package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FsX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408060FsX {
    public static final /* synthetic */ int LJII = 0;

    @SerializedName("type")
    public final int LIZ;

    @SerializedName("to_sec_uid")
    public final String LIZIZ;

    @SerializedName("media_type")
    public final String LIZJ;

    @SerializedName("conversation_id")
    public final String LIZLLL;

    @SerializedName("conversation_short_id")
    public final Long LJ;

    @SerializedName("conversation_type")
    public final Integer LJFF;

    @SerializedName("music_id")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C408060FsX)) {
            return false;
        }
        C408060FsX c408060FsX = (C408060FsX) obj;
        return this.LIZ == c408060FsX.LIZ && Intrinsics.areEqual(this.LIZIZ, c408060FsX.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c408060FsX.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c408060FsX.LIZLLL) && Intrinsics.areEqual(this.LJ, c408060FsX.LJ) && Intrinsics.areEqual(this.LJFF, c408060FsX.LJFF) && Intrinsics.areEqual(this.LJI, c408060FsX.LJI);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.LJ;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.LJFF;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.LJI;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiggRingToneRequest(setType=");
        sb.append(this.LIZ);
        sb.append(", toSecUid=");
        sb.append(this.LIZIZ);
        sb.append(", mediaType=");
        sb.append(this.LIZJ);
        sb.append(", conversationId=");
        sb.append(this.LIZLLL);
        sb.append(", conversationShortId=");
        sb.append(this.LJ);
        sb.append(", conversationType=");
        sb.append(this.LJFF);
        sb.append(", musicId=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C408060FsX() {
        this(-1, null, null, null, null, null, null);
    }

    public C408060FsX(int i, String str, String str2, String str3, Long l, Integer num, String str4) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = l;
        this.LJFF = num;
        this.LJI = str4;
    }
}
