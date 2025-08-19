package X;

import Y.AObjectS286S0100000_16;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.als.DistinctMutableLiveState;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qgd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C680960Qgd extends Scene {
    public final DistinctMutableLiveState<Float> a;
    public long b;
    public LinearLayout c;
    public DmtTextView d;

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        View viewRequireViewById = requireViewById(R.id.eh1);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.c = (LinearLayout) viewRequireViewById;
        View viewRequireViewById2 = requireViewById(R.id.eh2);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewRequireViewById2;
        this.d = dmtTextView;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commerceStickerText");
            dmtTextView = null;
        }
        dmtTextView.setFontType("PingFangSC-Medium");
        this.a.observe(this, new AObjectS286S0100000_16(this, 690));
    }

    public C680960Qgd(C689040Qtf<Pair<Boolean, Boolean>> relayoutEvent, DistinctMutableLiveState<Float> translationY) {
        Intrinsics.checkNotNullParameter(relayoutEvent, "relayoutEvent");
        Intrinsics.checkNotNullParameter(translationY, "translationY");
        this.a = translationY;
        this.b = FaceStickerBean.NONE.getStickerId();
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d443f, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
