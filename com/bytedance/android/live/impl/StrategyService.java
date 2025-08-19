package com.bytedance.android.live.impl;

import X.C18567078w;
import X.C1887107Ko;
import X.C2305711F6w;
import X.C908450Zdg;
import X.C950210aj2;
import X.C950360ajH;
import X.InterfaceC1591810rPs;
import X.InterfaceC912590ZkM;
import X.InterfaceC912610ZkO;
import X.InterfaceC912780Zkf;
import X.InterfaceC950150aiw;
import X.InterfaceC950270aj8;
import X.InterfaceC950280aj9;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.impl.monitor.StrategyTeaLogHelper;
import com.bytedance.android.live.impl.strategy.Strategy;
import com.bytedance.android.live.strategy.api.CombineBaseInfo;
import com.bytedance.android.live.strategy.api.CombineInfo;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.live.v2.StrategyEngine;
import com.bytedance.android.live.v2.TriggerCalculateSource;
import com.bytedance.android.livesdk.HostAppMonitorService;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.ExperimentManager;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes16.dex */
public class StrategyService implements IStrategyService {
    public final boolean isV2Enable;
    public volatile C950210aj2 strategyCenter;
    public final Map<String, Object> v2FactorMap;

    public final C950210aj2 getStrategyCenter() {
        return this.strategyCenter;
    }

    public final boolean isV2Enable() {
        return this.isV2Enable;
    }

    @Override // com.bytedance.android.live.strategy.api.IStrategyService
    public void init() throws IOException {
        if (this.isV2Enable) {
            initV2();
        } else {
            StrategyManager.LIZ.LIZJ();
        }
    }

    @Override // com.bytedance.android.live.strategy.api.IStrategyService
    public boolean isSmartSDKInit() {
        if (this.isV2Enable) {
            if (this.strategyCenter != null) {
                return true;
            }
            return false;
        }
        StrategyManager.LIZ.getClass();
        return StrategyManager.LJIIJ;
    }

    public StrategyService() {
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0OlV
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.isV2Enable = value.booleanValue();
        this.v2FactorMap = new ConcurrentHashMap();
        if (!ServiceManager.LJFF(IStrategyService.class)) {
            ServiceManager.registerService(IStrategyService.class, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0akA] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0a2U] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0a2M] */
    private final void initV2() throws IOException {
        InterfaceC912590ZkM featureManager;
        InterfaceC912590ZkM featureManager2;
        if (this.strategyCenter != null) {
            return;
        }
        this.strategyCenter = new C950210aj2(new InterfaceC950270aj8() { // from class: X.0a2M
            @Override // X.InterfaceC950270aj8
            public final Object LIZIZ(String chName) {
                Intrinsics.checkNotNullParameter(chName, "chName");
                return C1162904a0.LIZ(chName);
            }

            @Override // X.InterfaceC950270aj8
            public final Object LIZ(String fa_name, String anchor_id) {
                InterfaceC912590ZkM featureManager3;
                Intrinsics.checkNotNullParameter(fa_name, "fa_name");
                Intrinsics.checkNotNullParameter(anchor_id, "anchor_id");
                IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                if (iFeatureService == null || (featureManager3 = iFeatureService.getFeatureManager()) == null) {
                    return null;
                }
                return featureManager3.LJIILIIL(null, fa_name, anchor_id);
            }
        }, new InterfaceC950150aiw() { // from class: X.0akA
            @Override // X.InterfaceC950150aiw
            public final String LIZ(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                C1270540j3h c1270540j3h = ExperimentManager.LIZIZ.LJII;
                c1270540j3h.getClass();
                if (TextUtils.isEmpty(key)) {
                    return null;
                }
                return c1270540j3h.LJIIIIZZ.get(key);
            }

            @Override // X.InterfaceC950150aiw
            public final Boolean LIZIZ(String key, boolean z) {
                Intrinsics.checkNotNullParameter(key, "key");
                return (Boolean) ExperimentManager.getExperimentValue(key, Boolean.TYPE, Boolean.FALSE, false, z);
            }

            @Override // X.InterfaceC950150aiw
            public final void LIZJ(String key, Function1<? super String, Unit> callback) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String strLJII = SharedPrefHelper.LIZIZ(C1621630sBy.LJI()).LJII(key, "");
                if (strLJII != null) {
                    callback.invoke(strLJII);
                }
            }

            @Override // X.InterfaceC950150aiw
            public final void LJ(String key, String value) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                SharedPrefHelper.LIZIZ(C1621630sBy.LJI()).LJIIIZ(value, key);
            }

            @Override // X.InterfaceC950150aiw
            public final void LIZLLL(Object obj, String key, Function1 callback) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Object value = new SettingKey(key, "", obj, obj).getValue();
                if (value != null) {
                    callback.invoke(value);
                } else {
                    callback.invoke(obj);
                }
            }
        });
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null && (featureManager2 = iFeatureService.getFeatureManager()) != 0) {
            featureManager2.LIZ(new InterfaceC912780Zkf() { // from class: X.0a2U
                @Override // X.InterfaceC912780Zkf
                public final void LIZJ(Object obj, String name) {
                    Intrinsics.checkNotNullParameter(name, "name");
                    C950210aj2 strategyCenter = this.a.getStrategyCenter();
                    if (strategyCenter != null) {
                        StrategyEngine strategyEngine = strategyCenter.LIZJ;
                        if (strategyEngine == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("engine");
                            strategyEngine = null;
                        }
                        strategyEngine.getClass();
                        ArrayList arrayListLIZ = strategyEngine.LIZ(obj, name, null);
                        int i = 0;
                        while (true) {
                            Intrinsics.checkNotNullParameter(arrayListLIZ, "<this>");
                            if (i < arrayListLIZ.size()) {
                                Object obj2 = arrayListLIZ.get(i);
                                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                                strategyEngine.LIZLLL((String) obj2, null, TriggerCalculateSource.FeatureUpdated, true);
                                i++;
                            } else {
                                return;
                            }
                        }
                    }
                }
            });
        }
        IFeatureService iFeatureService2 = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService2 != null && (featureManager = iFeatureService2.getFeatureManager()) != null) {
            featureManager.LJ(new InterfaceC912610ZkO() { // from class: com.bytedance.android.live.impl.StrategyService.initV2.4
                @Override // X.InterfaceC912610ZkO
                public final void p1(List<String> name) {
                    Intrinsics.checkNotNullParameter(name, "name");
                    C950210aj2 strategyCenter = StrategyService.this.getStrategyCenter();
                    if (strategyCenter != null) {
                        C950210aj2.LJFF(strategyCenter, new ALambdaS886S0100000_2(name, (List<String>) 40));
                    }
                }
            });
        }
        Lazy<HostAppMonitorService> lazy = HostAppMonitorService.LIZLLL;
        C1887107Ko.LIZ().LIZ(new C18567078w() { // from class: X.0a2O
            @Override // X.C18567078w, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                if (this.a.getStrategyCenter() != null) {
                    C950210aj2.LJIIIIZZ();
                }
            }
        });
        C950210aj2 c950210aj2 = this.strategyCenter;
        if (c950210aj2 != null) {
            C950210aj2.LJIIIZ(c950210aj2);
        }
    }

    @Override // com.bytedance.android.live.strategy.api.IStrategyService
    public void releaseCache() throws InterruptedException {
        if (new SSettingKey<Boolean>() { // from class: X.0Okh
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            if (this.isV2Enable) {
                for (Object factor_name : this.v2FactorMap.keySet()) {
                    C950210aj2 c950210aj2 = this.strategyCenter;
                    if (c950210aj2 != null) {
                        Intrinsics.checkNotNullParameter(factor_name, "factor_name");
                        C2305711F6w c2305711F6w = c950210aj2.LIZLLL;
                        if (c2305711F6w != null) {
                            c2305711F6w.LIZ();
                        }
                        if (C950360ajH.LIZJ(factor_name, c950210aj2.LIZ)) {
                            C950360ajH.LIZ(factor_name, c950210aj2.LIZ);
                            C2305711F6w c2305711F6w2 = c950210aj2.LIZLLL;
                            if (c2305711F6w2 != null) {
                                c2305711F6w2.LIZIZ();
                            }
                        } else {
                            C2305711F6w c2305711F6w3 = c950210aj2.LIZLLL;
                            if (c2305711F6w3 != null) {
                                c2305711F6w3.LIZIZ();
                            }
                        }
                    }
                }
                this.v2FactorMap.clear();
                return;
            }
            StrategyManager.LIZ.getClass();
            ((ConcurrentHashMap) StrategyManager.LJ).keySet().retainAll(StrategyManager.LJIIIIZZ);
            ((ArrayList) StrategyManager.LJIIIZ).clear();
        }
    }

    public final void setStrategyCenter(C950210aj2 c950210aj2) {
        this.strategyCenter = c950210aj2;
    }

    @Override // com.bytedance.android.live.strategy.api.IStrategyService
    public void updateAnchorId(String str) {
        C950210aj2 c950210aj2 = this.strategyCenter;
        if (c950210aj2 != null) {
            c950210aj2.LJIIJ(str);
        }
    }

    @Override // com.bytedance.android.live.strategy.api.IStrategyService
    public boolean isStrategyFactor(String faName) {
        Intrinsics.checkNotNullParameter(faName, "faName");
        if (this.isV2Enable) {
            return false;
        }
        StrategyManager.LIZ.getClass();
        if (!StrategyManager.LJIILIIL) {
            return false;
        }
        return StrategyManager.LJFF.contains(faName);
    }

    @Override // com.bytedance.android.live.strategy.api.IStrategyService
    public CombineInfo getShotStrategy(String faName) {
        String str;
        String combineId;
        Map<String, String> map;
        Map<String, String> map2;
        String str2;
        Intrinsics.checkNotNullParameter(faName, "faName");
        if (this.isV2Enable) {
            return new CombineInfo(new CombineBaseInfo(-1, ""), "", 0, new CopyOnWriteArrayList(), "", 0, new LinkedHashMap(), new CopyOnWriteArrayList());
        }
        StrategyManager.LIZ.getClass();
        if (StrategyManager.LJIIJ) {
            ConcurrentHashMap<String, Map<String, String>> concurrentHashMap = StrategyTeaLogHelper.LIZ;
            Set<String> setKeySet = StrategyTeaLogHelper.LIZ.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : setKeySet) {
                String str3 = (String) obj;
                Intrinsics.checkNotNull(str3);
                if (Intrinsics.areEqual(StringsKt__StringsKt.split$default((CharSequence) str3, new String[]{"|"}, false, 0, 6, (Object) null).get(0), faName) && ((map2 = StrategyTeaLogHelper.LIZ.get(str3)) == null || (str2 = map2.get("combine_info_type")) == null || !str2.equals("3"))) {
                    arrayList.add(obj);
                }
            }
            if (!(!arrayList.isEmpty()) || (map = StrategyTeaLogHelper.LIZ.get(arrayList.get(0))) == null || (str = map.get("detail_combine_id")) == null) {
                str = "";
            }
            Strategy strategy = StrategyManager.LIZIZ;
            if (strategy == null) {
                Intrinsics.throwUninitializedPropertyAccessException("strategy");
                strategy = null;
            }
            CopyOnWriteArrayList<CombineInfo> combineStrategys = strategy.getCombineStrategys();
            if (combineStrategys != null) {
                Iterator<CombineInfo> it = combineStrategys.iterator();
                while (it.hasNext()) {
                    CombineInfo next = it.next();
                    if (next != null && (combineId = next.getCombineId()) != null && combineId.equals(str)) {
                        return next;
                    }
                }
            }
        }
        return new CombineInfo(new CombineBaseInfo(-1, ""), "", 0, new CopyOnWriteArrayList(), "", 0, new LinkedHashMap(), new CopyOnWriteArrayList());
    }

    @Override // com.bytedance.android.live.strategy.api.IStrategyService
    public void sendLog(String faName, String value) {
        InterfaceC1591810rPs roomDataContext;
        Intrinsics.checkNotNullParameter(faName, "faName");
        Intrinsics.checkNotNullParameter(value, "value");
        HashMap map = new HashMap();
        map.put("faName", faName);
        map.put("value", value);
        map.put("isV2Enable", String.valueOf(this.isV2Enable));
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        Class<?> clsSb = null;
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null) {
            clsSb = roomDataContext.Sb();
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_strategy_fa_monitor", map, clsSb);
    }

    @Override // com.bytedance.android.live.strategy.api.IStrategyService
    public <T> T getFactor(String faName, T t2, String anchorId, boolean z) {
        Intrinsics.checkNotNullParameter(faName, "faName");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        try {
            if (this.isV2Enable) {
                if (this.strategyCenter == null) {
                    initV2();
                }
                C950210aj2 c950210aj2 = this.strategyCenter;
                if (c950210aj2 != null) {
                    return (T) c950210aj2.LJI(t2, faName, z, anchorId);
                }
                return null;
            }
            return t2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.im.str47", "gfac1", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.i("strategy_tag", e.getMessage());
            return t2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0a2N] */
    @Override // com.bytedance.android.live.strategy.api.IStrategyService
    public <T> LiveData<T> getFactor(String faName, final T t2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(faName, "faName");
        try {
            if (this.isV2Enable) {
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                T t3 = (T) this.v2FactorMap.get(faName);
                objectRef.element = t3;
                if (t3 == null) {
                    objectRef.element = (T) new C908450Zdg();
                    initV2();
                    C950210aj2 c950210aj2 = this.strategyCenter;
                    if (c950210aj2 != 0) {
                        c950210aj2.LJ(faName, new InterfaceC950280aj9() { // from class: X.0a2N
                            @Override // X.InterfaceC950280aj9
                            public final void LIZIZ(String strategy_id) {
                                Intrinsics.checkNotNullParameter(strategy_id, "strategy_id");
                            }

                            @Override // X.InterfaceC950280aj9
                            public final void LIZ(Object value, String key) {
                                Intrinsics.checkNotNullParameter(key, "key");
                                Intrinsics.checkNotNullParameter(value, "value");
                                ((LiveData) objectRef.element).setValue(C939940aST.LIZ(value, t2));
                            }
                        });
                    }
                }
                T t4 = objectRef.element;
                Intrinsics.checkNotNull(t4, "null cannot be cast to non-null type com.bytedance.android.live.strategy.api.StrategyMutableLiveData<T of com.bytedance.android.live.impl.StrategyService.getFactor>");
                C908450Zdg c908450Zdg = (C908450Zdg) t4;
                C950210aj2 c950210aj22 = this.strategyCenter;
                Object objLJI = null;
                if (c950210aj22 != null) {
                    objLJI = c950210aj22.LJI(t2, faName, z2, null);
                }
                c908450Zdg.setValue(objLJI);
                return (LiveData) objectRef.element;
            }
            return StrategyManager.LIZ.LIZIZ(faName, t2, z, z2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.im.str47", "gfac1", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.i("strategy_tag", e.getMessage());
            C908450Zdg c908450Zdg2 = new C908450Zdg();
            c908450Zdg2.setValue(t2);
            return c908450Zdg2;
        }
    }
}
