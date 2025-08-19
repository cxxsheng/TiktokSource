package X;

import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.response.RequestError;
import kotlin.Unit;

/* renamed from: X.12M3, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12M3 extends C12M4<Object, Extra> implements InterfaceC19783512Lu {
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

    public C12M3(int i, RequestError requestError, Extra extra) {
        super(Unit.INSTANCE, extra);
        this.LJ = i;
        this.LJFF = requestError;
        this.LJI = extra;
    }
}
