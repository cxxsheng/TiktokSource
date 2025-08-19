package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04SK, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04SK {

    @SerializedName("tag")
    public final String LIZ;

    @SerializedName("arguments")
    public final List<String> LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C04SK) {
            return CheckNpe.checkEqual(((C04SK) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AbilityConfig:%s,%s", LIZIZ());
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C04SK() {
        this("", CollectionsKt__CollectionsKt.emptyList());
    }

    public C04SK(String tag, List<String> args) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(args, "args");
        this.LIZ = tag;
        this.LIZIZ = args;
    }
}
