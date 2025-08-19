package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uTJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1709260uTJ {

    @SerializedName("self_block_notice_text")
    public final String LIZ;

    @SerializedName("other_block_notice_text")
    public final String LIZIZ;

    @SerializedName("stranger_use_follow_ability_text")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1709260uTJ)) {
            return false;
        }
        C1709260uTJ c1709260uTJ = (C1709260uTJ) obj;
        return Intrinsics.areEqual(this.LIZ, c1709260uTJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1709260uTJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1709260uTJ.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(selfBlockNoticeText=");
        sb.append(this.LIZ);
        sb.append(", otherBlockNoticeText=");
        sb.append(this.LIZIZ);
        sb.append(", strangerUserFollowAbilityText=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C1709260uTJ() {
        this("对方回复你或互关之前，可发送 1 条文字消息", "回复或互关之前，对方可发送一条文字消息", "互相关注后才能使用该功能");
    }

    public C1709260uTJ(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
