package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.KVData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06RW, reason: invalid class name */
/* loaded from: classes34.dex */
public abstract class C06RW extends C06RZ {
    public final Room g;

    @Override // androidx.lifecycle.Observer
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public void onChanged(KVData kVData) {
    }

    @Override // X.InterfaceC1791606tD
    public boolean LIZIZ() {
        return !(this instanceof C06RY);
    }

    @Override // X.InterfaceC1791606tD
    public void LIZLLL() {
    }

    @Override // X.InterfaceC1791606tD
    public void onLoad() {
    }

    @Override // X.InterfaceC1791606tD
    public void onUnLoad() {
        this.b.removeObserver(this);
    }

    @Override // X.InterfaceC1792606tN
    public final String debugName() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C06RW(C1792506tM env) {
        super(env);
        Intrinsics.checkNotNullParameter(env, "env");
        this.g = (Room) this.b.get("data_room");
    }
}
