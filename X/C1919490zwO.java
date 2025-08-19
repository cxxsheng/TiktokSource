package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0zwO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919490zwO {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("item_cnt")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1919490zwO) {
            return CheckNpe.checkEqual(((C1919490zwO) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ToolsAlbumFirstFrameOptPreloadLayout$ToolsAlbumFirstFrameOptPreloadConfig:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C1919490zwO() {
        this(false, 50);
    }

    public C1919490zwO(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
