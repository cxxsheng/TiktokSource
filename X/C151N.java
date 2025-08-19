package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.callback.IServiceTimeListener;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogSDKApiManager;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.IUpdateSettingFinishDataListener;
import com.bytedance.ug.sdk.luckydog.api.settings.IUpdateSettingFinishListener;
import com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.defaulttrigger.PollingTrigger;
import com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.utils.PollingSettingsDataUtils;
import com.bytedance.ug.sdk.luckydog.api.stage.LuckyActivityStageManager;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import com.bytedance.ug.sdk.luckydog.api.window.LuckyDogRainDialogUtils;
import com.bytedance.ug.sdk.luckydog.api.window.PopupModel;
import com.bytedance.ug.sdk.luckydog.service.model.PollSettingsModel;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitScheduledThreadPoolExecutor;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.151N, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C151N {
    public static C151U LIZ;
    public static C151T LIZIZ;
    public static volatile C151V LIZJ;
    public static final C151N LJII = new C151N();
    public static final CopyOnWriteArrayList<AnonymousClass1523> LIZLLL = new CopyOnWriteArrayList<>();
    public static final AtomicBoolean LJ = new AtomicBoolean(false);
    public static final AtomicBoolean LJFF = new AtomicBoolean(false);
    public static final CopyOnWriteArrayList<C151M> LJI = new CopyOnWriteArrayList<>();

    public final synchronized void LJFF() {
        if (LIZIZ == null) {
            LuckyDogLogger.i("LuckyDogCommonSettingsManager", "start init dynamic settings");
            LIZIZ = new C151T();
            LIZLLL(ILuckyDogCommonSettingsService.Channel.DYNAMIC);
        }
    }

    public final synchronized void LJI() {
        if (LIZJ == null) {
            LuckyDogLogger.i("LuckyDogCommonSettingsManager", "start init polling settings");
            LIZJ = new C151V();
            C151V c151v = LIZJ;
            if (c151v != null) {
                c151v.LIZLLL.add(new IUpdateSettingFinishListener() { // from class: X.151I
                    @Override // com.bytedance.ug.sdk.luckydog.api.settings.IUpdateSettingFinishListener
                    public final void onUpdateSettingFinish(ILuckyDogCommonSettingsService.Channel channel, boolean z) {
                        List<PollSettingsModel.StageConfig> listLIZJ;
                        int iOptInt;
                        if (z) {
                            LuckyActivityStageManager luckyActivityStageManager = LuckyActivityStageManager.INSTANCE;
                            ILuckyDogCommonSettingsService.Channel channel2 = ILuckyDogCommonSettingsService.Channel.POLL;
                            luckyActivityStageManager.getClass();
                            LuckyActivityStageManager.LJJIFFI(channel2);
                            LuckyDogSDKApiManager.getInstance().getClass();
                            LuckyDogSDKApiManager.LJIIJJI(channel);
                        }
                        LuckyDogRainDialogUtils luckyDogRainDialogUtils = LuckyDogRainDialogUtils.INSTANCE;
                        synchronized (luckyDogRainDialogUtils) {
                            boolean z2 = true;
                            if (LuckyDogRainDialogUtils.LJIIIIZZ.get() == 1 && !z) {
                                LuckyDogLogger.i("LuckyDogRainDialogUtils", "polling settings fail and requestFail");
                                LuckyDogRainDialogUtils.LIZJ.clear();
                                LuckyDogRainDialogUtils.LIZ.clear();
                                LuckyDogRainDialogUtils.LIZIZ();
                                return;
                            }
                            if (LuckyDogRainDialogUtils.LJ()) {
                                LuckyDogRainDialogUtils.LJII.set(true);
                                luckyDogRainDialogUtils.LJII();
                                return;
                            }
                            LuckyDogRainDialogUtils.LIZJ.clear();
                            LuckyDogRainDialogUtils.LJII.set(false);
                            PollingSettingsDataUtils.INSTANCE.getClass();
                            PollSettingsModel pollSettingsModelLIZIZ = PollingSettingsDataUtils.LIZIZ();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("pollingSettingsData = null is ");
                            if (pollSettingsModelLIZIZ != null) {
                                z2 = false;
                            }
                            sb.append(z2);
                            LuckyDogLogger.d("LuckyDogRainDialogUtils", StringBuilderCache.release(sb));
                            if (pollSettingsModelLIZIZ != null) {
                                if (pollSettingsModelLIZIZ.LIZJ() != null) {
                                    LuckyDogRainDialogUtils.LIZ.clear();
                                }
                                if (pollSettingsModelLIZIZ != null && (listLIZJ = pollSettingsModelLIZIZ.LIZJ()) != null) {
                                    for (PollSettingsModel.StageConfig stageConfig : listLIZJ) {
                                        int i = stageConfig.getmCid();
                                        String strLIZ = stageConfig.LIZ();
                                        for (Map.Entry<Long, PopupModel> entry : LuckyDogRainDialogUtils.LIZIZ.entrySet()) {
                                            if (entry.getValue().getCid() == i && Intrinsics.areEqual(entry.getValue().getStageName(), strLIZ)) {
                                                entry.getValue().LJI(stageConfig.getmStartTimePp() * 1000);
                                                entry.getValue().LJFF(stageConfig.getmEndTimePp() * 1000);
                                                PopupModel value = entry.getValue();
                                                JSONObject jSONObject = stageConfig.getmExt();
                                                if (jSONObject != null) {
                                                    iOptInt = jSONObject.optInt("force_popup");
                                                } else {
                                                    iOptInt = 0;
                                                }
                                                value.LIZLLL(iOptInt);
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("updatePollingSettingsData popupId = ");
                                                sb2.append(entry.getValue().getPopupId());
                                                sb2.append(" isForce = ");
                                                sb2.append(entry.getValue().getIsForce());
                                                LuckyDogLogger.i("LuckyDogRainDialogUtils", StringBuilderCache.release(sb2));
                                                LuckyDogRainDialogUtils luckyDogRainDialogUtils2 = LuckyDogRainDialogUtils.INSTANCE;
                                                long jLongValue = entry.getKey().longValue();
                                                luckyDogRainDialogUtils2.getClass();
                                                if (!LuckyDogRainDialogUtils.LIZ(jLongValue, stageConfig)) {
                                                    LuckyDogRainDialogUtils.LIZ.put(entry.getKey(), stageConfig);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                });
            }
            C151V c151v2 = LIZJ;
            if (c151v2 != null) {
                c151v2.LJ.add(new IUpdateSettingFinishDataListener() { // from class: X.151r
                    @Override // com.bytedance.ug.sdk.luckydog.api.settings.IUpdateSettingFinishDataListener
                    public final void onUpdateSettingFinish(boolean z, String str) {
                        if (z && str != null) {
                            LuckyDogSDKApiManager.getInstance().getClass();
                            HashMap map = new HashMap();
                            map.put("type", 2);
                            map.put("data", str);
                            Event event = new Event("luckycatSettingsChanged", System.currentTimeMillis(), null);
                            event.setMapParams(map);
                            EventCenter.enqueueEvent(event);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("luckycatSettingsChanged :");
                            sb.append(event.toString());
                            LuckyDogLogger.d("LuckyDogSDKApiManager", StringBuilderCache.release(sb));
                        }
                    }
                });
            }
        }
    }

    public final void LJ() {
        LuckyDogLogger.i("LuckyDogCommonSettingsManager", "start init common settings");
        TransmitScheduledThreadPoolExecutor transmitScheduledThreadPoolExecutor = new TransmitScheduledThreadPoolExecutor(1);
        transmitScheduledThreadPoolExecutor.setMaximumPoolSize(3);
        transmitScheduledThreadPoolExecutor.setThreadFactory(new ThreadFactory() { // from class: X.0iVV
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                TransmitThread transmitThread = new TransmitThread(runnable);
                ThreadMethodProxy.setName(transmitThread, "ThreadPoolUtils");
                return transmitThread;
            }
        });
        transmitScheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitScheduledThreadPoolExecutor, true);
        C151W.LIZ = transmitScheduledThreadPoolExecutor;
        synchronized (this) {
            if (LIZ == null) {
                LuckyDogLogger.i("LuckyDogCommonSettingsManager", "start init static settings");
                C151U c151u = new C151U();
                LIZ = c151u;
                c151u.LJI.add(new C151R() { // from class: X.151Q
                    @Override // X.C151R
                    public final void LIZ(ILuckyDogCommonSettingsService.Channel channel) {
                        C151N c151n = C151N.LJII;
                        LuckyDogLogger.i("LuckyDogCommonSettingsManager", "registerPollingTrigger");
                        c151n.LJI();
                        C151V c151v = C151N.LIZJ;
                        if (c151v != null) {
                            CopyOnWriteArrayList<AnonymousClass1523> copyOnWriteArrayList = C151N.LIZLLL;
                            PollingTrigger pollingTrigger = new PollingTrigger(ILuckyDogCommonSettingsService.Channel.POLL, c151v.LJI());
                            pollingTrigger.observer(c151v);
                            copyOnWriteArrayList.add(pollingTrigger);
                            AnonymousClass1523 anonymousClass1523 = new AnonymousClass1523() { // from class: X.1528
                                {
                                    TimeManager.inst().registerTimeCheckListener(new IServiceTimeListener() { // from class: X.1527
                                        @Override // com.bytedance.ug.sdk.luckydog.api.callback.IServiceTimeListener
                                        public final void onchange(boolean z, long j) {
                                            if (z) {
                                                postValue("time_jump");
                                            }
                                            TimeManager.inst().LJ.remove(this);
                                        }
                                    });
                                }
                            };
                            anonymousClass1523.observer(c151v);
                            copyOnWriteArrayList.add(anonymousClass1523);
                            C204953151o c204953151o = new C204953151o();
                            c204953151o.observer(c151v);
                            copyOnWriteArrayList.add(c204953151o);
                            C204969152e c204969152e = new C204969152e();
                            c204969152e.observer(c151v);
                            copyOnWriteArrayList.add(c204969152e);
                            C204968152d c204968152d = new C204968152d();
                            c204968152d.observer(c151v);
                            copyOnWriteArrayList.add(c204968152d);
                            AnonymousClass1523 anonymousClass15232 = new AnonymousClass1523() { // from class: X.152J
                                public final C152I LIZJ = new EmptyLifecycleCallback() { // from class: X.152I
                                    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
                                    public final void onEnterForeground(Activity activity) {
                                        postValue("hot_start");
                                    }
                                };

                                /* JADX WARN: Type inference failed for: r0v0, types: [X.152I] */
                                {
                                    LifecycleSDK.registerAppLifecycleCallback(this.LIZJ);
                                }
                            };
                            anonymousClass15232.observer(c151v);
                            copyOnWriteArrayList.add(anonymousClass15232);
                        }
                        C151U c151u2 = C151N.LIZ;
                        if (c151u2 != null) {
                            c151u2.LJI.remove(this);
                        }
                    }
                });
                LIZLLL(ILuckyDogCommonSettingsService.Channel.STATIC);
            }
        }
        LJFF();
        LJI();
    }

    public static int LIZJ(ILuckyDogCommonSettingsService.Channel channel) {
        C151S c151sLIZIZ = LIZIZ(channel);
        if (c151sLIZIZ != null) {
            return c151sLIZIZ.LJII(c151sLIZIZ.LIZJ);
        }
        return 0;
    }

    public static C151S LIZIZ(ILuckyDogCommonSettingsService.Channel channel) {
        int i = AnonymousClass1513.LIZ[channel.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return LIZJ;
                }
                throw new NoWhenBranchMatchedException();
            }
            return LIZIZ;
        }
        return LIZ;
    }

    public static void LIZ(ILuckyDogCommonSettingsService.Channel channel) {
        Object objLJIIIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("callbackSettingsByKey(), channel = ");
        sb.append(channel);
        LuckyDogLogger.i("LuckyDogCommonSettingsManager", StringBuilderCache.release(sb));
        CopyOnWriteArrayList<C151M> copyOnWriteArrayList = LJI;
        if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
            Iterator<C151M> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                C151M next = it.next();
                if (next.LIZ == channel) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (String str : next.LIZIZ) {
                        C151S c151sLIZIZ = LIZIZ(next.LIZ);
                        if (c151sLIZIZ != null) {
                            objLJIIIZ = c151sLIZIZ.LJIIIZ(str);
                        } else {
                            objLJIIIZ = null;
                        }
                        linkedHashMap.put(str, objLJIIIZ);
                    }
                    LuckyDogLogger.i("LuckyDogCommonSettingsManager", "callbackSettingsByKey(), callback key = " + next.LIZIZ);
                    InterfaceC463101kQ interfaceC463101kQ = next.LIZJ;
                    if (interfaceC463101kQ != null) {
                        interfaceC463101kQ.LIZ(linkedHashMap);
                    }
                    LJI.remove(next);
                }
            }
        }
    }

    public static void LIZLLL(ILuckyDogCommonSettingsService.Channel channel) {
        if (LIZJ(channel) > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleSettingsByKey(), ");
            sb.append(channel);
            sb.append(" settings has local data");
            LuckyDogLogger.i("LuckyDogCommonSettingsManager", StringBuilderCache.release(sb));
            LIZ(channel);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("handleSettingsByKey(), ");
        sb2.append(channel);
        sb2.append(" settings has no local data");
        LuckyDogLogger.i("LuckyDogCommonSettingsManager", StringBuilderCache.release(sb2));
        C151S c151sLIZIZ = LIZIZ(channel);
        if (c151sLIZIZ == null) {
            return;
        }
        c151sLIZIZ.LJI.add(new C151R() { // from class: X.151O
            @Override // X.C151R
            public final void LIZ(ILuckyDogCommonSettingsService.Channel channel2) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("handleSettingsByKey(), ");
                sb3.append(channel2);
                sb3.append(" settings request finish");
                LuckyDogLogger.i("LuckyDogCommonSettingsManager", StringBuilderCache.release(sb3));
                C151U c151u = C151N.LIZ;
                C151N.LIZ(channel2);
                C151S c151sLIZIZ2 = C151N.LIZIZ(channel2);
                if (c151sLIZIZ2 != null) {
                    c151sLIZIZ2.LJI.remove(this);
                }
            }
        });
    }
}
