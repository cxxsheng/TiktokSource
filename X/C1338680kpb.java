package X;

import com.ss.android.ugc.aweme.music.model.MatchedSongStruct;
import com.ss.android.ugc.aweme.music.service.Copyright;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0kpb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1338680kpb {
    @JvmStatic
    public static Copyright LIZ(MatchedSongStruct matchedSongStruct) {
        String dspName;
        if (matchedSongStruct == null || (dspName = matchedSongStruct.getDspName()) == null) {
            return null;
        }
        int iHashCode = dspName.hashCode();
        if (iHashCode != -1325936172) {
            if (iHashCode != 3351434 || !dspName.equals("migu")) {
                return null;
            }
            return Copyright.MIGU;
        }
        if (!dspName.equals("douyin")) {
            return null;
        }
        return Copyright.DOUYIN;
    }
}
