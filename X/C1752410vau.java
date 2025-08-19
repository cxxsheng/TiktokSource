package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.utils.LoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vau, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1752410vau {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String calledId, Function1 transform) {
        Intrinsics.checkNotNullParameter(calledId, "calledId");
        Intrinsics.checkNotNullParameter(transform, "transform");
        C1752420vav c1752420vav = new C1752420vav();
        transform.invoke(c1752420vav);
        RemoteImageView remoteImageView = c1752420vav.LIZ;
        if (remoteImageView == null) {
            return;
        }
        Context context = remoteImageView.getContext();
        C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.im_emoji_failed_down);
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJJIIZ = drawable;
        ScalingUtils.ScaleType scaleType = ScalingUtils.ScaleType.CENTER_CROP;
        frescoLoadParams.LJJIIZI = scaleType;
        Drawable drawableLIZ = c1752420vav.LJIIJ;
        if (drawableLIZ == null) {
            Map<Integer, List<Integer>> map = C770560U4l.LIZ;
            Intrinsics.checkNotNull(context);
            drawableLIZ = C770560U4l.LIZ(R.drawable.im_emoji_loading, context);
        }
        FrescoLoadParams frescoLoadParams2 = c555440Ljf.LIZ;
        frescoLoadParams2.LJJIIJ = drawableLIZ;
        frescoLoadParams2.LJJIIJZLJL = scaleType;
        Drawable drawable2 = ContextCompat.getDrawable(context, R.drawable.im_emoji_failed_down);
        FrescoLoadParams frescoLoadParams3 = c555440Ljf.LIZ;
        frescoLoadParams3.LJJIJ = drawable2;
        frescoLoadParams3.LJJIJIIJI = scaleType;
        c555440Ljf.LIZ(calledId);
        c1752420vav.LJIILIIL = "card_preload";
        BaseControllerListener<ImageInfo> baseControllerListenerLIZ = c1752420vav.LIZ();
        String str = c1752420vav.LIZLLL;
        if (C1745420vPd.LJIJ(str) || C1745420vPd.LJIJJ(str)) {
            FrescoLoadParams frescoLoadParams4 = c555440Ljf.LIZ;
            frescoLoadParams4.LJJIII = true;
            if (c1752420vav.LJIIIZ) {
                frescoLoadParams4.setAutoPlayAnimations(true);
            }
        }
        c555440Ljf.LIZIZ(baseControllerListenerLIZ);
        ImFrescoHelper.LJIIIZ(c1752420vav.LJIIL, c1752420vav.LIZ, c555440Ljf.LIZ, null, null, false);
    }

    public static void LIZIZ(String callerId, Function1 transform) {
        Context contextLIZJ;
        int iIntValue;
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        Intrinsics.checkNotNullParameter(transform, "transform");
        C1752420vav c1752420vav = new C1752420vav();
        transform.invoke(c1752420vav);
        if (c1752420vav.LIZIZ != null && c1752420vav.LIZJ != null && c1752420vav.LIZ != null) {
            String str = c1752420vav.LIZLLL;
            BaseControllerListener<ImageInfo> baseControllerListenerLIZ = c1752420vav.LIZ();
            RemoteImageView remoteImageView = c1752420vav.LIZ;
            if (remoteImageView == null || (contextLIZJ = remoteImageView.getContext()) == null) {
                contextLIZJ = C1740710vI2.LIZJ();
            }
            C555440Ljf c555440Ljf = new C555440Ljf(c1752420vav.LIZ);
            Integer num = c1752420vav.LIZIZ;
            int iIntValue2 = -1;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            c555440Ljf.LIZ.LJFF = iIntValue;
            Integer num2 = c1752420vav.LIZJ;
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            }
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LJI = iIntValue2;
            frescoLoadParams.setConfig(Bitmap.Config.ARGB_8888);
            c555440Ljf.LIZ.LJJIII = c1752420vav.LJI;
            c555440Ljf.LIZ(callerId);
            c555440Ljf.LIZ.setFrescoDisplayListener(baseControllerListenerLIZ);
            Drawable drawable = ContextCompat.getDrawable(contextLIZJ, R.drawable.im_emoji_failed_down);
            FrescoLoadParams frescoLoadParams2 = c555440Ljf.LIZ;
            frescoLoadParams2.LJJIIZ = drawable;
            ScalingUtils.ScaleType scaleType = ScalingUtils.ScaleType.CENTER_CROP;
            frescoLoadParams2.LJJIIZI = scaleType;
            Drawable drawable2 = c1752420vav.LJIIJ;
            if (drawable2 == null) {
                drawable2 = ContextCompat.getDrawable(contextLIZJ, R.drawable.im_emoji_loading);
            }
            FrescoLoadParams frescoLoadParams3 = c555440Ljf.LIZ;
            frescoLoadParams3.LJJIIJ = drawable2;
            frescoLoadParams3.LJJIIJZLJL = scaleType;
            Drawable drawable3 = ContextCompat.getDrawable(contextLIZJ, R.drawable.im_emoji_failed_down);
            FrescoLoadParams frescoLoadParams4 = c555440Ljf.LIZ;
            frescoLoadParams4.LJJIJ = drawable3;
            frescoLoadParams4.LJJIJIIJI = scaleType;
            if (c1752420vav.LJIIIZ) {
                frescoLoadParams4.setAutoPlayAnimations(true);
            }
            if (!C1745420vPd.LJIJ(str) && !C1745420vPd.LJIJJ(str)) {
                UrlModel urlModel = c1752420vav.LJ;
                if (urlModel == null) {
                    c555440Ljf.LIZ.setUrlModel(c1752420vav.LJFF);
                    ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                    return;
                }
                c555440Ljf.LIZ.setUrlModel(urlModel);
                FrescoLoadParams frescoLoadParams5 = c555440Ljf.LIZ;
                frescoLoadParams5.LJJIIZ = null;
                frescoLoadParams5.LJJIIJ = null;
                frescoLoadParams5.LJJIJ = null;
                ImFrescoHelper.loadFresco(frescoLoadParams5);
                return;
            }
            UrlModel urlModel2 = c1752420vav.LJ;
            if (urlModel2 == null) {
                urlModel2 = c1752420vav.LJFF;
            }
            c555440Ljf.LIZ.setUrlModel(urlModel2);
            LoadParams loadParamsLJJJJI = ImFrescoHelper.LJJJJI(c555440Ljf.LIZ);
            if (loadParamsLJJJJI != null) {
                EmojiServiceProxy.get().LJIJI(loadParamsLJJJJI);
            } else {
                c555440Ljf.LIZ.setUrlModel(urlModel2);
                ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            }
        }
    }
}
