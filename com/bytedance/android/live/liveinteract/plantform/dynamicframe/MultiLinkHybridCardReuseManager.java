package com.bytedance.android.live.liveinteract.plantform.dynamicframe;

import X.C0C6S;
import X.C0Q3H;
import X.C0Q3W;
import X.C0Q45;
import X.C0Q48;
import X.C0Q4A;
import X.C0Q4L;
import X.C0Q4N;
import X.C0QF4;
import X.C1486600ogB;
import X.C313670CBe;
import X.C666200Pxv;
import X.C668340Q3h;
import X.C668470Q3u;
import X.C668970Q5s;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702406ep;
import X.InterfaceC668390Q3m;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class MultiLinkHybridCardReuseManager {
    public static final MultiLinkHybridCardReuseManager LIZ = new MultiLinkHybridCardReuseManager();
    public static final int LIZIZ = C668970Q5s.LJJIL().LIZJ();
    public static final long LIZJ = C668970Q5s.LJJIL().LIZLLL();
    public static final C0QF4<InterfaceC668390Q3m> LIZLLL = new C0QF4<>(2);
    public static Disposable LJ;
    public static Disposable LJFF;

    public static C0Q4A LIZ(MultiLinkHybridCardReuseManager multiLinkHybridCardReuseManager, Context context) {
        Long lValueOf;
        IRoom value;
        multiLinkHybridCardReuseManager.getClass();
        boolean z = C668340Q3h.LIZ;
        String strLJI = C668340Q3h.LJI();
        String strLJFF = C668340Q3h.LJFF();
        InterfaceC1162204Zt<IRoom> room = C313670CBe.LJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            lValueOf = Long.valueOf(value.getRoomId());
        } else {
            lValueOf = null;
        }
        Uri uriLIZIZ = C0Q48.LIZIZ(strLJI, strLJFF, lValueOf, false, 0, false, 48);
        C0Q3W c0q3w = new C0Q3W(uriLIZIZ, true, null);
        C0Q4A c0q4a = new C0Q4A(((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).getHybridCard(context, uriLIZIZ, c0q3w));
        c0q3w.LIZLLL = c0q4a;
        return c0q4a;
    }

    public final void LIZJ(Context context, DataCenter dataCenter, boolean z) {
        Long lValueOf;
        final InterfaceC668390Q3m interfaceC668390Q3mLIZ;
        IRoom value;
        Intrinsics.checkNotNullParameter(context, "context");
        ALogger.i("MultiLinkHybridCardReuseManager", "开始预加载AnnieCard...");
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z2 = C668340Q3h.LIZ;
        String strLJI = C668340Q3h.LJI();
        String strLJFF = C668340Q3h.LJFF();
        InterfaceC1162204Zt<IRoom> room = C313670CBe.LJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            lValueOf = Long.valueOf(value.getRoomId());
        } else {
            lValueOf = null;
        }
        Uri uriLIZIZ = C0Q48.LIZIZ(strLJI, strLJFF, lValueOf, false, 0, z, 16);
        final C0Q3W c0q3w = new C0Q3W(uriLIZIZ, true, null);
        C0QF4<InterfaceC668390Q3m> c0qf4 = LIZLLL;
        if (c0qf4.LIZ() < LIZIZ) {
            if (C0Q3H.LIZ.getValue().booleanValue()) {
                interfaceC668390Q3mLIZ = C1486600ogB.LIZ(C668470Q3u.LIZ(context), uriLIZIZ, c0q3w, jCurrentTimeMillis, dataCenter);
            } else {
                interfaceC668390Q3mLIZ = LIZ(this, C668470Q3u.LIZ(context));
            }
            c0q3w.LIZLLL = interfaceC668390Q3mLIZ;
            if (!C0C6S.LIZ() && !z) {
                c0q3w.LJFF = System.currentTimeMillis();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(ThreadMethodProxy.currentThread().getName());
                sb.append(":load card 2 start");
                ALogger.i("MultiLinkDynamicWidget-Time", StringBuilderCache.release(sb));
                interfaceC668390Q3mLIZ.yp0(null, null);
            } else {
                Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0Q3j
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c0q3w.LJFF = System.currentTimeMillis();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(ThreadMethodProxy.currentThread().getName());
                        sb2.append(":load card start");
                        ALogger.i("MultiLinkDynamicWidget-Time", StringBuilderCache.release(sb2));
                        InterfaceC668390Q3m interfaceC668390Q3m = interfaceC668390Q3mLIZ;
                        if (interfaceC668390Q3m != null) {
                            interfaceC668390Q3m.yp0(null, null);
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(ThreadMethodProxy.currentThread().getName());
                        sb3.append(":load card end");
                        ALogger.i("MultiLinkDynamicWidget-Time", StringBuilderCache.release(sb3));
                    }
                });
            }
            c0qf4.release(interfaceC668390Q3mLIZ);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("预加载AnnieCard成功！mHybridCardPoolSize=");
            sb2.append(c0qf4.LIZ());
            ALogger.i("MultiLinkHybridCardReuseManager", StringBuilderCache.release(sb2));
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("已有AnnieCard缓存！无需再预加载，mHybridCardPoolSize=");
        sb3.append(c0qf4.LIZ());
        ALogger.i("MultiLinkHybridCardReuseManager", StringBuilderCache.release(sb3));
    }

    public static void LIZLLL(InterfaceC668390Q3m interfaceC668390Q3m, DataCenter dataCenter, MessageHub messageHub) {
        WRDSManager value;
        JsonObject jsonObject;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("开始回收AnnieCard...AnnieCard=");
        sb.append(interfaceC668390Q3m);
        ALogger.i("MultiLinkHybridCardReuseManager", StringBuilderCache.release(sb));
        if (C668970Q5s.LJJIL().LIZIZ()) {
            try {
                jsonObject = new JsonObject();
                jsonObject.addProperty("lifecycle", "reset");
                jsonObject.addProperty("source", "feed");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.dyn.MultiLinkHybridCardReuseManager", "sendResetEvent", "org/json/JSONException", ProfileManager.VERSION);
                ALogger.e("MultiLinkHybridCardReuseManager", "逻辑容器完全复用-" + e);
                if (interfaceC668390Q3m == null) {
                    return;
                }
            }
            if (interfaceC668390Q3m != null) {
                interfaceC668390Q3m.sendJsEvent("logicWidgetLifecycle", jsonObject);
                View hybridView = interfaceC668390Q3m.getHybridView();
                if (hybridView != null) {
                    InterfaceC1702406ep<WRDSManager> interfaceC1702406epGa = C313670CBe.LJ().Ga();
                    if (interfaceC1702406epGa != null) {
                        value = interfaceC1702406epGa.getValue();
                    } else {
                        value = null;
                    }
                    C0Q45.LIZJ(hybridView);
                    C666200Pxv.LJIIIZ(interfaceC668390Q3m);
                    C0Q4L.LIZLLL(hybridView, dataCenter, messageHub);
                    C0Q4L.LIZ(hybridView, value, messageHub);
                    C0QF4<InterfaceC668390Q3m> c0qf4 = LIZLLL;
                    if (!c0qf4.release(interfaceC668390Q3m)) {
                        interfaceC668390Q3m.FN();
                        interfaceC668390Q3m.release();
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("逻辑容器完全复用-回收AnnieCard...放入复用池！mHybridCardPool=");
                    sb2.append(c0qf4.LIZ());
                    ALogger.e("MultiLinkRenderWidgetReuseManager", StringBuilderCache.release(sb2));
                    ALogger.i("MultiLinkHybridCardReuseManager", "逻辑容器完全复用-回收AnnieCard成功！");
                    C0Q4N.c.clear();
                } else {
                    return;
                }
            } else {
                return;
            }
        } else {
            if (interfaceC668390Q3m != null) {
                interfaceC668390Q3m.release();
            }
            long j = LIZJ;
            Disposable disposable = LJFF;
            if (disposable != null) {
                disposable.dispose();
            }
            Observable<Long> observableTimer = Observable.timer(j, TimeUnit.SECONDS);
            Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
            LJFF = RxUtilKt.LJ(observableTimer).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(dataCenter, 257), 105));
        }
        ALogger.i("MultiLinkHybridCardReuseManager", "回收AnnieCard成功！");
        if (C668970Q5s.LJJIL().LJIIL()) {
            Disposable disposable2 = LJ;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            Observable<Long> observableTimer2 = Observable.timer(C668970Q5s.LJJIL().LJIILIIL(), TimeUnit.SECONDS);
            Intrinsics.checkNotNullExpressionValue(observableTimer2, "timer(...)");
            LJ = RxUtilKt.LJ(observableTimer2).subscribe(new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(68), 105));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC668390Q3m LIZIZ(android.content.Context r20, java.lang.Long r21, com.bytedance.ies.sdk.widgets.DataCenter r22) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.dynamicframe.MultiLinkHybridCardReuseManager.LIZIZ(android.content.Context, java.lang.Long, com.bytedance.ies.sdk.widgets.DataCenter):X.0Q3m");
    }
}
