package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MI9, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MI9 {

    @SerializedName("group")
    public C2405581IzZ LIZ;

    @SerializedName("private")
    public C2405591Iza LIZIZ;

    @SerializedName("panel_sub_title")
    public String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0MI9)) {
            return false;
        }
        C0MI9 c0mi9 = (C0MI9) obj;
        return Intrinsics.areEqual(this.LIZ, c0mi9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0mi9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0mi9.LIZJ);
    }

    public final int hashCode() {
        C2405581IzZ c2405581IzZ = this.LIZ;
        int iHashCode = (c2405581IzZ == null ? 0 : c2405581IzZ.hashCode()) * 31;
        C2405591Iza c2405591Iza = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c2405591Iza == null ? 0 : c2405591Iza.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShootTogetherTextConfig(groupConfig=");
        sb.append(this.LIZ);
        sb.append(", privateConfig=");
        sb.append(this.LIZIZ);
        sb.append(", panelSubTitle=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C2405581IzZ LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final C2405591Iza LIZJ() {
        return this.LIZIZ;
    }

    public C0MI9() {
        this(null, null, "和朋友一起玩转百变风格");
    }

    public C0MI9(C2405581IzZ c2405581IzZ, C2405591Iza c2405591Iza, String str) {
        this.LIZ = c2405581IzZ;
        this.LIZIZ = c2405591Iza;
        this.LIZJ = str;
    }
}
