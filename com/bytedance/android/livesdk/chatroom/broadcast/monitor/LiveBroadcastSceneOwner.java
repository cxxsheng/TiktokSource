package com.bytedance.android.livesdk.chatroom.broadcast.monitor;

import X.C1454310nq6;
import X.HandlerC1438705dO;
import android.app.Application;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.broadcast.monitor.LiveBroadcastSceneOwner;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveBroadcastSceneOwner {
    public static final LiveBroadcastSceneOwner LJII = new LiveBroadcastSceneOwner();
    public HandlerC1438705dO LIZIZ;
    public boolean LIZJ;
    public volatile boolean LJ;
    public final PthreadHandlerThreadV2 LIZ = new PthreadHandlerThreadV2("LiveBroadcastSceneOwner");
    public final ConcurrentHashMap<String, Object> LIZLLL = new ConcurrentHashMap<>();
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 654));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 655));

    public final void LIZIZ(FragmentActivity fragmentActivity) {
        Application application;
        if (!new SSettingKey<Boolean>() { // from class: X.0Or9
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            return;
        }
        this.LIZLLL.clear();
        this.LJ = false;
        try {
            if (!this.LIZJ) {
                Context applicationContext = fragmentActivity.getApplicationContext();
                if ((applicationContext instanceof Application) && (application = (Application) applicationContext) != null) {
                    application.registerActivityLifecycleCallbacks((C1454310nq6) this.LJFF.getValue());
                }
                ThreadMethodProxy.start(this.LIZ);
                final Looper looper = this.LIZ.getLooper();
                TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.05dO
                    @Override // android.os.Handler
                    public final void handleMessage(Message message) {
                        try {
                            StackCarrier.replay(message);
                            LJI(message);
                        } finally {
                            StackCarrier.restore();
                        }
                    }

                    public final void LJI(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        LiveBroadcastSceneOwner liveBroadcastSceneOwner = this.r;
                        try {
                            if (msg.what == 1001 && !liveBroadcastSceneOwner.LJ) {
                                C2359291HGy.LIZLLL().sendLog("livesdk_anchor_stream_page_unexpect_exit", liveBroadcastSceneOwner.LIZ("background"), new Object[0]);
                            }
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.bro.mon.LiveBroadcastSceneOwner$init$1", "com_bytedance_android_livesdk_chatroom_broadcast_monitor_LiveBroadcastSceneOwner$init$1_fork_by_async_handleMessage", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                };
                QmiHandler.setName2(transmitHandler, "LiveBroadcastSceneOwner_init");
                this.LIZIZ = (HandlerC1438705dO) transmitHandler;
                this.LIZJ = true;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.bro.mon.liv347", "in", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.w("LiveBroadcastSceneOwner", th);
        }
        if (fragmentActivity instanceof AppCompatActivity) {
            fragmentActivity.getSupportFragmentManager().registerFragmentLifecycleCallbacks((FragmentManager.FragmentLifecycleCallbacks) this.LJI.getValue(), false);
        }
    }

    public final Map<String, String> LIZ(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object obj = this.LIZLLL.get("is_background");
        if (obj != null) {
            linkedHashMap.put("is_background", obj.toString());
        }
        Object obj2 = this.LIZLLL.get("pre_create");
        if (obj2 != null) {
            linkedHashMap.put("pre_create", obj2.toString());
        }
        Object obj3 = this.LIZLLL.get("top_activity");
        if (obj3 != null) {
            linkedHashMap.put("top_activity", obj3.toString());
        }
        Object obj4 = this.LIZLLL.get("room_id");
        if (obj4 != null) {
            linkedHashMap.put("room_id", obj4.toString());
        }
        Object obj5 = this.LIZLLL.get("anchor_id");
        if (obj5 != null) {
            linkedHashMap.put("anchor_id", obj5.toString());
        }
        Object obj6 = this.LIZLLL.get("live_mode");
        if (obj6 != null) {
            linkedHashMap.put("live_mode", obj6.toString());
        }
        Object obj7 = this.LIZLLL.get("last_fragment");
        if (obj7 != null) {
            linkedHashMap.put("last_fragment", obj7.toString());
        }
        linkedHashMap.put("cause", str);
        return linkedHashMap;
    }
}
