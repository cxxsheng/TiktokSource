package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0334, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0334 {
    public final Function1<JSONObject, Unit> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("JSONObjectEnvPair:%s", this.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AnonymousClass0334(Function1<? super JSONObject, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        this.LIZ = init;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass0334)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((AnonymousClass0334) obj).LIZ}, new Object[]{this.LIZ});
    }
}
