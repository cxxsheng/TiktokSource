package X;

import android.graphics.PointF;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ui.UIExtKt;
import com.ss.android.ugc.campaign.float_pendant.FloatViewLayout;
import com.ss.android.ugc.pendant.core.FloatLayerService;
import com.ss.android.ugc.pendant.core.FloatLayerServiceImpl;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0fM3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1128160fM3 implements InterfaceC1128180fM5 {
    public final FragmentActivity a;
    public InterfaceC1128170fM4 b;

    @Override // X.InterfaceC1126420fJF
    public final String getEnterFrom() {
        return "playlet_pendant";
    }

    @Override // X.InterfaceC1126420fJF
    public final List<InterfaceC1126510fJO> LLJL() {
        InterfaceC1126510fJO topView = getTopView();
        if (topView == null) {
            return null;
        }
        return CollectionsKt__CollectionsJVMKt.listOf(topView);
    }

    public final InterfaceC1128170fM4 LIZLLL() {
        InterfaceC1128170fM4 interfaceC1128170fM4LIZ;
        if (this.b == null) {
            FloatLayerService floatLayerServiceLJI = FloatLayerServiceImpl.LJI();
            if (floatLayerServiceLJI != null) {
                interfaceC1128170fM4LIZ = floatLayerServiceLJI.LIZ("pendant", "playlet_video");
            } else {
                interfaceC1128170fM4LIZ = null;
            }
            this.b = interfaceC1128170fM4LIZ;
        }
        return this.b;
    }

    @Override // X.InterfaceC1126420fJF
    public final InterfaceC1126510fJO getTopView() {
        View view;
        C1128120fLz c1128120fLzLIZJ;
        InterfaceC1128170fM4 interfaceC1128170fM4LIZLLL = LIZLLL();
        if (interfaceC1128170fM4LIZLLL != null && (c1128120fLzLIZJ = interfaceC1128170fM4LIZLLL.LIZJ(this.a)) != null) {
            view = c1128120fLzLIZJ.LJFF;
        } else {
            view = null;
        }
        if (!(view instanceof InterfaceC1126510fJO)) {
            return null;
        }
        return (InterfaceC1126510fJO) view;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005f A[PHI: r2
      0x005f: PHI (r2v3 float) = (r2v2 float), (r2v5 float) binds: [B:30:0x005c, B:25:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0017  */
    @Override // X.InterfaceC1128180fM5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLJL() {
        /*
            r6 = this;
            X.0fM4 r1 = r6.LIZLLL()
            r2 = 0
            if (r1 == 0) goto L66
            androidx.fragment.app.FragmentActivity r0 = r6.a
            X.0fLz r5 = r1.LIZJ(r0)
            if (r5 == 0) goto L67
            com.ss.android.ugc.campaign.float_pendant.FloatViewLayout r4 = r5.LIZIZ
        L11:
            X.0fM4 r0 = r6.LIZLLL()
            if (r0 == 0) goto L64
            X.0fNc r3 = r0.LJIILIIL()
        L1b:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "tryAdjustPendantPosition, state="
            r1.append(r0)
            if (r4 == 0) goto L2a
            java.lang.Integer r2 = r4.getFloatState()
        L2a:
            r1.append(r2)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r4 == 0) goto L57
            java.lang.Integer r0 = r4.getFloatState()
            if (r0 == 0) goto L57
            int r0 = r0.intValue()
            if (r0 != 0) goto L57
            com.ss.android.ugc.aweme.ui.UIExtKt.LJ(r4)
            if (r3 == 0) goto L58
            android.graphics.PointF r0 = r3.LIZ()
            if (r0 == 0) goto L58
            float r2 = r0.x
        L4b:
            android.graphics.PointF r0 = r3.LIZ()
            if (r0 == 0) goto L5f
            float r1 = r0.y
        L53:
            r0 = 1
            r5.LIZ(r2, r1, r0)
        L57:
            return
        L58:
            float r2 = r4.getX()
            if (r3 == 0) goto L5f
            goto L4b
        L5f:
            float r1 = r4.getY()
            goto L53
        L64:
            r3 = r2
            goto L1b
        L66:
            r5 = r2
        L67:
            r4 = r2
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1128160fM3.LLLJL():void");
    }

    @Override // X.InterfaceC1128180fM5
    public final boolean getRealStayOnRight() {
        int screenWidth;
        int iRoundToInt;
        float x;
        InterfaceC1128170fM4 interfaceC1128170fM4LIZLLL;
        C1129130fNc c1129130fNcLJIILIIL;
        PointF pointFLIZ;
        View view;
        C1128120fLz c1128120fLzLIZJ;
        InterfaceC1128170fM4 interfaceC1128170fM4LIZLLL2 = LIZLLL();
        FloatViewLayout floatViewLayout = null;
        if (interfaceC1128170fM4LIZLLL2 != null && (c1128120fLzLIZJ = interfaceC1128170fM4LIZLLL2.LIZJ(this.a)) != null) {
            floatViewLayout = c1128120fLzLIZJ.LIZIZ;
        }
        if (floatViewLayout == null) {
            return false;
        }
        Object parent = floatViewLayout.getParent();
        if ((parent instanceof View) && (view = (View) parent) != null && view.getWidth() > 0) {
            screenWidth = view.getWidth();
        } else {
            screenWidth = UIUtils.getScreenWidth(this.a);
        }
        if (floatViewLayout.getWidth() <= 0) {
            try {
                UIExtKt.LJ(floatViewLayout);
                iRoundToInt = floatViewLayout.getMeasuredWidth();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.pen.pla13.pen1.ada.pla111", "grea1sta9ori", "java/lang/Throwable", ProfileManager.VERSION);
                ALog.e("PlayletPendantCoreComponent", "getRealStayOnRight, t=" + th);
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
        } else {
            iRoundToInt = floatViewLayout.getWidth();
        }
        if (floatViewLayout.getWidth() == 0 && floatViewLayout.getHeight() == 0 && (interfaceC1128170fM4LIZLLL = LIZLLL()) != null && (c1129130fNcLJIILIIL = interfaceC1128170fM4LIZLLL.LJIILIIL()) != null && (pointFLIZ = c1129130fNcLJIILIIL.LIZ()) != null) {
            x = pointFLIZ.x;
        } else {
            x = floatViewLayout.getX();
        }
        if (x + (iRoundToInt / 2) <= screenWidth / 2) {
            return false;
        }
        return true;
    }

    public C1128160fM3(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
    }
}
