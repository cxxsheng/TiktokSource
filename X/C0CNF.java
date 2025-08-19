package X;

import com.bytedance.android.livesdk.chatroom.model.interact.SilenceResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.UnSilenceResponse;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CNF, reason: invalid class name */
/* loaded from: classes52.dex */
public abstract class C0CNF extends C06GX<C0CNL> {
    public final boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public long f;
    public final CompositeDisposable g;

    public abstract void LJJJJL(SilenceResponse silenceResponse);

    public abstract void LJJJJLI(UnSilenceResponse unSilenceResponse);

    @Override // X.C06GX
    public final void detachView() {
        super.detachView();
        this.g.clear();
    }

    public C0CNF(boolean z, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.b = z;
        this.g = new CompositeDisposable();
    }
}
