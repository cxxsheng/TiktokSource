package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.storytab.exp.StoryTabEmptyConfigSettings;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1D1r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2253401D1r extends FrameLayout implements InterfaceC2253441D1v {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;

    @Override // X.InterfaceC2253441D1v
    public View getLockView() {
        return null;
    }

    @Override // X.InterfaceC2253441D1v
    public View getView() {
        return this;
    }

    @Override // X.InterfaceC2253441D1v
    public View getEmptyView() {
        return getEmptyView2();
    }

    @Override // X.InterfaceC2253441D1v
    public View getErrorView() {
        return getErrorView2();
    }

    @Override // X.InterfaceC2253441D1v
    public View getLoadingView() {
        return getLoadingView2();
    }

    private final View getEmptyView2() {
        return (View) this.a.getValue();
    }

    private final View getErrorView2() {
        return (View) this.b.getValue();
    }

    private final View getLoadingView2() {
        return (View) this.c.getValue();
    }

    private final String getEmptyTitle() {
        StoryTabEmptyConfigSettings.LIZ.getClass();
        return ((C1D21) StoryTabEmptyConfigSettings.LIZJ.getValue()).LIZ();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto6.ui.my.MyStoryTabStatusView", "com_ss_android_ugc_aweme_storytab_ui_my_MyStoryTabStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2253401D1r(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 583));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 584));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 585));
        View.inflate(context, R.layout.__res_0x7f0d35a7, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.clp);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS932S0100000_48(context, 473));
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2_o_res_0x7f0abdfc);
        if (textView != null) {
            BrandService brandService = BrandService.INSTANCE;
            String strLJI = C2253271D1e.LIZIZ().LJI();
            textView.setText(brandService.getString((strLJI == null || !(StringsKt__StringsKt.isBlank(strLJI) ^ true)) ? "拍{social_brand}" : strLJI));
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2qw_res_0x7f0abab4);
        if (textView2 != null) {
            BrandService brandService2 = BrandService.INSTANCE;
            String emptyTitle = getEmptyTitle();
            textView2.setText(brandService2.getString(emptyTitle == null ? "生活{social_brand}，仅你的朋友可见" : emptyTitle));
        }
    }
}
