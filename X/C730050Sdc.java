package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sdc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C730050Sdc extends LogicComponent<C0SM6> implements C0SM6, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public final ObjectContainer a;
    public final String b;
    public final C730050Sdc c;
    public final MutableLiveData<C768910TzC> d;
    public final MutableLiveData<Boolean> e;
    public final C694510R5y<Pair<Integer, Float>> f;
    public final C694510R5y<C0CXA> g;

    @Override // X.C0SM6
    public final void Pm(int i) {
    }

    @Override // X.C0SM6
    public final boolean Th() {
        return false;
    }

    @Override // X.C0SM6
    public final boolean Ti() {
        return false;
    }

    @Override // X.C0SM6
    public final void dy0(C725690SRw snapshot) {
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
    }

    @Override // X.C0SM6
    public final boolean isClickable() {
        return false;
    }

    @Override // X.C0SM6
    public final void og0(int i) {
    }

    @Override // X.C0SM6
    public final int q6() {
        return 0;
    }

    @Override // X.C0SM6
    public final void sh(boolean z) {
    }

    @Override // X.C0SM6
    public final void zg(String from, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(from, "from");
    }

    @Override // X.C0SM6
    public final MutableLiveData KD() {
        return this.e;
    }

    @Override // X.C0SM6
    public final C694510R5y au0() {
        return this.g;
    }

    @Override // X.C0SM6
    public final C694510R5y bf() {
        return this.f;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.C0SM6
    public final MutableLiveData uA0() {
        return this.d;
    }

    @Override // X.C0SM6
    public final C725690SRw so() {
        return new C725690SRw(null, 0, new ArrayList());
    }

    public C730050Sdc(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = "InfiniMusicBeatLogicComponentDefault";
        this.c = this;
        new MutableLiveData();
        this.d = new MutableLiveData<>();
        this.e = new MutableLiveData<>();
        this.f = new C694510R5y<>();
        new C694510R5y();
        this.g = new C694510R5y<>();
    }
}
