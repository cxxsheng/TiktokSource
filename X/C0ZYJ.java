package X;

import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.LivePlayerEventController;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZYJ, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZYJ extends LivePlayerClient implements InterfaceC1784906s8 {
    @Override // com.bytedance.android.livesdk.player.LivePlayerClient, com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient, com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController
    public final void onHeadPoseUpdate(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
    }

    @Override // com.bytedance.android.livesdk.player.LivePlayerClient, com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public final void setEnableSr(boolean z) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0ZYJ(C903750ZQs config) {
        super(config, new LivePlayerEventController(), new C905890ZYy(), new C905490ZXk());
        Intrinsics.checkNotNullParameter(config, "config");
    }
}
