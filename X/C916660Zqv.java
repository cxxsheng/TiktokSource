package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.livesdk.preview.base.NoPriority;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zqv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C916660Zqv extends AbstractC916820ZrB {

    /* renamed from: t, reason: collision with root package name */
    public View f2690t;
    public View u;

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
    }

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "PreviewBottomGroupWidget";
    }

    @Override // X.AbstractC916820ZrB, X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.ug2;
    }

    @Override // X.AbstractC916820ZrB
    public final InterfaceC916870ZrG ui() {
        return NoPriority.NO_PRIORITY;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super.Wh();
        ViewGroup viewGroup = this.containerView;
        this.f2690t = viewGroup;
        if (!C916650Zqu.LIZ) {
            if (viewGroup != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.q1z);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.u = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        super.hi();
        if (!ABManager.getInstance().getBooleanValue(true, "live_preview_bottom_visiable_opt", 31744, true)) {
            View view = this.f2690t;
            if (view != null) {
                view.setAlpha(1.0f);
            }
            View view2 = this.f2690t;
            if (view2 != null) {
                view2.setTranslationY(0.0f);
            }
            View view3 = this.f2690t;
            if (view3 != null) {
                view3.setVisibility(0);
            }
        }
    }

    @Override // X.AbstractC916820ZrB, com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        View view;
        super.ti();
        if (!C916650Zqu.LIZ && (view = this.u) != null) {
            view.setAlpha(1.0f);
        }
        View view2 = this.f2690t;
        if (view2 != null) {
            view2.setAlpha(1.0f);
        }
        View view3 = this.f2690t;
        if (view3 != null) {
            view3.setTranslationY(0.0f);
        }
        View view4 = this.f2690t;
        if (view4 != null) {
            view4.setVisibility(0);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void li(Function1<? super Class<? extends VHWidget>, Unit> registerAction) {
        Intrinsics.checkNotNullParameter(registerAction, "registerAction");
        if (!C916650Zqu.LIZ) {
            registerAction.invoke(C916690Zqy.class);
            registerAction.invoke(C917270Zru.class);
            registerAction.invoke(C916670Zqw.class);
        }
    }
}
