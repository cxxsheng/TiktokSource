package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PAa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C644610PAa {

    @SerializedName("rtc_ext_info")
    public final String LIZ;

    @SerializedName("rtc_live_core_ext_info")
    public final String LIZIZ;

    @SerializedName("link_mic_id")
    public final String LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C644610PAa) {
            return CheckNpe.checkEqual(((C644610PAa) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XplayApi$User:%s,%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C644610PAa() {
        this("", "", "");
    }

    public C644610PAa(String rtcExtInfo, String rtcLiveCoreExtInfo, String linkMicId) {
        Intrinsics.checkNotNullParameter(rtcExtInfo, "rtcExtInfo");
        Intrinsics.checkNotNullParameter(rtcLiveCoreExtInfo, "rtcLiveCoreExtInfo");
        Intrinsics.checkNotNullParameter(linkMicId, "linkMicId");
        this.LIZ = rtcExtInfo;
        this.LIZIZ = rtcLiveCoreExtInfo;
        this.LIZJ = linkMicId;
    }
}
