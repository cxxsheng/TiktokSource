package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11tE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19684911tE {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("action_type")
    public final Long LIZIZ;

    @SerializedName("announcement_type")
    public final Long LIZJ;

    @SerializedName("jump_content")
    public final String LIZLLL;

    @SerializedName("game_stage")
    public final Long LJ;

    @SerializedName("landscape_jump_content")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19684911tE)) {
            return false;
        }
        C19684911tE c19684911tE = (C19684911tE) obj;
        return Intrinsics.areEqual(this.LIZ, c19684911tE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19684911tE.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19684911tE.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19684911tE.LIZLLL) && Intrinsics.areEqual(this.LJ, c19684911tE.LJ) && Intrinsics.areEqual(this.LJFF, c19684911tE.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str3 = this.LJFF;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameDetailNotice(title=");
        sb.append(this.LIZ);
        sb.append(", actionType=");
        sb.append(this.LIZIZ);
        sb.append(", announcementType=");
        sb.append(this.LIZJ);
        sb.append(", jumpContent=");
        sb.append(this.LIZLLL);
        sb.append(", gameStage=");
        sb.append(this.LJ);
        sb.append(", landScapeJumpContent=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C19684911tE() {
        this("", -1L, null, "", null, "");
    }

    public C19684911tE(String str, Long l, Long l2, String str2, Long l3, String str3) {
        this.LIZ = str;
        this.LIZIZ = l;
        this.LIZJ = l2;
        this.LIZLLL = str2;
        this.LJ = l3;
        this.LJFF = str3;
    }
}
