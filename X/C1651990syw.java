package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Animatable;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageLoadListener;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.NitaInflateUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.GiftLabelTextView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveSendGiftAnimationView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemStatus;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ShowProbCountErrorTipsEffect;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftPanelNitaViewInfo;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0syw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1651990syw extends AbstractC1651980syv {
    public final TextView LJJJLZIJ;

    @Override // X.AbstractC1651980syv, com.bytedance.android.anya.BaseMVIView
    public final boolean LIZLLL(InterfaceC1479650oUy e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof ShowProbCountErrorTipsEffect) {
            C21198317qk.LIZ(R.string.__res_0x7f11a3f3, 0);
            return true;
        }
        return super.LIZLLL(e);
    }

    public final void LJJIIZI(ItemStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (C1652490szk.LIZ[status.ordinal()] == 1) {
            this.LJJJLZIJ.setVisibility(8);
        } else {
            this.LJJJLZIJ.setVisibility(0);
        }
    }

    @Override // X.AbstractC1651980syv
    public final String LJIJ(C1651860syj dialogIconModel) {
        String str;
        Intrinsics.checkNotNullParameter(dialogIconModel, "dialogIconModel");
        if (dialogIconModel.LJ && (str = dialogIconModel.LJI.LIZJ) != null && str.length() != 0) {
            String str2 = dialogIconModel.LJI.LIZJ;
            if (str2 == null) {
                return "";
            }
            return str2;
        }
        return super.LJIJ(dialogIconModel);
    }

    @Override // X.AbstractC1651980syv
    public final void LJIJJLI(IImageModel iImageModel) {
        if (iImageModel != null) {
            this.LJIJJLI.setVisibility(0);
            HSImageView hSImageView = this.LJIJJLI;
            ImageLoader.LJII(hSImageView, iImageModel, hSImageView.getWidth(), this.LJIJJLI.getHeight(), new ImageLoadListener() { // from class: X.0ZM3
                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                    ImageLoadListener.CC.$default$onFinalImageSet(this, str, imageInfo, animatable);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onImageInfo(ImageInfo imageInfo, boolean z) {
                    ImageLoadListener.CC.$default$onImageInfo(this, imageInfo, z);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onStarted(IImageModel iImageModel2) {
                    ImageLoadListener.CC.$default$onStarted(iImageModel2, this);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final void onFailed(IImageModel iImageModel2, Exception exc) {
                    this.LIZ.LJIJJLI.setVisibility(8);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final void onSuccess(IImageModel iImageModel2, int i, int i2, boolean z) {
                    ViewGroup.LayoutParams layoutParams = this.LIZ.LJIJJLI.getLayoutParams();
                    layoutParams.width = (int) (layoutParams.height * (i / i2));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZ.LJIJJLI, layoutParams);
                    this.LIZ.LJIJJLI.setVisibility(0);
                }
            });
            return;
        }
        this.LJIJJLI.setVisibility(8);
    }

    public void LJJIJ(C1651860syj dialogIconModel) {
        Intrinsics.checkNotNullParameter(dialogIconModel, "dialogIconModel");
        boolean z = true;
        boolean z2 = false;
        this.LJJJLZIJ.setText(this.LJIIIZ.getContext().getString(R.string.__res_0x7f11a17d, Integer.valueOf(dialogIconModel.LJI.LIZIZ)));
        this.LJJJLZIJ.setVisibility(0);
        long j = dialogIconModel.LJI.LIZLLL;
        if (j > 0) {
            long jCurrentTimeMillis = j - ((System.currentTimeMillis() / 1000) + dialogIconModel.LJI.LJ);
            if (jCurrentTimeMillis <= 0) {
                this.LJJIIJZLJL.setAlpha(this.LJIILJJIL);
            } else {
                z = false;
            }
            GiftLabelTextView giftLabelTextView = this.LJJIIJ;
            C1652130szA c1652130szA = dialogIconModel.LJI;
            long j2 = c1652130szA.LIZLLL;
            long j3 = c1652130szA.LJ;
            giftLabelTextView.getClass();
            long j4 = C21075617St.h.a;
            giftLabelTextView.LJIL(j2 * j4, j3 * j4);
            this.LJJIIJ.setVisibility(0);
            if (jCurrentTimeMillis < TimeUnit.DAYS.toSeconds(1L)) {
                this.LJJIIJ.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08620f));
            } else if (((Boolean) C1646450sq0.LJJIL.getValue(null, C1646450sq0.LIZ[37])).booleanValue()) {
                this.LJJIIJ.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086212));
            }
            z2 = z;
        } else {
            this.LJJIIJ.setVisibility(8);
        }
        C1652130szA c1652130szA2 = dialogIconModel.LJI;
        if ((c1652130szA2.LIZIZ > 0 || c1652130szA2.LJFF == 4) && !z2) {
            this.LJJIIJZLJL.setAlpha(this.LJIILL);
        } else {
            this.LJJIIJZLJL.setAlpha(this.LJIILJJIL);
        }
    }

    @Override // X.AbstractC1651980syv
    public void LJIJJ(C21111217ch<ItemListData> c21111217ch, ItemListData state) throws Resources.NotFoundException {
        boolean z;
        LiveSendGiftAnimationView liveSendGiftAnimationView;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        String string;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC21118517ds<ItemListData, C1651860syj> itemData = state.getItemData();
        Object objLIZ = c21111217ch.LIZJ.LIZ(itemData);
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(itemData);
            C1651860syj c1651860syj = (C1651860syj) objLIZ;
            LJJIJ(c1651860syj);
            C1652130szA c1652130szA = c1651860syj.LJI;
            if (c1652130szA != null) {
                if (c1652130szA.LJFF == 4) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(C1621630sBy.LJIJI(), R.color.__res_0x7f061cbf);
                    if (c1651860syj.LJI.LIZIZ <= 0) {
                        string = C1621630sBy.LJIJI().getString(R.string.__res_0x7f11b19e);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(C1621630sBy.LJIJI(), R.color.__res_0x7f0621d9);
                        this.LJJ.setAlpha(1.0f);
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(C1621630sBy.LJIJI(), R.color.__res_0x7f061cbf);
                        string = "";
                    }
                    this.LJJ.setText(string);
                    this.LJJ.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                    LJIIZILJ().LJI(C1621630sBy.LJIJI().getString(R.string.__res_0x7f11b1c0));
                } else if (c1652130szA != null && c1652130szA.LJFF == 5) {
                    LJIIZILJ().LJI(C1621630sBy.LJIJI().getString(R.string.__res_0x7f11b1c0));
                    C1652000syx c1652000syxLJIIZILJ = LJIIZILJ();
                    SpannableString spannableString = new SpannableString(C1621630sBy.LJIJI().getString(R.string.__res_0x7f11b1c0));
                    if (c1652000syxLJIIZILJ.LIZLLL && (liveSendGiftAnimationView = c1652000syxLJIIZILJ.LJ) != null) {
                        liveSendGiftAnimationView.setSendText(spannableString);
                    }
                    c1652000syxLJIIZILJ.LJII = spannableString;
                    LJIIZILJ().LJ(c1651860syj.LJI.LJIIIIZZ);
                    this.LJJ.setText(c1651860syj.LJI.LJIIIIZZ);
                }
            }
        }
        InterfaceC21118517ds<ItemListData, ItemStatus> itemStatus = state.getItemStatus();
        Object objLIZ2 = c21111217ch.LIZJ.LIZ(itemStatus);
        if (objLIZ2 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(itemStatus);
            LJJIIZI((ItemStatus) objLIZ2);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1651990syw(ViewGroup parent, int i, int i2) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (C21201317rE.LIZJ().getXmlPreloadOpt()) {
            GiftPanelNitaViewInfo giftPanelNitaViewInfo = GiftPanelNitaViewInfo.TTLIVE_BASE_PROP_VIEW_HOLDER_NEW_VERTICAL;
            int resId = giftPanelNitaViewInfo.getResId();
            String tag = giftPanelNitaViewInfo.getTag();
            Context context = parent.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = NitaInflateUtil.LIZ(tag, (Activity) context, resId, parent);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3830, parent, false);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        super(parent, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, i, i2, 16);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.u4o);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJJJLZIJ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
