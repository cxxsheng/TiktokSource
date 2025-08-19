package com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.observer;

import X.AbstractC1452790nne;
import X.C1452940nnt;
import X.C1456520ntf;
import X.C1456530ntg;
import X.C1457080nuZ;
import X.C1621630sBy;
import X.C775890UOy;
import X.InterfaceC1162304Zu;
import X.InterfaceC1452000nmN;
import X.InterfaceC1616790s4A;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.log.FloatWindowDebugLog;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageSource;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.event.BroadcastPauseEvent;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class DataCenterObserver extends AbstractC1452790nne {
    public final DataCenter b;
    public final C1457080nuZ c;
    public final InterfaceC1452000nmN d;

    @Override // X.AbstractC1452790nne
    public final void LIZ() {
        this.b.removeObserver(this);
        this.a.clear();
    }

    @Override // X.AbstractC1452790nne
    public final void LIZJ() {
        BroadcastPauseEvent broadcastPauseEvent = new BroadcastPauseEvent();
        broadcastPauseEvent.LIZ = 3;
        this.c.gl1().setValue(this.b.get("data_broadcast_pause_state", (String) broadcastPauseEvent));
        this.b.observeForever("data_broadcast_pause_state", this);
        this.c.fl1().setValue(this.b.get("data_link_state", (String) 0));
        this.b.observeForever("data_link_state", this);
        RxUtilKt.LIZIZ(this.c.bl1().onEvent().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 28), 30)), this.a);
        this.b.observeForever("cmd_broadcast_game_live_intercept_state", this);
        C1457080nuZ c1457080nuZ = this.c;
        RxUtilKt.LIZIZ(((InterfaceC1616790s4A) c1457080nuZ.y.LIZ(c1457080nuZ, C1457080nuZ.E[23])).onEvent().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 29), 30)), this.a);
    }

    @Override // X.AbstractC1452790nne, androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
        onChanged((KVData) obj);
    }

    @Override // X.AbstractC1452790nne
    /* renamed from: LIZIZ */
    public final void onChanged(KVData kVData) {
        Integer numValueOf;
        if (kVData != null) {
            if (Intrinsics.areEqual(kVData.getKey(), "data_broadcast_pause_state")) {
                BroadcastPauseEvent broadcastPauseEvent = (BroadcastPauseEvent) kVData.getData();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onChanged ");
                sb.append(kVData.getKey());
                sb.append(' ');
                if (broadcastPauseEvent != null) {
                    numValueOf = Integer.valueOf(broadcastPauseEvent.LIZ);
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                FloatWindowDebugLog.LIZIZ("DataCenterObserver", StringBuilderCache.release(sb));
                if (broadcastPauseEvent != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("let ");
                    sb2.append(kVData.getKey());
                    sb2.append(' ');
                    sb2.append(Integer.valueOf(broadcastPauseEvent.LIZ));
                    FloatWindowDebugLog.LIZIZ("DataCenterObserver", StringBuilderCache.release(sb2));
                    this.c.gl1().setValue(broadcastPauseEvent);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onLiveStateEvent:");
                    sb3.append(broadcastPauseEvent.LIZ);
                    FloatWindowDebugLog.LIZIZ("DataCenterObserver", StringBuilderCache.release(sb3));
                    if (broadcastPauseEvent.LIZ == 1 && broadcastPauseEvent.getSource() != 2) {
                        FloatWindowDebugLog.LIZIZ("onLiveStatePause", "");
                        C1452940nnt.LIZJ(new C1456530ntg(MessageSource.PAUSE_LIVE, "直播已暂停，观众无法看到你的画面", 3, AFLambdaS328S0000000_30.get$arr$(100)));
                    } else {
                        int i = broadcastPauseEvent.LIZ;
                        if (i == 3) {
                            FloatWindowDebugLog.LIZIZ("onLiveStateResume", "");
                            C1452940nnt.LIZIZ(MessageSource.PAUSE_LIVE);
                            C1452940nnt.LIZIZ(MessageSource.PAUSE_LIVE_ERROR);
                        } else if (i == 2 && broadcastPauseEvent.LIZLLL == 30) {
                            FloatWindowDebugLog.LIZIZ("onLiveCountDown", "");
                            C1452940nnt.LIZIZ(MessageSource.PAUSE_LIVE);
                            MessageSource messageSource = MessageSource.PAUSE_LIVE_ERROR;
                            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a9a8);
                            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f1197a8);
                            Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                            C1452940nnt.LIZJ(new C1456520ntf(messageSource, strLJJIII, strLJJIII2, new C775890UOy(2, 30000L), AFLambdaS328S0000000_30.get$arr$(99)));
                        }
                    }
                }
            }
            if (Intrinsics.areEqual(kVData.getKey(), "data_link_state")) {
                Integer num = (Integer) kVData.getData();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("onChanged ");
                sb4.append(kVData.getKey());
                sb4.append(' ');
                sb4.append(num);
                FloatWindowDebugLog.LIZIZ("DataCenterObserver", StringBuilderCache.release(sb4));
                if (num != null) {
                    num.intValue();
                    this.c.fl1().setValue(num);
                }
            }
            if (Intrinsics.areEqual(kVData.getKey(), "cmd_broadcast_game_live_intercept_state")) {
                Integer num2 = (Integer) kVData.getData();
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("onChanged ");
                sb5.append(kVData.getKey());
                sb5.append(' ');
                sb5.append(num2);
                FloatWindowDebugLog.LIZIZ("DataCenterObserver", StringBuilderCache.release(sb5));
                if (num2 != null) {
                    num2.intValue();
                    C1457080nuZ c1457080nuZ = this.c;
                    ((InterfaceC1162304Zu) c1457080nuZ.x.LIZ(c1457080nuZ, C1457080nuZ.E[22])).setValue(num2);
                }
            }
        }
    }

    public DataCenterObserver(DataCenter dataCenter, C1457080nuZ dataContext, InterfaceC1452000nmN fragment) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.b = dataCenter;
        this.c = dataContext;
        this.d = fragment;
    }
}
