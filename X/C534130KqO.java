package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Deprecated;

@Deprecated(message = "仅用于告知JSB环境这是全局的端智能Worker")
/* renamed from: X.0KqO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C534130KqO {
    public final String LIZ;

    public C534130KqO() {
        this(0);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnnieXWorkerTag:%s", this.LIZ);
    }

    public C534130KqO(int i) {
        this.LIZ = "AnnieXJSWorker";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C534130KqO)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C534130KqO) obj).LIZ}, new Object[]{this.LIZ});
    }
}
