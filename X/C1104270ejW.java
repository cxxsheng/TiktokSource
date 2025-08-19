package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ejW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104270ejW {
    public static final C980570bW0 LJFF = new Object() { // from class: X.0bW0
    };
    public static final ArrayList<String> LJI = CollectionsKt__CollectionsKt.arrayListOf(LiveAudienceAvatarConfig.DEFAULT, "live", "ad", "all_ad", "leader", "gov", "interact", "playlet", "longVideo", "story", "multiImage", "landscape", "dou_plus_except_gd", "pricing", "anti_addiction", "recommend_user", "music_card", "questionnaire", "search_card", "nearby_card");
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1104270ejW)) {
            return false;
        }
        C1104270ejW c1104270ejW = (C1104270ejW) obj;
        return Intrinsics.areEqual(this.LIZ, c1104270ejW.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1104270ejW.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1104270ejW.LIZJ) && this.LIZLLL == c1104270ejW.LIZLLL && Intrinsics.areEqual(this.LJ, c1104270ejW.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZLLL) * 31;
        String str3 = this.LJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoInfo(id=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", aid=");
        sb.append(this.LIZJ);
        sb.append(", awemeType=");
        sb.append(this.LIZLLL);
        sb.append(", seriesId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1104270ejW(String str, String type, String str2, int i, String str3) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = str;
        this.LIZIZ = type;
        this.LIZJ = str2;
        this.LIZLLL = i;
        this.LJ = str3;
    }
}
