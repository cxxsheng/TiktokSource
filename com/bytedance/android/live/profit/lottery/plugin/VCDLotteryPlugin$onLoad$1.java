package com.bytedance.android.live.profit.lottery.plugin;

import X.C21069917Qo;
import io.reactivex.Single;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final /* synthetic */ class VCDLotteryPlugin$onLoad$1 extends FunctionReferenceImpl implements Function1<Unit, Single<Boolean>> {
    public VCDLotteryPlugin$onLoad$1(Object obj) {
        super(1, obj, C21069917Qo.class, "interceptLotteryEntrance", "interceptLotteryEntrance(Lkotlin/Unit;)Lio/reactivex/Single;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Single<Boolean> invoke(Unit p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((C21069917Qo) this.receiver).LIZLLL();
    }
}
