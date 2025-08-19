package X;

import android.util.LruCache;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.ies.ugc.aweme.photos.ui.scale.assemble.AssembleScaleView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.viewholder.SlidesDetailPhotoItemViewHolder;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener;
import com.ss.android.ugc.aweme.horizon.model.HorizonImageLoadParams;
import com.ss.android.ugc.aweme.horizon.utils.HorizonPhotoUrlSelector;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.ImagePreview;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tIj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1664260tIj {
    public final SlidesDetailPhotoItemViewHolder LIZ;
    public final C1661240tDr LIZIZ;
    public final AssembleScaleView LIZJ;
    public final LottieAnimationView LIZLLL;
    public final ImageView LJ;

    public final void LIZ(HorizonImageLoadParams horizonImageLoadParams) {
        int size;
        String aid;
        List<ImageUrlStruct> list;
        C1661240tDr c1661240tDr = this.LIZIZ;
        horizonImageLoadParams.LIZ = c1661240tDr.LIZ;
        horizonImageLoadParams.LIZIZ = c1661240tDr.LIZJ.getEnterFrom();
        SlidesDetailPhotoItemViewHolder slidesDetailPhotoItemViewHolder = this.LIZ;
        horizonImageLoadParams.LJ = slidesDetailPhotoItemViewHolder.h;
        Aweme aweme = slidesDetailPhotoItemViewHolder.e.LIZLLL;
        if (aweme != null && (list = aweme.images) != null) {
            size = list.size();
        } else {
            size = 0;
        }
        horizonImageLoadParams.LJIIJJI = size;
        Aweme aweme2 = this.LIZIZ.LIZLLL;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        horizonImageLoadParams.LJIIL = aid;
        horizonImageLoadParams.LJIILL = LiveAudienceAvatarConfig.V2;
        LruCache<String, String> lruCache = HorizonPhotoUrlSelector.LIZ;
        String strLIZJ = HorizonPhotoUrlSelector.LIZJ(this.LIZIZ.LIZLLL);
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        horizonImageLoadParams.LJIIZILJ = strLIZJ;
        horizonImageLoadParams.LJIL = C1349370l6q.LIZJ();
    }

    public C1664260tIj(C1661240tDr params, SlidesDetailPhotoItemViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = viewHolder;
        this.LIZIZ = params;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.a, R.id.lgv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZJ = (AssembleScaleView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LIZLLL = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.a, R.id.loading_view);
        this.LJ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder.a, R.id.lg0);
    }

    public final boolean LIZIZ(CloseableStaticBitmap closeableStaticBitmap, String str) {
        Map<String, String> extraMap;
        String nickname;
        User author;
        if (closeableStaticBitmap != null && (extraMap = closeableStaticBitmap.getExtraMap()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isUsedAbility ");
            Aweme aweme = this.LIZIZ.LIZLLL;
            if (aweme != null && (author = aweme.getAuthor()) != null) {
                nickname = author.getNickname();
            } else {
                nickname = null;
            }
            sb.append(nickname);
            sb.append(' ');
            sb.append(this.LIZ.h);
            sb.append(' ');
            sb.append(extraMap);
            StringBuilderCache.release(sb);
            return Intrinsics.areEqual(extraMap.get(str), "0");
        }
        return false;
    }

    public final void LIZJ(String str, String str2, ImageUrlStruct imageUrlStruct) {
        Long lValueOf;
        C1664360tIt c1664360tIt = new C1664360tIt();
        ImagePreview imagePreview = imageUrlStruct.preview;
        if (imagePreview != null) {
            lValueOf = Long.valueOf(imagePreview.type);
        } else {
            lValueOf = null;
        }
        c1664360tIt.LJFF = lValueOf;
        c1664360tIt.LIZJ = 0;
        c1664360tIt.LIZ = this.LIZ.h;
        c1664360tIt.LIZLLL = str2;
        c1664360tIt.LJ = str;
        HorizonImageLoadListener horizonImageLoadListener = this.LIZIZ.LJII;
        if (horizonImageLoadListener != null) {
            horizonImageLoadListener.onBlurHashCompleted(c1664360tIt);
        }
    }
}
