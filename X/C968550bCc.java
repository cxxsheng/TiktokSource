package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bCc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968550bCc {

    @SerializedName("lottery_id")
    public final String LIZ;

    @SerializedName("card_id")
    public final String LIZIZ;

    @SerializedName("component_id")
    public final String LIZJ;

    @SerializedName("lucky_uids")
    public final List<String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968550bCc)) {
            return false;
        }
        C968550bCc c968550bCc = (C968550bCc) obj;
        return Intrinsics.areEqual(this.LIZ, c968550bCc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968550bCc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c968550bCc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c968550bCc.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.LIZLLL;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DrawLotteryResult(lotteryId=");
        sb.append(this.LIZ);
        sb.append(", cardId=");
        sb.append(this.LIZIZ);
        sb.append(", componentId=");
        sb.append(this.LIZJ);
        sb.append(", luckyUids=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZLLL;
    }

    public C968550bCc() {
        this("", "", "", null);
    }

    public C968550bCc(String str, String str2, String str3, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = list;
    }
}
