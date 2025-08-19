package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cm0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C327570Cm0 {
    public static final int LJ;
    public static final int LJFF;
    public final AnchorV4VM LIZ;
    public Boolean LIZIZ;
    public Boolean LIZJ;
    public InterfaceC327580Cm1 LIZLLL;

    public final boolean LIZJ() {
        Boolean bool = this.LIZJ;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (LJFF == 1) {
            return true;
        }
        return false;
    }

    public final boolean LIZLLL() {
        Boolean bool = this.LIZIZ;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (LJ == 1) {
            return true;
        }
        return false;
    }

    public final void LIZ() {
        InterfaceC327580Cm1 interfaceC327580Cm1;
        View rootView;
        ViewGroup viewGroupLIZIZ;
        InterfaceC327580Cm1 interfaceC327580Cm12 = this.LIZLLL;
        if ((interfaceC327580Cm12 != null && (viewGroupLIZIZ = interfaceC327580Cm12.LIZIZ()) != null) || ((interfaceC327580Cm1 = this.LIZLLL) != null && (rootView = interfaceC327580Cm1.getRootView()) != null && (viewGroupLIZIZ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.aru)) != null)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViewsInLayout(viewGroupLIZIZ);
            if (LIZJ()) {
                Context context = viewGroupLIZIZ.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C325890CjI c325890CjI = new C325890CjI(context);
                c325890CjI.setId(R.id.arv);
                SceneContextHookUtil.setViewInvokePoint(c325890CjI, "com.bytedance.android.shopping.anchorv4.helper.TopAndBottomNavHelper.injectBottomNavView()");
                viewGroupLIZIZ.addView(c325890CjI, -1, -2);
                return;
            }
            Context context2 = viewGroupLIZIZ.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            C325330CiO c325330CiO = new C325330CiO(context2);
            c325330CiO.setId(R.id.aro);
            SceneContextHookUtil.setViewInvokePoint(c325330CiO, "com.bytedance.android.shopping.anchorv4.helper.TopAndBottomNavHelper.injectBottomNavView()");
            viewGroupLIZIZ.addView(c325330CiO, -1, -2);
        }
    }

    public final void LIZIZ() {
        InterfaceC327580Cm1 interfaceC327580Cm1;
        View rootView;
        ViewGroup viewGroupLIZ;
        boolean z = this.LIZ.sl1().LIZ;
        InterfaceC327580Cm1 interfaceC327580Cm12 = this.LIZLLL;
        if ((interfaceC327580Cm12 != null && (viewGroupLIZ = interfaceC327580Cm12.LIZ()) != null) || ((interfaceC327580Cm1 = this.LIZLLL) != null && (rootView = interfaceC327580Cm1.getRootView()) != null && (viewGroupLIZ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.avn)) != null)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViewsInLayout(viewGroupLIZ);
            if (LIZLLL()) {
                Context context = viewGroupLIZ.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C325960CjP c325960CjP = new C325960CjP(context);
                c325960CjP.setId(R.id.avo);
                SceneContextHookUtil.setViewInvokePoint(c325960CjP, "com.bytedance.android.shopping.anchorv4.helper.TopAndBottomNavHelper.injectTopNavView()");
                viewGroupLIZ.addView(c325960CjP, -1, -2);
                return;
            }
            Context context2 = viewGroupLIZ.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            C323210Cey c323210Cey = new C323210Cey(context2);
            c323210Cey.setId(R.id.avm);
            SceneContextHookUtil.setViewInvokePoint(c323210Cey, "com.bytedance.android.shopping.anchorv4.helper.TopAndBottomNavHelper.injectTopNavView()");
            viewGroupLIZ.addView(c323210Cey, -1, -2);
            Context context3 = viewGroupLIZ.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            C327300ClZ c327300ClZ = new C327300ClZ(context3);
            c327300ClZ.setId(R.id.avr);
            SceneContextHookUtil.setViewInvokePoint(c327300ClZ, "com.bytedance.android.shopping.anchorv4.helper.TopAndBottomNavHelper.injectTopNavView()");
            if (!z) {
                c327300ClZ.setAlpha(0.0f);
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = C357840Dtj.LIZIZ(80);
            viewGroupLIZ.addView(c327300ClZ, layoutParams);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    static {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C327570Cm0.<clinit>():void");
    }

    public C327570Cm0(AnchorV4VM anchorV4VM) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.LIZ = anchorV4VM;
    }

    public final void LJ(boolean z, boolean z2) {
        boolean z3;
        boolean z4 = true;
        if (z != LIZLLL()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2 == LIZJ()) {
            z4 = false;
        }
        this.LIZIZ = Boolean.valueOf(z);
        this.LIZJ = Boolean.valueOf(z2);
        if (z3) {
            LIZIZ();
            InterfaceC327580Cm1 interfaceC327580Cm1 = this.LIZLLL;
            if (interfaceC327580Cm1 != null) {
                interfaceC327580Cm1.LIZJ(z);
            }
        }
        if (z4) {
            LIZ();
            InterfaceC327580Cm1 interfaceC327580Cm12 = this.LIZLLL;
            if (interfaceC327580Cm12 != null) {
                interfaceC327580Cm12.LIZLLL(z2);
            }
        }
    }
}
