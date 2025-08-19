package X;

import Y.AActionS602S0100000_43;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16fm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20875516fm extends C1627510sLS implements InterfaceC20919816mv {
    public final InterfaceC20901816k1 b;
    public String c;
    public final CompositeDisposable d;

    @Override // X.InterfaceC20919816mv
    public final void reset() {
        this.c = null;
    }

    @Override // X.InterfaceC20919816mv
    public final String getRequestId() {
        return this.c;
    }

    public C20875516fm(InterfaceC20901816k1 interfaceC20901816k1) {
        this.b = interfaceC20901816k1;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.d = compositeDisposable;
        DisposableKt.bind(Yk1().subscribe(new AActionS602S0100000_43(this, 57)), compositeDisposable);
    }

    @Override // X.InterfaceC20919816mv
    public final void setRequestId(String requestId) {
        C20902216k5 c20902216k5A2;
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        InterfaceC20901816k1 interfaceC20901816k1 = this.b;
        if (interfaceC20901816k1 != null && (c20902216k5A2 = interfaceC20901816k1.A2()) != null && c20902216k5A2.LIZJ() && requestId.length() == 0) {
            C21223317um.LJ("AnchorLogParamsContext", "request id is empty when linking", null);
            return;
        }
        this.c = requestId;
        C0IQG<?> c0iqgLIZIZ = C20878116gC.LIZIZ(LogCommon.ROOM);
        if (c0iqgLIZIZ != null) {
            ((C17N9) c0iqgLIZIZ).LIZIZ("request_id", requestId);
        }
    }
}
