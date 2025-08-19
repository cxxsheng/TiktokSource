package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0I2A, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I2A implements Application.ActivityLifecycleCallbacks {
    public static final C0I2A a = new C0I2A();
    public static final CopyOnWriteArrayList<String> b = new CopyOnWriteArrayList<>();
    public static String c;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @JvmStatic
    public static final String LIZ() {
        return LIZJ((String) CollectionsKt___CollectionsKt.lastOrNull((List) b));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZLLL() {
        /*
            r5 = 0
            java.util.concurrent.CopyOnWriteArrayList<java.lang.String> r2 = X.C0I2A.b     // Catch: java.lang.Throwable -> L1d
            int r1 = r2.size()     // Catch: java.lang.Throwable -> L1d
            r0 = 1
            if (r1 <= r0) goto L18
            int r0 = r2.size()     // Catch: java.lang.Throwable -> L1d
            int r0 = r0 + (-2)
            java.lang.Object r0 = r2.get(r0)     // Catch: java.lang.Throwable -> L1d
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L1d
            if (r0 != 0) goto L19
        L18:
            r0 = r5
        L19:
            if (r0 == 0) goto L2a
            r5 = r0
            goto L2a
        L1d:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.pla3.radar.analyzer.ActivityLifecycleCallbacks"
            java.lang.String r2 = "preActivity"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L2a:
            java.lang.String r0 = LIZJ(r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0I2A.LIZLLL():java.lang.String");
    }

    public static String LIZIZ(Activity activity) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(activity.getClass().getSimpleName());
        sb.append('#');
        sb.append(activity.hashCode());
        return StringBuilderCache.release(sb);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        SimRadar.keyScan("Activity", "onDestroy", LIZIZ(activity));
        b.remove(LIZIZ(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        SimRadar.keyScan("Activity", "onPause", LIZIZ(activity));
        c = LIZIZ(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        SimRadar.keyScan("Activity", "onStart", LIZIZ(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        SimRadar.keyScan("Activity", "onStop", LIZIZ(activity));
    }

    public static String LIZJ(String str) {
        String strSubstring;
        if (str != null) {
            try {
                strSubstring = str.substring(0, StringsKt__StringsKt.indexOf$default((CharSequence) str, "#", 0, false, 6, (Object) null));
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.pla3.radar.analyzer.ActivityLifecycleCallbacks", "idToSimpleName", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            strSubstring = null;
        }
        if (strSubstring == null) {
            return null;
        }
        return strSubstring;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        String str = c;
        if (str != null && !Intrinsics.areEqual(LIZIZ(activity), str)) {
            b.remove(str);
        }
        CopyOnWriteArrayList<String> copyOnWriteArrayList = b;
        copyOnWriteArrayList.remove(LIZIZ(activity));
        copyOnWriteArrayList.add(LIZIZ(activity));
        SimRadar.keyScan("Activity", "onResume", copyOnWriteArrayList);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        SimRadar.keyScan("Activity", "onCreate", LIZIZ(activity));
        b.add(LIZIZ(activity));
        c = null;
    }
}
