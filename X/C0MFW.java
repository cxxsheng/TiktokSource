package X;

import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.OnlyPictureContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.MediaViewSizeHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MFW, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MFW extends BasicViewHolder<C0MKD> {
    public final String M4;
    public final int N4;
    public SmartImageView O4;
    public final AbstractC1714740uc9 P4;
    public final AdapterController<Message> Q4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean H3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean J3() {
        if (this.n4 != null && !this.g2) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        SmartImageView smartImageView;
        super.s3();
        View view = this.y;
        if (view != null) {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tc8);
        } else {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tc8);
        }
        this.O4 = smartImageView;
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 146));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MFW(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.M4 = "IMOnlyPicture";
        this.N4 = C1740710vI2.LIZJ().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070697);
        this.P4 = (AbstractC1714740uc9) InjectionViewModelKt.LIZJ(this, "message_model");
        this.Q4 = (AdapterController) InjectionViewModelKt.LIZJ(this, "DelegateAdapter");
        InjectionViewModelKt.LIZJ(this, "recycler_view");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MFX
            public final /* synthetic */ Message LJIIIZ;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILLIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                if (this.LJIIIZ.getMsgStatus() != 3) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, message, baseContent, z);
                this.LJIIIZ = message;
                Intrinsics.checkNotNull(context);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        ViewGroup.LayoutParams layoutParams;
        GenericDraweeHierarchy hierarchy;
        GenericDraweeHierarchy hierarchy2;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        OnlyPictureContent onlyPictureContent = (OnlyPictureContent) item.LIZIZ;
        if (onlyPictureContent != null) {
            Pair<Integer, Integer> pairMeasureV1 = MediaViewSizeHelper.measureV1(onlyPictureContent.getWidth(), onlyPictureContent.getHeight());
            SmartImageView smartImageView = this.O4;
            FrameLayout.LayoutParams layoutParams2 = null;
            if (smartImageView != null) {
                layoutParams = smartImageView.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams) != null) {
                layoutParams2.width = pairMeasureV1.getFirst().intValue();
                layoutParams2.height = pairMeasureV1.getSecond().intValue();
            }
            SmartImageView smartImageView2 = this.O4;
            if (smartImageView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, layoutParams2);
            }
            float f = this.N4;
            RoundingParams roundingParamsFromCornersRadii = RoundingParams.fromCornersRadii(f, f, f, f);
            SmartImageView smartImageView3 = this.O4;
            if (smartImageView3 != null && (hierarchy2 = smartImageView3.getHierarchy()) != null) {
                hierarchy2.setRoundingParams(roundingParamsFromCornersRadii);
            }
            SmartImageView smartImageView4 = this.O4;
            if (smartImageView4 != null && (hierarchy = smartImageView4.getHierarchy()) != null) {
                hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
            }
            UrlModel urlModelLJ = C0MGX.LJ(onlyPictureContent.getUrl(), onlyPictureContent.getPicturePath());
            FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.O4);
            frescoLoadParams.setCallerId(this.M4);
            frescoLoadParams.setUrlModel(urlModelLJ);
            frescoLoadParams.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
            frescoLoadParams.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
            ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
        }
    }
}
