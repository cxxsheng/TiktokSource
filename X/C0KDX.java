package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KDX, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KDX {

    @SerializedName("enter_from")
    public String LIZ;

    @SerializedName("conversation_id")
    public String LIZIZ;

    @SerializedName("conversation_short_id")
    public String LIZJ;

    @SerializedName(Scene.SCENE_SERVICE)
    public int LIZLLL;

    @SerializedName("identity_quota")
    public C1855750yHa LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0KDX)) {
            return false;
        }
        C0KDX c0kdx = (C0KDX) obj;
        return Intrinsics.areEqual(this.LIZ, c0kdx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0kdx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0kdx.LIZJ) && this.LIZLLL == c0kdx.LIZLLL && Intrinsics.areEqual(this.LJ, c0kdx.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LIZLLL) * 31;
        C1855750yHa c1855750yHa = this.LJ;
        return iHashCode3 + (c1855750yHa != null ? c1855750yHa.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserQuotaInstruction(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", conversationId=");
        sb.append(this.LIZIZ);
        sb.append(", conversationShortId=");
        sb.append(this.LIZJ);
        sb.append(", scene=");
        sb.append(this.LIZLLL);
        sb.append(", quotaInfo=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1855750yHa LIZ() {
        return this.LJ;
    }

    public final boolean LIZJ() {
        if (this.LIZLLL == 1) {
            return true;
        }
        return false;
    }

    public C0KDX() {
        this("", null, null, 0, null);
    }

    public final boolean LIZIZ() {
        if (this.LIZLLL == 2) {
            return true;
        }
        return false;
    }

    public C0KDX(String str, String str2, String str3, int i, C1855750yHa c1855750yHa) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = i;
        this.LJ = c1855750yHa;
    }
}
