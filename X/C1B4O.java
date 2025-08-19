package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.ugc.aweme.BannerCardCover;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B4O, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B4O {
    public static final BannerCardCover LIZ(UrlModel urlModel) {
        Intrinsics.checkNotNullParameter(urlModel, "<this>");
        BannerCardCover bannerCardCover = new BannerCardCover();
        bannerCardCover.urlList = urlModel.getUrlList();
        Integer width = urlModel.getWidth();
        Intrinsics.checkNotNullExpressionValue(width, "getWidth(...)");
        bannerCardCover.width = width.intValue();
        Integer height = urlModel.getHeight();
        Intrinsics.checkNotNullExpressionValue(height, "getHeight(...)");
        bannerCardCover.height = height.intValue();
        return bannerCardCover;
    }
}
