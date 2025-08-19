package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.LVideoEntrance;
import com.ss.ugc.aweme.LVideoEntranceData;
import java.util.List;

/* renamed from: X.08sB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2294808sB {
    public static int LIZ(QModel qModel) {
        Aweme aweme;
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        LVideoEntranceData lVideoEntranceData;
        List<LVideoEntrance> list;
        if (C2315108vS.LJIIIIZZ(qModel) || !(qModel instanceof LandscapeFeedItem) || (aweme = ((LandscapeFeedItem) qModel).getAweme()) == null || (lVideoBriefStruct = aweme.lvideoBrief) == null || (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) == null || (lVideoEntranceData = episodeInfoStructNew.entranceData) == null || (list = lVideoEntranceData.play) == null) {
            return 8;
        }
        for (Object obj : list) {
            if (((LVideoEntrance) obj).type == 1000) {
                if (obj == null) {
                    return 8;
                }
                return 0;
            }
        }
        return 8;
    }
}
