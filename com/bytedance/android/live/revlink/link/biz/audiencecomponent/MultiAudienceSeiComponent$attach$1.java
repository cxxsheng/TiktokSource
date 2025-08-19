package com.bytedance.android.live.revlink.link.biz.audiencecomponent;

import X.C1615780s2X;
import X.C20523015Cf;
import X.C20877916gA;
import X.C20900316jm;
import X.C20951916s6;
import X.C21223317um;
import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import Y.AObjectS103S0000000_6;
import Y.AObjectS204S0200000_43;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.revenue.common.player.vendor.link.RevSeiFrame;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiAudienceSeiComponent$attach$1 extends FunctionReferenceImpl implements Function1<RevSeiFrame, Unit> {
    public MultiAudienceSeiComponent$attach$1(Object obj) {
        super(1, obj, MultiAudienceSeiComponent.class, "onSeiFrameChange", "onSeiFrameChange(Lcom/bytedance/android/live/revenue/common/player/vendor/link/RevSeiFrame;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(RevSeiFrame revSeiFrame) {
        invoke2(revSeiFrame);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(RevSeiFrame revSeiFrame) {
        int iIntValue;
        MultiAudienceSeiComponent multiAudienceSeiComponent = (MultiAudienceSeiComponent) this.receiver;
        if (revSeiFrame == null) {
            multiAudienceSeiComponent.getClass();
            return;
        }
        multiAudienceSeiComponent.f.LIZIZ(revSeiFrame.LIZ, multiAudienceSeiComponent.i);
        if (revSeiFrame.LJI.getValue() != null) {
            C20900316jm.LJJJIL(multiAudienceSeiComponent).LJFF();
            C20900316jm.LJJJIL(multiAudienceSeiComponent).LJ();
        }
        if (C1615780s2X.LIZLLL.getMultiSeiOpt() && StringsKt__StringsKt.contains$default((CharSequence) revSeiFrame.LIZ, (CharSequence) "app_data", false, 2, (Object) null)) {
            Integer numLJIIL = revSeiFrame.LJIIL();
            if (numLJIIL == null || numLJIIL.intValue() != 6) {
                C20877916gA c20877916gALJJZZIII = C20900316jm.LJJZZIII(multiAudienceSeiComponent);
                Integer numLJIIL2 = revSeiFrame.LJIIL();
                if (numLJIIL2 != null) {
                    iIntValue = numLJIIL2.intValue();
                } else {
                    iIntValue = -1;
                }
                c20877916gALJJZZIII.LJIIL(7, iIntValue, multiAudienceSeiComponent.j, revSeiFrame.LIZ);
            }
            multiAudienceSeiComponent.g.LIZ(revSeiFrame.LIZ, revSeiFrame.LIZJ());
            multiAudienceSeiComponent.LIZ(revSeiFrame);
            multiAudienceSeiComponent.k = revSeiFrame;
            return;
        }
        multiAudienceSeiComponent.LIZ(revSeiFrame);
        multiAudienceSeiComponent.k = revSeiFrame;
        if (multiAudienceSeiComponent.i) {
            C20951916s6 c20951916s6 = C20951916s6.LIZ;
            c20951916s6.getClass();
            if (((Boolean) C20951916s6.LJIILIIL.getValue(c20951916s6, C20951916s6.LIZIZ[11])).booleanValue()) {
                String str = revSeiFrame.LIZ;
                if (str == null) {
                    str = "";
                }
                Observable observableJust = Observable.just(str);
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(t)");
                Observable map = observableJust.map(new AFunctionS475S0100000_43((Object) new AObjectS332S0100000_43(revSeiFrame, 239), 75));
                final AObjectS103S0000000_6 aObjectS103S0000000_6 = new AObjectS103S0000000_6(3);
                Observable observableFilter = map.filter(new Predicate() { // from class: X.0BCi
                    @Override // io.reactivex.functions.Predicate
                    public final boolean test(Object p0) {
                        Function1 function1 = aObjectS103S0000000_6;
                        Intrinsics.checkNotNullParameter(p0, "p0");
                        return ((Boolean) function1.invoke(p0)).booleanValue();
                    }
                });
                Scheduler schedulerIo = Schedulers.io();
                Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
                Observable observableSubscribeOn = observableFilter.subscribeOn(schedulerIo);
                Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                observableSubscribeOn.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(multiAudienceSeiComponent, revSeiFrame, 32), 474), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(multiAudienceSeiComponent, ReportExperiment.MASK_REPORT), 475));
                return;
            }
        }
        String str2 = revSeiFrame.LIZ;
        if (!StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "TTLiveSDK_Android", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "TTLiveSDK_IOS", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "TTLiveSDK_Windows", false, 2, (Object) null)) {
            return;
        }
        String strLIZ = C20523015Cf.LIZ(multiAudienceSeiComponent);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seiUpdated=");
        sb.append(multiAudienceSeiComponent.i);
        sb.append(" intercept sei unload, loadDuration=");
        sb.append(System.currentTimeMillis() - multiAudienceSeiComponent.j);
        sb.append("ms, ");
        sb.append(str2);
        C21223317um.LJ(strLIZ, StringBuilderCache.release(sb), null);
    }
}
