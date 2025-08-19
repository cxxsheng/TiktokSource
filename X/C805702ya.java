package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02ya, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C805702ya {

    @SerializedName("fake_data_use_record")
    public final Map<Integer, Long> LIZ;

    @SerializedName("external_data_use_record")
    public final Map<Integer, Long> LIZIZ;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C805702ya) {
            return CheckNpe.checkEqual(((C805702ya) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DataReportRecord:%s,%s", LIZLLL());
    }

    public final Map<Integer, Long> LIZIZ() {
        return this.LIZIZ;
    }

    public final Map<Integer, Long> LIZJ() {
        return this.LIZ;
    }

    public C805702ya() {
        this(MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap());
    }

    public C805702ya(Map<Integer, Long> fakeDataUseRecord, Map<Integer, Long> externalDataUseRecord) {
        Intrinsics.checkNotNullParameter(fakeDataUseRecord, "fakeDataUseRecord");
        Intrinsics.checkNotNullParameter(externalDataUseRecord, "externalDataUseRecord");
        this.LIZ = fakeDataUseRecord;
        this.LIZIZ = externalDataUseRecord;
    }

    public static C805702ya LIZ(C805702ya c805702ya, Map fakeDataUseRecord, Map externalDataUseRecord, int i) {
        if ((i & 1) != 0) {
            fakeDataUseRecord = c805702ya.LIZ;
        }
        if ((i & 2) != 0) {
            externalDataUseRecord = c805702ya.LIZIZ;
        }
        Intrinsics.checkNotNullParameter(fakeDataUseRecord, "fakeDataUseRecord");
        Intrinsics.checkNotNullParameter(externalDataUseRecord, "externalDataUseRecord");
        return new C805702ya(fakeDataUseRecord, externalDataUseRecord);
    }
}
