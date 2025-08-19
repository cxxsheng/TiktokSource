package X;

import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.utils.OptCardUtil;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.promotion.ECUISmallPopCard;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OVx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C624820OVx {
    public static void LIZ(ECUIPromotion promotion) {
        Unit unit;
        String str;
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        try {
            String imageUrl = promotion.imageUrl;
            Intrinsics.checkNotNullExpressionValue(imageUrl, "imageUrl");
            C1886380z4z.LJII.getClass();
            C1886380z4z c1886380z4zLIZIZ = C612440NtP.LIZIZ("goods_card_view");
            Priority priority = Priority.IMMEDIATE;
            ImageExtensionsKt.LJJIFFI(null, null, c1886380z4zLIZIZ, imageUrl, null, priority, null, new BaseRequestListener() { // from class: X.0OW3
                @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                public final void onRequestSuccess(ImageRequest imageRequest, String str2, boolean z) {
                    super.onRequestSuccess(imageRequest, str2, z);
                    OptCardUtil.debug("image", "prefetch success");
                }

                @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                public final void onRequestStart(ImageRequest imageRequest, Object obj, String str2, boolean z) {
                    super.onRequestStart(imageRequest, obj, str2, z);
                    OptCardUtil.debug("image", "prefetch start");
                }
            }, true);
            if (!C0OXB.LJIIL) {
                return;
            }
            String normalBottonIcon = promotion.normalBottonIcon;
            Intrinsics.checkNotNullExpressionValue(normalBottonIcon, "normalBottonIcon");
            ImageExtensionsKt.LJJIFFI(null, null, C612440NtP.LIZIZ("goods_card_botton_normal_view"), normalBottonIcon, null, priority, null, new BaseRequestListener() { // from class: X.0OW0
                @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                public final void onRequestSuccess(ImageRequest imageRequest, String str2, boolean z) {
                    super.onRequestSuccess(imageRequest, str2, z);
                    OptCardUtil.debug("image", "botton prefetch success");
                }

                @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                public final void onRequestStart(ImageRequest imageRequest, Object obj, String str2, boolean z) {
                    super.onRequestStart(imageRequest, obj, str2, z);
                    OptCardUtil.debug("image", "botton prefetch start");
                }
            }, true);
            String qIvIcon = promotion.qIvIcon;
            Intrinsics.checkNotNullExpressionValue(qIvIcon, "qIvIcon");
            ImageExtensionsKt.LJJIFFI(null, null, C612440NtP.LIZIZ("goods_card_up_view"), qIvIcon, null, priority, null, new BaseRequestListener() { // from class: X.0OW5
                @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                public final void onRequestSuccess(ImageRequest imageRequest, String str2, boolean z) {
                    super.onRequestSuccess(imageRequest, str2, z);
                    OptCardUtil.debug("image", "up prefetch success");
                }

                @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                public final void onRequestStart(ImageRequest imageRequest, Object obj, String str2, boolean z) {
                    super.onRequestStart(imageRequest, obj, str2, z);
                    OptCardUtil.debug("image", "up prefetch start");
                }
            }, true);
            ECUISmallPopCard eCUISmallPopCard = promotion.smallPopCard;
            if (eCUISmallPopCard == null || (str = eCUISmallPopCard.backgroundImgNew) == null) {
                unit = null;
            } else {
                ImageExtensionsKt.LJJIFFI(null, null, C612440NtP.LIZIZ("goods_card_activity_view"), str, null, priority, null, new BaseRequestListener() { // from class: X.0OW7
                    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                    public final void onRequestSuccess(ImageRequest imageRequest, String str2, boolean z) {
                        super.onRequestSuccess(imageRequest, str2, z);
                        OptCardUtil.debug("image", "activity prefetch success");
                    }

                    @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                    public final void onRequestStart(ImageRequest imageRequest, Object obj, String str2, boolean z) {
                        super.onRequestStart(imageRequest, obj, str2, z);
                        OptCardUtil.debug("image", "activity prefetch start");
                    }
                }, true);
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.r.wid.pro30.pro193", "preimg", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
