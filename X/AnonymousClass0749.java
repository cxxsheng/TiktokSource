package X;

import android.graphics.Bitmap;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.utils.OfflineImageUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0749, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0749 implements C074B, C07VH {
    @Override // X.C074B
    public final String LIZIZ() {
        return "/vs/ttlive_match_room_camera_playing.json";
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C074B
    public final void LIZLLL(HSImageView hSImageView, String str) {
        OfflineImageUtils.INSTANCE.loadImage(hSImageView, str);
    }

    @Override // X.C074B
    public final boolean LIZ(LottieAnimationView lottieView, String key) {
        Intrinsics.checkNotNullParameter(lottieView, "lottieView");
        Intrinsics.checkNotNullParameter(key, "key");
        return OfflineImageUtils.INSTANCE.loadOfflineLottie(lottieView, key);
    }

    @Override // X.C074B
    public final void LIZJ(IImageModel iImageModel, final Function1<? super Bitmap, Unit> onNewResultImpl) {
        Intrinsics.checkNotNullParameter(onNewResultImpl, "onNewResultImpl");
        ((InterfaceC1604770rkm) ServiceManager.LJIIJ(InterfaceC1604770rkm.class)).LJJLIIIJL((IImageModel) ModelUtilsKt.LIZ(ImageModel.class, iImageModel), new InterfaceC915670ZpK() { // from class: X.074C
            @Override // X.InterfaceC915670ZpK
            public final void LIZ(Bitmap bitmap) {
                onNewResultImpl.invoke(bitmap);
            }
        });
    }
}
