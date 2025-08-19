package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.lang.ref.WeakReference;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DoR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2271281DoR {
    public String LIZ;
    public final String LIZIZ;
    public WeakReference<Object> LIZJ;
    public final C0OXK LIZLLL;

    public C2271281DoR() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2271281DoR) {
            return CheckNpe.checkEqual(((C2271281DoR) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RoomInfoForActivity:%s,%s,%s,%s", LIZ());
    }

    public C2271281DoR(String roomId, String uniqueKey, WeakReference controller) {
        C0OXK c0oxk = new C0OXK();
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.LIZ = roomId;
        this.LIZIZ = uniqueKey;
        this.LIZJ = controller;
        this.LIZLLL = c0oxk;
    }
}
