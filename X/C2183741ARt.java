package X;

import Y.AObjectS177S0100000_40;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.skylight.HomeSkylightMaskView;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ARt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2183741ARt extends FrameLayout implements C1IJ9 {
    public int a;
    public View b;
    public InterfaceC2183761ARv c;
    public int d;
    public C1IJ9 e;
    public int f;
    public final ViewGroup g;
    public final HomeSkylightMaskView h;

    @Override // X.C1IJ9
    public final void LIZ() {
    }

    @Override // X.C1IJ9
    public final void LIZLLL() {
    }

    public Fragment getHostFragment() {
        return null;
    }

    @Override // X.C1IJ9
    public final void onPause() {
    }

    @Override // X.C1IJ9
    public final void onResume() {
    }

    @Override // X.C1IJ9
    public int getContentHeight() {
        return this.d;
    }

    @Override // X.C1IJ9
    public final boolean isShowing() {
        if (getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C1IJ9 c1ij9 = this.e;
        if (c1ij9 != null) {
            c1ij9.LIZLLL();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1IJ9 c1ij9 = this.e;
        if (c1ij9 != null) {
            c1ij9.LIZ();
        }
    }

    @Override // X.C1IJ9
    public final void LJ() {
        this.c = null;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.g);
        HomeSkylightMaskView homeSkylightMaskView = this.h;
        homeSkylightMaskView.getClass();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(homeSkylightMaskView, null);
        homeSkylightMaskView.f = false;
    }

    public final void LJIIIIZZ() {
        if (isShowing()) {
            View view = this.b;
            if (view != null) {
                view.setTranslationY(this.d + this.f);
                return;
            }
            return;
        }
        View view2 = this.b;
        if (view2 == null) {
            return;
        }
        view2.setTranslationY(0.0f);
    }

    @Override // X.C1IJA
    public final void LJFF(AObjectS177S0100000_40 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
    }

    @Override // X.C1IJ9
    public final void LJI(View anchorView) {
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        this.b = anchorView;
    }

    public final void setContainerManager$homepage_structure_release(C1IJ9 container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.e = container;
    }

    public void setEnableScrollSwitchTab(boolean z) {
        this.h.setFakeCanScrollHorizontally(!z);
    }

    @Override // X.C1IJ9
    public void setOffsetWithAnchor(int i) {
        this.f = i;
        LJIIIIZZ();
    }

    public void setTopMarginWithParent(int i) {
        this.a = i;
        ViewExtensionFunctionsKt.setMargin(this.g, 0, i, 0, 0);
    }

    @Override // X.C1IJ9
    public final void updateContentHeight(int i) {
        this.d = i;
        C1044620dBJ.LJJJLL(this.g, i);
        LJIIIIZZ();
    }

    @Override // X.C1IJ9
    public final void LIZIZ(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        ViewExtensionsKt.LJIIIZ(this);
        container.addView(this);
        ViewExtensionFunctionsKt.setMargin(this.g, 0, this.a, 0, 0);
    }

    @Override // X.C1IJ9
    public final void hide(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        setVisibility(8);
        LJIIIIZZ();
        this.h.g = false;
    }

    @Override // X.C1IJ9
    public final void show(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        setVisibility(0);
        LJIIIIZZ();
        this.h.g = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2183741ARt(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(context, R.layout.__res_0x7f0d15c0, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yip);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.g = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yit);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.h = (HomeSkylightMaskView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        setVisibility(8);
    }

    @Override // X.C1IJ9
    public final void LJII(InterfaceC2183761ARv content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.c = content;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.g);
        ViewExtensionsKt.LJIIIZ(content.getView());
        this.g.addView(content.getView());
        this.h.setOnSkyLightGestureListener(new InterfaceC2183711ARq() { // from class: X.1ARr
            @Override // X.InterfaceC2183711ARq
            public final boolean LIZ() {
                InterfaceC2183761ARv interfaceC2183761ARv = this.a.c;
                if (interfaceC2183761ARv != null) {
                    return interfaceC2183761ARv.LIZ();
                }
                return false;
            }

            @Override // X.InterfaceC2183711ARq
            public final boolean LJII() {
                InterfaceC2183761ARv interfaceC2183761ARv = this.a.c;
                if (interfaceC2183761ARv != null) {
                    return interfaceC2183761ARv.LJII();
                }
                return false;
            }

            @Override // X.InterfaceC2183711ARq
            public final void LJIIIIZZ() {
                InterfaceC2183761ARv interfaceC2183761ARv = this.a.c;
                if (interfaceC2183761ARv != null) {
                    interfaceC2183761ARv.LJIIIIZZ();
                }
            }

            @Override // X.InterfaceC2183711ARq
            public void onCancelEvent() {
                InterfaceC2183761ARv interfaceC2183761ARv = this.a.c;
                if (interfaceC2183761ARv != null) {
                    interfaceC2183761ARv.onCancelEvent();
                }
            }

            @Override // X.InterfaceC2183711ARq
            public final boolean LIZLLL(float f, float f2) {
                InterfaceC2183761ARv interfaceC2183761ARv = this.a.c;
                if (interfaceC2183761ARv != null) {
                    return interfaceC2183761ARv.LIZLLL(f, f2);
                }
                return false;
            }

            @Override // X.InterfaceC2183711ARq
            public final boolean LJIIIZ(float f, float f2) {
                InterfaceC2183761ARv interfaceC2183761ARv = this.a.c;
                if (interfaceC2183761ARv != null) {
                    return interfaceC2183761ARv.LJIIIZ(f, f2);
                }
                return false;
            }
        });
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sky.SkylightTopContainerView", "com_ss_android_ugc_aweme_skylight_SkylightTopContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C1IJA
    public final void LIZJ(Fragment owner, Observer observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
    }
}
