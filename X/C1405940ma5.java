package X;

import com.bytedance.ies.ezdatanode.data.DataNodeMutationType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ma5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1405940ma5 implements InterfaceC1406010maC {
    public final DataNodeMutationType LIZ;
    public final Exception LIZIZ;

    @Override // X.InterfaceC1406010maC
    public Exception getException() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1406010maC
    public DataNodeMutationType getReason() {
        return this.LIZ;
    }

    public C1405940ma5(DataNodeMutationType reason, Exception exception) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(exception, "exception");
        this.LIZ = reason;
        this.LIZIZ = exception;
    }
}
