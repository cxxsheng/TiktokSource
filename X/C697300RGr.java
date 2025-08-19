package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0RGr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C697300RGr {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("preload_sticker_scene_config")
    public final int LIZIZ;

    @SerializedName("record_ui_other_component_delay")
    public final boolean LIZJ;

    @SerializedName("record_ui_other_component_delay_default_time")
    public final int LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C697300RGr) {
            return CheckNpe.checkEqual(((C697300RGr) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecordPresetLoaderOptimizeConfig:%s,%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public C697300RGr() {
        this(false, 0, false, 5000);
    }

    public C697300RGr(boolean z, int i, boolean z2, int i2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = z2;
        this.LIZLLL = i2;
    }
}
