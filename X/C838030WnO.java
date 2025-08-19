package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.beauty.views.BeautyStyleFrameLayout;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WnO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C838030WnO extends FrameLayout implements InterfaceC1393900mGf {
    public final ViewGroup a;
    public C1393100mFN b;
    public Function0<? extends View> c;
    public View d;
    public final View e;
    public final BeautyStyleFrameLayout f;
    public C1394500mHd g;
    public View.OnClickListener h;
    public ViewGroup i;

    public ViewGroup getContainer() {
        return this.i;
    }

    @Override // android.view.View, android.view.ViewParent
    public final ViewGroup getParent() {
        return this.a;
    }

    @Override // X.InterfaceC1393900mGf
    public View getRoot() {
        return this.d;
    }

    public final Function0<View> getRootProvider() {
        return this.c;
    }

    public final C1393100mFN getViewConfig() {
        return this.b;
    }

    @Override // X.InterfaceC1393900mGf
    public final void dismiss() {
        C1394500mHd c1394500mHd = this.g;
        if (c1394500mHd != null) {
            c1394500mHd.endTransition(new C696830REw());
        }
    }

    @Override // X.InterfaceC1393900mGf
    public final void show() {
        C1394500mHd c1394500mHd = this.g;
        if (c1394500mHd != null) {
            this.b.getClass();
            c1394500mHd.LJ = true;
        }
        C1394500mHd c1394500mHd2 = this.g;
        if (c1394500mHd2 != null) {
            c1394500mHd2.startTransition(new C696830REw());
        }
    }

    @Override // X.InterfaceC1393900mGf
    public final void LIZ() {
        BeautyStyleFrameLayout beautyStyleFrameLayout = this.f;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        beautyStyleFrameLayout.LIZ(UIUtils.dip2Px(context, this.b.LIZLLL.LIZ));
        BeautyStyleFrameLayout beautyStyleFrameLayout2 = this.f;
        this.b.LIZLLL.getClass();
        beautyStyleFrameLayout2.getClass();
    }

    public final void setRootProvider(Function0<? extends View> function0) {
        this.c = function0;
    }

    public void setRoot(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.d = view;
    }

    public final void setViewConfig(C1393100mFN c1393100mFN) {
        Intrinsics.checkNotNullParameter(c1393100mFN, "<set-?>");
        this.b = c1393100mFN;
    }

    @Override // X.InterfaceC1393900mGf
    public void setContainer(ViewGroup value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.i = value;
        this.g = new C1394500mHd(this, getRoot(), value);
    }

    @Override // X.InterfaceC1393900mGf
    public void setDismissViewClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.h = listener;
        if (this.b.LIZ) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.e, listener);
        } else {
            this.e.setClickable(false);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.bea.im.v.InternalBeautyContentView", "com_ss_android_ugc_aweme_tools_beauty_impl_view_InternalBeautyContentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C838030WnO(Context context, ViewGroup parent, C1393100mFN viewConfig, Function0<? extends View> function0) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(viewConfig, "viewConfig");
        this.a = parent;
        this.b = viewConfig;
        this.c = function0;
        if (function0 == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = function0.invoke()) == null) {
            this.b.LIZLLL.getClass();
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d02f4, this, true);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "let(...)");
        }
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRoot(), R.id._36i_res_0x7f0ac37c);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setImportantForAccessibility(1);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setContentDescription(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext().getResources().getString(R.string.__res_0x7f110109));
        C1473905j4.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.f = (BeautyStyleFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRoot(), R.id.ixc);
        this.i = parent;
    }
}
