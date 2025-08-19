package com.bytedance.android.livesdk.dslservice;

import X.C06MW;
import X.C1614110rzq;
import X.C1626440sJj;
import X.C1637570sbg;
import X.C442650HHg;
import X.C945080aal;
import X.ComponentCallbacks2C793320UxT;
import X.InterfaceC1162204Zt;
import X.InterfaceC1603630riw;
import X.InterfaceC1626470sJm;
import X.InterfaceC1702406ep;
import X.InterfaceC918970Zue;
import Y.AConsumerS119S0100000_32;
import Y.AConsumerS137S0100000_50;
import android.content.Context;
import android.os.MessageQueue;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.dslservice.gecko.GeckoUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class TriangleServiceWidget extends LiveWidget {
    public C1626440sJj a;
    public String c;
    public final ArrayList<InterfaceC1626470sJm> b = new ArrayList<>();
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(137));

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void Ig() {
        Iterator<InterfaceC1626470sJm> it = this.b.iterator();
        while (it.hasNext()) {
            InterfaceC1626470sJm next = it.next();
            if (next.M3()) {
                Context context = this.context;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                next.preLoad(context);
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        ComponentCallbacks2C793320UxT componentCallbacks2C793320UxT = ComponentCallbacks2C793320UxT.a;
        ComponentCallbacks2C793320UxT.b = null;
        C442650HHg.LIZ().unregisterComponentCallbacks(componentCallbacks2C793320UxT);
        C1626440sJj c1626440sJj = this.a;
        if (c1626440sJj != null && c1626440sJj.LIZJ) {
            c1626440sJj.LIZJ = false;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().getQueue().removeIdleHandler((MessageQueue.IdleHandler) c1626440sJj.LJ.getValue());
        }
        GeckoUtils.LIZ.clear();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy room=");
        String str = this.c;
        if (str == null) {
            str = "";
        }
        sb.append(str);
        ALogger.i("TriangleManager", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [X.0sJl] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        IRoom value;
        InterfaceC1702406ep<C06MW> interfaceC1702406epL5;
        C06MW value2;
        super.onCreate();
        this.b.add(new InterfaceC1626470sJm() { // from class: X.0rzr
            @Override // X.InterfaceC1626470sJm
            public final boolean M3() {
                return C1673506aA.LJFF().LJIJJLI(ToolbarButton.COMMERCE);
            }

            @Override // X.InterfaceC1626470sJm
            public final void preLoad(Context context) {
                InterfaceC1702406ep<InterfaceC956410at2> interfaceC1702406epIa;
                InterfaceC956410at2 value3;
                Intrinsics.checkNotNullParameter(context, "context");
                InterfaceC1603630riw interfaceC1603630riwLIZ = C1614110rzq.LIZ(this.LIZ.dataCenter);
                if (interfaceC1603630riwLIZ != null && (interfaceC1702406epIa = interfaceC1603630riwLIZ.Ia()) != null && (value3 = interfaceC1702406epIa.getValue()) != null) {
                    value3.LJI(context);
                }
            }
        });
        Integer value3 = new SettingKey<Integer>() { // from class: X.04W3
        }.getValue();
        String idStr = null;
        if (value3 != null && value3.intValue() == 1) {
            C1626440sJj c1626440sJj = new C1626440sJj(new Runnable() { // from class: X.0sJl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.Ig();
                }
            });
            if (!c1626440sJj.LIZJ) {
                c1626440sJj.LIZJ = true;
                ALogger.i("IdleTaskHandler", "start");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().getQueue().removeIdleHandler((MessageQueue.IdleHandler) c1626440sJj.LJ.getValue());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().getQueue().addIdleHandler((MessageQueue.IdleHandler) c1626440sJj.LJ.getValue());
            } else {
                c1626440sJj = null;
            }
            this.a = c1626440sJj;
        } else {
            Observable<Long> observableTimer = Observable.timer(6L, TimeUnit.SECONDS);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            ((InterfaceC918970Zue) observableTimer.compose(new C945080aal()).as(autoDispose())).LIZ(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 251), 163));
        }
        ComponentCallbacks2C793320UxT componentCallbacks2C793320UxT = ComponentCallbacks2C793320UxT.a;
        ComponentCallbacks2C793320UxT.b = new AConsumerS137S0100000_50(this, 8);
        C442650HHg.LIZ().registerComponentCallbacks(componentCallbacks2C793320UxT);
        InterfaceC1603630riw interfaceC1603630riwLIZ = C1614110rzq.LIZ(this.dataCenter);
        if (interfaceC1603630riwLIZ != null && (interfaceC1702406epL5 = interfaceC1603630riwLIZ.l5()) != null && (value2 = interfaceC1702406epL5.getValue()) != null) {
            value2.LIZIZ();
        }
        InterfaceC1162204Zt<IRoom> room = ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomDataContext(this.dataCenter, 0L).getRoom();
        if (room != null && (value = room.getValue()) != null) {
            idStr = value.getIdStr();
        }
        this.c = idStr;
    }
}
