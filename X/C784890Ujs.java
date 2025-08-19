package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ujs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784890Ujs {

    @SerializedName("activity")
    public final C784880Ujr LIZ;

    @SerializedName("gift_package")
    public final C784880Ujr LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C784890Ujs) {
            return CheckNpe.checkEqual(((C784890Ujs) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FloatBallType:%s,%s", LIZJ());
    }

    public final C784880Ujr LIZ() {
        return this.LIZ;
    }

    public final C784880Ujr LIZIZ() {
        return this.LIZIZ;
    }

    public C784890Ujs() {
        this(new C784880Ujr(1, 20, 900), new C784880Ujr(1, 20, 900));
    }

    public C784890Ujs(C784880Ujr activity, C784880Ujr giftPackage) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(giftPackage, "giftPackage");
        this.LIZ = activity;
        this.LIZIZ = giftPackage;
    }
}
