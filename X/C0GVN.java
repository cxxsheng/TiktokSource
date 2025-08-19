package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCustomBusinessParams;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GVN, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GVN extends AbstractC2274651Dts {
    public final C0GQU a;
    public final C0GV8 b;
    public final C0GR1 c;
    public final ShortVideoContext d;
    public final AICreationLoraCustomBusinessParams e;

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        C2274291DtI.LIZIZ(this, false, new ALambdaS893S0100000_9(this, 330), 3);
        AlsDSLKt.LIZIZ(this, new ALambdaS893S0100000_9(this, 331));
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d02bc, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public C0GVN(C0GQU mob, C0GV8 businessRouteParams, C0GR1 panelConfig, ShortVideoContext shortVideoContext, AICreationLoraCustomBusinessParams aICreationLoraCustomBusinessParams) {
        Intrinsics.checkNotNullParameter(mob, "mob");
        Intrinsics.checkNotNullParameter(businessRouteParams, "businessRouteParams");
        Intrinsics.checkNotNullParameter(panelConfig, "panelConfig");
        this.a = mob;
        this.b = businessRouteParams;
        this.c = panelConfig;
        this.d = shortVideoContext;
        this.e = aICreationLoraCustomBusinessParams;
    }
}
