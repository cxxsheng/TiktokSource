package Y;

import android.graphics.Bitmap;
import com.bytedance.android.ec.core.utils.ConsumerC;
import com.bytedance.android.ec.core.utils.ECLiveImageUtils;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class AOSubscribeS30S1000000_7 implements ObservableOnSubscribe {
    public final int $t;
    public String s0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Bitmap> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
            case 3:
                subscribe$3(this, observableEmitter);
                break;
        }
    }

    public AOSubscribeS30S1000000_7(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }

    public static final void subscribe$0(AOSubscribeS30S1000000_7 aOSubscribeS30S1000000_7, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        ECLiveImageUtils.loadBitmapSynchronized(aOSubscribeS30S1000000_7.s0, 0, 0, new ConsumerC() { // from class: X.0CkM
            @Override // com.bytedance.android.ec.core.utils.ConsumerC
            public final void accept(Object obj) {
                if (!emitter.isDisposed()) {
                    if (obj != null) {
                        emitter.onNext(obj);
                    } else {
                        emitter.onError(new Throwable("load bitmap error"));
                    }
                }
            }
        });
    }

    public static final void subscribe$1(AOSubscribeS30S1000000_7 aOSubscribeS30S1000000_7, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        ECLiveImageUtils.loadBitmapSynchronized(aOSubscribeS30S1000000_7.s0, 0, 0, new ConsumerC() { // from class: X.0CkK
            @Override // com.bytedance.android.ec.core.utils.ConsumerC
            public final void accept(Object obj) {
                emitter.onNext(new C326520CkJ((Bitmap) obj));
            }
        });
    }

    public static final void subscribe$2(AOSubscribeS30S1000000_7 aOSubscribeS30S1000000_7, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        ECLiveImageUtils.loadBitmapSynchronized(aOSubscribeS30S1000000_7.s0, 0, 0, new ConsumerC() { // from class: X.0CkI
            @Override // com.bytedance.android.ec.core.utils.ConsumerC
            public final void accept(Object obj) {
                emitter.onNext(new C326520CkJ((Bitmap) obj));
            }
        });
    }

    public static final void subscribe$3(AOSubscribeS30S1000000_7 aOSubscribeS30S1000000_7, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        ECLiveImageUtils.loadBitmapSynchronized(aOSubscribeS30S1000000_7.s0, 0, 0, new ConsumerC() { // from class: X.0CkL
            @Override // com.bytedance.android.ec.core.utils.ConsumerC
            public final void accept(Object obj) {
                emitter.onNext(new C326520CkJ((Bitmap) obj));
            }
        });
    }
}
