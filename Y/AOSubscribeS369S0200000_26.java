package Y;

import X.C1218180hhF;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class AOSubscribeS369S0200000_26 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<byte[]> observableEmitter) throws Throwable {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS369S0200000_26 aOSubscribeS369S0200000_26, ObservableEmitter emitter) throws Throwable {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        Bitmap bitmapLJ = C1218180hhF.LJ((Uri) aOSubscribeS369S0200000_26.l0, (Context) aOSubscribeS369S0200000_26.l1);
        if (bitmapLJ != null) {
            emitter.onNext(C1218180hhF.LIZJ(95, bitmapLJ));
        } else {
            emitter.onError(new Throwable());
        }
    }

    public static final void subscribe$1(AOSubscribeS369S0200000_26 aOSubscribeS369S0200000_26, ObservableEmitter emitter) throws Throwable {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        Bitmap bitmapLJ = C1218180hhF.LJ((Uri) aOSubscribeS369S0200000_26.l0, (Context) aOSubscribeS369S0200000_26.l1);
        if (bitmapLJ != null) {
            emitter.onNext(C1218180hhF.LIZJ(95, bitmapLJ));
        } else {
            emitter.onError(new Throwable());
        }
    }

    public AOSubscribeS369S0200000_26(Uri uri, Context context, int i) {
        this.$t = i;
        this.l0 = uri;
        this.l1 = context;
    }
}
