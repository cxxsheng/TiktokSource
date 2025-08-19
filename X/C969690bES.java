package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bES, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969690bES {

    @SerializedName(Scene.SCENE_SERVICE)
    public final String LIZ;

    @SerializedName("components")
    public final List<C1021350cZm> LIZIZ;

    @SerializedName("component_verify_params")
    public final C0AD2 LIZJ;

    @SerializedName("component_action")
    public final int LIZLLL;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJ;

    @SerializedName("code")
    public final int LJFF;

    @SerializedName("msg")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C969690bES)) {
            return false;
        }
        C969690bES c969690bES = (C969690bES) obj;
        return Intrinsics.areEqual(this.LIZ, c969690bES.LIZ) && Intrinsics.areEqual(this.LIZIZ, c969690bES.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c969690bES.LIZJ) && this.LIZLLL == c969690bES.LIZLLL && Intrinsics.areEqual(this.LJ, c969690bES.LJ) && this.LJFF == c969690bES.LJFF && Intrinsics.areEqual(this.LJI, c969690bES.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<C1021350cZm> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        C0AD2 c0ad2 = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (c0ad2 == null ? 0 : c0ad2.hashCode())) * 31) + this.LIZLLL) * 31;
        String str2 = this.LJ;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LJFF) * 31;
        String str3 = this.LJI;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MsgReachScene(tabId=");
        sb.append(this.LIZ);
        sb.append(", components=");
        sb.append(this.LIZIZ);
        sb.append(", componentVerifyParams=");
        sb.append(this.LIZJ);
        sb.append(", componentAction=");
        sb.append(this.LIZLLL);
        sb.append(", extra=");
        sb.append(this.LJ);
        sb.append(", code=");
        sb.append(this.LJFF);
        sb.append(", message=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LJFF;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final C0AD2 LIZJ() {
        return this.LIZJ;
    }

    public final List<C1021350cZm> LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LJI;
    }

    public final String LJI() {
        return this.LIZ;
    }

    public C969690bES() {
        this(null, null, null, 0, null, 0, null);
    }

    public C969690bES(String str, List<C1021350cZm> list, C0AD2 c0ad2, int i, String str2, int i2, String str3) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = c0ad2;
        this.LIZLLL = i;
        this.LJ = str2;
        this.LJFF = i2;
        this.LJI = str3;
    }
}
