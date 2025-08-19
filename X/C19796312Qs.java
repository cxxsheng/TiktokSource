package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.12Qs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19796312Qs {

    @SerializedName("use_cloud_game")
    public final boolean LIZ;

    @SerializedName("min_memory_left")
    public final long LIZIZ = 1500;

    @SerializedName("min_internal_storage_left")
    public final long LIZJ = 500;

    @SerializedName("min_android_sdk_version")
    public final int LIZLLL = 28;

    @SerializedName("max_unity_process_die_count")
    public final int LJ = 3;

    @SerializedName("hardware_not_support_unity_downgrade")
    public final boolean LJFF = true;

    public final boolean LIZ() {
        return this.LJFF;
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public final long LJ() {
        return this.LIZIZ;
    }

    public final boolean LJFF() {
        return this.LIZ;
    }
}
