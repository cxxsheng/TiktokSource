package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0azB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960220azB {

    @SerializedName("enable_v3_profile")
    public boolean LIZ;

    @SerializedName("enable_stick_top_exposed")
    public boolean LIZIZ;

    @SerializedName("enable_group_owner_msg")
    public boolean LIZJ;

    @SerializedName("diff_chat_share_media")
    public boolean LIZLLL;

    @SerializedName("member_search_style")
    public int LJ;

    @SerializedName("default_tab_landing")
    public String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C960220azB)) {
            return false;
        }
        C960220azB c960220azB = (C960220azB) obj;
        return this.LIZ == c960220azB.LIZ && this.LIZIZ == c960220azB.LIZIZ && this.LIZJ == c960220azB.LIZJ && this.LIZLLL == c960220azB.LIZLLL && this.LJ == c960220azB.LJ && Intrinsics.areEqual(this.LJFF, c960220azB.LJFF);
    }

    public final int hashCode() {
        int i = (((((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ) * 31;
        String str = this.LJFF;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(enabled=");
        sb.append(this.LIZ);
        sb.append(", enableStickChat=");
        sb.append(this.LIZIZ);
        sb.append(", enableGroupOwnerMsg=");
        sb.append(this.LIZJ);
        sb.append(", diffChatShareMedia=");
        sb.append(this.LIZLLL);
        sb.append(", memberSearchStyle=");
        sb.append(this.LJ);
        sb.append(", tabLanding=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C960220azB() {
        this(false, false, false, false, 1, "");
    }

    public C960220azB(boolean z, boolean z2, boolean z3, boolean z4, int i, String str) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = i;
        this.LJFF = str;
    }
}
