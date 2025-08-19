package X;

import com.bytedance.ies.ezdatanode.data.DataNodeMutationType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ma3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1405920ma3 extends C1405940ma5 implements InterfaceC1405680mZf {
    public final DataNodeMutationType LIZJ;
    public final Exception LIZLLL;
    public final String LJ;
    public final String LJFF;

    @Override // X.InterfaceC1405680mZf
    public final String LIZIZ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1405680mZf
    public final String LIZJ() {
        return this.LJ;
    }

    @Override // X.C1405940ma5, X.InterfaceC1406010maC
    public final Exception getException() {
        return this.LIZLLL;
    }

    @Override // X.C1405940ma5, X.InterfaceC1406010maC
    public final DataNodeMutationType getReason() {
        return this.LIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1405920ma3(DataNodeMutationType reason, Exception exception, String upStreamNodeTag, String sourceStreamNodeTag) {
        super(reason, exception);
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(exception, "exception");
        Intrinsics.checkNotNullParameter(upStreamNodeTag, "upStreamNodeTag");
        Intrinsics.checkNotNullParameter(sourceStreamNodeTag, "sourceStreamNodeTag");
        this.LIZJ = reason;
        this.LIZLLL = exception;
        this.LJ = upStreamNodeTag;
        this.LJFF = sourceStreamNodeTag;
    }
}
