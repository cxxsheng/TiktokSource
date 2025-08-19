package X;

import android.net.Uri;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.livesdk.chatroom.utils.OfflineImageUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0748, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0748 implements InterfaceC1884507Jo, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1884507Jo
    public final Uri hb(String str) {
        return OfflineImageUtils.getWebpUri("/vs/ttlive_vs_linked_room_living.webp");
    }

    @Override // X.InterfaceC1884507Jo
    public final boolean LIZ(LottieAnimationView lottieView) {
        Intrinsics.checkNotNullParameter(lottieView, "lottieView");
        return OfflineImageUtils.INSTANCE.loadLottie(lottieView, "/vs/ttlive_match_room_camera_playing.json");
    }
}
