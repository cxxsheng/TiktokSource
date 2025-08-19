package com.bytedance.android.btm.impl.page.lifecycle.layer1_inner;

import X.C20308514Rs;
import X.C2303321Ez1;
import X.C2303881Ezv;
import X.C2303891Ezw;
import X.C2304051F0m;
import X.InterfaceC2303331Ez2;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.api.model.BtmPageInfo;
import com.bytedance.android.btm.api.model.BufferBtm;
import com.bytedance.android.btm.impl.BtmServiceImpl;
import com.bytedance.android.btm.impl.chain.BtmChainRecorder;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.bytedance.android.btm.impl.page.BtmPageRecorder;
import com.bytedance.android.btm.impl.page.BufferQueue;
import com.bytedance.android.btm.impl.page.lifecycle.layer3.BtmPageLifecycleCallbackV2;
import com.bytedance.android.btm.impl.page.model.PageInfoStack;
import com.bytedance.android.btm.impl.page.unknown.UnionChainRecorder;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.android.btm.impl.startnode.StartNodeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class ProcessRecycleDiskCache {
    public static PageInfoStack LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(141));

    public static C2304051F0m LIZ() {
        return (C2304051F0m) LIZIZ.getValue();
    }

    public static void LIZJ() {
        Object objCreateFailure;
        Unit unit;
        String string;
        String string2;
        C2304051F0m c2304051F0m;
        BtmChainRecorder btmChainRecorderLIZJ = C2303321Ez1.LJFF.LIZJ();
        btmChainRecorderLIZJ.getClass();
        Object objCreateFailure2 = null;
        try {
            C2304051F0m c2304051F0mLIZLLL = btmChainRecorderLIZJ.LIZLLL();
            if (c2304051F0mLIZLLL != null) {
                JSONObject jSONObject = new JSONObject();
                Map<String, String> synchronizedMap = btmChainRecorderLIZJ.LJFF;
                Intrinsics.checkExpressionValueIsNotNull(synchronizedMap, "synchronizedMap");
                synchronized (synchronizedMap) {
                    Map<String, String> synchronizedMap2 = btmChainRecorderLIZJ.LJFF;
                    Intrinsics.checkExpressionValueIsNotNull(synchronizedMap2, "synchronizedMap");
                    for (Map.Entry<String, String> entry : synchronizedMap2.entrySet()) {
                        jSONObject.putOpt(entry.getKey(), entry.getValue());
                    }
                }
                c2304051F0mLIZLLL.LIZ("key_btm_chain", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
            C2304051F0m c2304051F0mLIZLLL2 = btmChainRecorderLIZJ.LIZLLL();
            if (c2304051F0mLIZLLL2 != null) {
                JSONObject jSONObject2 = new JSONObject();
                Map<String, BtmPageInfo> map = BtmPageRecorder.LJIIIZ;
                synchronized (map) {
                    for (Map.Entry<String, BtmPageInfo> entry2 : map.entrySet()) {
                        jSONObject2.putOpt(entry2.getKey(), ((Gson) btmChainRecorderLIZJ.LIZ.getValue()).toJson(entry2.getValue()));
                    }
                }
                c2304051F0mLIZLLL2.LIZ("btmId_btmPageInfo_map", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bt.im.cha5.BtmChainRecorder", "saveToCache", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
        }
        Lazy lazy = UnionChainRecorder.LIZ;
        if (BtmSetting.LIZLLL.LIZIZ().LIZJ().LJJIL() == 1 && (c2304051F0m = (C2304051F0m) UnionChainRecorder.LIZ.getValue()) != null) {
            JSONObject jSONObject3 = new JSONObject();
            Map<String, String> synchronizedMap3 = UnionChainRecorder.LIZLLL;
            Intrinsics.checkExpressionValueIsNotNull(synchronizedMap3, "synchronizedMap");
            for (Map.Entry<String, String> entry3 : synchronizedMap3.entrySet()) {
                jSONObject3.putOpt(entry3.getKey(), entry3.getValue());
            }
            c2304051F0m.LIZ("key_union_chain", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
        }
        C2304051F0m c2304051F0mLIZ = LIZ();
        if (c2304051F0mLIZ != null) {
            c2304051F0mLIZ.LIZ("launch_id", C2303321Ez1.LIZLLL);
        }
        C2304051F0m c2304051F0mLIZ2 = LIZ();
        if (c2304051F0mLIZ2 != null) {
            c2304051F0mLIZ2.LIZ("last_btmId", C20308514Rs.LIZLLL);
        }
        if (BtmSetting.LIZLLL.LIZIZ().LIZLLL().LJIJJLI() == 1) {
            try {
                Map<String, BufferBtm> syncUsedTokenMap = BufferQueue.LJIIJJI;
                Intrinsics.checkExpressionValueIsNotNull(syncUsedTokenMap, "syncUsedTokenMap");
                JSONObject jSONObject4 = new JSONObject();
                for (Map.Entry<String, BufferBtm> entry4 : syncUsedTokenMap.entrySet()) {
                    jSONObject4.put(entry4.getKey(), entry4.getValue().toString());
                }
                C2304051F0m c2304051F0mLIZ3 = LIZ();
                if (c2304051F0mLIZ3 != null) {
                    c2304051F0mLIZ3.LIZ("last_buffer_btm_map", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4));
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.bt.im.pag.lif.layer1_inner.ProcessRecycleDiskCache", "saveSourceBtmTokenBufferBtmMap", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
        }
        StartNodeManager.LJII();
        InterfaceC2303331Ez2 saveCacheCallback = BtmServiceImpl.INSTANCE.getSaveCacheCallback();
        if (saveCacheCallback != null) {
            saveCacheCallback.LIZIZ();
        }
        if (BtmSetting.LIZLLL.LIZIZ().LIZIZ().LJIIL() == 1) {
            String str = BufferQueue.LIZ;
            C2304051F0m c2304051F0mLIZ4 = LIZ();
            if (c2304051F0mLIZ4 != null) {
                String str2 = BufferQueue.LJI;
                BufferBtm bufferBtm = BufferQueue.LJIIIIZZ;
                if (bufferBtm != null) {
                    string2 = bufferBtm.toString();
                } else {
                    string2 = null;
                }
                c2304051F0mLIZ4.LIZ(str2, string2);
            }
            C2304051F0m c2304051F0mLIZ5 = LIZ();
            if (c2304051F0mLIZ5 != null) {
                C2303881Ezv c2303881Ezv = BtmPageLifecycleCallbackV2.LJII;
                if (c2303881Ezv != null) {
                    string = c2303881Ezv.toString();
                } else {
                    string = null;
                }
                c2304051F0mLIZ5.LIZ("paused_info", string);
            }
            C2304051F0m c2304051F0mLIZ6 = LIZ();
            if (c2304051F0mLIZ6 != null) {
                try {
                    JSONObject jSONObject5 = new JSONObject();
                    for (Map.Entry entry5 : ((LinkedHashMap) C2303891Ezw.LIZ).entrySet()) {
                        jSONObject5.putOpt((String) entry5.getKey(), entry5.getValue());
                    }
                    c2304051F0mLIZ6.LIZ("singleton_cache", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject5));
                    objCreateFailure2 = Unit.INSTANCE;
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.b.a.bt.im.pag.lif.SingletonCache", "saveToCache", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th3);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
            }
            Result.m1866constructorimpl(objCreateFailure2);
            if (Result.m1869exceptionOrNullimpl(objCreateFailure2) != null) {
                IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, 1121, "SingletonCache", null, null, false, 28, null);
            }
        }
    }

    public static void LIZIZ(PageInfoStack pageInfoStack) {
        String strSave;
        if (pageInfoStack != null) {
            strSave = pageInfoStack.save();
        } else {
            strSave = null;
        }
        ALogger.INSTANCE.btmLayer1("ProcessRecycleDiskCache_saveInfoStack", false, new ALambdaS105S1000000_7(strSave, 12));
        C2304051F0m c2304051F0mLIZ = LIZ();
        if (c2304051F0mLIZ != null) {
            if (strSave == null) {
                strSave = "";
            }
            c2304051F0mLIZ.LIZ("page_info_stack", strSave);
        }
    }
}
