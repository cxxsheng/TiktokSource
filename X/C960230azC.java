package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0azC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960230azC {

    @SerializedName("enabled_v2_profile")
    public boolean LIZ;

    @SerializedName("enable_slide_goto")
    public boolean LIZIZ;

    @SerializedName("profile_tab_landing")
    public String LIZJ;

    @SerializedName("group_member_with_chat_btn")
    public boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C960230azC)) {
            return false;
        }
        C960230azC c960230azC = (C960230azC) obj;
        return this.LIZ == c960230azC.LIZ && this.LIZIZ == c960230azC.LIZIZ && Intrinsics.areEqual(this.LIZJ, c960230azC.LIZJ) && this.LIZLLL == c960230azC.LIZLLL;
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        return ((i + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(enabled=");
        sb.append(this.LIZ);
        sb.append(", enableSlideGoto=");
        sb.append(this.LIZIZ);
        sb.append(", tabLanding=");
        sb.append(this.LIZJ);
        sb.append(", groupMemberWithChatBtn=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C960230azC() {
        this(false, false, "", false);
    }

    public C960230azC(boolean z, boolean z2, String str, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = str;
        this.LIZLLL = z3;
    }
}
