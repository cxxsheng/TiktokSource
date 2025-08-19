package com.bytedance.android.bcm.impl;

import X.C14W9;
import X.C1F00;
import X.C20308514Rs;
import X.C2302111Ex4;
import X.C2302581Exp;
import X.C2302721Ey3;
import X.C2303031EyY;
import X.C2303141Eyj;
import X.C2303171Eym;
import X.C2303181Eyn;
import X.C2303321Ez1;
import X.C2303741Ezh;
import X.C2304061F0n;
import X.C2304101F0r;
import X.C2304721F3b;
import X.InterfaceC1175480gaN;
import X.InterfaceC2302101Ex3;
import X.InterfaceC2303191Eyo;
import X.InterfaceC2303211Eyq;
import X.InterfaceC2303241Eyt;
import X.InterfaceC2303361Ez5;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.provider.BcmDefaultConfigProvider;
import com.bytedance.android.bcm.impl.BcmParamsCheckerOld;
import com.bytedance.android.bcm.impl.config.BcmConfig;
import com.bytedance.android.bcm.impl.jsb.SetBcmParamsHelper;
import com.bytedance.android.bcm.impl.model.BcmPageInfo;
import com.bytedance.android.bcm.impl.monitor.BcmApiCallMonitor;
import com.bytedance.android.bcm.impl.paramcheck.BcmParamsChecker;
import com.bytedance.android.bcm.impl.paramcheck.BcmRuleStore;
import com.bytedance.android.bcm.impl.paramcheck.PageCheckItem;
import com.bytedance.android.bcm.impl.spi.BcmConfigForBtmImpl;
import com.bytedance.android.bcm.impl.spi.BcmConfigForBtmImpl$getChainRecordCallback$1;
import com.bytedance.android.bcm.impl.spi.BcmConfigForBtmImpl$getEnterPageCallback$1;
import com.bytedance.android.bcm.impl.spi.BcmConfigForBtmImpl$getPageShowCallback$1;
import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.android.btm.api.BtmThreadExecutor;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.api.page.lifecycle.AbsBtmPageCallback;
import com.bytedance.android.btm.api.tool.BtmDebugTool;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.btm.api.util.LazySet;
import com.bytedance.android.btm.impl.BtmIdCreator;
import com.bytedance.android.btm.impl.BtmServiceImpl;
import com.bytedance.android.btm.impl.chain.BtmChainRecorder;
import com.bytedance.android.btm.impl.event.BtmEventParamFiller;
import com.bytedance.android.btm.impl.page.BtmPageFinder;
import com.bytedance.android.btm.impl.page.BtmPageRecorder;
import com.bytedance.android.btm.impl.page.lifecycle.layer3.BtmPageLifecycleCallbackV2;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.bytedance.android.btm.impl.page.model.PageInfoStack;
import com.bytedance.android.btm.impl.pageshow.PageShowLog;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.android.btm.impl.thread.ThreadUtils;
import com.bytedance.android.btm.impl.virtualnode.VirtualNodeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.Lazy;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.ALambdaS165S1200000_39;
import kotlin.jvm.internal.ALambdaS21S2000000_9;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class BcmServiceImpl extends AbsBtmPageCallback implements InterfaceC2303361Ez5 {
    public static final BcmServiceImpl INSTANCE = new BcmServiceImpl();
    public static InterfaceC2303241Eyt updateParamsCallback;

    public final InterfaceC2303241Eyt getUpdateParamsCallback() {
        return null;
    }

    public void setPageParams(PageFinder pageFinder, Map<String, ? extends BcmParams> map) {
    }

    public void setUnitParams(PageFinder pageFinder, Map<String, ? extends BcmParams> map) {
    }

    public final void setUpdateParamsCallback(InterfaceC2303241Eyt interfaceC2303241Eyt) {
    }

    @Override // X.InterfaceC2303361Ez5
    public void init() {
        if (BtmSetting.LIZLLL.LIZIZ().LIZ() != 1) {
            return;
        }
        ALogger.INSTANCE.bcmInit("BcmServiceImpl", false, AFLambdaS345S0000000_47.get$arr$(1));
        if (BtmHostDependManager.INSTANCE.getDebug()) {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.bcm.devtool.BcmDevTool");
                Constructor constructor = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredConstructor(new Class[0]);
                Intrinsics.checkExpressionValueIsNotNull(constructor, "constructor");
                constructor.setAccessible(true);
                Object objNewInstance = constructor.newInstance(new Object[0]);
                Method method = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("init", new Class[0]);
                Intrinsics.checkExpressionValueIsNotNull(method, "method");
                method.setAccessible(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, objNewInstance, new Object[0]);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.bc.im.BcmServiceImpl", "in", "java/lang/Throwable", ProfileManager.VERSION);
                ALogger.INSTANCE.bcmInit("BcmServiceImpl", false, new ALambdaS833S0100000_2(th, 0));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        if (!BcmDefaultConfigProvider.LIZ()) {
            C2303741Ezh c2303741Ezh = PageInfoStack.Companion;
            BcmConfigForBtmImpl bcmConfigForBtmImpl = BcmConfigForBtmImpl.LIZ;
            bcmConfigForBtmImpl.getClass();
            C2303181Eyn c2303181Eyn = C2303181Eyn.LIZ;
            c2303741Ezh.getClass();
            PageInfoStack.pageInfoFactory$delegate.setValue(c2303741Ezh, C2303741Ezh.LIZ[0], c2303181Eyn);
            BtmIdCreator btmIdCreator = BtmIdCreator.LJFF;
            BcmConfigForBtmImpl$getEnterPageCallback$1 bcmConfigForBtmImpl$getEnterPageCallback$1 = new BcmConfigForBtmImpl$getEnterPageCallback$1();
            btmIdCreator.getClass();
            LazySet lazySet = BtmIdCreator.LIZLLL;
            KProperty<?>[] kPropertyArr = BtmIdCreator.LIZ;
            lazySet.setValue(btmIdCreator, kPropertyArr[0], bcmConfigForBtmImpl$getEnterPageCallback$1);
            BcmRecorder bcmRecorder = BcmRecorder.LJ;
            BtmIdCreator.LJ.setValue(btmIdCreator, kPropertyArr[1], bcmRecorder);
            VirtualNodeManager virtualNodeManager = VirtualNodeManager.LIZJ;
            virtualNodeManager.getClass();
            VirtualNodeManager.LIZIZ.setValue(virtualNodeManager, VirtualNodeManager.LIZ[0], bcmRecorder);
            Iterator<InterfaceC2303191Eyo> it = bcmConfigForBtmImpl.LIZJ().iterator();
            while (it.hasNext()) {
                InterfaceC2303191Eyo item = it.next();
                Lazy lazy = BtmEventParamFiller.LIZ;
                Intrinsics.checkExpressionValueIsNotNull(item, "item");
                ((CopyOnWriteArrayList) BtmEventParamFiller.LIZ.getValue()).add(item);
            }
            BtmChainRecorder btmChainRecorderLIZJ = C2303321Ez1.LJFF.LIZJ();
            BcmConfigForBtmImpl.LIZ.getClass();
            btmChainRecorderLIZJ.LJIIIIZZ = new BcmConfigForBtmImpl$getChainRecordCallback$1();
            PageShowLog pageShowLog = PageShowLog.LIZLLL;
            BcmConfigForBtmImpl$getPageShowCallback$1 bcmConfigForBtmImpl$getPageShowCallback$1 = new BcmConfigForBtmImpl$getPageShowCallback$1();
            pageShowLog.getClass();
            PageShowLog.LIZIZ.setValue(pageShowLog, PageShowLog.LIZ[0], bcmConfigForBtmImpl$getPageShowCallback$1);
            boolean z = BtmPageLifecycleCallbackV2.LIZ;
            BtmPageLifecycleCallbackV2.LIZ().add(INSTANCE);
            BtmServiceImpl.INSTANCE.setSaveCacheCallback(new C2303031EyY());
        }
        C2304101F0r.LJ.submitCPUTask(new Runnable() { // from class: X.1EyU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BtmSetting btmSetting = BtmSetting.LIZLLL;
                if (btmSetting.LIZIZ().LIZJ().LJFF().LIZ() == 1) {
                    BcmParamsChecker.LIZ.LIZIZ();
                } else if (btmSetting.LIZIZ().LIZJ().LJ()) {
                    BcmParamsCheckerOld.LJII();
                }
                if (!BcmDefaultConfigProvider.LIZ()) {
                    BcmConfig.LIZIZ();
                }
            }
        }, true);
    }

    @Override // X.InterfaceC2303361Ez5
    public void registerExtraChecker(InterfaceC2302101Ex3 interfaceC2302101Ex3) {
        ((ArrayList) BcmParamsCheckerOld.LJIIIIZZ.getValue()).add(interfaceC2302101Ex3);
    }

    public void registerFormatter(InterfaceC2303211Eyq<?> interfaceC2303211Eyq) {
        if (BtmSetting.LIZLLL.LIZIZ().LIZ() != 1) {
            return;
        }
        C2304721F3b.LIZ.put(interfaceC2303211Eyq.id(), interfaceC2303211Eyq);
    }

    public InterfaceC2303211Eyq<?> getFormatter(String str) {
        if (BtmSetting.LIZLLL.LIZIZ().LIZ() != 1 || str == null || str.length() == 0) {
            return null;
        }
        return (InterfaceC2303211Eyq) ((LinkedHashMap) C2304721F3b.LIZ).get(str);
    }

    @Override // com.bytedance.android.btm.api.page.lifecycle.AbsBtmPageCallback, com.bytedance.android.btm.api.page.lifecycle.IBtmPageCallback
    public void onPageDestroyed(Object obj) {
        boolean z = BcmRecorder.LIZ;
        String str = BtmPageRecorder.LIZ;
        PageInfo pageInfoLJII = BtmPageRecorder.LJII(obj);
        if (pageInfoLJII != null) {
            if (BtmSetting.LIZLLL.LIZIZ().LIZIZ().LJIILL() == 1) {
                QmiHandler.removeCallbacksAndMessages2(ThreadUtils.LIZ(), pageInfoLJII.getPageId());
            }
            Iterator it = ((HashSet) BtmPageRecorder.LIZLLL(new ALambdaS934S0100000_50(pageInfoLJII, 1))).iterator();
            while (it.hasNext()) {
                BcmRecorder.LIZIZ.remove(it.next());
            }
            if (!(pageInfoLJII instanceof BcmPageInfo)) {
                pageInfoLJII = null;
            }
            BcmPageInfo bcmPageInfo = (BcmPageInfo) pageInfoLJII;
            if (bcmPageInfo != null) {
                bcmPageInfo.setPageParamsProvider(null);
            }
        }
    }

    public final Triple<Map<String, Object>, Map<String, Object>, Map<String, Object>> filterBcmParams(BcmParams bcmParams) {
        Map<String, Object> map;
        BcmConfig.LIZ();
        List<String> listLIZJ = BcmConfig.LIZ.LIZJ();
        BcmConfig.LIZ();
        List<String> listLIZ = BcmConfig.LIZ.LIZ();
        BcmConfig.LIZ();
        List<String> listLIZIZ = BcmConfig.LIZ.LIZIZ();
        if (bcmParams != null && (map = bcmParams.toMap()) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (!listLIZ.contains(key)) {
                    linkedHashMap.put(key, value);
                }
                if (!listLIZJ.contains(key)) {
                    linkedHashMap2.put(key, value);
                }
                if (listLIZIZ.contains(key)) {
                    linkedHashMap3.put(key, value);
                }
            }
            return new Triple<>(MapsKt__MapsKt.toMap(linkedHashMap), MapsKt__MapsKt.toMap(linkedHashMap2), MapsKt__MapsKt.toMap(linkedHashMap3));
        }
        return new Triple<>(MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap());
    }

    @Override // com.bytedance.android.btm.api.page.lifecycle.AbsBtmPageCallback, com.bytedance.android.btm.api.page.lifecycle.IBtmPageCallback
    public void onPagePaused(Object obj) {
        PageInfo pageInfo;
        PageInfo pageInfo2;
        Map<String, ? extends BcmParams> map;
        Map<String, ? extends BcmParams> map2;
        PageInfo pageInfo3;
        String str = BtmPageRecorder.LIZ;
        PageInfo pageInfoLJII = BtmPageRecorder.LJII(obj);
        if (pageInfoLJII != null) {
            BtmSetting btmSetting = BtmSetting.LIZLLL;
            if (btmSetting.LIZIZ().LIZIZ().LJJIJ() != 1) {
                if (!(pageInfoLJII instanceof BcmPageInfo)) {
                    pageInfo3 = null;
                } else {
                    pageInfo3 = pageInfoLJII;
                }
                BcmPageInfo bcmPageInfo = (BcmPageInfo) pageInfo3;
                if (bcmPageInfo != null) {
                    bcmPageInfo.setPageParamsByProvider(obj);
                }
            }
            boolean z = pageInfoLJII instanceof BcmPageInfo;
            if (!z) {
                pageInfo = null;
            } else {
                pageInfo = pageInfoLJII;
            }
            BcmPageInfo bcmPageInfo2 = (BcmPageInfo) pageInfo;
            if (bcmPageInfo2 != null) {
                if (btmSetting.LIZIZ().LIZJ().LJFF().LIZ() == 1) {
                    BcmRuleStore bcmRuleStore = BcmParamsChecker.LIZ;
                    Map<String, BcmParams> pageParams = bcmPageInfo2.getPageParams();
                    String pageBtm = bcmPageInfo2.getPageBtm();
                    if (pageBtm == null) {
                        pageBtm = "";
                    }
                    BcmParamsChecker.LIZ(new PageCheckItem(pageBtm, bcmPageInfo2.getClassSimpleName(), pageParams));
                } else if (btmSetting.LIZIZ().LIZJ().LJ()) {
                    boolean z2 = BcmParamsCheckerOld.LIZ;
                    BcmPageInfo bcmPageInfoCopy = bcmPageInfo2.copy();
                    if (bcmPageInfoCopy != null) {
                        String latestBtmId = bcmPageInfoCopy.getLatestBtmId();
                        if (latestBtmId == null) {
                            latestBtmId = bcmPageInfoCopy.getLatestPageBtmId();
                        }
                        boolean z3 = BcmRecorder.LIZ;
                        C14W9 c14w9LJ = BcmRecorder.LJ(latestBtmId);
                        if (c14w9LJ != null) {
                            map2 = c14w9LJ.LIZ;
                            map = c14w9LJ.LIZIZ;
                        } else {
                            map = null;
                            map2 = null;
                        }
                        String pageBtm2 = bcmPageInfoCopy.getPageBtm();
                        bcmPageInfoCopy.getBtmPre();
                        final C2302111Ex4 c2302111Ex4 = new C2302111Ex4(latestBtmId, pageBtm2, map2, map);
                        BtmThreadExecutor.DefaultImpls.submitCPUTask$default(C2304101F0r.LJ, new Runnable() { // from class: X.1EyO
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (BtmSetting.LIZLLL.LIZIZ().LIZJ().LJIL()) {
                                    BcmParamsCheckerOld.LJII();
                                }
                                boolean z4 = BcmParamsCheckerOld.LIZ;
                                if (!BcmParamsCheckerOld.LIZIZ) {
                                    if (!((LinkedBlockingQueue) BcmParamsCheckerOld.LJII.getValue()).offer(c2302111Ex4)) {
                                        C2304061F0n.LIZIZ(ReportExperiment.REPORT_RANDOM_MAX, "queue is full", null, null, null, null, 252);
                                    }
                                } else {
                                    while (true) {
                                        Lazy lazy = BcmParamsCheckerOld.LJII;
                                        if (!((AbstractCollection) lazy.getValue()).isEmpty()) {
                                            BcmParamsCheckerOld.LJIIIZ((C2302111Ex4) ((LinkedBlockingQueue) lazy.getValue()).poll());
                                        } else {
                                            BcmParamsCheckerOld.LJIIIZ(c2302111Ex4);
                                            return;
                                        }
                                    }
                                }
                            }
                        }, false, 2, null);
                    }
                }
            }
            boolean z4 = BcmRecorder.LIZ;
            if (btmSetting.LIZIZ().LIZIZ().LJIILL() == 1) {
                ThreadUtils.LIZ().postAtTime(new BcmRecorder$delayAndClearBcmDescription$1(pageInfoLJII), pageInfoLJII.getPageId(), SystemClock.uptimeMillis() + 6000);
            }
            if (!z) {
                pageInfo2 = null;
            } else {
                pageInfo2 = pageInfoLJII;
            }
            BcmPageInfo bcmPageInfo3 = (BcmPageInfo) pageInfo2;
            if (bcmPageInfo3 != null) {
                bcmPageInfo3.setUnitParams(new LinkedHashMap());
            }
            pageInfoLJII.setLatestPageBtmId(null);
            pageInfoLJII.setLatestBtmId(null);
        }
    }

    @Override // X.InterfaceC2303361Ez5
    public boolean setBcmParams(PageFinder pageFinder, Map<String, ? extends Object> map) {
        return SetBcmParamsHelper.LIZ(pageFinder, map);
    }

    @Override // X.InterfaceC2303361Ez5
    public boolean setBcmParamsV2(PageFinder pageFinder, Map<String, ? extends Object> map) {
        return SetBcmParamsHelper.LIZIZ(pageFinder, map);
    }

    @Override // X.InterfaceC2303361Ez5
    public boolean registerPageParamsProvider(PageFinder pageFinder, InterfaceC1175480gaN interfaceC1175480gaN) {
        String str = BtmPageRecorder.LIZ;
        String str2 = BtmPageFinder.LIZ;
        PageInfo pageInfoLJII = BtmPageRecorder.LJII(BtmPageFinder.LIZ(pageFinder));
        if (pageInfoLJII instanceof BcmPageInfo) {
            ((BcmPageInfo) pageInfoLJII).setPageParamsProvider(interfaceC1175480gaN);
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2303361Ez5
    public void configBusiness(String str, C2303171Eym c2303171Eym) {
        if (BtmSetting.LIZLLL.LIZIZ().LIZ() != 1) {
            return;
        }
        Lazy lazy = BcmBusinessManager.LIZ;
        if (str != null && c2303171Eym != null) {
            Map map = (Map) BcmBusinessManager.LIZ.getValue();
            C2303171Eym c2303171Eym2 = new C2303171Eym();
            c2303171Eym2.LIZ = c2303171Eym.LIZ;
            InterfaceC2303211Eyq<?> interfaceC2303211Eyq = c2303171Eym.LIZIZ;
            if (interfaceC2303211Eyq != null) {
                interfaceC2303211Eyq.id();
            }
            c2303171Eym2.LIZIZ = interfaceC2303211Eyq;
            map.put(str, c2303171Eym2);
        }
    }

    public void setPageParamsV2(PageFinder pageFinder, Map<String, ? extends Object> map) {
        if (map != null) {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                Object value = entry.getValue();
                if (value instanceof BcmParams) {
                    INSTANCE.setPageParams(pageFinder, entry.getKey(), (BcmParams) value);
                } else if (value instanceof JSONObject) {
                    INSTANCE.setPageParams(pageFinder, entry.getKey(), BcmParams.Companion.fromJSON((JSONObject) value));
                } else if (value instanceof Map) {
                    INSTANCE.setPageParams(pageFinder, entry.getKey(), BcmParams.Companion.fromMap((Map) value));
                }
            }
        }
    }

    @Override // X.InterfaceC2303361Ez5
    public void setUnitParamsV2(PageFinder pageFinder, Map<String, ? extends Object> map) {
        if (map != null) {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                Object value = entry.getValue();
                if (value instanceof BcmParams) {
                    INSTANCE.setUnitParams(pageFinder, entry.getKey(), (BcmParams) value);
                } else if (value instanceof JSONObject) {
                    INSTANCE.setUnitParams(pageFinder, entry.getKey(), BcmParams.Companion.fromJSON((JSONObject) value));
                } else if (value instanceof Map) {
                    INSTANCE.setUnitParams(pageFinder, entry.getKey(), BcmParams.Companion.fromMap((Map) value));
                }
            }
        }
    }

    @Override // X.InterfaceC2303361Ez5
    public List<Object> getBcmParamValues(String str, String str2) {
        C2302721Ey3 c2302721Ey3LIZ;
        List<Object> listLJFF = null;
        if (BtmSetting.LIZLLL.LIZIZ().LIZJ().LJFF().LIZ() == 1) {
            C2302581Exp c2302581ExpLIZ = BcmParamsChecker.LIZ.LIZ(str);
            if (c2302581ExpLIZ == null || (c2302721Ey3LIZ = c2302581ExpLIZ.LIZ(str2)) == null) {
                return null;
            }
            return c2302721Ey3LIZ.LJI();
        }
        String strLJIIJ = BcmParamsCheckerOld.LJIIJ(str);
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strLJIIJ, new String[]{"."}, false, 0, 6, (Object) null);
        if (listSplit$default.size() != 4 || (listLJFF = BcmParamsCheckerOld.LJFF(strLJIIJ, str2, BcmParamsCheckerOld.LJFF)) == null) {
            if (listSplit$default.size() >= 3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append((String) listSplit$default.get(0));
                sb.append('.');
                sb.append((String) listSplit$default.get(1));
                sb.append('.');
                sb.append((String) listSplit$default.get(2));
                listLJFF = BcmParamsCheckerOld.LJFF(StringBuilderCache.release(sb), str2, BcmParamsCheckerOld.LJI);
                if (listLJFF != null) {
                    return listLJFF;
                }
            }
            if (listSplit$default.size() >= 2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append((String) listSplit$default.get(0));
                sb2.append('.');
                sb2.append((String) listSplit$default.get(1));
                sb2.append(".c0.d0");
                return BcmParamsCheckerOld.LJFF(StringBuilderCache.release(sb2), str2, BcmParamsCheckerOld.LJ);
            }
        }
        return listLJFF;
    }

    @Override // X.InterfaceC2303361Ez5
    public void setPageEventParams(PageFinder pageFinder, Map<String, ? extends Object> map) {
        BcmParams bcmParamsFromMap = BcmParams.Companion.fromMap(map);
        BcmApiCallMonitor.LIZ(bcmParamsFromMap, pageFinder, "setPageEventParams", "");
        String str = BtmPageFinder.LIZ;
        Object objLIZ = BtmPageFinder.LIZ(pageFinder);
        String str2 = BtmPageRecorder.LIZ;
        PageInfo pageInfoLJII = BtmPageRecorder.LJII(objLIZ);
        if (pageInfoLJII == null) {
            monitorPageInfoNotFind("set_page_event_params", pageFinder, "", bcmParamsFromMap, objLIZ);
        }
        checkThread("set_page_event_params", pageFinder, "", bcmParamsFromMap, pageInfoLJII);
        if ((pageInfoLJII instanceof BcmPageInfo) && (!map.isEmpty())) {
            checkPageState(objLIZ, pageInfoLJII, "set_page_event_params", String.valueOf(bcmParamsFromMap));
            BcmPageInfo bcmPageInfo = (BcmPageInfo) pageInfoLJII;
            if (bcmPageInfo.getEventParams() == null) {
                bcmPageInfo.setEventParams(new LinkedHashMap());
            }
            JSONObject jSONObjectBuildJSONObject = BtmExtKt.buildJSONObject(map);
            Iterator<String> itKeys = jSONObjectBuildJSONObject.keys();
            Intrinsics.checkExpressionValueIsNotNull(itKeys, "json.keys()");
            while (itKeys.hasNext()) {
                String it = itKeys.next();
                Map<String, Object> eventParams = bcmPageInfo.getEventParams();
                if (eventParams != null) {
                    Intrinsics.checkExpressionValueIsNotNull(it, "it");
                    eventParams.put(it, jSONObjectBuildJSONObject.get(it));
                }
            }
        }
        ALogger.INSTANCE.bcm("BcmServiceImpl_setPageEventParams", false, new ALambdaS564S0200000_39(pageInfoLJII, bcmParamsFromMap, 0));
    }

    @Override // X.InterfaceC2303361Ez5
    public void setBcmPageParams(PageFinder pageFinder, BcmParams bcmParams, boolean z) {
        if (z) {
            setPageParams(pageFinder, "ecom_entrance", bcmParams);
        } else {
            appendPageParams(pageFinder, "ecom_entrance", bcmParams);
        }
    }

    @Override // X.InterfaceC2303361Ez5
    public void appendPageParams(PageFinder pageFinder, String str, BcmParams bcmParams) {
        BcmParams bcmParams2;
        BcmApiCallMonitor.LIZ(bcmParams, pageFinder, "appendBcmPageParams", str);
        if (BtmSetting.LIZLLL.LIZIZ().LIZ() != 1) {
            return;
        }
        String str2 = BtmPageFinder.LIZ;
        Object objLIZ = BtmPageFinder.LIZ(pageFinder);
        String str3 = BtmPageRecorder.LIZ;
        PageInfo pageInfoLJII = BtmPageRecorder.LJII(objLIZ);
        if (pageInfoLJII == null) {
            monitorPageInfoNotFind("append_page", pageFinder, str, bcmParams, objLIZ);
        }
        checkThread("append_page", pageFinder, str, bcmParams, pageInfoLJII);
        if ((pageInfoLJII instanceof BcmPageInfo) && bcmParams != null && str != null && str.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('\n');
            sb.append(bcmParams);
            checkPageState(objLIZ, pageInfoLJII, "append_page", StringBuilderCache.release(sb));
            checkBcmBizAndKey(pageInfoLJII, str, bcmParams, "appendBcmPageParams", null);
            BcmPageInfo bcmPageInfo = (BcmPageInfo) pageInfoLJII;
            if (bcmPageInfo.getPageParams() == null) {
                bcmPageInfo.setPageParams(new LinkedHashMap());
            }
            Map<String, BcmParams> pageParams = bcmPageInfo.getPageParams();
            if (pageParams != null && (bcmParams2 = pageParams.get(str)) != null) {
                bcmParams2.merge(bcmParams);
            } else {
                Map<String, BcmParams> pageParams2 = bcmPageInfo.getPageParams();
                if (pageParams2 != null) {
                    pageParams2.put(str, bcmParams);
                }
            }
        }
        String pageBtm = null;
        ALogger.INSTANCE.bcm("BcmServiceImpl_appendPageParams", false, new ALambdaS165S1200000_39(pageInfoLJII, str, bcmParams, 0));
        if (BtmHostDependManager.INSTANCE.getDebug()) {
            Triple<Map<String, Object>, Map<String, Object>, Map<String, Object>> tripleFilterBcmParams = filterBcmParams(bcmParams);
            Map<String, Object> first = tripleFilterBcmParams.getFirst();
            Map<String, Object> second = tripleFilterBcmParams.getSecond();
            Map<String, Object> third = tripleFilterBcmParams.getThird();
            BtmDebugTool btmDebugTool = BtmDebugTool.INSTANCE;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("pageType", "setPageParams");
                String pageBtm2 = null;
                if (pageInfoLJII != null) {
                    pageBtm = pageInfoLJII.getPageBtm();
                }
                jSONObject.put("btm", pageBtm);
                if (pageInfoLJII != null) {
                    pageBtm2 = pageInfoLJII.getPageBtm();
                }
                jSONObject.put("page_btm", pageBtm2);
                jSONObject.put("api", "appendPageParams:finder:biz:content");
                jSONObject.put("biz", str);
                jSONObject.put("type", "consume");
                jSONObject.put("noRegisteredParams", first);
                jSONObject.put("noChainParams", second);
                jSONObject.put("bcmBizAllowList", third);
                jSONObject.put("clearOldValue", "false");
                jSONObject.put("classPassName", C1F00.LIZ(pageFinder));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.bc.im.BcmServiceImpl", "appendPageParams", "java/lang/Throwable", ProfileManager.VERSION);
            }
            btmDebugTool.updateSchemaPathInfo(jSONObject);
        }
    }

    @Override // X.InterfaceC2303361Ez5
    public void appendUnitParams(PageFinder pageFinder, String str, BcmParams bcmParams) {
        BcmParams bcmParams2;
        BcmApiCallMonitor.LIZ(bcmParams, pageFinder, "appendBcmUnitParams", str);
        if (BtmSetting.LIZLLL.LIZIZ().LIZ() != 1) {
            return;
        }
        String str2 = BtmPageFinder.LIZ;
        Object objLIZ = BtmPageFinder.LIZ(pageFinder);
        String str3 = BtmPageRecorder.LIZ;
        PageInfo pageInfoLJII = BtmPageRecorder.LJII(objLIZ);
        if (pageInfoLJII == null) {
            monitorPageInfoNotFind("append_unit", pageFinder, str, bcmParams, objLIZ);
        }
        checkThread("append_unit", pageFinder, str, bcmParams, pageInfoLJII);
        if ((pageInfoLJII instanceof BcmPageInfo) && bcmParams != null && str != null && str.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('\n');
            sb.append(bcmParams);
            checkPageState(objLIZ, pageInfoLJII, "append_unit", StringBuilderCache.release(sb));
            checkBcmBizAndKey(pageInfoLJII, str, bcmParams, "appendBcmUnitParams", null);
            BcmPageInfo bcmPageInfo = (BcmPageInfo) pageInfoLJII;
            if (bcmPageInfo.getUnitParams() == null) {
                bcmPageInfo.setUnitParams(new LinkedHashMap());
            }
            Map<String, BcmParams> unitParams = bcmPageInfo.getUnitParams();
            if (unitParams != null && (bcmParams2 = unitParams.get(str)) != null) {
                bcmParams2.merge(bcmParams);
            } else {
                Map<String, BcmParams> unitParams2 = bcmPageInfo.getUnitParams();
                if (unitParams2 != null) {
                    unitParams2.put(str, bcmParams);
                }
            }
        }
        String pageBtm = null;
        ALogger.INSTANCE.bcm("BcmServiceImpl_appendUnitParams", false, new ALambdaS165S1200000_39(pageInfoLJII, str, bcmParams, 1));
        if (BtmHostDependManager.INSTANCE.getDebug()) {
            Triple<Map<String, Object>, Map<String, Object>, Map<String, Object>> tripleFilterBcmParams = filterBcmParams(bcmParams);
            Map<String, Object> first = tripleFilterBcmParams.getFirst();
            Map<String, Object> second = tripleFilterBcmParams.getSecond();
            Map<String, Object> third = tripleFilterBcmParams.getThird();
            BtmDebugTool btmDebugTool = BtmDebugTool.INSTANCE;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("pageType", "setPageParams");
                String pageBtm2 = null;
                if (pageInfoLJII != null) {
                    pageBtm = pageInfoLJII.getPageBtm();
                }
                jSONObject.put("btm", pageBtm);
                if (pageInfoLJII != null) {
                    pageBtm2 = pageInfoLJII.getPageBtm();
                }
                jSONObject.put("page_btm", pageBtm2);
                jSONObject.put("api", "appendUnitParams:finder:biz:content");
                jSONObject.put("type", "consume");
                jSONObject.put("noRegisteredParams", first);
                jSONObject.put("noChainParams", second);
                jSONObject.put("bcmBizAllowList", third);
                jSONObject.put("biz", str);
                jSONObject.put("clearOldValue", "false");
                jSONObject.put("classPassName", C1F00.LIZ(pageFinder));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.bc.im.BcmServiceImpl", "appendUnitParams", "java/lang/Throwable", ProfileManager.VERSION);
            }
            btmDebugTool.updateSchemaPathInfo(jSONObject);
        }
    }

    @Override // X.InterfaceC2303361Ez5
    public void setPageParams(PageFinder pageFinder, String str, BcmParams bcmParams) {
        BcmApiCallMonitor.LIZ(bcmParams, pageFinder, "setBcmPageParams", str);
        BtmSetting btmSetting = BtmSetting.LIZLLL;
        if (btmSetting.LIZIZ().LIZ() != 1) {
            return;
        }
        if (btmSetting.LIZIZ().LIZJ().LIZJ() > 0) {
            ALogger.INSTANCE.btmApi("BcmServiceImpl_setPageParams", false, new ALambdaS881S0100000_50(new Throwable(), 3));
        }
        String str2 = BtmPageFinder.LIZ;
        Object objLIZ = BtmPageFinder.LIZ(pageFinder);
        String str3 = BtmPageRecorder.LIZ;
        PageInfo pageInfoLJII = BtmPageRecorder.LJII(objLIZ);
        if (pageInfoLJII == null) {
            monitorPageInfoNotFind("set_page", pageFinder, str, bcmParams, objLIZ);
        }
        checkThread("set_page", pageFinder, str, bcmParams, pageInfoLJII);
        if ((pageInfoLJII instanceof BcmPageInfo) && bcmParams != null && str != null && str.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('\n');
            sb.append(bcmParams);
            checkPageState(objLIZ, pageInfoLJII, "set_page", StringBuilderCache.release(sb));
            checkBcmBizAndKey(pageInfoLJII, str, bcmParams, "setBcmPageParams", null);
            BcmPageInfo bcmPageInfo = (BcmPageInfo) pageInfoLJII;
            if (bcmPageInfo.getPageParams() == null) {
                bcmPageInfo.setPageParams(new LinkedHashMap());
            }
            Map<String, BcmParams> pageParams = bcmPageInfo.getPageParams();
            if (pageParams != null) {
                pageParams.put(str, bcmParams);
            }
        }
        String pageBtm = null;
        ALogger.INSTANCE.bcm("BcmServiceImpl_setPageParams", false, new ALambdaS165S1200000_39(pageInfoLJII, str, bcmParams, 2));
        if (BtmHostDependManager.INSTANCE.getDebug()) {
            Triple<Map<String, Object>, Map<String, Object>, Map<String, Object>> tripleFilterBcmParams = filterBcmParams(bcmParams);
            Map<String, Object> first = tripleFilterBcmParams.getFirst();
            Map<String, Object> second = tripleFilterBcmParams.getSecond();
            Map<String, Object> third = tripleFilterBcmParams.getThird();
            BtmDebugTool btmDebugTool = BtmDebugTool.INSTANCE;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("pageType", "setPageParams");
                String pageBtm2 = null;
                if (pageInfoLJII != null) {
                    pageBtm = pageInfoLJII.getPageBtm();
                }
                jSONObject.put("btm", pageBtm);
                if (pageInfoLJII != null) {
                    pageBtm2 = pageInfoLJII.getPageBtm();
                }
                jSONObject.put("page_btm", pageBtm2);
                jSONObject.put("api", "setPageParams:finder:biz:content");
                jSONObject.put("type", "consume");
                jSONObject.put("noRegisteredParams", first);
                jSONObject.put("noChainParams", second);
                jSONObject.put("bcmBizAllowList", third);
                jSONObject.put("clearOldValue", "true");
                jSONObject.put("biz", str);
                jSONObject.put("classPassName", C1F00.LIZ(pageFinder));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.bc.im.BcmServiceImpl", "setPageParams", "java/lang/Throwable", ProfileManager.VERSION);
            }
            btmDebugTool.updateSchemaPathInfo(jSONObject);
        }
    }

    @Override // X.InterfaceC2303361Ez5
    public void setUnitParams(PageFinder pageFinder, String str, BcmParams bcmParams) {
        BcmApiCallMonitor.LIZ(bcmParams, pageFinder, "setBcmUnitParams", str);
        BtmSetting btmSetting = BtmSetting.LIZLLL;
        if (btmSetting.LIZIZ().LIZ() != 1) {
            return;
        }
        if (btmSetting.LIZIZ().LIZJ().LIZJ() > 0) {
            ALogger.INSTANCE.btmApi("BcmServiceImpl_setUnitParams", false, new ALambdaS881S0100000_50(new Throwable(), 4));
        }
        String str2 = BtmPageFinder.LIZ;
        Object objLIZ = BtmPageFinder.LIZ(pageFinder);
        if (objLIZ == null) {
            objLIZ = C20308514Rs.LIZ();
        }
        String str3 = BtmPageRecorder.LIZ;
        PageInfo pageInfoLJII = BtmPageRecorder.LJII(objLIZ);
        if (pageInfoLJII == null) {
            monitorPageInfoNotFind("set_unit", pageFinder, str, bcmParams, objLIZ);
        }
        checkThread("set_unit", pageFinder, str, bcmParams, pageInfoLJII);
        if ((pageInfoLJII instanceof BcmPageInfo) && bcmParams != null && str != null && str.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('\n');
            sb.append(bcmParams);
            checkPageState(objLIZ, pageInfoLJII, "set_unit", StringBuilderCache.release(sb));
            checkBcmBizAndKey(pageInfoLJII, str, bcmParams, "setBcmUnitParams", null);
            BcmPageInfo bcmPageInfo = (BcmPageInfo) pageInfoLJII;
            if (bcmPageInfo.getUnitParams() == null) {
                bcmPageInfo.setUnitParams(new LinkedHashMap());
            }
            Map<String, BcmParams> unitParams = bcmPageInfo.getUnitParams();
            if (unitParams != null) {
                unitParams.put(str, bcmParams);
            }
        }
        String pageBtm = null;
        ALogger.INSTANCE.bcm("BcmServiceImpl_setUnitParams", false, new ALambdaS165S1200000_39(pageInfoLJII, str, bcmParams, 3));
        if (BtmHostDependManager.INSTANCE.getDebug()) {
            Triple<Map<String, Object>, Map<String, Object>, Map<String, Object>> tripleFilterBcmParams = filterBcmParams(bcmParams);
            Map<String, Object> first = tripleFilterBcmParams.getFirst();
            Map<String, Object> second = tripleFilterBcmParams.getSecond();
            Map<String, Object> third = tripleFilterBcmParams.getThird();
            BtmDebugTool btmDebugTool = BtmDebugTool.INSTANCE;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("pageType", "setPageParams");
                String pageBtm2 = null;
                if (pageInfoLJII != null) {
                    pageBtm = pageInfoLJII.getPageBtm();
                }
                jSONObject.put("btm", pageBtm);
                if (pageInfoLJII != null) {
                    pageBtm2 = pageInfoLJII.getPageBtm();
                }
                jSONObject.put("page_btm", pageBtm2);
                jSONObject.put("api", "setUnitParams:finder:biz:content");
                jSONObject.put("type", "consume");
                jSONObject.put("noRegisteredParams", first);
                jSONObject.put("noChainParams", second);
                jSONObject.put("bcmBizAllowList", third);
                jSONObject.put("biz", str);
                jSONObject.put("clearOldValue", "true");
                jSONObject.put("classPassName", C1F00.LIZ(pageFinder));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.bc.im.BcmServiceImpl", "setUnitParams", "java/lang/Throwable", ProfileManager.VERSION);
            }
            btmDebugTool.updateSchemaPathInfo(jSONObject);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002a A[PHI: r2
      0x002a: PHI (r2v3 java.lang.String) = (r2v0 java.lang.String), (r2v4 java.lang.String) binds: [B:21:0x0057, B:11:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005a A[PHI: r2
      0x005a: PHI (r2v1 java.lang.String) = (r2v0 java.lang.String), (r2v3 java.lang.String) binds: [B:21:0x0057, B:13:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void checkPageState(java.lang.Object r17, com.bytedance.android.btm.impl.page.model.PageInfo r18, final java.lang.String r19, java.lang.String r20) {
        /*
            r16 = this;
            java.lang.String r0 = com.bytedance.android.btm.impl.page.BtmPageRecorder.LIZ
            com.bytedance.android.btm.impl.page.model.PageInfoStack r4 = com.bytedance.android.btm.impl.page.BtmPageRecorder.LJIIIIZZ(r17)
            if (r4 == 0) goto L18
            com.bytedance.android.btm.api.BtmPageLifecycle$State r1 = r4.getPageState()
            com.bytedance.android.btm.api.BtmPageLifecycle$State r0 = com.bytedance.android.btm.api.BtmPageLifecycle.State.RESUMED
            if (r1 == r0) goto L55
            com.bytedance.android.btm.api.BtmPageLifecycle$State r1 = r4.getPageState()
            com.bytedance.android.btm.api.BtmPageLifecycle$State r0 = com.bytedance.android.btm.api.BtmPageLifecycle.State.CREATED
            if (r1 == r0) goto L55
        L18:
            java.lang.Object r0 = X.C20308514Rs.LIZ()
            com.bytedance.android.btm.impl.page.model.PageInfo r0 = com.bytedance.android.btm.impl.page.BtmPageRecorder.LJII(r0)
            java.lang.String r3 = "null"
            if (r0 == 0) goto L56
            java.lang.String r2 = r0.getPageBtm()
            if (r2 == 0) goto L56
        L2a:
            java.lang.String r1 = r0.getClassName()
            if (r1 == 0) goto L5a
        L30:
            if (r4 == 0) goto L39
            com.bytedance.android.btm.api.BtmPageLifecycle$State r0 = r4.getPageState()
            if (r0 == 0) goto L39
            r3 = r0
        L39:
            com.bytedance.android.btm.impl.monitor.BtmMonitor r4 = com.bytedance.android.btm.impl.monitor.BtmMonitor.LIZJ
            r5 = 3004(0xbbc, float:4.21E-42)
            java.lang.String r6 = java.lang.String.valueOf(r20)
            r7 = 0
            r9 = 0
            com.bytedance.android.bcm.impl.BcmServiceImpl$checkPageState$1 r14 = new com.bytedance.android.bcm.impl.BcmServiceImpl$checkPageState$1
            r0 = r19
            r14.<init>()
            r15 = 500(0x1f4, float:7.0E-43)
            r8 = r18
            r10 = r9
            r11 = r7
            r12 = r9
            r13 = r7
            com.bytedance.android.btm.impl.monitor.BtmMonitor.LJFF(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
        L55:
            return
        L56:
            r2 = r3
            if (r0 == 0) goto L5a
            goto L2a
        L5a:
            r1 = r3
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.bcm.impl.BcmServiceImpl.checkPageState(java.lang.Object, com.bytedance.android.btm.impl.page.model.PageInfo, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005b  */
    @Override // X.InterfaceC2303361Ez5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.android.bcm.api.model.BcmRawChain getBcmChainByFinder(com.bytedance.android.btm.api.model.PageFinder r9, java.util.List<java.lang.String> r10, int r11, boolean r12) {
        /*
            r8 = this;
            java.lang.String r0 = "getBcmFullParamsForKey"
            r3 = 0
            com.bytedance.android.bcm.impl.monitor.BcmApiCallMonitor.LIZIZ(r0, r9, r10, r3)
            com.bytedance.android.btm.impl.setting.BtmSetting r0 = com.bytedance.android.btm.impl.setting.BtmSetting.LIZLLL
            X.1Ez3 r0 = r0.LIZIZ()
            int r1 = r0.LIZ()
            r0 = 1
            if (r1 == r0) goto L14
            return r3
        L14:
            com.bytedance.android.bcm.impl.chain.BcmChainProvider r0 = com.bytedance.android.bcm.impl.chain.BcmChainProvider.LIZ
            com.bytedance.android.bcm.api.model.BcmRawChain r7 = r0.LIZ(r9, r10, r11)
            if (r7 == 0) goto L37
            if (r12 == 0) goto L21
            com.bytedance.android.bcm.impl.chain.ChainUtilsKt.LIZ(r7)
        L21:
            com.bytedance.android.btm.api.BtmHostDependManager r0 = com.bytedance.android.btm.api.BtmHostDependManager.INSTANCE
            boolean r0 = r0.getDebug()
            if (r0 == 0) goto L6d
            if (r7 == 0) goto L2f
            org.json.JSONObject r3 = r7.toJSON()
        L2f:
            com.bytedance.android.btm.api.tool.BtmDebugTool r6 = com.bytedance.android.btm.api.tool.BtmDebugTool.INSTANCE
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            goto L39
        L37:
            r7 = r3
            goto L21
        L39:
            java.lang.String r2 = "title"
            if (r7 == 0) goto L5b
            java.util.List r1 = r7.getList()     // Catch: java.lang.Throwable -> L5e
            if (r1 == 0) goto L5b
            r0 = 0
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r1, r0)     // Catch: java.lang.Throwable -> L5e
            com.bytedance.android.bcm.api.model.BcmRawChain$Item r0 = (com.bytedance.android.bcm.api.model.BcmRawChain.Item) r0     // Catch: java.lang.Throwable -> L5e
            if (r0 == 0) goto L5b
            java.lang.String r0 = r0.getBtm()     // Catch: java.lang.Throwable -> L5e
            if (r0 == 0) goto L5b
        L52:
            r5.put(r2, r0)     // Catch: java.lang.Throwable -> L5e
            java.lang.String r0 = "bcmChain"
            r5.put(r0, r3)     // Catch: java.lang.Throwable -> L5e
            goto L6a
        L5b:
            java.lang.String r0 = "null"
            goto L52
        L5e:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.bc.im.BcmServiceImpl"
            java.lang.String r2 = "getBcmChainByFinder"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L6a:
            r6.updateBcmChainInfo(r5)
        L6d:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.bcm.impl.BcmServiceImpl.getBcmChainByFinder(com.bytedance.android.btm.api.model.PageFinder, java.util.List, int, boolean):com.bytedance.android.bcm.api.model.BcmRawChain");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0056  */
    @Override // X.InterfaceC2303361Ez5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.android.bcm.api.model.BcmRawChain getBcmChainByToken(java.lang.String r9, java.util.List<java.lang.String> r10, int r11, boolean r12) {
        /*
            r8 = this;
            com.bytedance.android.btm.impl.setting.BtmSetting r0 = com.bytedance.android.btm.impl.setting.BtmSetting.LIZLLL
            X.1Ez3 r0 = r0.LIZIZ()
            int r1 = r0.LIZ()
            r0 = 1
            r3 = 0
            if (r1 == r0) goto Lf
            return r3
        Lf:
            com.bytedance.android.bcm.impl.chain.BcmChainProvider r0 = com.bytedance.android.bcm.impl.chain.BcmChainProvider.LIZ
            r2 = 0
            com.bytedance.android.bcm.api.model.BcmRawChain r7 = r0.LIZLLL(r11, r9, r10, r2)
            if (r7 == 0) goto L33
            if (r12 == 0) goto L1d
            com.bytedance.android.bcm.impl.chain.ChainUtilsKt.LIZ(r7)
        L1d:
            com.bytedance.android.btm.api.BtmHostDependManager r0 = com.bytedance.android.btm.api.BtmHostDependManager.INSTANCE
            boolean r0 = r0.getDebug()
            if (r0 == 0) goto L68
            if (r7 == 0) goto L2b
            org.json.JSONObject r3 = r7.toJSON()
        L2b:
            com.bytedance.android.btm.api.tool.BtmDebugTool r6 = com.bytedance.android.btm.api.tool.BtmDebugTool.INSTANCE
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            goto L35
        L33:
            r7 = r3
            goto L1d
        L35:
            java.lang.String r1 = "title"
            if (r7 == 0) goto L56
            java.util.List r0 = r7.getList()     // Catch: java.lang.Throwable -> L59
            if (r0 == 0) goto L56
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r0, r2)     // Catch: java.lang.Throwable -> L59
            com.bytedance.android.bcm.api.model.BcmRawChain$Item r0 = (com.bytedance.android.bcm.api.model.BcmRawChain.Item) r0     // Catch: java.lang.Throwable -> L59
            if (r0 == 0) goto L56
            java.lang.String r0 = r0.getBtm()     // Catch: java.lang.Throwable -> L59
            if (r0 == 0) goto L56
        L4d:
            r5.put(r1, r0)     // Catch: java.lang.Throwable -> L59
            java.lang.String r0 = "bcmChain"
            r5.put(r0, r3)     // Catch: java.lang.Throwable -> L59
            goto L65
        L56:
            java.lang.String r0 = "null"
            goto L4d
        L59:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.bc.im.BcmServiceImpl"
            java.lang.String r2 = "getBcmChainByToken"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L65:
            r6.updateBcmChainInfo(r5)
        L68:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.bcm.impl.BcmServiceImpl.getBcmChainByToken(java.lang.String, java.util.List, int, boolean):com.bytedance.android.bcm.api.model.BcmRawChain");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0165  */
    @Override // X.InterfaceC2303361Ez5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.android.bcm.api.model.BcmRawChain getBcmChainByBtmModel(com.bytedance.android.btm.api.model.BtmModel r22, java.util.List<java.lang.String> r23, int r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.bcm.impl.BcmServiceImpl.getBcmChainByBtmModel(com.bytedance.android.btm.api.model.BtmModel, java.util.List, int, boolean):com.bytedance.android.bcm.api.model.BcmRawChain");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0047 A[PHI: r14
      0x0047: PHI (r14v1 java.lang.String) = (r14v0 java.lang.String), (r14v3 java.lang.String) binds: [B:13:0x0044, B:9:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a A[PHI: r14
      0x001a: PHI (r14v3 java.lang.String) = (r14v0 java.lang.String), (r14v4 java.lang.String) binds: [B:13:0x0044, B:7:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void checkThread(java.lang.String r18, com.bytedance.android.btm.api.model.PageFinder r19, java.lang.String r20, com.bytedance.android.bcm.api.model.BcmParams r21, com.bytedance.android.btm.impl.page.model.PageInfo r22) {
        /*
            r17 = this;
            boolean r0 = com.bytedance.android.btm.impl.thread.ThreadUtils.LIZIZ()
            if (r0 != 0) goto L42
            java.lang.String r0 = com.bytedance.android.btm.impl.page.BtmPageRecorder.LIZ
            java.lang.Object r0 = X.C20308514Rs.LIZ()
            com.bytedance.android.btm.impl.page.model.PageInfo r1 = com.bytedance.android.btm.impl.page.BtmPageRecorder.LJII(r0)
            java.lang.String r0 = "null"
            if (r1 == 0) goto L43
            java.lang.String r14 = r1.getPageBtm()
            if (r14 == 0) goto L43
        L1a:
            java.lang.String r15 = r1.getClassName()
            if (r15 == 0) goto L47
        L20:
            com.bytedance.android.btm.impl.monitor.BtmMonitor r0 = com.bytedance.android.btm.impl.monitor.BtmMonitor.LIZJ
            r1 = 2027(0x7eb, float:2.84E-42)
            r3 = 0
            java.lang.String r2 = java.lang.String.valueOf(r21)
            r5 = 0
            kotlin.jvm.internal.ALambdaS4S4100000_50 r10 = new kotlin.jvm.internal.ALambdaS4S4100000_50
            r16 = 0
            r13 = r20
            r12 = r19
            r11 = r18
            r10.<init>(r11, r12, r13, r14, r15, r16)
            r11 = 500(0x1f4, float:7.0E-43)
            r4 = r22
            r6 = r5
            r7 = r3
            r8 = r5
            r9 = r3
            com.bytedance.android.btm.impl.monitor.BtmMonitor.LJFF(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
        L42:
            return
        L43:
            r14 = r0
            if (r1 == 0) goto L47
            goto L1a
        L47:
            r15 = r0
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.bcm.impl.BcmServiceImpl.checkThread(java.lang.String, com.bytedance.android.btm.api.model.PageFinder, java.lang.String, com.bytedance.android.bcm.api.model.BcmParams, com.bytedance.android.btm.impl.page.model.PageInfo):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020 A[PHI: r12
      0x0020: PHI (r12v3 java.lang.String) = (r12v0 java.lang.String), (r12v4 java.lang.String) binds: [B:15:0x0045, B:9:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0048 A[PHI: r12
      0x0048: PHI (r12v1 java.lang.String) = (r12v0 java.lang.String), (r12v3 java.lang.String) binds: [B:15:0x0045, B:11:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void monitorPageInfoNotFind(final java.lang.String r15, final com.bytedance.android.btm.api.model.PageFinder r16, final java.lang.String r17, final com.bytedance.android.bcm.api.model.BcmParams r18, java.lang.Object r19) {
        /*
            r14 = this;
            java.lang.String r1 = "null"
            if (r19 == 0) goto L4a
            java.lang.Class r0 = r19.getClass()
            java.lang.String r8 = r0.getCanonicalName()
            if (r8 == 0) goto L4a
        Le:
            java.lang.String r0 = com.bytedance.android.btm.impl.page.BtmPageRecorder.LIZ
            java.lang.Object r0 = X.C20308514Rs.LIZ()
            com.bytedance.android.btm.impl.page.model.PageInfo r0 = com.bytedance.android.btm.impl.page.BtmPageRecorder.LJII(r0)
            if (r0 == 0) goto L44
            java.lang.String r12 = r0.getPageBtm()
            if (r12 == 0) goto L44
        L20:
            java.lang.String r13 = r0.getClassName()
            if (r13 == 0) goto L48
        L26:
            com.bytedance.android.btm.impl.monitor.BtmMonitor r0 = com.bytedance.android.btm.impl.monitor.BtmMonitor.LIZJ
            r1 = 3007(0xbbf, float:4.214E-42)
            r9 = r18
            java.lang.String r2 = java.lang.String.valueOf(r9)
            r3 = 0
            r5 = 0
            com.bytedance.android.bcm.impl.BcmServiceImpl$monitorPageInfoNotFind$1 r6 = new com.bytedance.android.bcm.impl.BcmServiceImpl$monitorPageInfoNotFind$1
            r11 = r17
            r10 = r16
            r7 = r15
            r6.<init>()
            r7 = 28
            r4 = r3
            r8 = r3
            com.bytedance.android.btm.api.inner.IMonitor.DefaultImpls.monitor$default(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return
        L44:
            r12 = r1
            if (r0 == 0) goto L48
            goto L20
        L48:
            r13 = r1
            goto L26
        L4a:
            r8 = r1
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.bcm.impl.BcmServiceImpl.monitorPageInfoNotFind(java.lang.String, com.bytedance.android.btm.api.model.PageFinder, java.lang.String, com.bytedance.android.bcm.api.model.BcmParams, java.lang.Object):void");
    }

    public final void checkBcmBizAndKey(PageInfo pageInfo, String str, BcmParams bcmParams, final String str2, String str3) {
        List<String> listLIZ;
        boolean z;
        List<String> listLIZJ;
        String pageBtm;
        BtmSetting btmSetting = BtmSetting.LIZLLL;
        C2303141Eyj c2303141EyjLIZLLL = btmSetting.LIZIZ().LIZJ().LIZLLL();
        if (c2303141EyjLIZLLL.LIZLLL() == 1 || c2303141EyjLIZLLL.LJ() == 1) {
            boolean z2 = false;
            if (str != null && str.length() != 0 && bcmParams != null) {
                if (c2303141EyjLIZLLL.LJ() == 1) {
                    BcmConfig.LIZ();
                    listLIZ = BcmConfig.LIZ.LIZIZ();
                } else {
                    listLIZ = c2303141EyjLIZLLL.LIZ();
                }
                if ((!listLIZ.isEmpty()) && !listLIZ.contains(str)) {
                    z = true;
                } else {
                    z = false;
                }
                String pageBtm2 = null;
                if (z) {
                    if (c2303141EyjLIZLLL.LIZIZ() != 0) {
                        BcmParams.reset$default(bcmParams, null, 1, null);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str2);
                    sb.append(" call failed! new biz：");
                    sb.append(str);
                    sb.append(" cannot be added");
                    String strRelease = StringBuilderCache.release(sb);
                    if (pageInfo != null) {
                        pageBtm = pageInfo.getPageBtm();
                    } else {
                        pageBtm = null;
                    }
                    C2304061F0n.LIZIZ(3012, strRelease, null, pageBtm, null, new ALambdaS21S2000000_9(str, str2, 0), 116);
                }
                if (c2303141EyjLIZLLL.LJ() == 1) {
                    BcmConfig.LIZ();
                    listLIZJ = BcmConfig.LIZ.LIZ();
                } else {
                    listLIZJ = c2303141EyjLIZLLL.LIZJ();
                }
                if (!listLIZJ.isEmpty()) {
                    if (btmSetting.LIZIZ().LIZJ().LIZLLL().LIZIZ() != 0) {
                        z2 = true;
                    }
                    Iterator<Map.Entry<String, Object>> it = bcmParams.toMap().entrySet().iterator();
                    final ArrayList arrayList = new ArrayList();
                    while (it.hasNext()) {
                        Map.Entry<String, Object> next = it.next();
                        if (!listLIZJ.contains(next.getKey())) {
                            if (z2) {
                                it.remove();
                            }
                            arrayList.add(next.getKey());
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        if (pageInfo != null) {
                            pageBtm2 = pageInfo.getPageBtm();
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str2);
                        sb2.append(" call failed! these keys are not registered：");
                        sb2.append(arrayList);
                        C2304061F0n.LIZIZ(3013, StringBuilderCache.release(sb2), str3, pageBtm2, null, new Function1<JSONObject, Unit>() { // from class: com.bytedance.android.bcm.impl.BcmServiceImpl.checkBcmBizAndKey.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) throws JSONException {
                                JSONObject jSONObject2 = jSONObject;
                                jSONObject2.put("keys", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                                jSONObject2.put("api", str2);
                                String str4 = "page";
                                if (!StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "page", false, 2, (Object) null)) {
                                    str4 = "unit";
                                }
                                jSONObject2.put("type", str4);
                                return Unit.INSTANCE;
                            }
                        }, 112);
                    }
                }
            }
        }
    }
}
