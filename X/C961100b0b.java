package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b0b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961100b0b {

    @SerializedName("rom")
    public final String LIZ;

    @SerializedName("rom_key")
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C961100b0b) {
            return CheckNpe.checkEqual(((C961100b0b) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SysRom:%s,%s", LIZ());
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C961100b0b() {
        this("", "");
    }

    public C961100b0b(String rom, String romKey) {
        Intrinsics.checkNotNullParameter(rom, "rom");
        Intrinsics.checkNotNullParameter(romKey, "romKey");
        this.LIZ = rom;
        this.LIZIZ = romKey;
    }
}
