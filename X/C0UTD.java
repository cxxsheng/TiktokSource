package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UTD, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UTD {

    @SerializedName("single_streak_introduce_text_with_on")
    public final String LIZ;

    @SerializedName("single_streak_introduce_text_with_off")
    public final String LIZIZ;

    @SerializedName("single_streak_function_text")
    public final String LIZJ;

    @SerializedName("group_streak_introduce_text_with_on")
    public final String LIZLLL;

    @SerializedName("group_streak_introduce_text_with_off")
    public final String LJ;

    @SerializedName("group_streak_function_text")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UTD)) {
            return false;
        }
        C0UTD c0utd = (C0UTD) obj;
        return Intrinsics.areEqual(this.LIZ, c0utd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0utd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0utd.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0utd.LIZLLL) && Intrinsics.areEqual(this.LJ, c0utd.LJ) && Intrinsics.areEqual(this.LJFF, c0utd.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImStreakSwitchTextData(singleStreakIntroduceTextWithOn=");
        sb.append(this.LIZ);
        sb.append(", singleStreakIntroduceTextWithOff=");
        sb.append(this.LIZIZ);
        sb.append(", singleStreakFunctionText=");
        sb.append(this.LIZJ);
        sb.append(", groupStreakIntroduceTextWithOn=");
        sb.append(this.LIZLLL);
        sb.append(", groupStreakIntroduceTextWithOff=");
        sb.append(this.LJ);
        sb.append(", groupStreakFunctionText=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public C0UTD() {
        this("连续聊天火花", "已设置隐藏火花", "显示连续聊天火花", "连续聊天火花", "已设置隐藏火花", "显示连续聊天火花");
    }

    public C0UTD(String str, String str2, String str3, String str4, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
    }
}
