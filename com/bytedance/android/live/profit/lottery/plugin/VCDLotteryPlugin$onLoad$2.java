package com.bytedance.android.live.profit.lottery.plugin;

import X.C21069917Qo;
import io.reactivex.Single;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes32.dex */
public final /* synthetic */ class VCDLotteryPlugin$onLoad$2 extends FunctionReferenceImpl implements Function1<Integer, Single<Boolean>> {
    public VCDLotteryPlugin$onLoad$2(Object obj) {
        super(1, obj, C21069917Qo.class, "interceptLotteryEntranceIconClick", "interceptLotteryEntranceIconClick(I)Lio/reactivex/Single;", 0);
    }

    public final Single<Boolean> invoke(int i) {
        C21069917Qo c21069917Qo = (C21069917Qo) this.receiver;
        c21069917Qo.getClass();
        return c21069917Qo.LIZLLL();
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Single<Boolean> invoke(Integer num) {
        return invoke(num.intValue());
    }
}
