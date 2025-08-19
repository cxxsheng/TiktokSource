package X;

import Y.AObjectS167S0100000_30;
import com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0naC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1444450naC implements InterfaceC1444650naW {
    public final StartLiveScene a;
    public boolean b;

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.InterfaceC1444650naW
    public final boolean LJJII() {
        return this.b;
    }

    public C1444450naC(StartLiveScene startScene) {
        Intrinsics.checkNotNullParameter(startScene, "startScene");
        this.a = startScene;
        startScene.e.LIZIZ().bl1().observe(startScene.c, new AObjectS167S0100000_30(this, 22));
    }
}
