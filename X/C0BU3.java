package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.inspire.model.MaterialDetail;
import com.ss.android.ugc.aweme.inspire.model.RecordInspireKt;
import com.ss.android.ugc.aweme.profile.api.CollectionType;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BU3, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BU3 extends RecyclerView.ViewHolder implements InterfaceC1031000cpL {
    public final C431920Gpv a;
    public final RemoteImageView b;
    public final DmtTextView c;
    public final DmtTextView d;
    public final AppCompatImageView e;
    public final DmtTextView f;
    public final DmtTextView g;
    public final View h;
    public final View i;
    public MaterialDetail j;

    @Override // X.InterfaceC1031000cpL
    public final void K1() {
        MaterialDetail materialDetail = this.j;
        if (materialDetail != null) {
            if (RecordInspireKt.LIZ(materialDetail)) {
                C433370GsG.LIZJ(C423090Gbg.LIZ(materialDetail), "collection_sticker_and_mv", CollectionType.EffectTemplateCollectionType.getTabKeyWord());
            } else {
                C433370GsG.LIZ(materialDetail.getEffect(), "collection_sticker_and_mv", CollectionType.EffectTemplateCollectionType.getTabKeyWord());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0BU3(View itemView, C431920Gpv adapter) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.a = adapter;
        ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
        ProfileLargeFontModeUtil.LIZ.getClass();
        layoutParams.height = ProfileLargeFontModeUtil.LJIIZILJ(56);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uw__res_0x7f0a892b);
        RemoteImageView remoteImageView = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        remoteImageView.getLayoutParams().width = ProfileLargeFontModeUtil.LJIIZILJ(56);
        remoteImageView.getLayoutParams().height = ProfileLargeFontModeUtil.LJIIZILJ(56);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "apply(...)");
        this.b = remoteImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uxi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uxb);
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        dmtTextView.getLayoutParams().width = ProfileLargeFontModeUtil.LJIIZILJ(26);
        dmtTextView.getLayoutParams().height = ProfileLargeFontModeUtil.LJIIZILJ(14);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "apply(...)");
        this.d = dmtTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uxh);
        AppCompatImageView appCompatImageView = (AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        appCompatImageView.getLayoutParams().width = ProfileLargeFontModeUtil.LJIIZILJ(14);
        appCompatImageView.getLayoutParams().height = ProfileLargeFontModeUtil.LJIIZILJ(14);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "apply(...)");
        this.e = appCompatImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uxf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uxg);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.getLayoutParams().width = ProfileLargeFontModeUtil.LJIIZILJ(2);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.getLayoutParams().height = ProfileLargeFontModeUtil.LJIIZILJ(3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uxj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.g = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uxe);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8.getLayoutParams().width = ProfileLargeFontModeUtil.LJIIZILJ(68);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8.getLayoutParams().height = ProfileLargeFontModeUtil.LJIIZILJ(28);
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uw__res_0x7f0a892a);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9.getLayoutParams().width = ProfileLargeFontModeUtil.LJIIZILJ(12);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9.getLayoutParams().height = ProfileLargeFontModeUtil.LJIIZILJ(12);
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        ConstraintLayout constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uxc);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8.setVisibility(0);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9.setVisibility(8);
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(constraintLayout);
        constraintSet.clear(R.id.uxa, 7);
        constraintSet.connect(R.id.uxa, 7, R.id.uxe, 6);
        constraintSet.applyTo(constraintLayout);
    }
}
