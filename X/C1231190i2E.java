package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i2E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1231190i2E {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("sub_title")
    public final String LIZIZ;

    @SerializedName("cover")
    public final String LIZJ;

    @SerializedName("schema")
    public final String LIZLLL;

    @SerializedName(Scene.SCENE_SERVICE)
    public final String LJ;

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
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkylightItem(title=");
        sb.append(this.LIZ);
        sb.append(", subTitle=");
        sb.append(this.LIZIZ);
        sb.append(", cover=");
        sb.append(this.LIZJ);
        sb.append(", schema=");
        sb.append(this.LIZLLL);
        sb.append(", scene=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public C1231190i2E() {
        this(null, null, null, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1231190i2E) {
            C1231190i2E c1231190i2E = (C1231190i2E) obj;
            if (Intrinsics.areEqual(c1231190i2E.LIZ, this.LIZ) && Intrinsics.areEqual(c1231190i2E.LIZIZ, this.LIZIZ) && Intrinsics.areEqual(c1231190i2E.LIZJ, this.LIZJ) && Intrinsics.areEqual(c1231190i2E.LIZLLL, this.LIZLLL) && Intrinsics.areEqual(c1231190i2E.LJ, this.LJ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C1231190i2E(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
