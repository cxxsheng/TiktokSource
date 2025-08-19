package X;

import com.ss.ugc.aweme.ChapterInfo;
import com.ss.ugc.aweme.ChapterPoint;
import com.ss.ugc.aweme.creative.ChapterDetail;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zNU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1897850zNU {
    public static ChapterDetail LIZ(ChapterInfo chapterInfo) {
        Intrinsics.checkNotNullParameter(chapterInfo, "<this>");
        ChapterDetail chapterDetail = new ChapterDetail(null, 0L, null, new ArrayList());
        chapterDetail.setDesc(chapterInfo.desc);
        chapterDetail.setTimestamp(chapterInfo.timestamp);
        chapterDetail.setDetail(chapterInfo.detail);
        chapterDetail.setPoints(new ArrayList());
        List<ChapterPoint> list = chapterInfo.points;
        if (list != null) {
            for (ChapterPoint chapterPoint : list) {
                com.ss.ugc.aweme.creative.ChapterPoint chapterPoint2 = new com.ss.ugc.aweme.creative.ChapterPoint(null, null, null);
                chapterPoint2.setDesc(chapterPoint.desc);
                chapterPoint2.setDetail(chapterPoint.detail);
                chapterPoint2.setType(Integer.valueOf(chapterPoint.type));
                chapterDetail.getPoints().add(chapterPoint2);
            }
        }
        return chapterDetail;
    }
}
