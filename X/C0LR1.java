package X;

import com.bytedance.ttcjpaysdk.code.common.nfc.NfcPreloadState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* renamed from: X.0LR1, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LR1 {
    public final String LIZ;
    public final MutableSharedFlow<NfcPreloadState> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0LR1) {
            return CheckNpe.checkEqual(((C0LR1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NfcPreloadHelper$PreloadStateInfo:%s,%s", LIZ());
    }

    public C0LR1(String id, MutableSharedFlow<NfcPreloadState> stateFlow) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(stateFlow, "stateFlow");
        this.LIZ = id;
        this.LIZIZ = stateFlow;
    }
}
