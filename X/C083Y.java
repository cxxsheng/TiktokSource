package X;

import com.bytedance.ug.sdk.luckydog.api.window.CleanCacheSPInfo;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Objects;

/* renamed from: X.083Y, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C083Y {

    @SerializedName("clear_id")
    public final String LIZ;

    @SerializedName("android_clear_models")
    public final ArrayList<String> LIZIZ;

    @SerializedName("android_cache_sp_name")
    public final ArrayList<String> LIZJ;

    @SerializedName("android_cache_sp_key")
    public final ArrayList<CleanCacheSPInfo> LIZLLL;

    public final Object[] LJ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C083Y) {
            return CheckNpe.checkEqual(((C083Y) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CleanCacheModel:%s,%s,%s,%s", LJ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final ArrayList<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final ArrayList<String> LIZJ() {
        return this.LIZJ;
    }

    public final ArrayList<CleanCacheSPInfo> LIZLLL() {
        return this.LIZLLL;
    }

    public C083Y(String str, ArrayList<String> arrayList, ArrayList<String> arrayList2, ArrayList<CleanCacheSPInfo> arrayList3) {
        this.LIZ = str;
        this.LIZIZ = arrayList;
        this.LIZJ = arrayList2;
        this.LIZLLL = arrayList3;
    }
}
