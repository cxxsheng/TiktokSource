package X;

import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16EH, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16EH {
    public static final double LIZ = LargeFontModeService.LIZ().getSpecialDipSize(15.0f);

    public static final String LIZ(PoiUgcFeedItem poiUgcFeedItem) {
        String content;
        String str;
        Intrinsics.checkNotNullParameter(poiUgcFeedItem, "<this>");
        Boolean boolIsFolded = poiUgcFeedItem.getContentParams().isFolded();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolIsFolded, bool) && poiUgcFeedItem.getContentParams().getTruncatedText() != null) {
            content = poiUgcFeedItem.getContentParams().getTruncatedText();
        } else {
            content = poiUgcFeedItem.getContent();
        }
        if (content == null) {
            content = "";
        }
        StringBuilder sb = new StringBuilder(content);
        if (Intrinsics.areEqual(poiUgcFeedItem.getContentParams().isFolded(), Boolean.FALSE)) {
            if (Intrinsics.areEqual(poiUgcFeedItem.getContentParams().getSingleLineFold(), bool)) {
                str = "\n收起 ";
            } else {
                str = " 收起 ";
            }
            sb.append(str);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
