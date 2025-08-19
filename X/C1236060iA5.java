package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iA5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1236060iA5 {

    @SerializedName("legacy_event")
    public final C1236050iA4 LIZ;

    @SerializedName("unified_event")
    public final C1236050iA4 LIZIZ;

    @SerializedName("support_multi_process_with_file")
    public final boolean LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1236060iA5) {
            return CheckNpe.checkEqual(((C1236060iA5) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LegacyConfig:%s,%s,%s", LIZIZ());
    }

    public final C1236050iA4 LIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final C1236050iA4 LIZLLL() {
        return this.LIZIZ;
    }

    public C1236060iA5() {
        this(new C1236050iA4(true, true, true), new C1236050iA4(false, false, false), false);
    }

    public C1236060iA5(C1236050iA4 legacy_event, C1236050iA4 unified_event, boolean z) {
        Intrinsics.checkNotNullParameter(legacy_event, "legacy_event");
        Intrinsics.checkNotNullParameter(unified_event, "unified_event");
        this.LIZ = legacy_event;
        this.LIZIZ = unified_event;
        this.LIZJ = z;
    }
}
