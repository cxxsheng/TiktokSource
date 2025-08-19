package Y;

import X.C1757940vjp;
import X.C17A1;
import X.C20868716eg;
import X.C210139175a;
import X.C21064317Ok;
import X.C21127217fH;
import X.C21127317fI;
import X.C21223317um;
import X.InterfaceC20896516jA;
import X.InterfaceC20996416zH;
import com.bytedance.android.live.revlink.impl.behavior.IvPkId;
import com.bytedance.android.live.revlink.impl.behavior.PkPanelType;
import com.bytedance.android.live.revlink.impl.behavior.ToolbarPkIdleHolder;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class AOSubscribeS781S0100000_43 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<C21127217fH> observableEmitter) {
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

    public AOSubscribeS781S0100000_43(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void subscribe$1(AOSubscribeS781S0100000_43 aOSubscribeS781S0100000_43, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C21127317fI c21127317fI = (C21127317fI) aOSubscribeS781S0100000_43.l0;
        emitter.onNext(c21127317fI.LJIIJ(c21127317fI.a, true));
    }

    public static final void subscribe$2(AOSubscribeS781S0100000_43 aOSubscribeS781S0100000_43, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        int i = 0;
        while (true) {
            Object objRemoveFirstOrNull = ((C21064317Ok) aOSubscribeS781S0100000_43.l0).LIZIZ.removeFirstOrNull();
            if (objRemoveFirstOrNull == null) {
                break;
            }
            emitter.onNext(objRemoveFirstOrNull);
            i++;
        }
        if (i > 0) {
            String str = ((C21064317Ok) aOSubscribeS781S0100000_43.l0).LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("consumed ");
            sb.append(i);
            sb.append(" cached items(s)");
            C21223317um.LIZ(str, StringBuilderCache.release(sb));
        }
        emitter.onComplete();
    }

    public static final void subscribe$3(AOSubscribeS781S0100000_43 aOSubscribeS781S0100000_43, ObservableEmitter emitter) {
        NextLiveData<String> nextLiveDataCt0;
        NextLiveData<Integer> nextLiveDataMV;
        ToolbarPkIdleHolder toolbarPkIdleHolder = (ToolbarPkIdleHolder) aOSubscribeS781S0100000_43.l0;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataMV = interfaceC20896516jALIZ.MV()) != null) {
            nextLiveDataMV.setValue(1);
        }
        InterfaceC20996416zH interfaceC20996416zHLIZ = C210139175a.LIZ();
        C17A1 c17a1 = toolbarPkIdleHolder.LIZ;
        PkPanelType pkPanelType = PkPanelType.Anchor;
        c17a1.getClass();
        interfaceC20996416zHLIZ.LJIIIIZZ(C17A1.LJ(pkPanelType));
        InterfaceC20896516jA interfaceC20896516jALIZ2 = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ2 != null && (nextLiveDataCt0 = interfaceC20896516jALIZ2.Ct0()) != null) {
            toolbarPkIdleHolder.LIZ.getClass();
            nextLiveDataCt0.setValue(C17A1.LJFF(pkPanelType));
        }
        toolbarPkIdleHolder.LIZLLL(pkPanelType, IvPkId.MAIN, false);
        Observable observableJust = Observable.just(1);
        C1757940vjp c1757940vjp = ToolbarPkIdleHolder.LJI;
        c1757940vjp.getClass();
        toolbarPkIdleHolder.LJ.add(observableJust.delay(ToolbarPkIdleHolder.LJII.getValue(c1757940vjp, C1757940vjp.LIZ[0]).longValue(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Object) new AObjectS331S0100000_42(emitter, 16), 118)));
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00cf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void subscribe$0(Y.AOSubscribeS781S0100000_43 r17, io.reactivex.ObservableEmitter r18) {
        /*
            Method dump skipped, instructions count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AOSubscribeS781S0100000_43.subscribe$0(Y.AOSubscribeS781S0100000_43, io.reactivex.ObservableEmitter):void");
    }
}
