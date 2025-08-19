package X;

import com.minigame.merge.miniapp.business.rank.RankType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x4J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1809080x4J {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static RankType LIZ(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        switch (content.hashCode()) {
            case 96673:
                if (content.equals("all")) {
                    return RankType.ALL;
                }
                break;
            case 99228:
                if (content.equals("day")) {
                    return RankType.DAY;
                }
                break;
            case 3645428:
                if (content.equals("week")) {
                    return RankType.WEEK;
                }
                break;
            case 104080000:
                if (content.equals("month")) {
                    return RankType.MONTH;
                }
                break;
        }
        return RankType.DAY;
    }
}
