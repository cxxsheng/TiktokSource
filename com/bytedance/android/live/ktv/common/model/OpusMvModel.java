package com.bytedance.android.live.ktv.common.model;

import X.AbstractC19783912Ly;
import X.C0PWQ;
import X.C12M5;
import X.C1637570sbg;
import X.C652010Pb2;
import X.C668970Q5s;
import X.C945080aal;
import X.InterfaceC650590PXa;
import Y.AConsumerS93S0100000_5;
import android.graphics.Bitmap;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.ktv.common.api.KtvMvApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.ktvapi.model.mv.GetMVListResponse;
import com.bytedance.android.livesdk.ktvapi.model.mv.GetOfficialMVListResponse;
import com.bytedance.android.livesdk.message.model.KtvMVInfo;
import com.bytedance.android.livesdk.message.model.KtvTypetv;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.ALambdaS36S0210000_5;
import kotlin.jvm.internal.ALambdaS478S0200000_5;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class OpusMvModel implements InterfaceC650590PXa {
    public final long LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public C0PWQ LIZLLL;
    public final CompositeDisposable LJ;
    public long LJFF;
    public boolean LJI;
    public final NextLiveData<List<KtvMVInfo>> LJII;
    public final NextLiveData<ArrayList<KtvMVInfo>> LJIIIIZZ;
    public final NextLiveData<KtvMVInfo> LJIIIZ;
    public Long LJIIJ;
    public Long LJIIJJI;
    public boolean LJIIL;
    public final int LJIILIIL;

    @Override // X.InterfaceC650590PXa
    public final NextLiveData<List<KtvMVInfo>> LIZ() {
        return this.LJII;
    }

    @Override // X.InterfaceC650590PXa
    public final long LIZIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC650590PXa
    public final NextLiveData<KtvMVInfo> LJII() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC650590PXa
    public final C0PWQ LJIIJ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC650590PXa
    public final NextLiveData<ArrayList<KtvMVInfo>> LJIIJJI() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC650590PXa
    public final String getSingerId() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC650590PXa
    public final void release() {
        C652010Pb2.LJFF("model release");
        CompositeDisposable compositeDisposable = this.LJ;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
    }

    @Override // X.InterfaceC650590PXa
    public final void LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playMv:");
        sb.append(this.LIZJ);
        sb.append("，needPlay");
        sb.append(this.LIZIZ);
        C652010Pb2.LJFF(StringBuilderCache.release(sb));
        Observable<AbstractC19783912Ly> observableStartPlayMv = ((KtvMvApi) LiveClient.get().getService(KtvMvApi.class)).startPlayMv(this.LIZ, this.LIZJ, KtExtFunsKt.parseLong(this.LIZIZ), this.LIZIZ);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.LJ.add(observableStartPlayMv.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) AFLambdaS357S0000000_5.get$arr$(5), 4), new AConsumerS93S0100000_5((Function1) AFLambdaS354S0000000_2.get$arr$(20), 4)));
    }

    @Override // X.InterfaceC650590PXa
    public final void LJFF(C0PWQ c0pwq) {
        Intrinsics.checkNotNullParameter(c0pwq, "<set-?>");
        this.LIZLLL = c0pwq;
    }

    @Override // X.InterfaceC650590PXa
    public final void LIZJ(KtvMVInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.LJIIIZ.postValue(info);
    }

    @Override // X.InterfaceC650590PXa
    public final void LJI(Function0<Unit> cb) {
        long jLongValue;
        boolean z;
        long jLongValue2;
        Intrinsics.checkNotNullParameter(cb, "cb");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l = this.LJIIJJI;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        boolean z2 = false;
        if (jCurrentTimeMillis - jLongValue > this.LJIILIIL) {
            z = true;
        } else {
            z = false;
        }
        Long l2 = this.LJIIJ;
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        } else {
            jLongValue2 = 0;
        }
        if (jCurrentTimeMillis - jLongValue2 > this.LJIILIIL) {
            z2 = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("opusMvExpired:");
        sb.append(z);
        sb.append("，officeMvExpired:");
        sb.append(z2);
        C652010Pb2.LJFF(StringBuilderCache.release(sb));
        if (z) {
            if (z2) {
                LJIIIZ(null, true);
                return;
            }
        } else if (z2) {
            LJ(null, true);
            NextLiveData<ArrayList<KtvMVInfo>> nextLiveData = this.LJIIIIZZ;
            nextLiveData.setValue(nextLiveData.getValue());
            return;
        } else if (!z) {
            cb.invoke();
            return;
        }
        this.LJFF = 0L;
        ArrayList<KtvMVInfo> value = this.LJIIIIZZ.getValue();
        if (value != null) {
            value.clear();
        }
        LJIIL(null, true);
        NextLiveData<List<KtvMVInfo>> nextLiveData2 = this.LJII;
        nextLiveData2.setValue(nextLiveData2.getValue());
    }

    @Override // X.InterfaceC650590PXa
    public final void LJ(Function1 function1, boolean z) {
        List<KtvMVInfo> value;
        C652010Pb2.LJFF("changeMv");
        ArrayList arrayList = new ArrayList();
        if (!z && (value = this.LJII.getValue()) != null) {
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                arrayList.add(((KtvMVInfo) it.next()).getVideoId());
            }
        }
        Observable<C12M5<GetOfficialMVListResponse>> observableChangeMv = ((KtvMvApi) LiveClient.get().getService(KtvMvApi.class)).changeMv(this.LIZ, arrayList);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.LJ.add(observableChangeMv.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS478S0200000_5(this, (OpusMvModel) function1, (Function1<? super GetOfficialMVListResponse, Unit>) 5), 4), new AConsumerS93S0100000_5((Function1) new ALambdaS886S0100000_2(function1, (Function1<? super Bitmap, Unit>) 41), 4)));
    }

    @Override // X.InterfaceC650590PXa
    public final void LJIIIZ(Function1 function1, boolean z) {
        if (this.LJIIL) {
            return;
        }
        if (z) {
            this.LJFF = 0L;
            ArrayList<KtvMVInfo> value = this.LJIIIIZZ.getValue();
            if (value != null) {
                value.clear();
            }
            List<KtvMVInfo> value2 = this.LJII.getValue();
            if (value2 != null) {
                value2.clear();
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("minCursor:");
        sb.append(0L);
        sb.append("，maxCursor：");
        sb.append(this.LJFF);
        ALogger.i("requestMvList", StringBuilderCache.release(sb));
        if (!this.LJI && !z) {
            return;
        }
        LJIIL(function1, false);
    }

    public final void LJIIL(Function1 function1, boolean z) {
        boolean zIsNeedProtectUnderage;
        IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
        if (iMiddleWareHostContext != null) {
            zIsNeedProtectUnderage = iMiddleWareHostContext.isNeedProtectUnderage();
        } else {
            zIsNeedProtectUnderage = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestRemoteMvList:");
        sb.append(this.LJFF);
        C652010Pb2.LJFF(StringBuilderCache.release(sb));
        this.LJIIL = true;
        Observable<C12M5<GetMVListResponse>> mVList = ((KtvMvApi) LiveClient.get().getService(KtvMvApi.class)).getMVList(this.LIZ, 0L, this.LJFF, 18, zIsNeedProtectUnderage, "ktv_mode");
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.LJ.add(mVList.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS36S0210000_5(this, (OpusMvModel) z, (boolean) function1, (Function1<? super GetMVListResponse, Unit>) 0), 4), new AConsumerS93S0100000_5((Function1) new ALambdaS478S0200000_5(this, (OpusMvModel) function1, (Function1<? super GetOfficialMVListResponse, Unit>) 6), 4)));
    }

    public OpusMvModel(long j, String singerId, long j2) {
        Intrinsics.checkNotNullParameter(singerId, "singerId");
        this.LIZ = j;
        this.LIZIZ = singerId;
        this.LIZJ = j2;
        this.LIZLLL = new C0PWQ(j2, singerId);
        this.LJ = new CompositeDisposable();
        this.LJI = true;
        this.LJII = new NextLiveData<>();
        this.LJIIIIZZ = new NextLiveData<>();
        this.LJIIIZ = new NextLiveData<>();
        this.LJIILIIL = ((Number) C668970Q5s.LLJILLL.getValue(null, C668970Q5s.LIZ[136])).intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("model init.");
        sb.append(singerId);
        sb.append("--");
        sb.append(j2);
        C652010Pb2.LJFF(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC650590PXa
    public final void LJIIIIZZ(final int i, final String videoId, boolean z) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("chooseMv:");
        sb.append(videoId);
        sb.append("，needPlay");
        sb.append(z);
        C652010Pb2.LJFF(StringBuilderCache.release(sb));
        Observable<AbstractC19783912Ly> observableChooseMv = ((KtvMvApi) LiveClient.get().getService(KtvMvApi.class)).chooseMv(this.LIZ, this.LIZJ, KtExtFunsKt.parseLong(this.LIZIZ), this.LIZIZ, videoId, i, z);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.LJ.add(observableChooseMv.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new Function1<AbstractC19783912Ly, Unit>() { // from class: com.bytedance.android.live.ktv.common.model.OpusMvModel$chooseMv$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC19783912Ly abstractC19783912Ly) {
                LiveData liveData;
                if (i == KtvTypetv.KTVMVType_OFFICIAl.ordinal()) {
                    liveData = this.LJII;
                } else {
                    liveData = this.LJIIIIZZ;
                }
                List list = (List) liveData.getValue();
                if (list != null) {
                    String str = videoId;
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Intrinsics.areEqual(((KtvMVInfo) next).getVideoId(), str)) {
                            if (next != null) {
                                this.LJIIIZ.postValue(next);
                            }
                        }
                    }
                }
                ALogger.i("OpusMvModel", "chooseMv success");
                return Unit.INSTANCE;
            }
        }, 4), new AConsumerS93S0100000_5((Function1) AFLambdaS354S0000000_2.get$arr$(19), 4)));
    }
}
