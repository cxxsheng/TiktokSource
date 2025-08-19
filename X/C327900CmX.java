package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CmX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C327900CmX {
    public static final /* synthetic */ int LIZJ = 0;
    public final String LIZ;
    public final Map<String, Object> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C327900CmX) {
            return CheckNpe.checkEqual(((C327900CmX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DialogActionParams:%s,%s", LIZ());
    }

    public C327900CmX(String eventName, Map<String, ? extends Object> eventParams) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        this.LIZ = eventName;
        this.LIZIZ = eventParams;
    }
}
