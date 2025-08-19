package X;

import android.app.Activity;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0UvZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C792140UvZ {

    @SerializedName("activity")
    public final String LIZ;

    @SerializedName("event_type")
    public final String LIZIZ;

    @SerializedName("range")
    public final int LIZJ;

    @SerializedName("max_count")
    public final int LIZLLL;

    @SerializedName("delay")
    public final int LJ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C792140UvZ) {
            return CheckNpe.checkEqual(((C792140UvZ) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnchorInflateConfig:%s,%s,%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ(Activity activity, String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (Intrinsics.areEqual(this.LIZ, "ALL") && Intrinsics.areEqual(this.LIZIZ, "ALL")) {
            return true;
        }
        if (Intrinsics.areEqual(this.LIZ, "ALL") && Intrinsics.areEqual(this.LIZIZ, eventType)) {
            return true;
        }
        if (Intrinsics.areEqual(this.LIZ, Reflection.getOrCreateKotlinClass(activity.getClass()).getSimpleName()) && Intrinsics.areEqual(this.LIZIZ, "ALL")) {
            return true;
        }
        if (Intrinsics.areEqual(this.LIZ, Reflection.getOrCreateKotlinClass(activity.getClass()).getSimpleName()) && Intrinsics.areEqual(this.LIZIZ, eventType)) {
            return true;
        }
        return false;
    }

    public C792140UvZ(String activity, String eventType, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = activity;
        this.LIZIZ = eventType;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
    }
}
