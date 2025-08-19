package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.126q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197441126q {

    @SerializedName("expect_bitrate")
    public int LIZ;

    @SerializedName("expect_fps")
    public int LIZIZ;

    @SerializedName("expect_resolution")
    public String LIZJ = "";

    @SerializedName("expect_pod_type")
    public String LIZLLL = "";

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final void LJ(int i) {
        this.LIZ = i;
    }

    public final void LJFF(int i) {
        this.LIZIZ = i;
    }

    public final void LJI(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZLLL = str;
    }

    public final void LJII(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZJ = str;
    }
}
