package X;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MNG, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MNG {
    public static final /* synthetic */ int LIZ = 0;

    public static C0MZL LIZ(RefMsgHint refMsgHint, Message message, BaseContent baseContent) {
        UrlModel urlModel;
        boolean z;
        C0MZL c0mzl = null;
        if (baseContent == null) {
            return null;
        }
        C0MZL c0mzlGenerateCoverUrlModelWrapper = refMsgHint.generateCoverUrlModelWrapper(message, baseContent);
        if (c0mzlGenerateCoverUrlModelWrapper != null) {
            urlModel = c0mzlGenerateCoverUrlModelWrapper.LIZ;
        } else {
            urlModel = null;
        }
        LruCache<String, String> lruCache = C0MGX.LIZ;
        UrlModel urlModelLJ = C0MGX.LJ(urlModel, C0MGX.LIZLLL(baseContent, message, true));
        if (urlModelLJ.getUrlList() != null && (!r0.isEmpty())) {
            if ((baseContent instanceof StoryPictureContent) && baseContent.getType() == 2703) {
                z = true;
            } else {
                z = false;
            }
            c0mzl = new C0MZL(urlModelLJ, null, true, z, null, 98);
        }
        return c0mzl;
    }

    public static void LIZIZ(SmartImageView hintMediaCover, UrlModel urlModel, boolean z) {
        Intrinsics.checkNotNullParameter(hintMediaCover, "hintMediaCover");
        hintMediaCover.setVisibility(8);
        if (urlModel != null) {
            hintMediaCover.setVisibility(0);
            GenericDraweeHierarchy hierarchy = hintMediaCover.getHierarchy();
            if (hierarchy != null) {
                RoundingParams roundingParams = new RoundingParams();
                Intrinsics.checkNotNullExpressionValue(hintMediaCover.getContext(), "getContext(...)");
                roundingParams.setCornersRadius(ZoomUtils.LJI(r1, 4));
                hierarchy.setRoundingParams(roundingParams);
            }
            C555440Ljf c555440Ljf = new C555440Ljf(hintMediaCover);
            c555440Ljf.LIZ.setAutoPlayAnimations(true);
            c555440Ljf.LIZ("cause_RefMsgPanel4InputView");
            c555440Ljf.LIZ.setUrlModel(urlModel);
            Context context = hintMediaCover.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c555440Ljf.LIZ.LJI = ZoomUtils.LJI(context, 32);
            Context context2 = hintMediaCover.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            c555440Ljf.LIZ.LJFF = ZoomUtils.LJI(context2, 32);
            if (!z) {
                c555440Ljf.LIZ.LJJIIJ = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(hintMediaCover.getContext(), R.color.__res_0x7f060040));
            }
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        }
    }
}
