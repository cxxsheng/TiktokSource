package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0683, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0683 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("handler_configs")
    public final List<C1451410nlQ> LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnonymousClass0683) {
            return CheckNpe.checkEqual(((AnonymousClass0683) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GameLiveRetryConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<C1451410nlQ> LIZIZ() {
        return this.LIZIZ;
    }

    public AnonymousClass0683() {
        this(false, new ArrayList());
    }

    public AnonymousClass0683(boolean z, List<C1451410nlQ> handlerConfigs) {
        Intrinsics.checkNotNullParameter(handlerConfigs, "handlerConfigs");
        this.LIZ = z;
        this.LIZIZ = handlerConfigs;
    }
}
