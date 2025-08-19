package X;

import Y.AConsumerS128S0100000_41;
import android.text.TextUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.GeneralNoticeUpdateType;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS92S1000000_41;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1562, reason: invalid class name */
/* loaded from: classes37.dex */
public final class AnonymousClass1562 implements InterfaceC205121158a {
    public static final AnonymousClass1562 LIZ = new AnonymousClass1562();
    public static final C205087156s LIZIZ = new C205087156s();

    @Override // X.InterfaceC205121158a
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC205121158a
    public final void LJFF() {
        LIZIZ.getClass();
        C205087156s.LIZJ();
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, kotlin.Unit] */
    @Override // X.InterfaceC205121158a
    public final void LJII() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        Iterator it = C205078156j.LIZ().entrySet().iterator();
        while (it.hasNext()) {
            ((InterfaceC205077156i) ((Map.Entry) it.next()).getValue()).LLJZ();
        }
        Observable.create(new ObservableOnSubscribe() { // from class: X.1560
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<List<AnonymousClass1561>> observableEmitter) {
                Intrinsics.checkNotNullParameter(observableEmitter, "observableEmitter");
                ArrayList arrayList = new ArrayList();
                List<C20460314v0> listLIZJ = C20460614v3.LIZJ();
                if (listLIZJ != null) {
                    int size = listLIZJ.size();
                    for (int i = 0; i < size; i++) {
                        C20460314v0 c20460314v0 = listLIZJ.get(i);
                        C20460314v0 c20460314v02 = C20460314v0.LJIIIIZZ;
                        BaseNotice baseNoticeLIZ = C20461214v9.LIZ(c20460314v0);
                        if (baseNoticeLIZ != null) {
                            AnonymousClass1561 anonymousClass1561 = new AnonymousClass1561(0, null, "", null, null, "", GeneralNoticeUpdateType.UPDATE.getValue(), false, 0, 0, 0, 0, 0L, 0L, null, 0, null);
                            anonymousClass1561.LJIIZILJ(c20460314v0.LIZ);
                            anonymousClass1561.LJIJJ(c20460314v0.LJ);
                            if (!TextUtils.isEmpty(c20460314v0.LJFF)) {
                                anonymousClass1561.LJIJ((UrlModel) GsonUtil.fromJson(c20460314v0.LJFF, UrlModel.class));
                            }
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(baseNoticeLIZ);
                            anonymousClass1561.LJIJJLI(arrayList2);
                            arrayList.add(anonymousClass1561);
                        }
                    }
                }
                AnonymousClass1567.LIZ(null, arrayList);
                observableEmitter.onComplete();
            }
        }).subscribeOn(Schedulers.io()).subscribe();
    }

    @Override // X.InterfaceC205121158a
    public final void LJI(int i) {
        PlatformAbility.LIZIZ.getHostEnv().LJIIZILJ().getClass();
        if (!C1858640yMF.LJIILJJIL) {
            return;
        }
        C158S.b.fetchMultiNoticeForSource(C1740710vI2.LJIIIIZZ(), 1, i).subscribeOn(Schedulers.io()).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS92S1000000_41("2", 7), 46), new AConsumerS128S0100000_41((Function1) AFLambdaS377S0000000_19.get$arr$(405), 46), new Action() { // from class: X.1563
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        });
    }
}
