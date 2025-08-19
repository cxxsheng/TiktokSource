package X;

import android.graphics.Bitmap;
import android.view.View;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.request.Postprocessor;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.views.CircleDraweeView;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lOT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1360300lOT extends AbstractC1359430lN4<InfoStickerEffect> {
    @Override // X.AbstractC1359430lN4
    public final void LJJJI(InfoStickerEffect infoStickerEffect) {
        ProviderEffect.StickerBean sticker_info;
        String url;
        InfoStickerEffect stickerData = infoStickerEffect;
        Intrinsics.checkNotNullParameter(stickerData, "stickerData");
        Integer source = stickerData.getSource();
        if (source != null) {
            if (source.intValue() == 1) {
                List<String> url_list = stickerData.getLoki_effect().getIcon_url().getUrl_list();
                if (true ^ url_list.isEmpty()) {
                    List<String> tags = stickerData.getLoki_effect().getTags();
                    if (tags == null) {
                        tags = CollectionsKt__CollectionsKt.emptyList();
                    }
                    if (!tags.contains("scale_type")) {
                        this.a.getImageView().getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
                    }
                    CircleDraweeView imageView = this.a.getImageView();
                    UrlModel urlModel = new UrlModel();
                    urlModel.setUrlList(url_list);
                    C677510Qb4.LIZ(imageView, AVFrescoHelper.createImageRequests(urlModel, (ResizeOptions) null, (Postprocessor) null, Bitmap.Config.ARGB_8888));
                    return;
                }
                return;
            }
            if (source.intValue() != 2 || (sticker_info = stickerData.getSticker().getSticker_info()) == null || (url = sticker_info.getUrl()) == null || url.length() <= 0) {
                return;
            }
            this.a.getImageView().getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
            C677510Qb4.LIZIZ(this.a.getImageView(), url, Bitmap.Config.ARGB_8888);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1360300lOT(View itemView, EffectResourceStickerView view, Function3<? super InfoStickerEffect, ? super Integer, ? super CommonDataState, Unit> clickListener) {
        super(itemView, view, clickListener);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
    }
}
