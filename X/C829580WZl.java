package X;

import Y.ACListenerS57S0100000_20;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sidebar.templateui.SideBarRouteManager;
import com.ss.android.ugc.aweme.views.RoundedFrameLayout;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WZl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C829580WZl extends RoundedFrameLayout implements InterfaceC828980WXd<C829490WZc>, InterfaceC565180LzN {
    public final C849860XFl c;
    public final DuxTextView d;
    public final SmartImageView e;
    public final DuxBadgeView f;
    public C829490WZc g;
    public View.OnClickListener h;
    public SideBarRouteManager i;
    public C829590WZm j;
    public boolean k;
    public AbstractC829770Wa4 l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f2372m;
    public final Lazy n;

    @Override // X.InterfaceC828980WXd
    public final void LLI(int i, Integer num) {
    }

    @Override // X.InterfaceC565180LzN
    public final void onClose() {
    }

    @Override // X.InterfaceC828980WXd
    public final void updateSubTitle(String str) {
    }

    @Override // X.InterfaceC828980WXd
    public final AbstractC829770Wa4 LLJJJ() {
        return this.l;
    }

    public final AbstractC829770Wa4 getCurrentTipsType() {
        return this.l;
    }

    public final View.OnClickListener getItemClickListener() {
        return this.h;
    }

    @Override // X.InterfaceC828980WXd
    public View getBubbleAnchorView() {
        return C829000WXf.LIZ(this);
    }

    private final ImageDisplayListener getImgDisplayListener() {
        return (ImageDisplayListener) this.n.getValue();
    }

    public final InterfaceC829820Wa9 getSideBarAbility() {
        return (InterfaceC829820Wa9) this.f2372m.getValue();
    }

    @Override // X.InterfaceC565180LzN
    public final void onOpen() {
        C829590WZm c829590WZm;
        if (this.k && (c829590WZm = this.j) != null) {
            LIZIZ(c829590WZm);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.j = null;
        InterfaceC829820Wa9 sideBarAbility = getSideBarAbility();
        if (sideBarAbility != null) {
            sideBarAbility.LJJJJZ(this);
        }
        SideBarRouteManager sideBarRouteManager = this.i;
        if (sideBarRouteManager != null) {
            Disposable disposable = sideBarRouteManager.LIZLLL;
            if (disposable != null) {
                disposable.dispose();
            }
            sideBarRouteManager.LIZLLL = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC829820Wa9 sideBarAbility = getSideBarAbility();
        if (sideBarAbility != null) {
            sideBarAbility.LJLJJLL(this);
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.i = new SideBarRouteManager(context, this.c.LIZJ);
    }

    public final void setItemClickListener(View.OnClickListener onClickListener) {
        this.h = onClickListener;
    }

    @Override // X.InterfaceC828980WXd
    public final boolean LL(String subTitle) {
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        return false;
    }

    @Override // X.InterfaceC828980WXd
    public void setClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.h = listener;
    }

    public final void setCurrentTipsType(AbstractC829770Wa4 abstractC829770Wa4) {
        Intrinsics.checkNotNullParameter(abstractC829770Wa4, "<set-?>");
        this.l = abstractC829770Wa4;
    }

    @Override // X.InterfaceC828980WXd
    public final void updateDotTip(boolean z) {
        this.f.setMode(1);
        if (z) {
            this.f.setVisibility(0);
            this.l = C829800Wa7.LIZ;
        } else {
            this.f.hide();
            this.l = C829780Wa5.LIZ;
        }
    }

    public final void LIZIZ(C829590WZm imgLoadConfig) {
        Intrinsics.checkNotNullParameter(imgLoadConfig, "imgLoadConfig");
        this.k = false;
        this.j = imgLoadConfig;
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(imgLoadConfig.LIZIZ);
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
        C0WY7.LIZ(lightenImageRequestBuilderLoad, "BottomButtonCellView", imgLoadConfig.LIZ);
        lightenImageRequestBuilderLoad.into(imgLoadConfig.LIZJ);
        lightenImageRequestBuilderLoad.placeholder(imgLoadConfig.LIZLLL);
        lightenImageRequestBuilderLoad.display(getImgDisplayListener());
    }

    @Override // com.ss.android.ugc.aweme.views.RoundedFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.tem2.BottomButtonCellView", "com_ss_android_ugc_aweme_sidebar_templateui_BottomButtonCellView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C829580WZl(C849860XFl sContext) {
        super(sContext.LIZ.requireContext(), null, 0);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        this.c = sContext;
        this.l = C829780Wa5.LIZ;
        this.f2372m = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(656));
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d159f, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vz6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nxa);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gax);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = (DuxBadgeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.n = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS851S0100000_20(this, 792));
    }

    @Override // X.InterfaceC828980WXd
    public final void updateData(C829490WZc c829490WZc) {
        int i;
        C829430WYw c829430WYwLIZ;
        String strLIZIZ;
        int i2;
        C829430WYw c829430WYwLIZ2;
        String strLIZ;
        C829490WZc data = c829490WZc;
        Intrinsics.checkNotNullParameter(data, "data");
        this.g = data;
        this.d.setText(data.LIZLLL());
        C849930XFs c849930XFs = C849930XFs.LIZ;
        C829700WZx c829700WZxLJIIIIZZ = C849930XFs.LJIIIZ().LJIIIIZZ();
        c849930XFs.LIZ(this.d, c829700WZxLJIIIIZZ.LJII());
        c849930XFs.LJI(c829700WZxLJIIIIZZ.LIZIZ(), this.e);
        c849930XFs.LIZLLL(this.f);
        Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082a00);
        String str = "";
        if (this.c.LIZIZ) {
            C829490WZc c829490WZc2 = this.g;
            if (c829490WZc2 != null && (c829430WYwLIZ2 = c829490WZc2.LIZ()) != null && (strLIZ = c829430WYwLIZ2.LIZ()) != null) {
                str = strLIZ;
            }
            this.d.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060e04));
            if (drawable != null) {
                DrawableCompat.wrap(drawable);
                Drawable drawableMutate = drawable.mutate();
                Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060098));
            }
            setClickable(true);
            i = R.drawable.__res_0x7f082728;
        } else {
            C829490WZc c829490WZc3 = this.g;
            if (c829490WZc3 != null && (c829430WYwLIZ = c829490WZc3.LIZ()) != null && (strLIZIZ = c829430WYwLIZ.LIZIZ()) != null) {
                str = strLIZIZ;
            }
            this.d.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060e05));
            if (drawable != null) {
                DrawableCompat.wrap(drawable);
                Drawable drawableMutate2 = drawable.mutate();
                Intrinsics.checkNotNullExpressionValue(drawableMutate2, "mutate(...)");
                DrawableCompat.setTint(drawableMutate2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06016f));
            }
            setClickable(true);
            i = R.drawable.__res_0x7f0828d2;
        }
        Context context = getContext();
        if (this.c.LIZIZ) {
            i2 = R.drawable.__res_0x7f0824bb;
        } else {
            i2 = R.drawable.__res_0x7f0824bc;
        }
        setBackground(ContextCompat.getDrawable(context, i2));
        LIZIZ(new C829590WZm(i, this.e, this.c.LIZJ, str));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS57S0100000_20(this, 174));
    }

    @Override // X.InterfaceC828980WXd
    public final void LJJLIIIJJIZ(Bundle bundle, String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        FragmentActivity activity = this.c.LIZ.getActivity();
        if (activity != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            boolean z = this.c.LJ.get("dependent_plugins") instanceof List;
            SideBarRouteManager sideBarRouteManager = this.i;
            if (sideBarRouteManager != null) {
                sideBarRouteManager.LIZIZ(schema, activity, bundle);
            }
        }
    }
}
