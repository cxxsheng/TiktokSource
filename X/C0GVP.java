package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.AICreationLoraChooseModelParams;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.AICreationLoraPortraitManageParams;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GVP, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GVP extends AbstractC2274651Dts {
    public final AICreationLoraPortraitManageParams a;
    public final AICreationLoraChooseModelParams b;

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        C2274291DtI.LIZIZ(this, false, new ALambdaS893S0100000_9(this, 380), 3);
        AlsDSLKt.LIZIZ(this, new ALambdaS893S0100000_9(this, 381));
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
    }

    public C0GVP(AICreationLoraPortraitManageParams businessParams, AICreationLoraChooseModelParams chooseModelCallback) {
        Intrinsics.checkNotNullParameter(businessParams, "businessParams");
        Intrinsics.checkNotNullParameter(chooseModelCallback, "chooseModelCallback");
        this.a = businessParams;
        this.b = chooseModelCallback;
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d02f9, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
