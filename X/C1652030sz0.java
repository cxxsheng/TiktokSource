package X;

import Y.ACListenerS69S0100000_32;
import android.graphics.drawable.Animatable;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageLoadListener;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.gift.model.GiftPreviewInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.PluginInfo;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.vs.panel.statemachine.GiftListViewModelNew;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;

/* renamed from: X.0sz0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1652030sz0 extends C180T<AbsPanel<?>> {
    public AbsPanel b;
    public final HSImageView c;
    public final TextView d;

    public final List<Integer> i2() {
        ArrayList<PluginInfo> arrayList;
        AbsPanel absPanel = this.b;
        if (absPanel == null || (arrayList = absPanel.LIZIZ) == null || arrayList.size() == 0) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<PluginInfo> it = this.b.LIZIZ.iterator();
        while (it.hasNext()) {
            if (it.next() instanceof PluginInfo) {
                arrayList2.add(0);
            }
        }
        return arrayList2;
    }

    public C1652030sz0(View view) {
        super(view);
        this.c = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j0n);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j02);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS69S0100000_32(this, 4));
    }

    @Override // X.C180T
    public void h2(final AbsPanel absPanel) {
        IImageModel iImageModelLIZLLL;
        this.b = absPanel;
        HSImageView hSImageView = this.c;
        if (hSImageView != null) {
            GenericDraweeHierarchy hierarchy = hSImageView.getHierarchy();
            int iIntValue = ((Integer) C1644670sn8.LIZ().LIZJ(GiftConfigKey.KEY_GIFT_DEFAULT_ICON, Integer.valueOf(R.drawable.__res_0x7f086940))).intValue();
            hierarchy.setPlaceholderImage(iIntValue);
            hierarchy.setFailureImage(iIntValue);
            if (absPanel.LJI() != null) {
                iImageModelLIZLLL = absPanel.LJI();
            } else {
                iImageModelLIZLLL = absPanel.LIZLLL();
            }
            ImageLoader.LJII(this.c, iImageModelLIZLLL, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070be9), C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070be9), new ImageLoadListener() { // from class: X.0smZ
                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                    ImageLoadListener.CC.$default$onFinalImageSet(this, str, imageInfo, animatable);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onImageInfo(ImageInfo imageInfo, boolean z) {
                    ImageLoadListener.CC.$default$onImageInfo(this, imageInfo, z);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onStarted(IImageModel iImageModel) {
                    ImageLoadListener.CC.$default$onStarted(iImageModel, this);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final void onFailed(IImageModel iImageModel, Exception exc) throws JSONException {
                    AbsPanel absPanel2 = absPanel;
                    if (absPanel2.LIZ == 1) {
                        C1640740sgn.LIZLLL(absPanel2.LIZJ(), iImageModel.getUrls(), iImageModel.getUri(), exc.getMessage());
                    }
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final void onSuccess(IImageModel iImageModel, int i, int i2, boolean z) {
                    GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
                    if (giftContextLIZIZ != null && giftContextLIZIZ.il1().getValue().longValue() == 0) {
                        giftContextLIZIZ.il1().setValue(Long.valueOf(System.currentTimeMillis()));
                    }
                }
            });
        }
        TextView textView = this.d;
        if (textView != null) {
            textView.setText(absPanel.LJFF());
        }
    }

    @Override // X.C180T, android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        AbstractC1647960ssR abstractC1647960ssRLIZIZ;
        AbsPanel absPanel;
        boolean z;
        if (!C1645680sol.LIZIZ()) {
            GiftListViewModelNew giftListViewModelNewLJIIJJI = C1648290ssy.LJIIJJI();
            if (giftListViewModelNewLJIIJJI != null) {
                abstractC1647960ssRLIZIZ = giftListViewModelNewLJIIJJI.l.LIZIZ();
            } else {
                abstractC1647960ssRLIZIZ = null;
            }
            if ((abstractC1647960ssRLIZIZ instanceof C1648600stT) && (absPanel = this.b) != null) {
                T t2 = absPanel.LJII;
                boolean z2 = true;
                if (t2 instanceof IGift) {
                    IGift iGift = (IGift) t2;
                    if (iGift.getGiftPreviewInfo() != null && iGift.getGiftPreviewInfo().getLockStatus() == GiftPreviewInfo.UNLOCKED) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                IBaseUser iBaseUser = (IBaseUser) C21248617yr.LIZLLL(IBaseUser.class);
                if (C1641900sif.LIZJ() != null && C1641900sif.LIZJ().h != null) {
                    iBaseUser = C1641900sif.LIZJ().h;
                }
                T t3 = this.b.LJII;
                if (!(t3 instanceof IGift) || ((IGift) t3).getBizType() != 2) {
                    z2 = false;
                }
                long jLIZJ = this.b.LIZJ();
                boolean z3 = this.b.LJII instanceof IGift;
                int layoutPosition = getLayoutPosition();
                AbsPanel absPanel2 = this.b;
                C1645650soi.LJJIIZ(jLIZJ, z3, layoutPosition, false, absPanel2.LJFF, absPanel2.LIZJ, absPanel2.LIZIZ, z, iBaseUser, z2);
            }
        }
    }
}
