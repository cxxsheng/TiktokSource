package X;

import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0np8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1453710np8 implements C07VH, InterfaceC672660QJx {
    public final InterfaceC1453140noD a;
    public final InterfaceC1449930nj2 b;
    public final InterfaceC1454080npj c;
    public final InterfaceC1453990npa d;
    public final InterfaceC1454100npl e;
    public final InterfaceC1454090npk f;

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC672660QJx
    public final boolean LJJJIL() {
        return this.d.LJJJIL();
    }

    @Override // X.InterfaceC672660QJx
    public final boolean LLJILJIL() {
        return this.d.LLJILJIL();
    }

    @Override // X.InterfaceC672660QJx
    public final boolean LLJILLL() {
        return this.b.LLJILLL();
    }

    @Override // X.InterfaceC672660QJx
    public final boolean LLJJ() {
        return this.c.LLJJ();
    }

    @Override // X.InterfaceC672660QJx
    public final LiveMode getLiveMode() {
        return this.b.getLiveMode();
    }

    @Override // X.InterfaceC672660QJx
    public final void onSurfaceRenderReady() {
        this.c.onSurfaceRenderReady();
    }

    @Override // X.C07VH
    public final void onStart() {
        this.a.LJII(Reflection.getOrCreateKotlinClass(InterfaceC672660QJx.class), this.a.getScope());
    }

    @Override // X.InterfaceC672660QJx
    public final void LJJIIZI(int i) {
        this.d.LJJIIZI(i);
    }

    @Override // X.InterfaceC672660QJx
    public final void LJJJJIZL(int i) {
        this.d.LJJJJIZL(i);
    }

    @Override // X.InterfaceC672660QJx
    public final void onLiveStreamPushKbps(float f) {
        this.e.onLiveStreamPushKbps(f);
    }

    @Override // X.InterfaceC672660QJx
    public final void switchRecordEnable(boolean z) {
        this.c.switchRecordEnable(z);
    }

    @Override // X.InterfaceC672660QJx
    public final void Cu(InterfaceC639050OvE controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.b.X4(true);
        this.f.LLLLLLLZIL(controller);
    }

    public C1453710np8(InterfaceC1453140noD streamInstance, InterfaceC1449930nj2 roomStatusService, InterfaceC1454080npj streamService, InterfaceC1453990npa corePushFragmentService, InterfaceC1454100npl interactionFragment, InterfaceC1454090npk keyNodeObserver) {
        Intrinsics.checkNotNullParameter(streamInstance, "streamInstance");
        Intrinsics.checkNotNullParameter(roomStatusService, "roomStatusService");
        Intrinsics.checkNotNullParameter(streamService, "streamService");
        Intrinsics.checkNotNullParameter(corePushFragmentService, "corePushFragmentService");
        Intrinsics.checkNotNullParameter(interactionFragment, "interactionFragment");
        Intrinsics.checkNotNullParameter(keyNodeObserver, "keyNodeObserver");
        this.a = streamInstance;
        this.b = roomStatusService;
        this.c = streamService;
        this.d = corePushFragmentService;
        this.e = interactionFragment;
        this.f = keyNodeObserver;
    }
}
