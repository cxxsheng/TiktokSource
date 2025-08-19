package com.bytedance.android.live.liveinteract.plantform.dynamicframe;

import X.C0C6S;
import X.C0Q3H;
import X.C0Q3Y;
import X.C0Q45;
import X.C0Q48;
import X.C0Q4A;
import X.C0Q4L;
import X.C0Q4N;
import X.C0QF4;
import X.C1486600ogB;
import X.C307660Buz;
import X.C313670CBe;
import X.C666200Pxv;
import X.C668340Q3h;
import X.C668470Q3u;
import X.C668490Q3w;
import X.C668520Q3z;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702406ep;
import X.InterfaceC668390Q3m;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class MultiLinkRenderWidgetReuseManager {
    public static final MultiLinkRenderWidgetReuseManager LIZ = new MultiLinkRenderWidgetReuseManager();
    public static final long LIZIZ;
    public static final int LIZJ;
    public static InterfaceC668390Q3m LIZLLL;
    public static final C0QF4<InterfaceC668390Q3m> LJ;
    public static Disposable LJFF;
    public static Disposable LJI;

    public static boolean LIZLLL() {
        if (C668490Q3w.LIZ.getValue().LJII() == 1) {
            return true;
        }
        return false;
    }

    static {
        C668490Q3w c668490Q3w = C668490Q3w.LIZ;
        LIZIZ = c668490Q3w.getValue().LJIIIIZZ();
        LIZJ = c668490Q3w.getValue().LJFF();
        LJ = new C0QF4<>(c668490Q3w.getValue().LJII());
    }

    public static boolean LIZJ() {
        boolean z;
        boolean z2;
        if (LIZLLL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("有无AnnieCard缓存？ ");
            if (LIZLLL != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            sb.append(z2);
            ALogger.i("MultiLinkRenderWidgetReuseManager", StringBuilderCache.release(sb));
            if (LIZLLL == null) {
                return false;
            }
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("有无AnnieCard复用池缓存？ ");
        C0QF4<InterfaceC668390Q3m> c0qf4 = LJ;
        if (c0qf4.LIZIZ.size() == 0) {
            z = true;
        } else {
            z = false;
        }
        sb2.append(!z);
        sb2.append(" mHybridCardPool=");
        sb2.append(c0qf4.LIZ());
        ALogger.i("MultiLinkRenderWidgetReuseManager", StringBuilderCache.release(sb2));
        if (c0qf4.LIZ() < LIZJ) {
            return false;
        }
        return true;
    }

    public static void LJ(final InterfaceC668390Q3m interfaceC668390Q3m) {
        if (C0C6S.LIZ()) {
            Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0Q3n
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(ThreadMethodProxy.currentThread().getName());
                    sb.append(":load card start");
                    ALogger.i("MultiLinkDynamicWidget-Time", StringBuilderCache.release(sb));
                    InterfaceC668390Q3m interfaceC668390Q3m2 = interfaceC668390Q3m;
                    if (interfaceC668390Q3m2 != null) {
                        interfaceC668390Q3m2.yp0(null, null);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(ThreadMethodProxy.currentThread().getName());
                    sb2.append(":load card end");
                    ALogger.i("MultiLinkDynamicWidget-Time", StringBuilderCache.release(sb2));
                }
            });
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ThreadMethodProxy.currentThread().getName());
        sb.append(":load card 2 start");
        ALogger.i("MultiLinkDynamicWidget-Time", StringBuilderCache.release(sb));
        interfaceC668390Q3m.yp0(null, null);
    }

    public static C0Q4A LIZ(MultiLinkRenderWidgetReuseManager multiLinkRenderWidgetReuseManager, Context context) {
        Long lValueOf;
        IRoom value;
        multiLinkRenderWidgetReuseManager.getClass();
        boolean z = C668340Q3h.LIZ;
        String strLJ = C668340Q3h.LJ();
        String strLIZLLL = C668340Q3h.LIZLLL();
        InterfaceC1162204Zt<IRoom> room = C313670CBe.LJ().getRoom();
        HybridCard hybridCard = null;
        if (room != null && (value = room.getValue()) != null) {
            lValueOf = Long.valueOf(value.getRoomId());
        } else {
            lValueOf = null;
        }
        Uri uriLIZIZ = C0Q48.LIZIZ(strLJ, strLIZLLL, lValueOf, false, 0, false, 48);
        C0Q3Y c0q3y = new C0Q3Y(uriLIZIZ, null);
        IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBaseBrowserService.class);
        if (iBaseBrowserService != null) {
            hybridCard = iBaseBrowserService.getHybridCard(context, uriLIZIZ, c0q3y);
        }
        C0Q4A c0q4a = new C0Q4A(hybridCard);
        c0q3y.LIZJ = c0q4a;
        return c0q4a;
    }

    public final void LJFF(Context context, DataCenter dataCenter, boolean z) {
        Long lValueOf;
        InterfaceC668390Q3m interfaceC668390Q3mLIZ;
        InterfaceC668390Q3m interfaceC668390Q3mLIZ2;
        IRoom value;
        Intrinsics.checkNotNullParameter(context, "context");
        ALogger.i("MultiLinkRenderWidgetReuseManager", "开始预加载AnnieCard...");
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z2 = C668340Q3h.LIZ;
        String strLJ = C668340Q3h.LJ();
        String strLIZLLL = C668340Q3h.LIZLLL();
        InterfaceC1162204Zt<IRoom> room = C313670CBe.LJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            lValueOf = Long.valueOf(value.getRoomId());
        } else {
            lValueOf = null;
        }
        Uri uriLIZIZ = C0Q48.LIZIZ(strLJ, strLIZLLL, lValueOf, false, 0, z, 16);
        if (LIZLLL()) {
            if (LIZLLL == null) {
                C0Q3Y c0q3y = new C0Q3Y(uriLIZIZ, null);
                if (C0Q3H.LIZ.getValue().booleanValue()) {
                    interfaceC668390Q3mLIZ2 = C1486600ogB.LIZ(C668470Q3u.LIZ(context), uriLIZIZ, c0q3y, jCurrentTimeMillis, dataCenter);
                    c0q3y.LIZJ = interfaceC668390Q3mLIZ2;
                } else {
                    interfaceC668390Q3mLIZ2 = LIZ(this, C668470Q3u.LIZ(context));
                }
                LIZLLL = interfaceC668390Q3mLIZ2;
                LJ(interfaceC668390Q3mLIZ2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("预加载AnnieCard成功！mHybridCard=");
                sb.append(LIZLLL);
                ALogger.i("MultiLinkRenderWidgetReuseManager", StringBuilderCache.release(sb));
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("已有AnnieCard缓存！无需再预加载，mHybridCard=");
            sb2.append(LIZLLL);
            ALogger.i("MultiLinkRenderWidgetReuseManager", StringBuilderCache.release(sb2));
            return;
        }
        if (LIZJ()) {
            return;
        }
        if (C0Q3H.LIZ.getValue().booleanValue()) {
            C0Q3Y c0q3y2 = new C0Q3Y(uriLIZIZ, null);
            interfaceC668390Q3mLIZ = C1486600ogB.LIZ(C668470Q3u.LIZ(context), uriLIZIZ, c0q3y2, jCurrentTimeMillis, dataCenter);
            c0q3y2.LIZJ = interfaceC668390Q3mLIZ;
        } else {
            interfaceC668390Q3mLIZ = LIZ(this, C668470Q3u.LIZ(context));
        }
        LJ(interfaceC668390Q3mLIZ);
        if (!LJ.release(interfaceC668390Q3mLIZ)) {
            interfaceC668390Q3mLIZ.FN();
            interfaceC668390Q3mLIZ.release();
        } else {
            if (!C668520Q3z.LIZ.getValue().LIZIZ()) {
                return;
            }
            interfaceC668390Q3mLIZ.FN();
            interfaceC668390Q3mLIZ.SX0();
        }
    }

    public static void LJI(InterfaceC668390Q3m interfaceC668390Q3m, DataCenter dataCenter, MessageHub messageHub) {
        View hybridView;
        WRDSManager value;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("开始回收AnnieCard...AnnieCard=");
        sb.append(interfaceC668390Q3m);
        ALogger.i("MultiLinkRenderWidgetReuseManager", StringBuilderCache.release(sb));
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("lifecycle", "reset");
        if (interfaceC668390Q3m != null) {
            interfaceC668390Q3m.sendJsEvent("renderWidgetLifecycle", jsonObject);
            HashMap map = new HashMap();
            map.put("isWrokingState", Boolean.FALSE);
            interfaceC668390Q3m.updateData(map);
        }
        InterfaceC668390Q3m interfaceC668390Q3m2 = LIZLLL;
        if (interfaceC668390Q3m2 != null) {
            interfaceC668390Q3m2.FN();
        }
        if (LIZLLL()) {
            InterfaceC668390Q3m interfaceC668390Q3m3 = LIZLLL;
            if (interfaceC668390Q3m3 == null) {
                LIZLLL = interfaceC668390Q3m;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("回收AnnieCard...无AnnieCard缓存，回收后作为缓存！mHybridCard=");
                sb2.append(LIZLLL);
                ALogger.e("MultiLinkRenderWidgetReuseManager", StringBuilderCache.release(sb2));
            } else if (!Intrinsics.areEqual(interfaceC668390Q3m3, interfaceC668390Q3m)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("回收AnnieCard...有AnnieCard缓存，但与此处回收的AnnieCard不相符！mHybridCard=");
                sb3.append(LIZLLL);
                sb3.append("，annieCard=hybridCard");
                ALogger.e("MultiLinkRenderWidgetReuseManager", StringBuilderCache.release(sb3));
                if (interfaceC668390Q3m != null) {
                    interfaceC668390Q3m.release();
                }
            }
        } else if (interfaceC668390Q3m != null) {
            C0QF4<InterfaceC668390Q3m> c0qf4 = LJ;
            if (!c0qf4.release(interfaceC668390Q3m)) {
                interfaceC668390Q3m.FN();
                interfaceC668390Q3m.release();
            } else if (C668520Q3z.LIZ.getValue().LIZIZ()) {
                interfaceC668390Q3m.FN();
                interfaceC668390Q3m.SX0();
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("回收AnnieCard...放入复用池！mHybridCardPool=");
            sb4.append(c0qf4.LIZ());
            ALogger.e("MultiLinkRenderWidgetReuseManager", StringBuilderCache.release(sb4));
        }
        ALogger.i("MultiLinkRenderWidgetReuseManager", "回收AnnieCard成功！");
        if (C668490Q3w.LIZ.getValue().LJIIIZ()) {
            Disposable disposable = LJI;
            if (disposable != null) {
                disposable.dispose();
            }
            Observable<Long> observableTimer = Observable.timer(r1.getValue().LJIIJ(), TimeUnit.SECONDS);
            Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
            LJI = RxUtilKt.LJ(observableTimer).subscribe(new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(69), 106));
        }
        if (interfaceC668390Q3m != null && (hybridView = interfaceC668390Q3m.getHybridView()) != null) {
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
            C0Q4N.c.clear();
        }
    }

    public final InterfaceC668390Q3m LIZIZ(Context context, Long l, DataCenter dataCenter) {
        Long lValueOf;
        String ownerUserIdString;
        IRoom value;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value2;
        View viewGQ;
        InterfaceC668390Q3m interfaceC668390Q3mLIZ;
        IRoom value3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("开始获取AnnieCard...mHybridCard=");
        sb.append(LIZLLL);
        ALogger.i("MultiLinkRenderWidgetReuseManager", StringBuilderCache.release(sb));
        Disposable disposable = LJI;
        if (disposable != null) {
            disposable.dispose();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = C668340Q3h.LIZ;
        String strLJ = C668340Q3h.LJ();
        String strLIZLLL = C668340Q3h.LIZLLL();
        InterfaceC1162204Zt<IRoom> room2 = C313670CBe.LJ().getRoom();
        if (room2 != null && (value3 = room2.getValue()) != null) {
            lValueOf = Long.valueOf(value3.getRoomId());
        } else {
            lValueOf = null;
        }
        Uri uriLIZIZ = C0Q48.LIZIZ(strLJ, strLIZLLL, lValueOf, false, 0, false, 48);
        if (LIZLLL()) {
            if (LIZLLL == null) {
                ALogger.i("MultiLinkRenderWidgetReuseManager", "无AnnieCard缓存，开始创建");
                if (C0Q3H.LIZ.getValue().booleanValue()) {
                    C0Q3Y c0q3y = new C0Q3Y(uriLIZIZ, null);
                    interfaceC668390Q3mLIZ = C1486600ogB.LIZ(context, uriLIZIZ, c0q3y, jCurrentTimeMillis, dataCenter);
                    c0q3y.LIZJ = interfaceC668390Q3mLIZ;
                } else {
                    interfaceC668390Q3mLIZ = LIZ(this, context);
                }
                LIZLLL = interfaceC668390Q3mLIZ;
                View viewGQ2 = interfaceC668390Q3mLIZ.GQ();
                if (viewGQ2 != null) {
                    viewGQ2.setTag(R.id._1au_res_0x7f0ab1e2, Boolean.FALSE);
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("有AnnieCard缓存，直接使用，mHybridCard=");
                sb2.append(LIZLLL);
                ALogger.i("MultiLinkRenderWidgetReuseManager", StringBuilderCache.release(sb2));
                InterfaceC668390Q3m interfaceC668390Q3m = LIZLLL;
                if (interfaceC668390Q3m != null && (viewGQ = interfaceC668390Q3m.GQ()) != null) {
                    viewGQ.setTag(R.id._1au_res_0x7f0ab1e2, Boolean.TRUE);
                }
            }
            return LIZLLL;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (l != null || ((room = C313670CBe.LJ().getRoom()) != null && (value2 = room.getValue()) != null && (l = Long.valueOf(value2.getRoomId())) != null)) {
            linkedHashMap.put("room_id", String.valueOf(l.longValue()));
        }
        InterfaceC1162204Zt<IRoom> room3 = C313670CBe.LJ().getRoom();
        if (room3 != null && (value = room3.getValue()) != null) {
            ownerUserIdString = value.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        String strLIZJ = C307660Buz.LIZJ();
        if (ownerUserIdString != null) {
            linkedHashMap.put("anchor_id", ownerUserIdString);
        }
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(strLIZJ) && strLIZJ != null) {
            linkedHashMap.put("user_id", strLIZJ);
        }
        C0QF4<InterfaceC668390Q3m> c0qf4 = LJ;
        InterfaceC668390Q3m interfaceC668390Q3mAcquire = c0qf4.acquire();
        if (interfaceC668390Q3mAcquire != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("有AnnieCard复用池缓存，直接使用，item=");
            sb3.append(interfaceC668390Q3mAcquire);
            sb3.append(", mHybridCardPool=");
            sb3.append(c0qf4.LIZ());
            ALogger.i("MultiLinkRenderWidgetReuseManager", StringBuilderCache.release(sb3));
            View viewGQ3 = interfaceC668390Q3mAcquire.GQ();
            if (viewGQ3 != null) {
                viewGQ3.setTag(R.id._1au_res_0x7f0ab1e2, Boolean.TRUE);
            }
        } else {
            ALogger.i("MultiLinkRenderWidgetReuseManager", "无AnnieCard复用池缓存，开始创建");
            if (C0Q3H.LIZ.getValue().booleanValue()) {
                C0Q3Y c0q3y2 = new C0Q3Y(uriLIZIZ, null);
                interfaceC668390Q3mAcquire = C1486600ogB.LIZ(context, uriLIZIZ, c0q3y2, jCurrentTimeMillis, dataCenter);
                c0q3y2.LIZJ = interfaceC668390Q3mAcquire;
            } else {
                interfaceC668390Q3mAcquire = LIZ(this, context);
            }
            View viewGQ4 = interfaceC668390Q3mAcquire.GQ();
            if (viewGQ4 != null) {
                viewGQ4.setTag(R.id._1au_res_0x7f0ab1e2, Boolean.FALSE);
            }
        }
        interfaceC668390Q3mAcquire.updateGlobalProps(linkedHashMap);
        return interfaceC668390Q3mAcquire;
    }
}
