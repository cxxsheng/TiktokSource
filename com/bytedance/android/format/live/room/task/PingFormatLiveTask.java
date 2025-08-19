package com.bytedance.android.format.live.room.task;

import X.AbstractC2237801CbX;
import X.C1634230sWI;
import X.C1E0X;
import X.InterfaceC918970Zue;
import Y.AConsumerS136S0100000_49;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.format.live.FormatLiveEvent$FormatCommonEvent;
import com.bytedance.android.format.live.feedcard.utils.FormatLivePingBackgroundTimeoutManager;
import com.bytedance.android.format.live.room.task.PingFormatLiveTask;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class PingFormatLiveTask extends AbstractC2237801CbX {
    public final Context LIZIZ;
    public final FormatLiveRoom.RtcInfo LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public C1E0X LJFF;
    public Disposable LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public final FormatLivePingBackgroundTimeoutManager LJIIIZ;
    public final ActivityStack.OnAppBackGroundListener LJIIJ;

    @Override // X.AbstractC2237801CbX
    public final void LIZ(Map<String, ? extends Object> map) {
        Object obj;
        boolean zBooleanValue;
        long jLongValue;
        Long pingIntervalMs;
        Boolean bool;
        FragmentActivity fragmentActivity = null;
        if (map != null) {
            obj = map.get("cancel_ping");
        } else {
            obj = null;
        }
        if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Disposable disposable = this.LJI;
        if (disposable != null) {
            disposable.dispose();
        }
        if (zBooleanValue) {
            FormatUtil.LJIIZILJ("停止ping");
            return;
        }
        FormatUtil.LJIIZILJ("开始ping");
        FormatLiveRoom.RtcInfo rtcInfo = this.LIZJ;
        long j = 1000;
        if (rtcInfo != null && (pingIntervalMs = rtcInfo.getPingIntervalMs()) != null) {
            jLongValue = pingIntervalMs.longValue();
        } else {
            jLongValue = 1000;
        }
        if (jLongValue > 0) {
            j = jLongValue;
        }
        Observable<Long> observableObserveOn = Observable.interval(0L, j, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Context context = this.LIZIZ;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        }
        this.LJI = ((InterfaceC918970Zue) observableObserveOn.as(C1634230sWI.LJ(fragmentActivity))).LIZ(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 74), 30));
    }

    public PingFormatLiveTask(Context context, FormatLiveRoom.RtcInfo rtcInfo, String str, String roomType, C1E0X c1e0x) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomType, "roomType");
        this.LIZIZ = context;
        this.LIZJ = rtcInfo;
        this.LIZLLL = str;
        this.LJ = roomType;
        this.LJFF = c1e0x;
        this.LJIIIZ = new FormatLivePingBackgroundTimeoutManager();
        ActivityStack.OnAppBackGroundListener onAppBackGroundListener = new ActivityStack.OnAppBackGroundListener() { // from class: X.1E05
            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppBackground() {
                this.a.LJIIIZ.LIZIZ = false;
            }

            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppForeground() {
                String str2;
                String roomId;
                ALogger.d("PingFormatLiveTask", "onAppForeground");
                PingFormatLiveTask pingFormatLiveTask = this.a;
                pingFormatLiveTask.LJIIIZ.LIZIZ = true;
                if (pingFormatLiveTask.LJII) {
                    ALogger.i("PingFormatLiveTask", "checkLeaveRoom: post leave room event");
                    EventBusWrapper.post(new FormatLiveEvent$FormatCommonEvent(FormatLiveEvent$FormatCommonEvent.CODE.EXIT_BY_TIME_OUT));
                }
                PingFormatLiveTask pingFormatLiveTask2 = this.a;
                if (pingFormatLiveTask2.LJII) {
                    ALogger.i("PingFormatLiveTask", "checkDeleteCard: post delete card event");
                    HashMap map = new HashMap();
                    if (pingFormatLiveTask2.LJIIIIZZ) {
                        str2 = "0";
                    } else {
                        str2 = ProfileManager.VERSION;
                    }
                    map.put("is_feed", str2);
                    map.put("leave_room_time_threshold", String.valueOf(((Number) pingFormatLiveTask2.LJIIIZ.LIZ.getValue()).longValue()));
                    map.put("action", "delete_card");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("format_live_tech_rtc_background_timeout", map, "com.bytedance.android.format.live.room.task.PingFormatLiveTask", "com.bytedance.android.format.live.room.task.PingFormatLiveTask", "reportDeleteCard", "()V", "0");
                    FormatLiveRoom.RtcInfo rtcInfo2 = pingFormatLiveTask2.LIZJ;
                    String str3 = "";
                    if (rtcInfo2 == null || (roomId = rtcInfo2.getRoomId()) == null) {
                        roomId = "";
                    }
                    String str4 = pingFormatLiveTask2.LIZLLL;
                    if (str4 != null) {
                        str3 = str4;
                    }
                    EventBusWrapper.post(new C928470a9y(roomId, str3, "timeout"));
                }
            }
        };
        this.LJIIJ = onAppBackGroundListener;
        ActivityStack.addAppBackGroundListener(onAppBackGroundListener);
    }
}
