package X;

import Y.AConsumerS91S0100000_3;
import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.paidlive.IPaidLiveTraceMonitor;
import com.bytedance.android.livesdkapi.roomplayer.IPaidLiveRefreshStreamListener;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS109S0101000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07UJ, reason: invalid class name */
/* loaded from: classes34.dex */
public class C07UJ implements C07UV {
    public CompositeDisposable a;
    public Disposable b;
    public long d;
    public boolean f;
    public long g;
    public final List<IPaidLiveRefreshStreamListener> c = new ArrayList();
    public String e = "";

    @Override // X.C07UV
    public void A41(Room room) {
    }

    @Override // X.C07UV
    public void Kz0(Boolean bool, Long l) {
    }

    public String LIZIZ() {
        throw null;
    }

    public String LIZJ() {
        throw null;
    }

    public void LJIIIIZZ(int i, String str) {
    }

    public void LJIIIZ(PaidSceneEnum paidSceneEnum) {
        throw null;
    }

    @Override // X.C07UV
    public void YZ(String reportReason, boolean z) {
        Intrinsics.checkNotNullParameter(reportReason, "reportReason");
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C07UV
    public void release() {
        CompositeDisposable compositeDisposable = this.a;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.a = null;
        ((ArrayList) this.c).clear();
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.C07UV
    public final void kC0(PaidSceneEnum paidSceneEnum) {
        LJIIIZ(paidSceneEnum);
    }

    @Override // X.C07UV
    public final void iP0(IPaidLiveRefreshStreamListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((ArrayList) this.c).contains(listener)) {
            ((ArrayList) this.c).add(listener);
        }
    }

    public void LIZLLL(long j, long j2, String str) {
        LJII(2, j, j2, str);
    }

    public void LJFF(Room room, List<? extends VSCameraInfo> list, int i) {
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            IPaidLiveRefreshStreamListener iPaidLiveRefreshStreamListener = (IPaidLiveRefreshStreamListener) it.next();
            if (i != 1) {
                if (i == 2) {
                    iPaidLiveRefreshStreamListener.requestStream4TempWatch(room, list);
                }
            } else {
                iPaidLiveRefreshStreamListener.requestStream4BuyTicket(room, list);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("listener ");
            sb.append(iPaidLiveRefreshStreamListener);
            sb.append(" notify request new stream url in legacy");
            LIZ(null, StringBuilderCache.release(sb), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("refresh_scene", String.valueOf(i))));
        }
    }

    public final void LIZ(String str, String msg, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (str != null) {
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("room_id", String.valueOf(this.d)), TuplesKt.to("camera_id", this.e), TuplesKt.to("extra_message", msg), TuplesKt.to("stream_ability_hash", String.valueOf(hashCode())));
            if (map != null) {
                mapMutableMapOf.putAll(map);
            }
            IPaidLiveTraceMonitor.DefaultImpls.trace$default(C929640aBr.LIZIZ, str, null, mapMutableMapOf, LIZJ(), LIZIZ(), 2, null);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidLiveTraceMonitorPaidRefreshStreamAbility-PaidRefreshStreamAbility[");
        sb.append(hashCode());
        sb.append(']');
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("PaidLiveRefreshStreamAbility, roomId: ");
        sb2.append(this.d);
        sb2.append(", cameraId: ");
        sb2.append(this.e);
        sb2.append(", ");
        sb2.append(msg);
        ALogger.i(strRelease, StringBuilderCache.release(sb2));
    }

    @Override // X.C07UV
    public void vk0(final String str, final long j, final long j2, Long l) {
        Boolean boolValueOf;
        Disposable disposable;
        long j3;
        long jLongValue;
        if (j2 == 0 || ((disposable = this.b) != null && !disposable.isDisposed())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startRefreshStreamTimer fail, room id ");
            sb.append(j2);
            sb.append(", time disposable ");
            sb.append(this.b);
            sb.append(", is disposed ");
            Disposable disposable2 = this.b;
            if (disposable2 != null) {
                boolValueOf = Boolean.valueOf(disposable2.isDisposed());
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            LIZ(null, StringBuilderCache.release(sb), null);
            return;
        }
        Disposable disposable3 = this.b;
        if (disposable3 != null) {
            disposable3.dispose();
        }
        C1913007Un.LIZ.getValue().booleanValue();
        if (l != null && l.longValue() > 0) {
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 60;
            }
            j3 = jLongValue / 2;
        } else {
            j3 = 30;
        }
        this.b = Observable.interval(0L, j3, TimeUnit.SECONDS).repeat(Long.MAX_VALUE).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new Function1<Long, Unit>() { // from class: com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.common.AbsPaidRefreshStreamAbility$startRefreshStreamTimer$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Long l2) {
                this.this$0.LIZLLL(j, j2, str);
                return Unit.INSTANCE;
            }
        }, 595));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("start timer, interval ");
        sb2.append(j3);
        LIZ(IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_REFRESH_TIMER_START, StringBuilderCache.release(sb2), null);
    }

    public final void LJII(int i, long j, long j2, String str) {
        String str2;
        Observable<C941030aUE<C262810ABo>> observableLIZIZ;
        Observable<C941030aUE<C262810ABo>> observableSubscribeOn;
        Observable<C941030aUE<C262810ABo>> observableObserveOn;
        Disposable disposableSubscribe;
        this.d = j2;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        this.e = str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestFullRightStream: start request, room id ");
        sb.append(this.d);
        sb.append(", camera id ");
        sb.append(this.e);
        sb.append(", isPreview=");
        sb.append(this instanceof C07UU);
        LIZ(null, StringBuilderCache.release(sb), null);
        if (this.a == null) {
            this.a = new CompositeDisposable();
        }
        if (str != null && !TextUtils.isEmpty(str) && !TextUtils.equals(str, "0")) {
            LIZ(IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_REFRESH_STREAM_START, "start request multi camera info", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("paidlive_scene", "paid_camera"), TuplesKt.to("refresh_scene", String.valueOf(i))));
            InterfaceC1876007Gh interfaceC1876007Gh = (InterfaceC1876007Gh) VSScopeUtil.INSTANCE.provideService(InterfaceC1876007Gh.class);
            if (interfaceC1876007Gh != null && (observableLIZIZ = interfaceC1876007Gh.LIZIZ(j, j2)) != null && (observableSubscribeOn = observableLIZIZ.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS109S0101000_3(this, i, 6), 595), new AConsumerS91S0100000_3((Function1) new ALambdaS109S0101000_3(i, this, 7), 595))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.a);
                return;
            }
            return;
        }
        LIZ(IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_REFRESH_STREAM_START, "start request room stream url", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("paidlive_scene", "paid_room"), TuplesKt.to("refresh_scene", String.valueOf(i))));
        RxUtilKt.LIZIZ(((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).getRoomInfoByScene(j2, "paid_live_change_stream").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS109S0101000_3(this, i, 8), 595), new AConsumerS91S0100000_3((Function1) new ALambdaS109S0101000_3(i, this, 9), 595)), this.a);
    }
}
