package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.event.PinchStableViewEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tGp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1663080tGp extends ViewModel implements InterfaceC1072100dtd {
    public boolean a;
    public boolean b;
    public C1072310dty c;
    public long j;
    public String d = "pinch";
    public final C1072130dtg<Boolean> e = new C1072130dtg<>();
    public final C1072130dtg<PinchStableViewEvent> f = new C1072130dtg<>();
    public final C1072130dtg<Object> g = new C1072130dtg<>();
    public final C1072130dtg<Object> h = new C1072130dtg<>();
    public final C1072130dtg<Object> i = new C1072130dtg<>();
    public final C1072130dtg<Boolean> k = new C1072130dtg<>();

    @Override // X.InterfaceC1072100dtd
    public final String getEnterMethod() {
        return this.d;
    }

    @Override // X.InterfaceC1072100dtd
    public final AbstractC1074670dxm<Boolean> hO0() {
        return this.e;
    }

    @Override // X.InterfaceC1072100dtd
    public final C1072310dty hU0() {
        return this.c;
    }

    public final void onStableViewEvent(PinchStableViewEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.f.setValue(event);
    }
}
