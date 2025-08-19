package X;

import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.SkinLoadResultType;
import com.bytedance.android.livesdk.chatroom.utils.SkinLoader;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ResKeyEnum;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.073r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18432073r implements AnonymousClass0742, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.AnonymousClass0742
    public final void LIZ(HSImageView hSImageView, C1888507Lc button, Object obj, final AnonymousClass0744 callback) {
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (C1888807Lf.LIZIZ()) {
            SkinLoader skinLoaderLIZLLL = C1888807Lf.LIZLLL(button);
            if (hSImageView != null) {
                ResKeyEnum resKeyEnum = ResKeyEnum.MULTI_CAMERA;
                if (skinLoaderLIZLLL.LIZIZ(C07B7.LIZIZ(resKeyEnum)) != null) {
                    callback.LIZIZ();
                    skinLoaderLIZLLL.LIZJ(C07B7.LIZ(resKeyEnum, obj), hSImageView, new C07BH() { // from class: X.073z
                        @Override // X.C07BH
                        public final void LIZ(Disposable disposable) {
                            callback.LIZ(disposable);
                        }

                        @Override // X.C07BH
                        public final void LIZIZ(SkinLoadResultType result, String str) {
                            Intrinsics.checkNotNullParameter(result, "result");
                        }
                    });
                }
            }
        }
    }
}
