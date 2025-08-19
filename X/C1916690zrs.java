package X;

import Y.AConsumerS285S0200000_37;
import Y.AFunctionS469S0100000_37;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.data.DitoPage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zrs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1916690zrs implements InterfaceC1908400zeV {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final InterfaceC1916730zrw LIZ;
    public final InterfaceC20812516Po LIZIZ;
    public final InterfaceC1916910zsE LIZJ;
    public final Function0<Map<String, String>> LIZLLL;
    public final C16MD LJ;
    public final Function1<DitoPage, Unit> LJFF;
    public final Function1<Throwable, Unit> LJI;
    public final C1916750zry LJII;

    @Override // X.InterfaceC1908400zeV
    public final Observable<C1914690zoe> LIZIZ(C1908380zeT requestData) {
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        C1916770zs0 c1916770zs0 = new C1916770zs0();
        Observable<C1916570zrg> observableLIZ = this.LIZ.LIZ(this.LIZJ, requestData, this.LIZLLL, c1916770zs0, this.LJII);
        Integer num = (Integer) HostServiceUtilsKt.LJIJJ().LIZJ("goods_detail_ditodata_thread", Integer.TYPE, 0);
        if (num == null || num.intValue() != 0) {
            observableLIZ = observableLIZ.observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableLIZ, "observable.observeOn(And…dSchedulers.mainThread())");
        }
        Observable<C1914690zoe> observableDoOnError = observableLIZ.doOnNext(new AConsumerS285S0200000_37(this, c1916770zs0, 4)).map(new AFunctionS469S0100000_37(this, 5)).doOnError(new AConsumerS285S0200000_37(this, c1916770zs0, 5));
        Intrinsics.checkNotNullExpressionValue(observableDoOnError, "override fun request(req…        )\n        }\n    }");
        return observableDoOnError;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1916690zrs(InterfaceC1916730zrw requestProvider, InterfaceC20812516Po trackManagerProvider, InterfaceC1916910zsE context, Function0<? extends Map<String, String>> defaultParamsBuilder, C16MD containerViewModel, Function1<? super DitoPage, Unit> sourceDitoPageGetCallback, Function1<? super Throwable, Unit> sourceDitoPageGetErrorCallback, C1916750zry c1916750zry) {
        Intrinsics.checkNotNullParameter(requestProvider, "requestProvider");
        Intrinsics.checkNotNullParameter(trackManagerProvider, "trackManagerProvider");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(defaultParamsBuilder, "defaultParamsBuilder");
        Intrinsics.checkNotNullParameter(containerViewModel, "containerViewModel");
        Intrinsics.checkNotNullParameter(sourceDitoPageGetCallback, "sourceDitoPageGetCallback");
        Intrinsics.checkNotNullParameter(sourceDitoPageGetErrorCallback, "sourceDitoPageGetErrorCallback");
        this.LIZ = requestProvider;
        this.LIZIZ = trackManagerProvider;
        this.LIZJ = context;
        this.LIZLLL = defaultParamsBuilder;
        this.LJ = containerViewModel;
        this.LJFF = sourceDitoPageGetCallback;
        this.LJI = sourceDitoPageGetErrorCallback;
        this.LJII = c1916750zry;
    }
}
