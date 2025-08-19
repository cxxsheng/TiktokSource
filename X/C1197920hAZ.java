package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hAZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1197920hAZ extends ViewModel {
    public static final /* synthetic */ int c = 0;
    public final MutableLiveData<Integer> a = new MutableLiveData<>();
    public final MutableLiveData<C1199280hCl> b = new MutableLiveData<>();

    public static Observable Yk1(final float f, final int i, final Context context, final String str, final String str2) {
        Observable observableObserveOn = Observable.create(new ObservableOnSubscribe(f, i, context, str, str2) { // from class: X.0OBW
            public final /* synthetic */ String LIZ;
            public final /* synthetic */ Context LIZIZ;
            public final /* synthetic */ String LIZJ;
            public final /* synthetic */ float LIZLLL;

            {
                this.LIZ = str;
                this.LIZIZ = context;
                this.LIZJ = str2;
            }

            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Pair<Bitmap, Bitmap>> emitter) throws Throwable {
                Bitmap bitmapCopy;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                Bitmap bitmapLJ = C1218180hhF.LJ(Uri.parse(this.LIZ), this.LIZIZ);
                if (bitmapLJ != null && !bitmapLJ.isRecycled()) {
                    String str3 = this.LIZJ;
                    if (str3 != null) {
                        bitmapCopy = C1218180hhF.LJI(bitmapLJ, C617960O5n.LIZ(bitmapLJ.getWidth(), bitmapLJ.getHeight(), str3), 0.5f);
                    } else {
                        bitmapCopy = bitmapLJ.copy(Bitmap.Config.ARGB_8888, true);
                    }
                    if (bitmapCopy != null && !bitmapCopy.isRecycled()) {
                        emitter.onNext(new Pair<>(bitmapCopy, C1218180hhF.LIZ(this.LIZIZ, bitmapCopy, this.LIZLLL)));
                        return;
                    } else {
                        emitter.onError(new Throwable());
                        return;
                    }
                }
                emitter.onError(new Throwable());
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }
}
