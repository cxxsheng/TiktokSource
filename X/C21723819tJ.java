package X;

import android.app.Activity;
import android.app.Application;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.deeplink.ZlinkDependAbility;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.19tJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21723819tJ implements Application.ActivityLifecycleCallbacks {
    public int a;
    public final /* synthetic */ C21724619tR b;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    public C21723819tJ(C21724619tR c21724619tR) {
        this.b = c21724619tR;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (activity != null) {
            this.b.LIZIZ.remove(activity);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00c8  */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityStarted(final android.app.Activity r7) {
        /*
            r6 = this;
            r1 = 0
            if (r7 == 0) goto L52
            java.lang.Class r0 = r7.getClass()
            java.lang.String r4 = r0.getCanonicalName()
        Lb:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            java.lang.String r3 = "AppFrontBackHelper"
            if (r0 != 0) goto L54
            com.bytedance.ug.sdk.deeplink.ZlinkDependAbility r0 = X.C21721219st.LIZ
            if (r0 == 0) goto L1b
            java.util.List r1 = r0.getForbiddenActivityList()
        L1b:
            boolean r0 = X.C1255740ifp.LIZ(r1)
            if (r0 != 0) goto L54
            if (r7 == 0) goto L54
            java.util.Iterator r1 = r1.iterator()
        L27:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L54
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            boolean r0 = r4.equalsIgnoreCase(r2)
            if (r0 == 0) goto L27
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "the forbidden activity is "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = " result the counter invalid where onActivityStarted"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C462740HyX.LIZ(r3, r0)
            return
        L52:
            r4 = r1
            goto Lb
        L54:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 == 0) goto L69
            java.lang.String r0 = "the activity is null which results the counter valid where onActivityStarted"
            X.C462740HyX.LIZ(r3, r0)
        L5f:
            int r0 = r6.a
            r1 = 1
            int r0 = r0 + 1
            r6.a = r0
            if (r0 != r1) goto Ldb
            goto L82
        L69:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "the activity is "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = " which results the counter valid where onActivityStarted"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C462740HyX.LIZ(r3, r0)
            goto L5f
        L82:
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> Lcc
            r0 = 29
            if (r1 >= r0) goto L8e
            X.19tR r0 = r6.b     // Catch: java.lang.Throwable -> Lcc
            r0.LIZIZ(r7)     // Catch: java.lang.Throwable -> Lcc
            return
        L8e:
            if (r7 == 0) goto La5
            android.view.Window r0 = r7.getWindow()     // Catch: java.lang.Throwable -> Lcc
            if (r0 == 0) goto La5
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(r0)     // Catch: java.lang.Throwable -> Lcc
            if (r1 == 0) goto La5
            X.19tv r0 = new X.19tv     // Catch: java.lang.Throwable -> Lcc
            r0.<init>()     // Catch: java.lang.Throwable -> Lcc
            t.TimonTransmit.android_view_View_post(r1, r0)     // Catch: java.lang.Throwable -> Lcc
            return
        La5:
            android.os.Handler r5 = X.C462750HyY.LIZLLL()     // Catch: java.lang.Throwable -> Lcc
            if (r5 == 0) goto Ldb
            com.bytedance.ug.sdk.deeplink.IZlinkDepend r0 = X.C21721219st.LIZ()     // Catch: java.lang.Throwable -> Lcc
            if (r0 == 0) goto Lc8
            com.bytedance.ug.sdk.deeplink.IZlinkDepend r0 = X.C21721219st.LIZ()     // Catch: java.lang.Throwable -> Lcc
            long r1 = r0.delayMillis()     // Catch: java.lang.Throwable -> Lcc
            r3 = 0
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto Lc8
        Lbf:
            X.19tw r0 = new X.19tw     // Catch: java.lang.Throwable -> Lcc
            r0.<init>()     // Catch: java.lang.Throwable -> Lcc
            r5.postDelayed(r0, r1)     // Catch: java.lang.Throwable -> Lcc
            goto Lcb
        Lc8:
            r1 = 500(0x1f4, double:2.47E-321)
            goto Lbf
        Lcb:
            return
        Lcc:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ug.sd.dee.h.AppFrontBackHelper$1"
            java.lang.String r0 = "handleEnterForeground"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        Ldb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21723819tJ.onActivityStarted(android.app.Activity):void");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        String canonicalName;
        List<String> forbiddenActivityList = null;
        if (activity != null) {
            canonicalName = activity.getClass().getCanonicalName();
        } else {
            canonicalName = null;
        }
        if (!TextUtils.isEmpty(canonicalName)) {
            ZlinkDependAbility zlinkDependAbility = C21721219st.LIZ;
            if (zlinkDependAbility != null) {
                forbiddenActivityList = zlinkDependAbility.getForbiddenActivityList();
            }
            if (!C1255740ifp.LIZ(forbiddenActivityList) && activity != null) {
                for (String str : forbiddenActivityList) {
                    if (canonicalName.equalsIgnoreCase(str)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("the forbidden activity is ");
                        sb.append(str);
                        sb.append(" result the counter invalid where onActivityStopped");
                        C462740HyX.LIZ("AppFrontBackHelper", StringBuilderCache.release(sb));
                        return;
                    }
                }
            }
        }
        if (TextUtils.isEmpty(canonicalName)) {
            C462740HyX.LIZ("AppFrontBackHelper", "the activity is null which results the counter valid where onActivityStopped");
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("the activity is ");
            sb2.append(canonicalName);
            sb2.append(" which results the counter valid where onActivityStopped");
            C462740HyX.LIZ("AppFrontBackHelper", StringBuilderCache.release(sb2));
        }
        int i = this.a - 1;
        this.a = i;
        if (i == 0) {
            C21724619tR c21724619tR = this.b;
            Iterator<InterfaceC21729419uD> it = c21724619tR.LIZJ.iterator();
            while (it.hasNext()) {
                InterfaceC21729419uD next = it.next();
                if (next != null) {
                    next.onBack();
                }
            }
            c21724619tR.LIZ = false;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        if (activity == null) {
            return;
        }
        this.b.LIZIZ.remove(activity);
        this.b.LIZIZ.add(activity);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityCreated ");
        sb.append(activity);
        C462740HyX.LIZ("AppFrontBackHelper", StringBuilderCache.release(sb));
        if (C21722419t5.LIZ(activity)) {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            C0IPD.LIZ(activity).getClass();
            if (C0IPD.LIZ != null && !TextUtils.isEmpty("first_launch_timestamp")) {
                SharedPreferences.Editor editorEdit = C0IPD.LIZ.edit();
                editorEdit.putLong("first_launch_timestamp", jCurrentTimeMillis);
                editorEdit.apply();
            }
        }
        if (C21722419t5.LIZIZ(activity.getClass().getCanonicalName())) {
            C21729119uA.LIZ.LIZIZ(activity, activity.getIntent());
        }
    }
}
