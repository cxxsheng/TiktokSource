package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.storytab.exp.StoryTabEmptyConfigSettings;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D20, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D20 extends FrameLayout implements InterfaceC2253441D1v {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;

    @Override // X.InterfaceC2253441D1v
    public View getView() {
        return this;
    }

    @Override // X.InterfaceC2253441D1v
    public View getEmptyView() {
        return getEmptyViewSubTab();
    }

    @Override // X.InterfaceC2253441D1v
    public View getErrorView() {
        return getErrorView2();
    }

    @Override // X.InterfaceC2253441D1v
    public View getLoadingView() {
        return getLoadingView2();
    }

    @Override // X.InterfaceC2253441D1v
    public View getLockView() {
        return getLockView2();
    }

    private final View getEmptyView2() {
        return (View) this.b.getValue();
    }

    private final View getEmptyViewSubTab() {
        return (View) this.a.getValue();
    }

    private final View getErrorView2() {
        return (View) this.d.getValue();
    }

    private final View getLoadingView2() {
        return (View) this.e.getValue();
    }

    private final View getLockView2() {
        return (View) this.c.getValue();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto6.ui.oth.oth1", "com_ss_android_ugc_aweme_storytab_ui_other_OtherStoryTabStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1D20(Context context) {
        TextView textView;
        TextView textView2;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 587));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 586));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 590));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 588));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 589));
        View.inflate(context, R.layout.__res_0x7f0d35a9, this);
        View emptyViewSubTab = getEmptyViewSubTab();
        if (emptyViewSubTab != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(emptyViewSubTab, R.id.sr__res_0x7f0a7bda)) != null) {
            BrandService brandService = BrandService.INSTANCE;
            StoryTabEmptyConfigSettings.LIZ.getClass();
            textView2.setText(brandService.getString(((C1D21) StoryTabEmptyConfigSettings.LIZJ.getValue()).LIZJ()));
        }
        View emptyViewSubTab2 = getEmptyViewSubTab();
        if (emptyViewSubTab2 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(emptyViewSubTab2, R.id.sr9)) != null) {
            BrandService brandService2 = BrandService.INSTANCE;
            StoryTabEmptyConfigSettings.LIZ.getClass();
            textView.setText(brandService2.getString(((C1D21) StoryTabEmptyConfigSettings.LIZJ.getValue()).LIZIZ()));
        }
        View emptyView2 = getEmptyView2();
        if (emptyView2 != null) {
            ViewExtensionsKt.makeGone(emptyView2);
        }
    }
}
