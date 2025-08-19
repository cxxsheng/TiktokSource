package com.bytedance.android.live.room.incentiveinfo.datamonitor;

import X.AbstractC1605180rlR;
import X.C079B;
import X.C1605120rlL;
import X.C1605160rlP;
import X.C1637570sbg;
import X.C945080aal;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import com.bytedance.android.live.base.model.message.IFreshmanSupportMessage;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.room.incentiveinfo.model.CarouselTabType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.data.IMessage;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class FreshmanSupportInfoDataChangeMonitor extends AbstractC1605180rlR {
    public final List<String> h;
    public Disposable i;
    public long j;
    public final C1605160rlP k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f6161m;
    public final Lazy n;

    @Override // X.AbstractC1605180rlR
    public final List<String> LIZLLL() {
        return this.h;
    }

    @Override // X.AbstractC1605180rlR
    public final void LJ(IMessage message) {
        Integer numValueOf;
        String strValueOf;
        Intrinsics.checkNotNullParameter(message, "message");
        if (message instanceof IFreshmanSupportMessage) {
            C1605160rlP c1605160rlP = this.k;
            c1605160rlP.LIZIZ = message;
            IFreshmanSupportMessage iFreshmanSupportMessage = (IFreshmanSupportMessage) message;
            c1605160rlP.LIZLLL = iFreshmanSupportMessage.getIcon();
            Disposable disposable = this.i;
            if (disposable != null) {
                disposable.dispose();
            }
            Long status = iFreshmanSupportMessage.getStatus();
            if (status != null && (numValueOf = Integer.valueOf((int) status.longValue())) != null) {
                if (numValueOf.intValue() == 1) {
                    if (!this.g) {
                        this.g = true;
                        this.j = System.currentTimeMillis();
                        LJFF((C1605120rlL) this.l.getValue());
                        return;
                    }
                    LJFF((C1605120rlL) this.n.getValue());
                    return;
                }
                if (numValueOf.intValue() != 2 || !this.g) {
                    return;
                }
                HashMap map = new HashMap();
                if (this.j > 0) {
                    strValueOf = String.valueOf(System.currentTimeMillis() - this.j);
                } else {
                    strValueOf = GeckoXAdapter.INVALID_BUCKET_ID;
                }
                map.put("duration", strValueOf);
                this.j = -1L;
                map.put("biz_type", "4");
                C079B.LIZ(this.a, "livesdk_new_anchor_support_plan_exit", iFreshmanSupportMessage.getExtra(), map);
                LJFF((C1605120rlL) this.l.getValue());
                Observable observableDelay = Observable.just("").delay(9500L, TimeUnit.MILLISECONDS);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                this.i = observableDelay.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 73), 63));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FreshmanSupportInfoDataChangeMonitor(Context context, IRoom iRoom, DataCenter dataCenter) {
        super(context, iRoom, dataCenter);
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.h = CollectionsKt__CollectionsJVMKt.listOf("WebcastFreshmanSupportMessage");
        this.j = -1L;
        this.k = new C1605160rlP(CarouselTabType.FRESHMAN_SUPPORT);
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 37));
        this.f6161m = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 38));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 39));
    }
}
