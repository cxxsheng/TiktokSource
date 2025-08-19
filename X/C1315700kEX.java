package X;

import com.ss.android.ugc.aweme.compliance.protection.teenintropage.detailfeed.TeenAlbumDetailFeedDataExtension;
import com.ss.android.ugc.aweme.compliance.protection.teenintropage.detailfeed.TeenAlbumDetailFeedMobExtension;
import com.ss.android.ugc.aweme.compliance.protection.teenintropage.detailfeed.TeenAlbumDetailFeedParam;
import com.ss.android.ugc.aweme.compliance.protection.teenintropage.detailfeed.TeenEpisodeExtension;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kEX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1315700kEX {
    public static final void LIZ(DetailFeedRouter detailFeedRouter, String enterFrom, C1315710kEY albumInfo, String str, String str2, String str3, String str4) {
        String strLIZLLL;
        int iLJ;
        long jLIZIZ;
        String strLIZLLL2;
        Intrinsics.checkNotNullParameter(detailFeedRouter, "<this>");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(albumInfo, "albumInfo");
        TeenAlbumDetailFeedParam teenAlbumDetailFeedParam = new TeenAlbumDetailFeedParam();
        C1315730kEa c1315730kEaLIZLLL = albumInfo.LIZLLL();
        String str5 = "";
        if (c1315730kEaLIZLLL == null || (strLIZLLL = c1315730kEaLIZLLL.LIZLLL()) == null) {
            strLIZLLL = "";
        }
        teenAlbumDetailFeedParam.setAid(strLIZLLL);
        teenAlbumDetailFeedParam.setEventType(enterFrom);
        teenAlbumDetailFeedParam.setEnterFrom(enterFrom);
        teenAlbumDetailFeedParam.setFakeAlbumType(albumInfo.LIZIZ());
        String strLIZJ = albumInfo.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        teenAlbumDetailFeedParam.setMinorAlbumId(strLIZJ);
        String strLJ = albumInfo.LJ();
        if (strLJ == null) {
            strLJ = "";
        }
        teenAlbumDetailFeedParam.setMinorAlbumTitle(strLJ);
        C1315730kEa c1315730kEaLIZLLL2 = albumInfo.LIZLLL();
        int iLIZJ = 0;
        if (c1315730kEaLIZLLL2 != null) {
            iLJ = c1315730kEaLIZLLL2.LJ();
        } else {
            iLJ = 0;
        }
        teenAlbumDetailFeedParam.setTeenAlbumCount(iLJ);
        C1315730kEa c1315730kEaLIZLLL3 = albumInfo.LIZLLL();
        if (c1315730kEaLIZLLL3 != null) {
            iLIZJ = c1315730kEaLIZLLL3.LIZJ();
        }
        teenAlbumDetailFeedParam.setTeenAlbumAnchorIndex(iLIZJ);
        C1315730kEa c1315730kEaLIZLLL4 = albumInfo.LIZLLL();
        if (c1315730kEaLIZLLL4 != null && (strLIZLLL2 = c1315730kEaLIZLLL4.LIZLLL()) != null) {
            str5 = strLIZLLL2;
        }
        teenAlbumDetailFeedParam.setTeenAlbumAnchorId(str5);
        C1315730kEa c1315730kEaLIZLLL5 = albumInfo.LIZLLL();
        if (c1315730kEaLIZLLL5 != null) {
            jLIZIZ = c1315730kEaLIZLLL5.LIZIZ();
        } else {
            jLIZIZ = 0;
        }
        teenAlbumDetailFeedParam.setTeenAlbumAnchorProgress(jLIZIZ);
        teenAlbumDetailFeedParam.setTeenAlbumChannelId(str);
        teenAlbumDetailFeedParam.setTeenAlbumChannelName(str2);
        teenAlbumDetailFeedParam.setTeenAlbumIndexId(str3);
        teenAlbumDetailFeedParam.setTeenAlbumIndexName(str4);
        detailFeedRouter.feedParam(teenAlbumDetailFeedParam);
        detailFeedRouter.uiExtension(TeenEpisodeExtension.class);
        detailFeedRouter.dataExtension(TeenAlbumDetailFeedDataExtension.class, null);
        detailFeedRouter.mobExtension(TeenAlbumDetailFeedMobExtension.class);
    }
}
