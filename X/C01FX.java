package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01FX, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01FX {

    @SerializedName("record_sticker_gray")
    public final boolean LIZ;

    @SerializedName("sticker_id_block_lists")
    public final String LIZIZ;

    @SerializedName("run_max_count")
    public final int LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01FX) {
            return CheckNpe.checkEqual(((C01FX) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecordStickerGrayConfig:%s,%s,%s", LIZJ());
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public C01FX() {
        this(false, "", 3);
    }

    public C01FX(boolean z, String blockStickerIds, int i) {
        Intrinsics.checkNotNullParameter(blockStickerIds, "blockStickerIds");
        this.LIZ = z;
        this.LIZIZ = blockStickerIds;
        this.LIZJ = i;
    }
}
