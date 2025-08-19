package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.UIRefreshMonitor;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DsX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2273821DsX {
    public static View LIZ;
    public static View LIZIZ;
    public static int LIZJ;
    public static int LIZLLL;
    public static boolean LJ;
    public static final RunnableC2273841DsZ LJFF = RunnableC2273841DsZ.a;

    public static void LIZLLL() {
        if (!LJ) {
            if (LIZJ > 0 || LIZLLL > 0) {
                Choreographer choreographer = Choreographer.getInstance();
                Intrinsics.checkNotNullExpressionValue(choreographer, "getInstance(...)");
                C2272091Dpk.LIZIZ(choreographer, LJFF);
                LJ = true;
            }
        }
    }

    public static boolean LIZIZ(int i) {
        if (i != 0) {
            if (i != 1 || !UIRefreshMonitor.LIZJ()) {
                return false;
            }
            return ((C2273861Dsb) UIRefreshMonitor.LIZJ.getValue()).LIZ();
        }
        if (!UIRefreshMonitor.LIZJ()) {
            return false;
        }
        return ((C2273861Dsb) UIRefreshMonitor.LIZLLL.getValue()).LIZ();
    }

    public static void LIZJ(View view) throws Resources.NotFoundException {
        String resourceEntryName;
        List<String> listLIZLLL = UIRefreshMonitor.LIZIZ().LIZLLL();
        if (listLIZLLL != null && (!listLIZLLL.isEmpty())) {
            String str = "NO_ID";
            if (view == null) {
                str = "";
            } else {
                try {
                    if (view.getId() == -1) {
                        resourceEntryName = "NO_ID";
                    } else {
                        resourceEntryName = view.getContext().getResources().getResourceEntryName(view.getId());
                    }
                    Intrinsics.checkNotNull(resourceEntryName);
                    str = resourceEntryName;
                } catch (Resources.NotFoundException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.mai14.uir", "gvid", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                }
            }
            listLIZLLL.contains(str);
        }
        List<String> listLIZJ = UIRefreshMonitor.LIZIZ().LIZJ();
        if (listLIZJ != null && (!listLIZJ.isEmpty())) {
            listLIZJ.contains(view.getClass().getSimpleName());
        }
    }

    public static Map LIZ(View view) {
        ViewGroup viewGroup;
        boolean z;
        Object obj;
        Object obj2;
        String strName;
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
            ViewParent parent = view.getParent();
            Object obj3 = null;
            if (parent instanceof ViewGroup) {
                viewGroup = (ViewGroup) parent;
            } else {
                viewGroup = null;
            }
            boolean z2 = true;
            if (viewGroup != null && viewGroup.getClipChildren()) {
                z = true;
            } else {
                z = false;
            }
            String str = "true";
            if (z) {
                obj = "true";
            } else {
                obj = "false";
            }
            linkedHashMap.put("parentClipChildren", obj);
            linkedHashMap.put("positonX", String.valueOf(iArr[0]));
            linkedHashMap.put("positonY", String.valueOf(iArr[1]));
            linkedHashMap.put("postionZ", String.valueOf(view.getZ()));
            linkedHashMap.put("width", String.valueOf(view.getWidth()));
            linkedHashMap.put("height", String.valueOf(view.getHeight()));
            if (Intrinsics.areEqual(view.getOutlineProvider(), ViewOutlineProvider.BACKGROUND)) {
                obj2 = "true";
            } else {
                obj2 = "false";
            }
            linkedHashMap.put("defaultOutlineProvider", obj2);
            if (Build.VERSION.SDK_INT >= 29) {
                Drawable background = view.getBackground();
                if (background == null || !background.isProjected()) {
                    z2 = false;
                }
                if (!z2) {
                    str = "false";
                }
                linkedHashMap.put("backgroundProjected", str);
            } else {
                linkedHashMap.put("backgroundProjected", "false");
            }
            linkedHashMap.put("durationSinceBoot", String.valueOf((System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ) / 1000));
            for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
                if (context instanceof Activity) {
                    obj3 = (Activity) context;
                }
            }
            if (obj3 instanceof LifecycleOwner) {
                strName = ((LifecycleOwner) obj3).getLifecycle().getCurrentState().name();
            } else {
                strName = "unknown";
            }
            linkedHashMap.put("pageState", strName);
            return linkedHashMap;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.mai14.uir", "gex", "java/lang/Throwable", ProfileManager.VERSION);
            return MapsKt__MapsKt.emptyMap();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0071 A[PHI: r6
      0x0071: PHI (r6v2 java.lang.String) = (r6v0 java.lang.String), (r6v3 java.lang.String) binds: [B:24:0x0054, B:22:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(final android.view.View r17, final android.view.View r18, int r19, final int r20) {
        /*
            if (r17 == 0) goto Lb
            r1 = 1
            r2 = r19
            r16 = r18
            if (r2 != r1) goto Lc
            if (r16 != 0) goto Lc
        Lb:
            return
        Lc:
            android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            java.lang.Thread r0 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.getLooperThread(r0)
            java.lang.StackTraceElement[] r3 = r0.getStackTrace()
            if (r2 != r1) goto L1f
            r4 = 6
        L1b:
            int r0 = r3.length
            if (r0 > r4) goto L21
            return
        L1f:
            r4 = 7
            goto L1b
        L21:
            if (r2 != r1) goto L78
            com.bytedance.scalpel.bigjank.HighFreqRefreshType r5 = com.bytedance.scalpel.bigjank.HighFreqRefreshType.INVALIDATE
        L25:
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            boolean r13 = r0.isAppBackground()
            java.lang.String r15 = com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils.LIZIZ()
            android.content.Context r0 = r17.getContext()
            java.lang.String r8 = ""
            if (r0 == 0) goto L76
            java.lang.Class r0 = r0.getClass()
            java.lang.String r14 = r0.getSimpleName()
        L3f:
            boolean r11 = r17.isShown()
            boolean r12 = r17.isInLayout()
            if (r16 == 0) goto L53
            java.lang.Class r0 = r16.getClass()
            java.lang.String r6 = r0.getCanonicalName()
            if (r6 != 0) goto L71
        L53:
            r6 = r8
            if (r16 != 0) goto L71
            r7 = -1
        L57:
            java.lang.Class r0 = r17.getClass()
            java.lang.String r0 = r0.getCanonicalName()
            if (r0 == 0) goto L62
            r8 = r0
        L62:
            int r9 = r17.getId()
            X.0jAv r2 = new X.0jAv
            r10 = r20
            r2.<init>()
            bolts.Task.callInBackground(r2)
            return
        L71:
            int r7 = r16.getId()
            goto L57
        L76:
            r14 = r8
            goto L3f
        L78:
            com.bytedance.scalpel.bigjank.HighFreqRefreshType r5 = com.bytedance.scalpel.bigjank.HighFreqRefreshType.REQUEST_LAYOUT
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2273821DsX.LJ(android.view.View, android.view.View, int, int):void");
    }
}
