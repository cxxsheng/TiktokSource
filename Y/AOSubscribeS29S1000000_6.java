package Y;

import X.C284010Axw;
import android.graphics.Bitmap;
import com.bytedance.android.livesdkapi.model.ParseSeiData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class AOSubscribeS29S1000000_6 implements ObservableOnSubscribe {
    public final int $t;
    public String s0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Pair<String, ParseSeiData>> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public AOSubscribeS29S1000000_6(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }

    public static final void subscribe$0(AOSubscribeS29S1000000_6 aOSubscribeS29S1000000_6, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        emitter.onNext(new Pair(aOSubscribeS29S1000000_6.s0, C284010Axw.LIZIZ(aOSubscribeS29S1000000_6.s0)));
        emitter.onComplete();
    }

    public static final void subscribe$1(AOSubscribeS29S1000000_6 aOSubscribeS29S1000000_6, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        if (aOSubscribeS29S1000000_6.s0 == null) {
            emitter.onNext(ProfileManager.VERSION);
        }
        String str = aOSubscribeS29S1000000_6.s0;
        Intrinsics.checkNotNull(str, "null cannot be cast to non-null type kotlin.String");
        Lighten.load(str).loadBitmap(new ImageLoadListener() { // from class: X.0FVT
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCanceled() {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onProgress(float f) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                C1275970jCS.LIZ(bitmap);
                emitter.onNext(ProfileManager.VERSION);
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                emitter.tryOnError(new Throwable("图片下载失败"));
            }
        });
    }
}
