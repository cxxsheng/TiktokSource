package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.core.log.ALogger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0npL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1453840npL implements C07VH {
    public final InterfaceC1453780npF a;

    @Override // X.C07VH
    public final void onStop() {
    }

    public final FragmentActivity LIZ() {
        return this.a.getActivity();
    }

    @Override // X.C07VH
    public final void onStart() {
        ALogger.i("BroadcastInLiveInstanceScope", "BroadcastEnvInitService start");
    }

    public final C1453160noF LIZIZ() {
        C0QJJ initData = this.a.getInitData();
        Intrinsics.checkNotNull(initData, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.broadcast.v2.scene.BroadcastShellInitData");
        return (C1453160noF) initData;
    }

    public C1453840npL(InterfaceC1453780npF inLiveInstance) {
        Intrinsics.checkNotNullParameter(inLiveInstance, "inLiveInstance");
        this.a = inLiveInstance;
    }
}
