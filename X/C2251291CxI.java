package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livehostapi.business.model.emoji.SelfEmoji;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CxI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2251291CxI {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final UrlModel LIZ(SelfEmoji selfEmoji) {
        if (selfEmoji == null) {
            return null;
        }
        UrlModel urlModel = new UrlModel();
        urlModel.setUri(selfEmoji.getWebUri());
        urlModel.setUrlList(selfEmoji.getmUrls());
        urlModel.setWidth(Integer.valueOf(selfEmoji.getViewWidth()));
        urlModel.setHeight(Integer.valueOf(selfEmoji.getViewHeight()));
        return urlModel;
    }

    @JvmStatic
    public static final ImageModel LIZIZ(UrlModel urlModel) {
        if (urlModel == null) {
            return null;
        }
        ImageModel imageModel = new ImageModel();
        imageModel.setUri(urlModel.getUri());
        imageModel.mUrls = urlModel.getUrlList();
        Integer width = urlModel.getWidth();
        Intrinsics.checkNotNullExpressionValue(width, "getWidth(...)");
        imageModel.width = width.intValue();
        Integer height = urlModel.getHeight();
        Intrinsics.checkNotNullExpressionValue(height, "getHeight(...)");
        imageModel.height = height.intValue();
        return imageModel;
    }
}
