package X;

import android.content.BroadcastReceiver;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HtV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459620HtV {
    public final BroadcastReceiver LIZ;
    public final List<String> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C459620HtV) {
            return CheckNpe.checkEqual(((C459620HtV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReceiverWithActions:%s,%s", LIZ());
    }

    public C459620HtV(BroadcastReceiver receiver, List<String> actions) {
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(actions, "actions");
        this.LIZ = receiver;
        this.LIZIZ = actions;
    }
}
