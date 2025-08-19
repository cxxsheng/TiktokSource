package X;

import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.messagewindow.framework.trigger.CycleDisplayTrigger;
import com.bytedance.android.live.room.api.messagewindow.trigger.TriggerId;
import com.bytedance.android.livesdk.utils.ntp.LiveNtpUtil;
import com.bytedance.android.livesdkapi.depend.model.live.IOfficialChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sJE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1626130sJE {
    @JvmStatic
    public static final AbstractC1626100sJB LIZ(final DataCenter dataCenter, int i, final Long l, final int i2) {
        if (i == TriggerId.ENTER_ROOM_TIME_LIMIT.getValue()) {
            return new AbstractC1626100sJB(dataCenter, l, i2) { // from class: X.0sJG
                public final TriggerId LJI = TriggerId.ENTER_ROOM_TIME_LIMIT;

                @Override // X.InterfaceC1626220sJN
                public final TriggerId LIZ() {
                    return this.LJI;
                }

                @Override // X.AbstractC1626100sJB, X.InterfaceC1626220sJN
                public final void startObserve() {
                    Long l2;
                    long jLongValue;
                    super.startObserve();
                    DataCenter dataCenter2 = this.LIZ;
                    if (dataCenter2 != null && (l2 = (Long) dataCenter2.get("live_enter_room_complete_time")) != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis() - l2.longValue();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("start time count down wait");
                        sb.append(jCurrentTimeMillis);
                        ALogger.d("EnterRoomTimeLimitTrigger", StringBuilderCache.release(sb));
                        Long l3 = this.LIZIZ;
                        long jLongValue2 = 0;
                        if (l3 != null) {
                            jLongValue = l3.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        if (jCurrentTimeMillis < jLongValue) {
                            Observable observableJust = Observable.just(1);
                            Long l4 = this.LIZIZ;
                            if (l4 != null) {
                                jLongValue2 = l4.longValue() - jCurrentTimeMillis;
                            }
                            Observable observableDelay = observableJust.delay(jLongValue2, TimeUnit.MILLISECONDS);
                            C1637570sbg c1637570sbg = RxUtil.LIZ;
                            Disposable disposableSubscribe = observableDelay.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 54), 42));
                            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                            this.LJ.add(disposableSubscribe);
                            return;
                        }
                        LIZJ(this.LIZJ);
                    }
                }
            };
        }
        if (i == TriggerId.EXIT_MIC_TIME_LIMIT.getValue()) {
            return new AbstractC1626100sJB(dataCenter, l, i2) { // from class: X.0sJF
                @Override // X.InterfaceC1626220sJN
                public final TriggerId LIZ() {
                    return TriggerId.EXIT_MIC_TIME_LIMIT;
                }

                @Override // X.AbstractC1626100sJB, X.InterfaceC1626220sJN
                public final void startObserve() {
                    IOfficialChannelInfo officialChannelInfo;
                    long jLongValue;
                    DataCenter dataCenter2 = this.LIZ;
                    IRoom iRoom = null;
                    if (dataCenter2 != null) {
                        iRoom = (IRoom) dataCenter2.get("data_room", (String) null);
                    }
                    super.startObserve();
                    if (iRoom != null && (officialChannelInfo = iRoom.getOfficialChannelInfo()) != null) {
                        long endTimeStamp = officialChannelInfo.getEndTimeStamp();
                        long jCurrentTimeMillis = LiveNtpUtil.currentTimeMillis();
                        Long l2 = this.LIZIZ;
                        if (l2 != null) {
                            jLongValue = l2.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        long j = endTimeStamp - ((jCurrentTimeMillis + jLongValue) / 1000);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("start time count down wait");
                        sb.append(j);
                        ALogger.d("ExitMicTimeLimitTrigger", StringBuilderCache.release(sb));
                        if (j > 0) {
                            Observable observableDelay = Observable.just(1).delay(j, TimeUnit.SECONDS);
                            C1637570sbg c1637570sbg = RxUtil.LIZ;
                            Disposable disposableSubscribe = observableDelay.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 55), 43));
                            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                            this.LJ.add(disposableSubscribe);
                            return;
                        }
                        LIZJ(this.LIZJ);
                    }
                }
            };
        }
        if (i == TriggerId.NO_LIMIT_TRIGGER.getValue()) {
            return new AbstractC1626100sJB(dataCenter, l, i2) { // from class: X.0sJI
                @Override // X.InterfaceC1626220sJN
                public final TriggerId LIZ() {
                    return TriggerId.NO_LIMIT_TRIGGER;
                }
            };
        }
        if (i == TriggerId.CYCLE_DISPLAY_WITH_LIMITED_TIMES_TRIGGER.getValue()) {
            return new CycleDisplayTrigger(dataCenter, l, i2);
        }
        return null;
    }
}
