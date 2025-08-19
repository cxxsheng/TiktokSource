package com.bytedance.android.live.tetris;

import X.C1620930sAq;
import X.C1620940sAr;
import X.C1620950sAs;
import X.C1621110sB8;
import X.C1621160sBD;
import X.C2359291HGy;
import X.C274780Aj3;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.LiveExpPushHelper;
import com.bytedance.android.live.base.model.push.LiveCommonPushMessage;
import com.bytedance.android.live.base.model.push.LivePushInfo;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.room.api.base.alog.SimpleAlogArgsBuilder;
import com.bytedance.android.live.room.api.experience.log.ExpOptLog;
import com.bytedance.android.live.room.api.experience.perf.LivePerfBizLevel;
import com.bytedance.android.live.room.api.experience.perf.LivePerfBizType;
import com.bytedance.android.live.room.api.experience.utils.PlatformExpUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.utils.DeviceScoreHelper;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ExpPushServiceWidget extends RoomRecyclableWidget {
    public Disposable b;
    public boolean d;
    public boolean f;
    public Disposable g;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(49));
    public final CompositeDisposable c = new CompositeDisposable();
    public final long e = PlatformExpUtils.LIZJ().LJ();
    public final Function1<LivePushInfo.ReportAction, Unit> h = new ALambdaS916S0100000_32(this, BuildConfig.VERSION_CODE);
    public final Function1<LivePushInfo.ReportAction, Unit> i = new ALambdaS916S0100000_32(this, 118);

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final String getTag() {
        return (String) this.a.getValue();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        String string;
        Room room;
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.g;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.c.clear();
        Lazy lazy = LiveExpPushHelper.LIZ;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null || (room = DataCenterExtensionsKt.room(dataCenter)) == null || (string = Long.valueOf(room.getRoomId()).toString()) == null) {
            string = "";
        }
        LiveExpPushHelper.LIZLLL.put(string, Boolean.FALSE);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad(java.lang.Object[] r5) {
        /*
            r4 = this;
            com.bytedance.android.live.room.api.experience.log.ExpOptLog r0 = com.bytedance.android.live.room.api.experience.log.ExpOptLog.LIZ
            com.bytedance.android.live.room.api.base.alog.SimpleAlogArgsBuilder r1 = new com.bytedance.android.live.room.api.base.alog.SimpleAlogArgsBuilder
            r1.<init>()
            java.lang.String r0 = r4.getTag()
            r1.LIZLLL(r0)
            java.lang.String r0 = "监听体验性能处理push功能"
            r1.LIZJ(r0)
            X.07Qz r0 = r1.LIZIZ()
            com.bytedance.android.live.room.api.experience.log.ExpOptLog.LIZLLL(r0)
            java.lang.Class<com.bytedance.android.live.room.api.experience.service.ILiveExpOptService> r0 = com.bytedance.android.live.room.api.experience.service.ILiveExpOptService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService r0 = (com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService) r0
            X.0sB0 r0 = r0.dispatcher()
            if (r0 == 0) goto L5a
            X.0rnb r1 = r0.LIZ()
            if (r1 == 0) goto L5a
            java.lang.Object r0 = r1.LIZ()
            if (r0 == 0) goto L58
            r0 = 1
        L35:
            r4.d = r0
            io.reactivex.Observable r0 = r1.LIZIZ()
            if (r0 == 0) goto L5a
            io.reactivex.Observable r3 = com.bytedance.android.live.core.utils.rxutils.RxUtilKt.LJ(r0)
            if (r3 == 0) goto L5a
            kotlin.jvm.internal.ALambdaS916S0100000_32 r2 = new kotlin.jvm.internal.ALambdaS916S0100000_32
            r0 = 115(0x73, float:1.61E-43)
            r2.<init>(r4, r0)
            Y.AConsumerS119S0100000_32 r1 = new Y.AConsumerS119S0100000_32
            r0 = 96
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r0 = r3.subscribe(r1)
        L55:
            r4.b = r0
            return
        L58:
            r0 = 0
            goto L35
        L5a:
            r0 = 0
            goto L55
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.tetris.ExpPushServiceWidget.onLoad(java.lang.Object[]):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Kg(C1620930sAq c1620930sAq) {
        LivePerfBizLevel livePerfBizLevel;
        C1621110sB8 c1621110sB8;
        C1621110sB8 c1621110sB82;
        if (c1620930sAq != null && c1620930sAq.LIZ == LivePerfBizType.Degrade) {
            PropertyOwner propertyOwner = C1620950sAs.LJFF;
            if (((Boolean) propertyOwner.c).booleanValue() && ((Boolean) C1620950sAs.LJII.c).booleanValue()) {
                ExpOptLog expOptLog = ExpOptLog.LIZ;
                SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
                simpleAlogArgsBuilder.LIZLLL(getTag());
                simpleAlogArgsBuilder.LIZJ("不展示流畅看播push，普通和极致开关都打开了");
                ExpOptLog.LIZLLL(simpleAlogArgsBuilder.LIZIZ());
                return;
            }
            String str = "not_switch";
            if (PlatformExpUtils.LIZJ().LJII()) {
                ExpOptLog.LIZ.LIZ("流畅看播（理解性实验） push展示");
                IHostAction iHostAction = (IHostAction) ServiceManager.getService(IHostAction.class);
                if (iHostAction != null) {
                    LivePushInfo.Companion companion = LivePushInfo.Companion;
                    LiveCommonPushMessage liveCommonPushMessage = new LiveCommonPushMessage();
                    liveCommonPushMessage.setTitle("即将进入极致流畅模式");
                    liveCommonPushMessage.setContent("检测设备性能差，为你关闭高能耗功能");
                    liveCommonPushMessage.setButtonText("不切换");
                    liveCommonPushMessage.setScene("image_quality");
                    liveCommonPushMessage.setDuration(PlatformExpUtils.LIZLLL());
                    liveCommonPushMessage.setCountdown(new LiveCommonPushMessage.Countdown(5L));
                    LivePushInfo.Builder builder = companion.builder(liveCommonPushMessage);
                    builder.callback(new ALambdaS505S0200000_32(c1620930sAq, this, 29));
                    builder.report(this.h);
                    builder.appendLogArgs(TuplesKt.to("button_type", "not_switch"), TuplesKt.to("is_low_degrade", "2"), TuplesKt.to("degrade_level", String.valueOf(c1620930sAq.LIZIZ.getLevel())));
                    builder.getClass();
                    iHostAction.showLiveCommonInnerPush(builder.build());
                }
                LiveExpPushHelper.LIZIZ();
                return;
            }
            LivePerfBizLevel livePerfBizLevel2 = null;
            if (c1620930sAq != null) {
                livePerfBizLevel = c1620930sAq.LIZIZ;
            } else {
                livePerfBizLevel = null;
            }
            if (livePerfBizLevel == LivePerfBizLevel.P0) {
                if (((Boolean) propertyOwner.c).booleanValue()) {
                    ExpOptLog expOptLog2 = ExpOptLog.LIZ;
                    SimpleAlogArgsBuilder simpleAlogArgsBuilder2 = new SimpleAlogArgsBuilder();
                    simpleAlogArgsBuilder2.LIZLLL(getTag());
                    simpleAlogArgsBuilder2.LIZJ("不展示普通流畅看播push，因为普通流畅看播开关打开了");
                    ExpOptLog.LIZLLL(simpleAlogArgsBuilder2.LIZIZ());
                    return;
                }
                ExpOptLog.LIZ.LIZ("普通流畅看播push展示");
                IHostAction iHostAction2 = (IHostAction) ServiceManager.getService(IHostAction.class);
                if (iHostAction2 != null) {
                    LivePushInfo.Companion companion2 = LivePushInfo.Companion;
                    LiveCommonPushMessage liveCommonPushMessage2 = new LiveCommonPushMessage();
                    liveCommonPushMessage2.setTitle("即将进入流畅看播");
                    liveCommonPushMessage2.setContent("检测设备性能差，为你开启功耗优化");
                    liveCommonPushMessage2.setButtonText("不切换");
                    liveCommonPushMessage2.setScene("image_quality");
                    liveCommonPushMessage2.setDuration(PlatformExpUtils.LIZLLL());
                    liveCommonPushMessage2.setCountdown(new LiveCommonPushMessage.Countdown(5L));
                    LivePushInfo.Builder builder2 = companion2.builder(liveCommonPushMessage2);
                    builder2.callback(new ALambdaS505S0200000_32(this, c1620930sAq, 27));
                    builder2.report(this.h);
                    builder2.appendLogArgs(TuplesKt.to("button_type", "not_switch"), TuplesKt.to("is_low_degrade", "2"), TuplesKt.to("degrade_level", String.valueOf(c1620930sAq.LIZIZ.getLevel())));
                    builder2.getClass();
                    iHostAction2.showLiveCommonInnerPush(builder2.build());
                }
                LiveExpPushHelper.LIZIZ();
                return;
            }
            if (c1620930sAq != null) {
                livePerfBizLevel2 = c1620930sAq.LIZIZ;
            }
            if (livePerfBizLevel2 != LivePerfBizLevel.P1) {
                return;
            }
            if (((Boolean) C1620950sAs.LJII.c).booleanValue()) {
                ExpOptLog expOptLog3 = ExpOptLog.LIZ;
                SimpleAlogArgsBuilder simpleAlogArgsBuilder3 = new SimpleAlogArgsBuilder();
                simpleAlogArgsBuilder3.LIZLLL(getTag());
                simpleAlogArgsBuilder3.LIZJ("不展示极致流畅看播push，因为极致流畅看播开关打开了");
                ExpOptLog.LIZLLL(simpleAlogArgsBuilder3.LIZIZ());
                return;
            }
            ExpOptLog.LIZ.LIZ("极致流畅看播push展示");
            IHostAction iHostAction3 = (IHostAction) ServiceManager.getService(IHostAction.class);
            if (iHostAction3 != null) {
                LivePushInfo.Companion companion3 = LivePushInfo.Companion;
                LiveCommonPushMessage liveCommonPushMessage3 = new LiveCommonPushMessage();
                liveCommonPushMessage3.setTitle("即将进入极致流畅看播");
                if (!PlatformExpUtils.LIZLLL) {
                    liveCommonPushMessage3.setContent("当前耗能较高，为你关闭特效动画");
                    if (c1620930sAq != null && (c1621110sB82 = c1620930sAq.LIZLLL) != null && (c1621110sB82.LIZ instanceof C1621160sBD)) {
                        liveCommonPushMessage3.setContent("当前电量较低，为你关闭特效动画");
                    }
                    liveCommonPushMessage3.setButtonText("不切换");
                    liveCommonPushMessage3.setScene("image_quality");
                    liveCommonPushMessage3.setDuration(PlatformExpUtils.LIZLLL());
                    liveCommonPushMessage3.setCountdown(new LiveCommonPushMessage.Countdown(5L));
                } else {
                    liveCommonPushMessage3.setTitle("建议开启极致流畅模式");
                    liveCommonPushMessage3.setContent("当前耗能较高，建议关闭特效动画");
                    if (c1620930sAq != null && (c1621110sB8 = c1620930sAq.LIZLLL) != null && (c1621110sB8.LIZ instanceof C1621160sBD)) {
                        liveCommonPushMessage3.setContent("当前电量较低，建议关闭特效动画");
                    }
                    liveCommonPushMessage3.setButtonText("去开启");
                }
                LivePushInfo.Builder builder3 = companion3.builder(liveCommonPushMessage3);
                builder3.callback(new ALambdaS505S0200000_32(this, c1620930sAq, 26));
                builder3.report(this.h);
                Pair<String, ? extends Object>[] pairArr = new Pair[3];
                if (PlatformExpUtils.LIZLLL) {
                    str = "go_and_open";
                }
                pairArr[0] = TuplesKt.to("button_type", str);
                pairArr[1] = TuplesKt.to("is_low_degrade", "2");
                pairArr[2] = TuplesKt.to("degrade_level", String.valueOf(c1620930sAq.LIZIZ.getLevel()));
                builder3.appendLogArgs(pairArr);
                builder3.getClass();
                iHostAction3.showLiveCommonInnerPush(builder3.build());
            }
            LiveExpPushHelper.LIZIZ();
        }
    }

    public static void Ig(final LiveCommonPushMessage pushMessage, final String actType, final Map logExtra) {
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
        Intrinsics.checkNotNullParameter(actType, "actType");
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        Single.create(new SingleOnSubscribe() { // from class: X.0sBp
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Unit> it) {
                String str;
                Intrinsics.checkNotNullParameter(it, "it");
                HashMap map = new HashMap();
                map.put("action_type", actType);
                map.put(MiPushMessage.KEY_CONTENT, String.valueOf(pushMessage.getContent()));
                int audienceDeviceLevel = DeviceScoreHelper.getAudienceDeviceLevel();
                Integer num = DeviceScoreHelper.LIZLLL;
                if (num != null && audienceDeviceLevel == num.intValue()) {
                    str = "low_level";
                } else {
                    str = "non_low_level";
                }
                map.put("machine_level", str);
                map.putAll(logExtra);
                C1620940sAr.LIZJ(actType, map);
                C2359291HGy.LIZLLL().sendLog("livesdk_live_common_inner_push", map, C274780Aj3.class, Room.class);
            }
        }).subscribeOn(Schedulers.io()).subscribe();
    }

    public static void Jg(LiveCommonPushMessage pushMessage, String actType, Map logExtra) {
        String str;
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
        Intrinsics.checkNotNullParameter(actType, "actType");
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        HashMap map = new HashMap();
        String str2 = pushMessage.l;
        if (str2 == null) {
            str2 = "";
        }
        map.put("business_scene", str2);
        map.put("action_type", actType);
        int audienceDeviceLevel = DeviceScoreHelper.getAudienceDeviceLevel();
        Integer num = DeviceScoreHelper.LIZLLL;
        if (num != null && audienceDeviceLevel == num.intValue()) {
            str = "low_level";
        } else {
            str = "non_low_level";
        }
        map.put("machine_level", str);
        map.put(MiPushMessage.KEY_CONTENT, String.valueOf(pushMessage.getContent()));
        map.putAll(logExtra);
        C1620940sAr.LIZJ(actType, map);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_common_inner_push", map, C274780Aj3.class, Room.class);
    }
}
