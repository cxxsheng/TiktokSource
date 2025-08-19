package com.bytedance.android.live.profit.redpacket;

import X.C07VH;
import X.C17RK;
import X.C17SC;
import X.C17SJ;
import X.C17SK;
import X.C21248617yr;
import com.bytedance.revenue.platform.api.core.rx.BehaviorObservable;
import com.bytedance.revenue.platform.api.core.rx.BehaviorObservableImpl;
import io.reactivex.Single;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.ALambdaS31S0000100_32;
import kotlin.jvm.internal.ALambdaS56S0001000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class LuckyBoxClientService implements C17SC, C07VH {
    public final List<Function1<RedpacketClientIconModel, Unit>> a = new ArrayList();
    public RedpacketClientIconModel b;
    public final BehaviorSubject<C17SK> c;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C17SC
    public final BehaviorObservable<C17SK> observeLuckyBoxShortTouchTempState() {
        return new BehaviorObservableImpl(this.c);
    }

    public LuckyBoxClientService() {
        BehaviorSubject<C17SK> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(C21248617yr.LIZLLL(C17SK.class));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.c = behaviorSubjectCreateDefault;
    }

    @Override // X.C17SC
    public final void activateIconFirst() {
        AFLambdaS402S0000000_43 aFLambdaS402S0000000_43 = AFLambdaS402S0000000_43.get$arr$(43);
        RedpacketClientIconModel redpacketClientIconModel = this.b;
        if (redpacketClientIconModel != null) {
            aFLambdaS402S0000000_43.invoke(redpacketClientIconModel);
        } else {
            this.a.add(aFLambdaS402S0000000_43);
        }
    }

    @Override // X.C17SC
    public final void adjustToTempStateWidth() {
        AFLambdaS402S0000000_43 aFLambdaS402S0000000_43 = AFLambdaS402S0000000_43.get$arr$(44);
        RedpacketClientIconModel redpacketClientIconModel = this.b;
        if (redpacketClientIconModel != null) {
            aFLambdaS402S0000000_43.invoke(redpacketClientIconModel);
        } else {
            this.a.add(aFLambdaS402S0000000_43);
        }
    }

    @Override // X.C17SC
    public final void removeLuckyBoxShortTouchItem() {
        AFLambdaS402S0000000_43 aFLambdaS402S0000000_43 = AFLambdaS402S0000000_43.get$arr$(45);
        RedpacketClientIconModel redpacketClientIconModel = this.b;
        if (redpacketClientIconModel != null) {
            aFLambdaS402S0000000_43.invoke(redpacketClientIconModel);
        } else {
            this.a.add(aFLambdaS402S0000000_43);
        }
    }

    @Override // X.C17SC
    public final void showNormalState() {
        AFLambdaS402S0000000_43 aFLambdaS402S0000000_43 = AFLambdaS402S0000000_43.get$arr$(46);
        RedpacketClientIconModel redpacketClientIconModel = this.b;
        if (redpacketClientIconModel != null) {
            aFLambdaS402S0000000_43.invoke(redpacketClientIconModel);
        } else {
            this.a.add(aFLambdaS402S0000000_43);
        }
    }

    @Override // X.C17SC
    public final Single<C17SJ> getTempStateDuration(int i) {
        long jLJIIZILJ;
        C17SJ c17sj = (C17SJ) C21248617yr.LIZLLL(C17SJ.class);
        RedpacketClientIconModel redpacketClientIconModel = this.b;
        if (redpacketClientIconModel != null) {
            jLJIIZILJ = redpacketClientIconModel.LJIIZILJ(i);
        } else {
            jLJIIZILJ = 0;
        }
        c17sj.setDuration(jLJIIZILJ);
        Single<C17SJ> singleJust = Single.just(c17sj);
        Intrinsics.checkNotNullExpressionValue(singleJust, "just(...)");
        return singleJust;
    }

    @Override // X.C17SC
    public final void requestShowTempState(int i) {
        ALambdaS56S0001000_43 aLambdaS56S0001000_43 = new ALambdaS56S0001000_43(i, 0);
        RedpacketClientIconModel redpacketClientIconModel = this.b;
        if (redpacketClientIconModel != null) {
            aLambdaS56S0001000_43.invoke(redpacketClientIconModel);
        } else {
            this.a.add(aLambdaS56S0001000_43);
        }
    }

    @Override // X.C17SC
    public final void updateDiamondCountForTempState(long j) {
        ALambdaS31S0000100_32 aLambdaS31S0000100_32 = new ALambdaS31S0000100_32(j, 1);
        RedpacketClientIconModel redpacketClientIconModel = this.b;
        if (redpacketClientIconModel != null) {
            aLambdaS31S0000100_32.invoke(redpacketClientIconModel);
        } else {
            this.a.add(aLambdaS31S0000100_32);
        }
    }

    @Override // X.C17SC
    public final void createLuckyBoxShortTouchItem(final String luckyBoxShowTouchInitData, final boolean z, final String luckyBoxAniViewInitData) {
        Intrinsics.checkNotNullParameter(luckyBoxShowTouchInitData, "luckyBoxShowTouchInitData");
        Intrinsics.checkNotNullParameter(luckyBoxAniViewInitData, "luckyBoxAniViewInitData");
        Function1<RedpacketClientIconModel, Unit> function1 = new Function1<RedpacketClientIconModel, Unit>() { // from class: com.bytedance.android.live.profit.redpacket.LuckyBoxClientService$createLuckyBoxShortTouchItem$execute$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(RedpacketClientIconModel redpacketClientIconModel) {
                RedpacketClientIconModel iconModel = redpacketClientIconModel;
                Intrinsics.checkNotNullParameter(iconModel, "iconModel");
                iconModel.LJII(new C17RK(z, luckyBoxShowTouchInitData, luckyBoxAniViewInitData));
                return Unit.INSTANCE;
            }
        };
        RedpacketClientIconModel redpacketClientIconModel = this.b;
        if (redpacketClientIconModel != null) {
            function1.invoke(redpacketClientIconModel);
        } else {
            this.a.add(function1);
        }
    }
}
