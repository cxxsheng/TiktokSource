package X;

import com.bytedance.android.gamecp.base.network.response.RequestError;
import com.bytedance.android.gamecp.host_api.model.network.Extra;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Lc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19781712Lc extends AbstractC19781912Le implements C12J4 {
    public final int LIZJ;
    public final RequestError LIZLLL;
    public final Extra LJ;

    @Override // X.C12J4
    public final Extra LIZ() {
        return this.LJ;
    }

    @Override // X.C12J4
    public final RequestError getError() {
        return this.LIZLLL;
    }

    @Override // X.C12J4
    public final int getStatusCode() {
        return this.LIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19781712Lc(int i, RequestError error, Extra errorExtra) {
        super(errorExtra);
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(errorExtra, "errorExtra");
        this.LIZJ = i;
        this.LIZLLL = error;
        this.LJ = errorExtra;
    }
}
