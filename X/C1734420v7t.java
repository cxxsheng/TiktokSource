package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.shop.Author;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v7t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1734420v7t {
    public static final BaseEmoji LIZ(C1734760v8R c1734760v8R) {
        Intrinsics.checkNotNullParameter(c1734760v8R, "<this>");
        BaseEmoji baseEmoji = new BaseEmoji();
        baseEmoji.LIZLLL = LIZIZ(c1734760v8R);
        return baseEmoji;
    }

    public static final Emoji LIZIZ(C1734760v8R c1734760v8R) {
        String secUid;
        int iLJIIJ;
        Intrinsics.checkNotNullParameter(c1734760v8R, "<this>");
        UrlModel urlModelLJIIJJI = c1734760v8R.LJIIJJI();
        UrlModel urlModelLJFF = c1734760v8R.LJFF();
        if (urlModelLJFF != null && urlModelLJIIJJI != null) {
            Emoji emoji = new Emoji();
            emoji.setAnimateUrl(urlModelLJFF);
            emoji.setStaticUrl(urlModelLJIIJJI);
            Author authorLIZ = c1734760v8R.LIZ();
            if (authorLIZ == null || (secUid = authorLIZ.getSecUid()) == null) {
                secUid = "";
            }
            emoji.setAuthorId(secUid);
            emoji.setSearchKeyword(c1734760v8R.LJIIL);
            emoji.setId(c1734760v8R.LJ());
            Integer width = urlModelLJFF.getWidth();
            Intrinsics.checkNotNullExpressionValue(width, "getWidth(...)");
            emoji.setWidth(width.intValue());
            Integer height = urlModelLJFF.getHeight();
            Intrinsics.checkNotNullExpressionValue(height, "getHeight(...)");
            emoji.setHeight(height.intValue());
            String strLJII = c1734760v8R.LJII();
            if (Intrinsics.areEqual(strLJII, "heycan_others")) {
                emoji.setStickerType(14);
                emoji.setSingleHeyCanId(c1734760v8R.LIZLLL());
            } else if (Intrinsics.areEqual(strLJII, "heycan_collections")) {
                emoji.setStickerType(13);
                emoji.setResourcesId(c1734760v8R.LJI());
                emoji.setSingleHeyCanId(c1734760v8R.LIZLLL());
            } else {
                if (c1734760v8R.LJIIJ() != 0) {
                    iLJIIJ = c1734760v8R.LJIIJ();
                } else {
                    iLJIIJ = 1;
                }
                emoji.setStickerType(iLJIIJ);
            }
            emoji.setSourceDesc(c1734760v8R.LJIIIIZZ());
            emoji.setSourceSchema(c1734760v8R.LJIIIZ());
            emoji.setDisplayName(c1734760v8R.LIZIZ());
            emoji.setStickerInfoSource(c1734760v8R.LJII());
            emoji.setAnimateType("gif");
            emoji.setStaticType("gif");
            return emoji;
        }
        return null;
    }
}
