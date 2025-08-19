package X;

import Y.AConsumerS186S0000000_28;
import Y.AConsumerS2S0001100_28;
import Y.AConsumerS5S0100100_28;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.effect.api.LiveBroadcastEffectApi;
import com.bytedance.android.live.broadcast.utils.LiveBroadcastBaseClient;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;

/* renamed from: X.0jth, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1302780jth implements InterfaceC1433370nIK {
    public Disposable LIZ;
    public Disposable LIZIZ;
    public CompositeDisposable LIZJ = new CompositeDisposable();
    public String LIZLLL;
    public InterfaceC1447920nfn LJ;

    @Override // X.InterfaceC1433370nIK
    public final void onStart() {
        this.LIZJ = new CompositeDisposable();
    }

    @Override // X.InterfaceC1433370nIK
    public final void LIZ() {
        LJ(2, -1L, 3, null);
    }

    @Override // X.InterfaceC1433370nIK
    public final void onDestroy() {
        Disposable disposable = this.LIZ;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        Disposable disposable2 = this.LIZIZ;
        if (disposable2 != null && !disposable2.isDisposed()) {
            disposable2.dispose();
        }
        this.LIZJ.dispose();
    }

    public C1302780jth() {
        BroadcastService.Companion.getClass();
        C1454900nr3 c1454900nr3 = (C1454900nr3) BroadcastService.diComponent;
        c1454900nr3.getClass();
        this.LJ = c1454900nr3.LIZ.LJ.get();
    }

    @Override // X.InterfaceC1433370nIK
    public final void LIZLLL(long j) {
        LJ(1, j, 1, null);
    }

    @Override // X.InterfaceC1433370nIK
    public final void LIZIZ(long j, boolean z) {
        String str;
        if (z) {
            str = this.LIZLLL;
        } else {
            str = "";
        }
        LJFF(j, str, z);
    }

    @Override // X.InterfaceC1433370nIK
    public final void LIZJ(long j, Long l) {
        LJ(1, j, 2, l);
    }

    public final void LJFF(final long j, String str, final boolean z) {
        Lazy lazy = LiveBroadcastBaseClient.LIZ;
        this.LIZ = ((LiveBroadcastEffectApi) LiveBroadcastBaseClient.LIZ(LiveBroadcastEffectApi.class)).sendStickerStatus(j, str, z).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.0kgX
            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                T t2;
                C1302780jth c1302780jth = this.a;
                boolean z2 = z;
                long j2 = j;
                C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
                c1302780jth.getClass();
                if (c1430760nE7 != null && (t2 = c1430760nE7.data) != 0) {
                    if (!z2) {
                        C1333070kgY c1333070kgY = (C1333070kgY) t2;
                        c1302780jth.LIZLLL = c1333070kgY.LIZ();
                        int iMax = Math.max(c1333070kgY.LIZIZ(), 2);
                        Disposable disposable = c1302780jth.LIZIZ;
                        if (disposable != null && !disposable.isDisposed()) {
                            c1302780jth.LIZIZ.dispose();
                        }
                        Observable<Long> observableTimer = Observable.timer(iMax, TimeUnit.SECONDS);
                        C1637570sbg c1637570sbg = RxUtil.LIZ;
                        c1302780jth.LIZIZ = observableTimer.compose(new C945080aal()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS5S0100100_28(c1302780jth, j2, 0));
                        return;
                    }
                    Disposable disposable2 = c1302780jth.LIZIZ;
                    if (disposable2 == null || disposable2.isDisposed()) {
                        return;
                    }
                    disposable2.dispose();
                }
            }
        }, new AConsumerS186S0000000_28(0));
    }

    public final void LJ(final int i, final long j, int i2, Long l) {
        String json;
        if (this.LJ != null) {
            if (l != null) {
                HashMap map = new HashMap();
                map.put("property_duration", l);
                json = GsonProtectorUtils.toJson(GsonHelper.get(), map);
            } else {
                json = "";
            }
            this.LJ.reportRoomEvent(i, j, i2, json).subscribe(new AConsumerS2S0001100_28(i, j, 0), new AConsumerS2S0001100_28(i, j, 1), new Action() { // from class: X.0jsW
                @Override // io.reactivex.functions.Action
                public final void run() {
                    int i3 = i;
                    long j2 = j;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("reportEvent response onComplete, itemType: ");
                    sb.append(i3);
                    sb.append("stickerId: ");
                    sb.append(j2);
                    ALogger.e("StickerStatusReportUtil", StringBuilderCache.release(sb));
                }
            });
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportEvent: null common service, itemType: ");
        sb.append(i);
        sb.append("stickerId: ");
        sb.append(j);
        ALogger.e("StickerStatusReportUtil", StringBuilderCache.release(sb));
    }
}
