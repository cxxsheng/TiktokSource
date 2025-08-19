package X;

import X.C02XT;
import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.shortvideo.widget.VideoCoverDataSource;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02XU, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02XU extends VideoCoverDataSource {
    public final Lazy LJI;

    @Override // com.ss.android.ugc.aweme.shortvideo.widget.VideoCoverDataSource
    public final Observable<Pair<Integer, Bitmap>> LIZIZ() {
        Object value = this.LJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Observable) value;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C02XU(final C0S4E generator, final int i, final int i2, int i3) {
        super(generator, i, i2, i3);
        Intrinsics.checkNotNullParameter(generator, "generator");
        this.LJI = LazyKt__LazyJVMKt.lazy(new Function0<Observable<Pair<? extends Integer, ? extends Bitmap>>>() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.timeedit.PackCoverDataSource$sourceObservable$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Observable<Pair<? extends Integer, ? extends Bitmap>> invoke() {
                final C02XT c02xt = generator;
                final int i4 = i;
                final int i5 = i2;
                return Observable.create(new ObservableOnSubscribe() { // from class: X.02XR
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(final ObservableEmitter<Pair<Integer, Bitmap>> emitter) {
                        Intrinsics.checkNotNullParameter(emitter, "emitter");
                        c02xt.LIZ(i4, i5, new C02XW() { // from class: X.02XQ
                            @Override // X.C02XW
                            public final void LIZ(int i6, Bitmap bitmap) {
                                emitter.onNext(new Pair<>(Integer.valueOf(i6), bitmap));
                            }
                        });
                    }
                });
            }
        });
    }
}
