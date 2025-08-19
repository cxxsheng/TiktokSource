package X;

import Y.AObjectS286S0100000_16;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qad, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C677240Qad extends Scene {
    public final C689040Qtf<Boolean> a;
    public final C689040Qtf<Boolean> b;
    public final C689040Qtf<Pair<Boolean, Boolean>> c;
    public RelativeLayout d;
    public RelativeLayout e;

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        View viewRequireViewById = requireViewById(R.id.e8__res_0x7f0a25f6);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.e = (RelativeLayout) viewRequireViewById;
        View viewRequireViewById2 = requireViewById(R.id.e8__res_0x7f0a25f5);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        this.d = (RelativeLayout) viewRequireViewById2;
        RelativeLayout relativeLayout = this.e;
        RelativeLayout relativeLayout2 = null;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cornersTop");
            relativeLayout = null;
        }
        relativeLayout.setVisibility(0);
        RelativeLayout relativeLayout3 = this.d;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cornersBottom");
        } else {
            relativeLayout2 = relativeLayout3;
        }
        relativeLayout2.setVisibility(0);
        this.b.observe(this, new AObjectS286S0100000_16(this, 895));
        this.c.observe(this, new AObjectS286S0100000_16(this, 896));
        this.a.observe(this, new AObjectS286S0100000_16(this, 897));
    }

    public C677240Qad(C692300Qyv showCorner, C689040Qtf enableTopMarginEvent, C689040Qtf relayoutEvent) {
        Intrinsics.checkNotNullParameter(showCorner, "showCorner");
        Intrinsics.checkNotNullParameter(enableTopMarginEvent, "enableTopMarginEvent");
        Intrinsics.checkNotNullParameter(relayoutEvent, "relayoutEvent");
        this.a = showCorner;
        this.b = enableTopMarginEvent;
        this.c = relayoutEvent;
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d444c, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
