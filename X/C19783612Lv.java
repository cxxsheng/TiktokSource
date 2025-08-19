package X;

import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.response.RequestError;

/* renamed from: X.12Lv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19783612Lv extends AbstractC19783712Lw implements InterfaceC19783512Lu {
    public final int LJ;
    public final RequestError LJFF;
    public final Extra LJI;

    @Override // X.InterfaceC19783512Lu
    public final Extra LIZ() {
        return this.LJI;
    }

    @Override // X.InterfaceC19783512Lu
    public final RequestError getError() {
        return this.LJFF;
    }

    @Override // X.InterfaceC19783512Lu
    public final int getStatusCode() {
        return this.LJ;
    }

    public C19783612Lv(int i, RequestError requestError, Extra extra) {
        super(extra);
        this.LJ = i;
        this.LJFF = requestError;
        this.LJI = extra;
    }
}
