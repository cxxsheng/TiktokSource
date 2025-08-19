package X;

import Y.AConsumerS99S0100000_12;
import Y.AFunctionS445S0100000_12;
import com.ss.android.ugc.aweme.music.model.MusicChartListResponse;
import com.ss.android.ugc.aweme.music.network.MusicApiService;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kpg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C533690Kpg {
    public String LIZ = "0";
    public String LIZIZ = "";
    public boolean LIZJ = true;
    public final CompositeDisposable LIZLLL = new CompositeDisposable();

    public final void LIZ(Function0 onError, Function2 onSuccess) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        if (!this.LIZJ) {
            onSuccess.invoke(new ArrayList(), Boolean.valueOf(this.LIZJ));
            return;
        }
        Lazy lazy = MusicApiService.LIZ;
        String cursor = this.LIZ;
        String str = this.LIZIZ;
        Boolean bool = Boolean.FALSE;
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Observable<MusicChartListResponse> observableObserveOn = MusicApiService.LIZJ().getMusicChartList("7088298745502646280", cursor, 50, 0, bool, str, bool).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        this.LIZLLL.add(observableObserveOn.map(new AFunctionS445S0100000_12((Function1) new ALambdaS896S0100000_12(this, 599), 21)).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS485S0200000_12(onSuccess, (Function2<? super List<MusicBuzModel>, ? super Boolean, Unit>) this, (C533690Kpg) 188), 72), new AConsumerS99S0100000_12((Function1) new ALambdaS888S0100000_4(onError, (Function0<Unit>) 595), 72)));
    }
}
