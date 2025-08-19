package X;

import com.bytedance.android.livesdkapi.model.ModeType;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PfY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C654810PfY {

    @SerializedName("mode_type")
    public final String LIZ;

    @SerializedName("live_ktv_first_level_tab_list")
    public final List<C654940Pfl> LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C654810PfY) {
            return CheckNpe.checkEqual(((C654810PfY) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveKtvFirstLevelTabConfigData:%s,%s", LIZJ());
    }

    public final List<C654940Pfl> LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C654810PfY() {
        this(ModeType.UNKNOWN.getValue(), new ArrayList());
    }

    public C654810PfY(String modeType, List<C654940Pfl> liveKtvFirstLevelTabList) {
        Intrinsics.checkNotNullParameter(modeType, "modeType");
        Intrinsics.checkNotNullParameter(liveKtvFirstLevelTabList, "liveKtvFirstLevelTabList");
        this.LIZ = modeType;
        this.LIZIZ = liveKtvFirstLevelTabList;
    }
}
