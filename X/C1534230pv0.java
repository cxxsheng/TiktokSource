package X;

import com.bytedance.forest.model.RequestOperation;
import com.bytedance.forest.model.Response;
import com.lynx.tasm.service.ILynxResourceServiceRequestOperation;
import com.lynx.tasm.service.ILynxResourceServiceResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pv0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1534230pv0 implements ILynxResourceServiceRequestOperation {
    public final RequestOperation LIZ;

    @Override // com.lynx.tasm.service.ILynxResourceServiceRequestOperation, com.lynx.tasm.provider.ILynxResourceRequestOperation
    public final void cancel() {
        this.LIZ.LIZ();
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceRequestOperation
    public final ILynxResourceServiceResponse execute() {
        Response responseExecute = this.LIZ.execute();
        if (responseExecute != null) {
            return new C1530560pp5(responseExecute);
        }
        return null;
    }

    public C1534230pv0(RequestOperation requestOperation) {
        Intrinsics.checkNotNullParameter(requestOperation, "requestOperation");
        this.LIZ = requestOperation;
    }
}
