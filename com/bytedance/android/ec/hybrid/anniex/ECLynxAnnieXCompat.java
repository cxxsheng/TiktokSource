package com.bytedance.android.ec.hybrid.anniex;

import O.O;
import X.C0JY7;
import X.C0N0Q;
import X.C0N0T;
import X.C0N0Y;
import X.C0N10;
import X.C0N9X;
import X.C0NAX;
import X.C0NB3;
import X.C0NBD;
import X.C1520830pZO;
import X.C587420Mu9;
import X.C590420Myz;
import X.C592370N5c;
import X.C593800NAp;
import X.C593840NAt;
import X.C593860NAv;
import X.C593870NAw;
import X.C593880NAx;
import X.C593890NAy;
import X.C593910NBa;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.base.service.AnnieXLynxOptimizeService;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.AnnieXLynxModelKt;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.ec.hybrid.anniex.ECLynxAnnieXCompat;
import com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam;
import com.bytedance.android.ec.hybrid.card.api.ECLynxSsrParam;
import com.bytedance.android.ec.hybrid.card.bridge.AppendEntranceInfoBridge;
import com.bytedance.android.ec.hybrid.card.bridge.BstSendBstExposureEventBridge;
import com.bytedance.android.ec.hybrid.card.bridge.CreateBtmChainBridge;
import com.bytedance.android.ec.hybrid.card.bridge.ECBridgeMethodFinder;
import com.bytedance.android.ec.hybrid.card.bridge.LynxSubscribeEventBridge;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxAnnieXBridgeRegistry;
import com.bytedance.android.ec.hybrid.data.gecko.HybridForestLoader;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.monitorV2.lynx.LynxViewMonitor;
import com.bytedance.android.shopping.verse.api.IVerseService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.device.UIUtils;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.platform.lynx.LynxBDXBridge;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.lynx.tasm.LynxGroup;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.lynx.tasm.behavior.Behavior;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS84S1300000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECLynxAnnieXCompat {
    public static volatile Integer LIZLLL;
    public static Pair<Boolean, ? extends List<C1520830pZO>> LJII;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(28));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(29));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(32));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(31));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(27));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(30));

    public static boolean LJIIJ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static void LJFF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (((Boolean) LIZIZ.getValue()).booleanValue()) {
            AnnieX.INSTANCE.ensureLynxInitialized(context);
        }
    }

    public static ThreadStrategyForRendering LJIIL(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return ThreadStrategyForRendering.ALL_ON_UI;
                }
                return ThreadStrategyForRendering.MULTI_THREADS;
            }
            return ThreadStrategyForRendering.PART_ON_LAYOUT;
        }
        return ThreadStrategyForRendering.MOST_ON_TASM;
    }

    public static void LIZIZ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(AnnieX.INSTANCE, "<this>");
        Lazy lazy = AnnieXLynxOptimizeService.LIZ;
        synchronized (AnnieXLynxOptimizeService.LIZ()) {
            HashMap map = (HashMap) AnnieXLynxOptimizeService.LIZ().get("annie_ecommerce");
            if (map != null) {
            }
        }
    }

    public static ContextProviderFactory LJI(int i) {
        Object obj;
        if (!ECLynxAnnieXExperiment.LIZJ() || (obj = ((ConcurrentHashMap) LJFF.getValue()).get(Integer.valueOf(i))) == null) {
            return null;
        }
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        contextProviderFactory.registerHolder(TemplateBundle.class, obj);
        return contextProviderFactory;
    }

    public static void LJIJ(C593800NAp processParam) {
        String str;
        Intrinsics.checkNotNullParameter(processParam, "processParam");
        if (processParam.LJIILJJIL == null) {
            C0NB3 c0nb3 = new C0NB3();
            c0nb3.LIZ = processParam;
            ECLynxLoadParam eCLynxLoadParam = processParam.LJIIL;
            String str2 = null;
            if (eCLynxLoadParam != null) {
                str = eCLynxLoadParam.LIZLLL;
            } else {
                str = null;
            }
            C0N9X c0n9x = new C0N9X(c0nb3, str);
            if (eCLynxLoadParam != null) {
                str2 = eCLynxLoadParam.LJIJ;
            }
            ECEventCenter eCEventCenter = ECEventCenter.LIZ;
            if (str2 == null) {
                str2 = "";
            }
            ECEventCenter.registerJsEventSubscriber$default("ec.updateGlobalProps", c0n9x, str2, 0L, null, 24, null);
            processParam.LJIILJJIL = c0n9x;
        }
    }

    public static void LIZJ(String schema) {
        List list;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(AnnieX.INSTANCE, "<this>");
        Lazy lazy = AnnieXLynxOptimizeService.LIZ;
        synchronized (AnnieXLynxOptimizeService.LIZIZ()) {
            HashMap map = (HashMap) AnnieXLynxOptimizeService.LIZIZ().get("annie_ecommerce");
            if (map != null) {
                list = (List) map.remove(schema);
            } else {
                list = null;
            }
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((LynxView) it.next()).destroy();
            }
            list.clear();
        }
    }

    public static AnnieXLynxModel LJIIJJI(String schema) {
        AnnieXLynxModel annieXLynxModel;
        List list;
        boolean z;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(AnnieX.INSTANCE, "<this>");
        Lazy lazy = AnnieXLynxOptimizeService.LIZ;
        new Ref.ObjectRef();
        synchronized (AnnieXLynxOptimizeService.LIZ()) {
            HashMap map = (HashMap) AnnieXLynxOptimizeService.LIZ().get("annie_ecommerce");
            annieXLynxModel = null;
            if (map != null && (list = (List) map.get(schema)) != null) {
                if (!list.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (Boolean.valueOf(z).booleanValue()) {
                    annieXLynxModel = (AnnieXLynxModel) list.remove(0);
                }
            }
        }
        return annieXLynxModel;
    }

    public static TemplateData LJIIIIZZ(String str, Map map) {
        TemplateData templateDataFromString = TemplateData.fromString(str);
        Intrinsics.checkNotNullExpressionValue(templateDataFromString, "fromString(...)");
        for (Map.Entry entry : map.entrySet()) {
            templateDataFromString.put((String) entry.getKey(), entry.getValue());
        }
        return templateDataFromString;
    }

    public static void LJIILJJIL(AnnieXLynxModel lynxModel, C593800NAp processParam) {
        Intrinsics.checkNotNullParameter(lynxModel, "lynxModel");
        Intrinsics.checkNotNullParameter(processParam, "processParam");
        processParam.LJIIIIZZ = lynxModel.getLynxViewBuilderParams().LJIIZILJ;
        processParam.LJIIIZ = lynxModel.getLynxViewBuilderParams().LJIJ;
        processParam.LJIIJJI = lynxModel.getLynxViewBuilderParams().LIZIZ.id();
    }

    public static void LIZ(AnnieXLynxView lynxView, ECLynxLoadParam loadParam) {
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        Intrinsics.checkNotNullParameter(loadParam, "loadParam");
        Map<String, String> map = loadParam.LJIJJ;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                LynxViewMonitor.Companion.getINSTANCE().LIZ(lynxView, entry.getKey(), entry.getValue());
            }
        }
        LynxViewMonitor.Companion.getINSTANCE().LIZ(lynxView, "gecko_offline_version", String.valueOf(HybridForestLoader.INSTANCE.LIZ(loadParam.LIZLLL)));
    }

    public static TemplateData LJIIIZ(List list, Map map) {
        Set<Map.Entry> setEntrySet;
        TemplateData templateDataFromString = null;
        if (list.isEmpty()) {
            return null;
        }
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj;
            if (i == 0) {
                templateDataFromString = TemplateData.fromString(str);
            } else {
                TemplateData templateDataFromString2 = TemplateData.fromString(str);
                Intrinsics.checkNotNullExpressionValue(templateDataFromString2, "fromString(...)");
                if (templateDataFromString != null) {
                    templateDataFromString.updateWithTemplateData(templateDataFromString2);
                }
            }
            i = i2;
        }
        if (templateDataFromString != null && map != null && (setEntrySet = map.entrySet()) != null) {
            for (Map.Entry entry : setEntrySet) {
                templateDataFromString.put((String) entry.getKey(), entry.getValue());
            }
        }
        return templateDataFromString;
    }

    public static void LJIIZILJ(AnnieXLynxModel lynxModel, String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(lynxModel, "lynxModel");
        Intrinsics.checkNotNullParameter(AnnieX.INSTANCE, "<this>");
        Lazy lazy = AnnieXLynxOptimizeService.LIZ;
        synchronized (AnnieXLynxOptimizeService.LIZ()) {
            if (AnnieXLynxOptimizeService.LIZ().containsKey("annie_ecommerce")) {
                HashMap map = (HashMap) AnnieXLynxOptimizeService.LIZ().get("annie_ecommerce");
                if (map != null) {
                    if (map.containsKey(schema)) {
                        List list = (List) map.get(schema);
                        if (list != null) {
                            list.add(lynxModel);
                        }
                    } else {
                        map.put(schema, CollectionsKt__CollectionsKt.mutableListOf(lynxModel));
                    }
                }
            } else {
                AnnieXLynxOptimizeService.LIZ().put("annie_ecommerce", MapsKt__MapsKt.hashMapOf(TuplesKt.to(schema, CollectionsKt__CollectionsKt.mutableListOf(lynxModel))));
            }
        }
    }

    public static void LJIJI(AnnieXLynxView annieXLynxView, String schema) {
        TemplateBundle templateBundle;
        Intrinsics.checkNotNullParameter(annieXLynxView, "annieXLynxView");
        Intrinsics.checkNotNullParameter(schema, "schema");
        List<Pair> listLIZ = C0NAX.LIZ(schema);
        if (listLIZ != null) {
            for (Pair pair : listLIZ) {
                String str = (String) pair.getFirst();
                Object second = pair.getSecond();
                if ((second instanceof TemplateBundle) && (templateBundle = (TemplateBundle) second) != null) {
                    Lazy lazy = ECMallLogUtil.LIZ;
                    C0NBD c0nbd = C0NBD.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("registerDynamicComponent at LynxCardCacheLoader url = ");
                    sb.append(str);
                    ECMallLogUtil.LIZLLL(c0nbd, StringBuilderCache.release(sb));
                    annieXLynxView.registerDynamicComponent(str, templateBundle);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.lynx.tasm.LynxGroup LJ(android.net.Uri r8, java.lang.String r9) {
        /*
            java.lang.String r0 = "schemaUri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "share_group"
            java.lang.String r0 = r8.getQueryParameter(r0)
            r5 = 0
            if (r0 == 0) goto L6d
            boolean r2 = java.lang.Boolean.parseBoolean(r0)
        L12:
            java.lang.String r0 = "enable_canvas"
            java.lang.String r0 = r8.getQueryParameter(r0)
            if (r0 == 0) goto L6b
            boolean r6 = java.lang.Boolean.parseBoolean(r0)
        L1e:
            java.lang.String r0 = "enable_dynamic_v8"
            java.lang.String r0 = r8.getQueryParameter(r0)
            if (r0 == 0) goto L69
            boolean r7 = java.lang.Boolean.parseBoolean(r0)
        L2a:
            java.lang.String r0 = "enable_canvas_optimization"
            java.lang.String r0 = r8.getQueryParameter(r0)
            if (r0 == 0) goto L67
            boolean r8 = java.lang.Boolean.parseBoolean(r0)
        L36:
            X.0N5b r0 = com.bytedance.android.ec.hybrid.card.util.ECLynxBuildUtilKt.LIZIZ()
            if (r0 == 0) goto L65
            boolean r1 = r0.LIZIZ()
            r0 = 1
            if (r1 != r0) goto L65
        L43:
            r4 = 0
            r3 = r9
            if (r0 == 0) goto L4d
            com.lynx.tasm.LynxGroup r0 = X.C595790NIg.LIZIZ(r3, r2, r6, r7, r8)
            if (r0 != 0) goto L64
        L4d:
            com.bytedance.android.anniex.assemble.AnnieX r0 = com.bytedance.android.anniex.assemble.AnnieX.INSTANCE
            r0.getClass()
            boolean r0 = com.bytedance.android.anniex.assemble.AnnieX.LIZLLL()
            if (r0 == 0) goto L82
            if (r2 == 0) goto L7a
            if (r6 == 0) goto L6f
            r6 = 1
            com.lynx.tasm.LynxGroup r0 = com.lynx.tasm.LynxGroup.Create(r3, r4, r5, r6, r7, r8)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
        L64:
            return r0
        L65:
            r0 = 0
            goto L43
        L67:
            r8 = 0
            goto L36
        L69:
            r7 = 0
            goto L2a
        L6b:
            r6 = 0
            goto L1e
        L6d:
            r2 = 0
            goto L12
        L6f:
            r0 = r3
            r1 = r5
            r2 = r7
            r3 = r4
            r4 = r8
            r5 = r5
            com.lynx.tasm.LynxGroup r0 = X.C595810NIi.LIZLLL(r0, r1, r2, r3, r4, r5)
            return r0
        L7a:
            com.lynx.tasm.LynxGroup r0 = com.lynx.tasm.LynxGroup.Create(r3, r4, r5, r6, r7, r8)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            return r0
        L82:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r8)
            com.lynx.tasm.LynxGroup r0 = X.C595800NIh.LIZIZ(r0, r3, r2, r6, r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.hybrid.anniex.ECLynxAnnieXCompat.LJ(android.net.Uri, java.lang.String):com.lynx.tasm.LynxGroup");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.ies.bullet.core.model.context.ContextProviderFactory LJII(com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam r9, X.C593800NAp r10) {
        /*
            java.lang.String r0 = "loadParam"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "processParam"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.Integer r0 = r9.LJIIZILJ
            if (r0 == 0) goto L19
            int r0 = r0.intValue()
            com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r0 = LJI(r0)
            if (r0 == 0) goto L19
            return r0
        L19:
            java.lang.String r7 = r9.LIZLLL
            java.lang.Integer r8 = r9.LJIIZILJ
            boolean r0 = X.C0NAY.LIZ(r7)
            r4 = 0
            r5 = 1
            r6 = 0
            if (r0 == 0) goto Laf
            java.lang.String r0 = "schema"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r1 = com.bytedance.android.ec.hybrid.card.util.UriUtilKt.LIZ(r7)
            if (r1 == 0) goto Lad
            X.0NAZ<java.lang.String, kotlin.Pair<java.lang.Object, java.lang.Boolean>> r0 = X.C0NAY.LIZ
            java.lang.Object r0 = r0.LIZIZ(r1)
            kotlin.Pair r0 = (kotlin.Pair) r0
            if (r0 == 0) goto Lad
            java.lang.Object r3 = r0.getFirst()
        L3f:
            boolean r0 = r3 instanceof com.lynx.tasm.TemplateBundle
            if (r0 == 0) goto Lab
            com.lynx.tasm.TemplateBundle r3 = (com.lynx.tasm.TemplateBundle) r3
        L45:
            kotlin.Lazy r0 = com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil.LIZ
            X.0NBC r2 = X.C0NBC.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "get decode bundle, itemType = "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = ", url = "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil.LIZLLL(r2, r0)
            if (r3 == 0) goto Laf
            boolean r0 = r3.isValid()
            if (r0 != r5) goto Laf
        L6c:
            java.lang.String r2 = "pre_decode"
            if (r3 == 0) goto L97
            kotlin.jvm.functions.Function1<java.util.Map<java.lang.String, ? extends java.lang.Object>, kotlin.Unit> r1 = r9.LJJIIZI
            if (r1 == 0) goto L83
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r0)
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r0)
            r1.invoke(r0)
        L83:
            com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle r1 = r9.LJIIJJI
            if (r1 == 0) goto L8c
            java.lang.String r0 = "decode_cache"
            r1.useCache(r0)
        L8c:
            com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r4 = new com.bytedance.ies.bullet.core.model.context.ContextProviderFactory
            r4.<init>()
            java.lang.Class<com.lynx.tasm.TemplateBundle> r0 = com.lynx.tasm.TemplateBundle.class
            r4.registerHolder(r0, r3)
        L96:
            return r4
        L97:
            kotlin.jvm.functions.Function1<java.util.Map<java.lang.String, ? extends java.lang.Object>, kotlin.Unit> r1 = r9.LJJIIZI
            if (r1 == 0) goto L96
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r0)
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r0)
            r1.invoke(r0)
            return r4
        Lab:
            r3 = r4
            goto L45
        Lad:
            r3 = r4
            goto L3f
        Laf:
            r3 = r4
            goto L6c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.hybrid.anniex.ECLynxAnnieXCompat.LJII(com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam, X.0NAp):com.bytedance.ies.bullet.core.model.context.ContextProviderFactory");
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0243  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIL(com.bytedance.android.anniex.ui.AnnieXLynxView r16, com.bytedance.android.ec.hybrid.card.impl.ECLynxAnnieXBridgeRegistry r17) {
        /*
            Method dump skipped, instructions count: 614
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.hybrid.anniex.ECLynxAnnieXCompat.LJIL(com.bytedance.android.anniex.ui.AnnieXLynxView, com.bytedance.android.ec.hybrid.card.impl.ECLynxAnnieXBridgeRegistry):void");
    }

    public static void LJIJJLI(AnnieXLynxView annieXLynxView, C0NB3 lynxViewProvider, ECLynxAnnieXBridgeRegistry bridgeRegistry) {
        Intrinsics.checkNotNullParameter(annieXLynxView, "annieXLynxView");
        Intrinsics.checkNotNullParameter(lynxViewProvider, "lynxViewProvider");
        Intrinsics.checkNotNullParameter(bridgeRegistry, "bridgeRegistry");
        if (ECLynxAnnieXExperiment.LIZIZ()) {
            ALambdaS539S0200000_14 aLambdaS539S0200000_14 = new ALambdaS539S0200000_14(lynxViewProvider, bridgeRegistry, 2);
            annieXLynxView.getClass();
            LynxBDXBridge lynxBDXBridge = annieXLynxView.c;
            if (lynxBDXBridge != null) {
                if (lynxBDXBridge.LJIJI == null) {
                    lynxBDXBridge.LJIJI = new ArrayList();
                }
                List<Function0<Unit>> list = lynxBDXBridge.LJIJI;
                if (list != null) {
                    ((ArrayList) list).add(aLambdaS539S0200000_14);
                    return;
                }
                return;
            }
            return;
        }
        LJIL(annieXLynxView, bridgeRegistry);
    }

    public static void LJJ(String str, JSONObject jSONObject, AnnieXLynxView annieXLynxView) {
        List<Object> listListOf;
        if (jSONObject == null) {
            listListOf = null;
        } else {
            try {
                listListOf = CollectionsKt__CollectionsJVMKt.listOf(jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.hy.ann1.ecl6", "triebjson", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = ECMallLogUtil.LIZ;
                ECMallLogUtil.LIZIZ(C587420Mu9.LIZIZ, O.C("send event by json reflect error, ", e.getMessage()));
                return;
            }
        }
        annieXLynxView.triggerEventBus(str, listListOf);
    }

    public static void LJIJJ(AnnieXLynxView annieXLynxView, ECLynxLoadParam loadParam, C593800NAp processParam) {
        Intrinsics.checkNotNullParameter(annieXLynxView, "annieXLynxView");
        Intrinsics.checkNotNullParameter(loadParam, "loadParam");
        Intrinsics.checkNotNullParameter(processParam, "processParam");
        String str = loadParam.LJIJ;
        Map<String, IDLXBridgeMethod> map = loadParam.LJIILL;
        C0NB3 c0nb3 = new C0NB3();
        c0nb3.LIZ = processParam;
        if (ECLynxAnnieXExperiment.LIZIZ()) {
            ALambdaS84S1300000_14 aLambdaS84S1300000_14 = new ALambdaS84S1300000_14(c0nb3, (C0NB3) str, (String) map, (Map<String, ? extends IDLXBridgeMethod>) processParam, (C593800NAp) 1);
            LynxBDXBridge lynxBDXBridge = annieXLynxView.c;
            if (lynxBDXBridge != null) {
                if (lynxBDXBridge.LJIJI == null) {
                    lynxBDXBridge.LJIJI = new ArrayList();
                }
                List<Function0<Unit>> list = lynxBDXBridge.LJIJI;
                if (list != null) {
                    ((ArrayList) list).add(aLambdaS84S1300000_14);
                    return;
                }
                return;
            }
            return;
        }
        ECLynxAnnieXBridgeRegistry eCLynxAnnieXBridgeRegistryLIZLLL = LIZLLL(str, processParam.LJ, map, c0nb3);
        eCLynxAnnieXBridgeRegistryLIZLLL.LIZ(processParam);
        LJIL(annieXLynxView, eCLynxAnnieXBridgeRegistryLIZLLL);
    }

    public static AnnieXLynxModel LJIILL(Uri schemaUri, C593880NAx params, C593890NAy extraParams) {
        TemplateData templateDataFromString;
        boolean z;
        String str;
        int screenWidth;
        int screenHeight;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(schemaUri, "schemaUri");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        String str2 = params.LIZIZ;
        if (str2 != null) {
            templateDataFromString = TemplateData.fromString(str2);
        } else {
            templateDataFromString = null;
        }
        String strLJI = C593860NAv.LJI(schemaUri);
        if (strLJI == null) {
            strLJI = schemaUri.toString();
            Intrinsics.checkNotNullExpressionValue(strLJI, "toString(...)");
        }
        ArrayList arrayList = new ArrayList();
        List<Object> list = params.LIZJ;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (Object obj : list) {
            if ((obj instanceof Behavior) && obj != null) {
                boolValueOf = Boolean.valueOf(arrayList.add(obj));
            } else {
                boolValueOf = null;
            }
            arrayList2.add(boolValueOf);
        }
        String queryParameter = schemaUri.getQueryParameter("group");
        if (queryParameter == null) {
            queryParameter = "";
        }
        boolean zLIZ = C593860NAv.LIZ(schemaUri);
        ThreadStrategyForRendering threadStrategyForRenderingLJIIL = LJIIL(params.LJII);
        LynxGroup lynxGroupLJ = LJ(schemaUri, queryParameter);
        if (!params.LJI && threadStrategyForRenderingLJIIL != ThreadStrategyForRendering.MULTI_THREADS) {
            z = false;
        } else {
            z = true;
        }
        boolean z2 = params.LIZLLL;
        boolean z3 = params.LJFF;
        if (zLIZ) {
            str = strLJI;
        } else {
            str = null;
        }
        boolean z4 = params.LJ;
        if (LJIIJ()) {
            screenWidth = UIUtils.INSTANCE.getScreenWidth(params.LIZ);
        } else {
            screenWidth = -1;
        }
        if (LJIIJ()) {
            screenHeight = UIUtils.INSTANCE.getScreenHeight(params.LIZ);
        } else {
            screenHeight = -1;
        }
        return new AnnieXLynxModel(strLJI, schemaUri, "annie_ecommerce", (TemplateData) null, (Object) extraParams, new LynxViewBuilderParams(false, threadStrategyForRenderingLJIIL, lynxGroupLJ, queryParameter, 0, 0, 1.0f, false, z, AFLambdaS368S0000000_14.get$arr$(5), true, screenWidth, screenHeight, arrayList, CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), null, false, z2, z3, zLIZ, str, z4, 1.0f), String.valueOf(extraParams.hashCode()), templateDataFromString, (AnnieXLynxModel.ComparableByteArray) null, false, false, (AnnieXLynxModel.SSRHydrateConfig) null, (String) null, new AnnieXLynxModel.CompactConfig(ECLynxAnnieXExperiment.LIZIZ(), null, 111), 16136);
    }

    public static AnnieXLynxModel LJIILLIIL(Uri schemaUri, C593840NAt params, C593870NAw extraParams) {
        TemplateData templateDataEmpty;
        Map linkedHashMap;
        int iIntValue;
        int iIntValue2;
        boolean z;
        int screenWidth;
        int screenHeight;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(schemaUri, "schemaUri");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        String str = params.LJIIIZ;
        if (str == null || (templateDataEmpty = TemplateData.fromString(str)) == null) {
            templateDataEmpty = TemplateData.empty();
            Intrinsics.checkNotNullExpressionValue(templateDataEmpty, "empty(...)");
        }
        List<String> list = params.LJIIJ;
        if (list != null) {
            int size = list.size();
            for (int i = 1; i < size; i++) {
                templateDataEmpty.updateWithTemplateData(TemplateData.fromString(list.get(i)));
            }
        }
        Map<String, Object> map = params.LJIIJJI;
        if (map != null) {
            templateDataEmpty.updateData(map);
        }
        templateDataEmpty.markReadOnly();
        Map<String, Object> map2 = params.LJIILIIL;
        if (map2 == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(map2)) == null) {
            linkedHashMap = new LinkedHashMap();
        }
        C592370N5c c592370N5c = params.LJFF;
        String str2 = null;
        if (c592370N5c != null && c592370N5c.LIZIZ) {
            linkedHashMap.put("sharedLynxGroupID", extraParams.LIZLLL);
        }
        C590420Myz c590420Myz = C590420Myz.LIZ;
        String str3 = extraParams.LJ;
        Map<String, Object> map3 = params.LJIIL;
        c590420Myz.getClass();
        TemplateData templateDataFromMap = TemplateData.fromMap(C590420Myz.LIZIZ(str3, map3, linkedHashMap));
        Intrinsics.checkNotNullExpressionValue(templateDataFromMap, "fromMap(...)");
        templateDataFromMap.put("containerID", extraParams.LJIIJJI);
        String strLJI = C593860NAv.LJI(schemaUri);
        if (strLJI == null) {
            strLJI = schemaUri.toString();
            Intrinsics.checkNotNullExpressionValue(strLJI, "toString(...)");
        }
        ArrayList arrayList = new ArrayList();
        List<Object> list2 = params.LJIILJJIL;
        if (list2 != null) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (Object obj : list2) {
                if ((obj instanceof Behavior) && obj != null) {
                    boolValueOf = Boolean.valueOf(arrayList.add(obj));
                } else {
                    boolValueOf = null;
                }
                arrayList2.add(boolValueOf);
            }
        }
        String queryParameter = schemaUri.getQueryParameter("group");
        if (queryParameter == null) {
            queryParameter = "";
        }
        boolean zLIZ = C593860NAv.LIZ(schemaUri);
        ThreadStrategyForRendering threadStrategyForRenderingLJIIL = LJIIL(params.LJI);
        LynxGroup lynxGroupLJ = LJ(schemaUri, queryParameter);
        Integer num = params.LJII;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        Integer num2 = params.LJIIIIZZ;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = 0;
        }
        if (!params.LJ && threadStrategyForRenderingLJIIL != ThreadStrategyForRendering.MULTI_THREADS) {
            z = false;
        } else {
            z = true;
        }
        boolean z2 = params.LIZIZ;
        boolean z3 = params.LIZLLL;
        if (zLIZ) {
            str2 = strLJI;
        }
        boolean z4 = params.LIZJ;
        if (LJIIJ()) {
            screenWidth = UIUtils.INSTANCE.getScreenWidth(params.LIZ);
        } else {
            screenWidth = -1;
        }
        if (LJIIJ()) {
            screenHeight = UIUtils.INSTANCE.getScreenHeight(params.LIZ);
        } else {
            screenHeight = -1;
        }
        return new AnnieXLynxModel(strLJI, schemaUri, "annie_ecommerce", templateDataFromMap, (Object) extraParams, new LynxViewBuilderParams(false, threadStrategyForRenderingLJIIL, lynxGroupLJ, queryParameter, iIntValue, iIntValue2, 1.0f, false, z, AFLambdaS368S0000000_14.get$arr$(6), true, screenWidth, screenHeight, arrayList, CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), null, true, z2, z3, zLIZ, str2, z4, 1.0f), extraParams.LJIIJJI, templateDataEmpty, (AnnieXLynxModel.ComparableByteArray) null, false, false, (AnnieXLynxModel.SSRHydrateConfig) null, (String) null, new AnnieXLynxModel.CompactConfig(ECLynxAnnieXExperiment.LIZIZ(), params.LJIILL, 79), 16128);
    }

    public static AnnieXLynxModel LJIILIIL(Uri schemaUri, ECLynxLoadParam loadParam, C593800NAp processParam) {
        TemplateData templateDataEmpty;
        Map linkedHashMap;
        AnnieXLynxModel.ComparableByteArray comparableByteArray;
        AnnieXLynxModel.SSRHydrateConfig sSRHydrateConfig;
        int iIntValue;
        boolean z;
        String str;
        int screenWidth;
        int screenHeight;
        boolean z2;
        Boolean boolValueOf;
        boolean z3;
        TemplateData templateDataFromMap;
        Intrinsics.checkNotNullParameter(schemaUri, "schemaUri");
        Intrinsics.checkNotNullParameter(loadParam, "loadParam");
        Intrinsics.checkNotNullParameter(processParam, "processParam");
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str2 = loadParam.LJII;
        if (str2 == null || (templateDataEmpty = TemplateData.fromString(str2)) == null) {
            templateDataEmpty = TemplateData.empty();
            Intrinsics.checkNotNullExpressionValue(templateDataEmpty, "empty(...)");
        }
        List<String> list = loadParam.LJIIIIZZ;
        if (list != null) {
            int size = list.size();
            for (int i = 1; i < size; i++) {
                templateDataEmpty.updateWithTemplateData(TemplateData.fromString(list.get(i)));
            }
        }
        Map<String, Object> map = loadParam.LJIIIZ;
        if (map != null) {
            templateDataEmpty.updateData(map);
        }
        templateDataEmpty.markReadOnly();
        C593910NBa c593910NBa = processParam.LJFF;
        if (c593910NBa != null) {
            c593910NBa.onTransDataTime(jCurrentTimeMillis, System.currentTimeMillis());
        }
        Map<String, Object> map2 = loadParam.LJIIL;
        if (map2 == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(map2)) == null) {
            linkedHashMap = new LinkedHashMap();
        }
        C592370N5c c592370N5c = loadParam.LJIJJLI;
        if (c592370N5c != null && c592370N5c.LIZIZ && loadParam.LJFF != null) {
            linkedHashMap.put("sharedLynxGroupID", loadParam.LJIJ);
        }
        C590420Myz c590420Myz = C590420Myz.LIZ;
        String str3 = loadParam.LIZLLL;
        Map<String, Object> map3 = loadParam.LJIILIIL;
        c590420Myz.getClass();
        TemplateData templateDataFromMap2 = TemplateData.fromMap(C590420Myz.LIZIZ(str3, map3, linkedHashMap));
        Intrinsics.checkNotNullExpressionValue(templateDataFromMap2, "fromMap(...)");
        templateDataFromMap2.put("containerID", processParam.LJ);
        ECLynxSsrParam eCLynxSsrParam = loadParam.LJ;
        if (eCLynxSsrParam != null) {
            byte[] bArr = eCLynxSsrParam.a;
            if (bArr != null) {
                comparableByteArray = AnnieXLynxModelKt.toComparableByteArray(bArr);
            } else {
                comparableByteArray = null;
            }
            String str4 = eCLynxSsrParam.c;
            Map<String, Object> map4 = eCLynxSsrParam.b;
            if (map4 != null) {
                templateDataFromMap = TemplateData.fromMap(map4);
            } else {
                templateDataFromMap = null;
            }
            sSRHydrateConfig = new AnnieXLynxModel.SSRHydrateConfig(str4, templateDataFromMap, 1);
        } else {
            comparableByteArray = null;
            sSRHydrateConfig = null;
        }
        Pair pair = new Pair(Boolean.FALSE, 0);
        Integer num = loadParam.LJIIZILJ;
        if (num != null) {
            int iIntValue2 = num.intValue();
            if (ECLynxAnnieXExperiment.LJ().LIZ && ECLynxAnnieXExperiment.LJ().LJI && ECLynxAnnieXExperiment.LJ().LIZ && ECLynxAnnieXExperiment.LJ().LJIIJ.contains(Integer.valueOf(iIntValue2))) {
                int iHashCode = loadParam.LIZIZ.hashCode();
                IVerseService iVerseService = (IVerseService) LIZJ.getValue();
                if (iVerseService != null) {
                    iVerseService.getMallDebugService();
                }
                Integer num2 = LIZLLL;
                if (num2 != null && num2.intValue() == iHashCode) {
                    AnnieXLynxModel annieXLynxModel = (AnnieXLynxModel) ((ConcurrentHashMap) LJ.getValue()).get(Integer.valueOf(iIntValue2));
                    if (annieXLynxModel != null) {
                        String str5 = processParam.LJ;
                        if (sSRHydrateConfig != null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        return AnnieXLynxModel.copy$default(annieXLynxModel, null, null, null, templateDataFromMap2, null, null, str5, templateDataEmpty, comparableByteArray, z3, false, sSRHydrateConfig, null, false, null, 29751, null);
                    }
                    pair = new Pair(Boolean.TRUE, Integer.valueOf(iIntValue2));
                } else {
                    LIZLLL = Integer.valueOf(iHashCode);
                    ((ConcurrentHashMap) LJ.getValue()).clear();
                    pair = new Pair(Boolean.TRUE, Integer.valueOf(iIntValue2));
                }
            }
        }
        String strLJI = C593860NAv.LJI(schemaUri);
        if (strLJI == null) {
            strLJI = schemaUri.toString();
            Intrinsics.checkNotNullExpressionValue(strLJI, "toString(...)");
        }
        ArrayList arrayList = new ArrayList();
        List<Object> list2 = loadParam.LJJIFFI;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator it = ((ArrayList) list2).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if ((next instanceof Behavior) && next != null) {
                boolValueOf = Boolean.valueOf(arrayList.add(next));
            } else {
                boolValueOf = null;
            }
            arrayList2.add(boolValueOf);
        }
        String queryParameter = schemaUri.getQueryParameter("group");
        if (queryParameter == null) {
            queryParameter = "";
        }
        boolean zLIZ = C593860NAv.LIZ(schemaUri);
        ThreadStrategyForRendering threadStrategyForRenderingLJIIL = LJIIL(processParam.LJIIJJI);
        LynxGroup lynxGroupLJ = LJ(schemaUri, queryParameter);
        Integer num3 = loadParam.LJIILLIIL;
        if (num3 != null) {
            iIntValue = num3.intValue();
        } else {
            iIntValue = 0;
        }
        if (threadStrategyForRenderingLJIIL == ThreadStrategyForRendering.MULTI_THREADS) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = processParam.LJIIIIZZ;
        boolean z5 = processParam.LJIIIZ;
        if (zLIZ) {
            str = strLJI;
        } else {
            str = null;
        }
        boolean z6 = loadParam.LJJIII;
        if (LJIIJ()) {
            screenWidth = UIUtils.INSTANCE.getScreenWidth(loadParam.LIZIZ);
        } else {
            screenWidth = -1;
        }
        if (LJIIJ()) {
            screenHeight = UIUtils.INSTANCE.getScreenHeight(loadParam.LIZIZ);
        } else {
            screenHeight = -1;
        }
        LynxViewBuilderParams lynxViewBuilderParams = new LynxViewBuilderParams(false, threadStrategyForRenderingLJIIL, lynxGroupLJ, queryParameter, 0, iIntValue, 1.0f, false, z, AFLambdaS368S0000000_14.get$arr$(4), true, screenWidth, screenHeight, arrayList, CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), null, false, z4, z5, zLIZ, str, z6, 1.0f);
        String str6 = processParam.LJ;
        if (sSRHydrateConfig != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        AnnieXLynxModel annieXLynxModel2 = new AnnieXLynxModel(strLJI, schemaUri, "annie_ecommerce", templateDataFromMap2, (Object) null, lynxViewBuilderParams, str6, templateDataEmpty, comparableByteArray, z2, false, sSRHydrateConfig, (String) null, new AnnieXLynxModel.CompactConfig(ECLynxAnnieXExperiment.LIZIZ(), loadParam.LJIL, 79), 13328);
        if (((Boolean) pair.getFirst()).booleanValue()) {
            ((ConcurrentHashMap) LJ.getValue()).put(pair.getSecond(), annieXLynxModel2);
        }
        return annieXLynxModel2;
    }

    public static ECLynxAnnieXBridgeRegistry LIZLLL(String sceneId, String containerId, Map map, final C0NB3 lynxViewProvider) {
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(lynxViewProvider, "lynxViewProvider");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ec.publishEvent", new C0N0Y(sceneId)), TuplesKt.to("ec.clearEvent", new C0N0T(sceneId)), TuplesKt.to("ec.subscribeEvent", new LynxSubscribeEventBridge(new C0JY7() { // from class: X.0N9Y
            @Override // X.C0JY7
            public final void LIZ(String eventName, Map<String, ? extends Object> map2) {
                JSONObject jSONObject;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Lazy lazy = ECLynxAnnieXCompat.LIZ;
                AnnieXLynxView annieXLynxViewLIZ = lynxViewProvider.LIZ();
                if (annieXLynxViewLIZ != null) {
                    if (map2 != null) {
                        jSONObject = new JSONObject(map2);
                    } else {
                        jSONObject = null;
                    }
                    annieXLynxViewLIZ.sendEvent(eventName, jSONObject, true);
                }
            }
        }, sceneId, containerId)), TuplesKt.to("ec.unsubscribeEvent", new C0N0Q(sceneId, containerId)), TuplesKt.to("setBcmParams", new C0N10(new ALambdaS845S0100000_14(lynxViewProvider, 7))), TuplesKt.to("createBtmChain", new CreateBtmChainBridge(new ALambdaS845S0100000_14(lynxViewProvider, 8))), TuplesKt.to("appendEntranceInfo", new AppendEntranceInfoBridge(new ALambdaS845S0100000_14(lynxViewProvider, 9))), TuplesKt.to("sendBstExposureMethod", new BstSendBstExposureEventBridge(new ALambdaS845S0100000_14(lynxViewProvider, 10))));
        if (map != null) {
            mapMutableMapOf.putAll(map);
        }
        return new ECLynxAnnieXBridgeRegistry(new ECBridgeMethodFinder(sceneId, mapMutableMapOf));
    }

    public static AnnieXLynxModel LJJI(AnnieXLynxModel lynxModel, C593890NAy cacheParam, ECLynxLoadParam loadParam, C593800NAp processParam) {
        TemplateData templateDataFromString;
        Map linkedHashMap;
        Intrinsics.checkNotNullParameter(lynxModel, "lynxModel");
        Intrinsics.checkNotNullParameter(cacheParam, "cacheParam");
        Intrinsics.checkNotNullParameter(loadParam, "loadParam");
        Intrinsics.checkNotNullParameter(processParam, "processParam");
        String str = cacheParam.LIZ;
        if (str != null && str.length() != 0 && Intrinsics.areEqual(cacheParam.LIZ, loadParam.LJII)) {
            templateDataFromString = lynxModel.getTemplateData();
        } else {
            templateDataFromString = TemplateData.fromString(loadParam.LJII);
        }
        List<String> list = loadParam.LJIIIIZZ;
        if (list != null) {
            int size = list.size();
            for (int i = 1; i < size; i++) {
                if (templateDataFromString != null) {
                    templateDataFromString.updateWithTemplateData(TemplateData.fromString(list.get(i)));
                }
            }
        }
        Map<String, Object> map = loadParam.LJIIIZ;
        if (map != null) {
            if (templateDataFromString != null) {
                templateDataFromString.updateData(map);
                templateDataFromString.markReadOnly();
            }
        } else if (templateDataFromString != null) {
            templateDataFromString.markReadOnly();
        }
        Map<String, Object> map2 = loadParam.LJIIL;
        if (map2 == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(map2)) == null) {
            linkedHashMap = new LinkedHashMap();
        }
        C592370N5c c592370N5c = loadParam.LJIJJLI;
        if (c592370N5c != null && c592370N5c.LIZIZ && loadParam.LJFF != null) {
            linkedHashMap.put("sharedLynxGroupID", loadParam.LJIJ);
        }
        C590420Myz c590420Myz = C590420Myz.LIZ;
        String str2 = loadParam.LIZLLL;
        Map<String, Object> map3 = loadParam.LJIILIIL;
        c590420Myz.getClass();
        TemplateData templateDataFromMap = TemplateData.fromMap(C590420Myz.LIZIZ(str2, map3, linkedHashMap));
        Intrinsics.checkNotNullExpressionValue(templateDataFromMap, "fromMap(...)");
        templateDataFromMap.put("containerID", processParam.LJ);
        return AnnieXLynxModel.copy$default(lynxModel, null, null, null, templateDataFromMap, null, null, processParam.LJ, templateDataFromString, null, false, false, null, null, false, null, 32567, null);
    }
}
