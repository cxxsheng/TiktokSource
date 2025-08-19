package X;

import Y.AConsumerS117S0100000_30;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.broadcast.LiveMultiCameraRtcManager;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.padutils.PadOrientationHelperKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nqJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1454440nqJ {
    public final Fragment LIZ;
    public final C1454450nqK LIZIZ;
    public final C0BVO LIZJ;
    public final InterfaceC639450Ovs LIZLLL;
    public boolean LJ;

    public final void LIZ(String toast) {
        Long l;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        Intrinsics.checkNotNullParameter(toast, "toast");
        C1454450nqK c1454450nqK = this.LIZIZ;
        if (c1454450nqK != null && (mutableLiveData = c1454450nqK.b) != null && (value = mutableLiveData.getValue()) != null && value.booleanValue()) {
            return;
        }
        PadOrientationHelperKt.centerToast(toast);
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[2];
        C1454450nqK c1454450nqK2 = this.LIZIZ;
        if (c1454450nqK2 != null) {
            l = c1454450nqK2.a;
        } else {
            l = null;
        }
        pairArr[0] = TuplesKt.to("room_id", String.valueOf(l));
        pairArr[1] = TuplesKt.to("toast_content", toast);
        iLiveLoggerLIZLLL.sendLog("subdevice_toast_show", MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
    }

    public C1454440nqJ(Fragment fragment, C1454450nqK c1454450nqK, LiveMultiCameraRtcManager liveMultiCameraRtcManager, InterfaceC639450Ovs interfaceC639450Ovs) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
        this.LIZIZ = c1454450nqK;
        this.LIZJ = liveMultiCameraRtcManager;
        this.LIZLLL = interfaceC639450Ovs;
    }

    public final void LIZIZ(C0BVO c0bvo, String rtcExtraInfo, String rtcUid, Long l, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(rtcExtraInfo, "rtcExtraInfo");
        Intrinsics.checkNotNullParameter(rtcUid, "rtcUid");
        if (c0bvo != null) {
            c0bvo.LIZJ(dataCenter, rtcExtraInfo, rtcUid, l);
        }
        Disposable disposableSubscribe = C1631590sS2.LIZLLL(C06GQ.LIZ.getValue().LJFF(), TimeUnit.MILLISECONDS).startWith((Observable<Long>) 2L).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 125), 80), new AConsumerS117S0100000_30((Function1) AFLambdaS377S0000000_19.get$arr$(37), 80));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        RxExtKt.lifecycle(disposableSubscribe, this.LIZ);
    }
}
