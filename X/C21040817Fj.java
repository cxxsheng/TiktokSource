package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Fj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21040817Fj {

    @SerializedName("ui_layout")
    public int LIZ;

    @SerializedName("file_name")
    public String LIZIZ = "";

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final void LIZLLL(int i) {
        this.LIZ = i;
    }

    public final void LIZJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }
}
