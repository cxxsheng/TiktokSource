package X;

import O.O;
import android.content.Context;
import android.net.Uri;
import android.webkit.WebResourceResponse;
import com.bytedance.android.anniex.base.depend.AnnieXRuntime;
import com.bytedance.android.anniex.base.depend.ApplicationDepend;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.settings.CommonConfig;
import com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.web.pia.PiaCustomContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.api.resource.LoadFrom;
import com.bytedance.pia.core.api.services.IPiaLifeCycleService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0phm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1526030phm {
    public static final Map<String, C1507610pE4> LIZ = new LinkedHashMap();

    public static String LIZJ(String str) {
        String strC = O.C("bullet-", str);
        Intrinsics.checkNotNullExpressionValue(strC, "StringBuilder(BULLET_PIA…X).append(bid).toString()");
        return strC;
    }

    public static C822830W9m LIZ(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        IPiaLifeCycleService iPiaLifeCycleServiceLIZ = C1526070phq.LIZ();
        if (iPiaLifeCycleServiceLIZ == null) {
            return null;
        }
        C2332401GBn c2332401GBnLIZIZ = iPiaLifeCycleServiceLIZ.LIZIZ(new PiaCustomContext(null), LIZJ(bid));
        Intrinsics.checkNotNullExpressionValue(c2332401GBnLIZIZ, "it.createLifeCycle(getNa…bid), PiaCustomContext())");
        return new C822830W9m(c2332401GBnLIZIZ);
    }

    public static void LIZIZ(final String str) {
        Boolean boolLLIILZL;
        C1G1G<Map<String, ?>> c1g1g;
        CommonConfig commonConfig;
        try {
            IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
            if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null) {
                boolLLIILZL = commonConfig.LLIILZL();
            } else {
                boolLLIILZL = null;
            }
            Map<String, C1507610pE4> map = LIZ;
            if (!map.containsKey(str)) {
                BulletLogger bulletLogger = BulletLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("init PiaEnv for ");
                sb.append(str);
                bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XWebKit");
                final C1507610pE4 c1507610pE4 = new C1507610pE4(MapsKt__MapsKt.emptyMap(), str);
                map.put(str, c1507610pE4);
                InterfaceC1483060oaT interfaceC1483060oaT = (InterfaceC1483060oaT) C525001uP.LIZ(InterfaceC1483060oaT.class);
                if (interfaceC1483060oaT != null) {
                    C1GBA c1gba = new C1GBA();
                    c1gba.LIZ = LIZJ(str);
                    if (Intrinsics.areEqual(str, "webcast") && Intrinsics.areEqual(boolLLIILZL, Boolean.TRUE)) {
                        c1g1g = new C1G1G<Map<String, ?>>() { // from class: X.0phn
                            @Override // X.C1G1G
                            public final Map<String, ?> create() {
                                return create(null);
                            }

                            @Override // X.C1G1G
                            /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                            public final Map<String, Object> create(Object obj) {
                                C1526050pho c1526050pho;
                                CommonConfig commonConfig2;
                                Boolean boolLLILL;
                                Uri originUrl;
                                SchemaModelUnion schemaModelUnion;
                                ISchemaData iSchemaData;
                                Uri originUrl2;
                                SchemaModelUnion schemaModelUnion2;
                                ISchemaData iSchemaData2;
                                PiaCustomContext piaCustomContext;
                                Map mapLJJJJJ = null;
                                strLIZIZ = null;
                                strLIZIZ = null;
                                strLIZIZ = null;
                                String strLIZIZ = null;
                                if ((obj instanceof PiaCustomContext) && (piaCustomContext = (PiaCustomContext) obj) != null) {
                                    c1526050pho = (C1526050pho) piaCustomContext.get(C1526050pho.class);
                                } else {
                                    c1526050pho = null;
                                }
                                InterfaceC1521590pac interfaceC1521590pac = (InterfaceC1521590pac) ServiceCenter.Companion.instance().get(str, InterfaceC1521590pac.class);
                                if (interfaceC1521590pac != null) {
                                    Context context = C1GBB.LIZ;
                                    if (c1526050pho != null && (schemaModelUnion2 = c1526050pho.LIZIZ) != null && (iSchemaData2 = schemaModelUnion2.LIZ) != null) {
                                        originUrl = iSchemaData2.getOriginUrl();
                                    } else {
                                        originUrl = null;
                                    }
                                    String strValueOf = String.valueOf(originUrl);
                                    if (c1526050pho != null && (schemaModelUnion = c1526050pho.LIZIZ) != null && (iSchemaData = schemaModelUnion.LIZ) != null && (originUrl2 = iSchemaData.getOriginUrl()) != null) {
                                        strLIZIZ = C1525850phU.LIZIZ(originUrl2);
                                    }
                                    mapLJJJJJ = interfaceC1521590pac.LJJJJJ(context, strValueOf, strLIZIZ);
                                }
                                IBulletSettingsService iBulletSettingsService2 = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
                                if (iBulletSettingsService2 != null && (commonConfig2 = (CommonConfig) iBulletSettingsService2.obtainSettings(CommonConfig.class)) != null && (boolLLILL = commonConfig2.LLILL()) != null && !boolLLILL.booleanValue()) {
                                    if (mapLJJJJJ != null) {
                                        return mapLJJJJJ;
                                    }
                                } else if (mapLJJJJJ != null) {
                                    mapLJJJJJ.put("containerType", "annie");
                                    return mapLJJJJJ;
                                }
                                return new LinkedHashMap();
                            }
                        };
                    } else {
                        c1g1g = new C1G1G() { // from class: X.0pE7
                            @Override // X.C1G1G
                            public final Object create() {
                                return c1507610pE4.LIZIZ;
                            }

                            @Override // X.C1G1G
                            public final Object create(Object obj) {
                                return create();
                            }
                        };
                    }
                    c1gba.LJI = c1g1g;
                    c1gba.LJFF = new C1G1G() { // from class: X.0pE6
                        @Override // X.C1G1G
                        public final Object create() {
                            return c1507610pE4.LIZJ;
                        }

                        @Override // X.C1G1G
                        public final Object create(Object obj) {
                            return create();
                        }
                    };
                    c1gba.LIZJ = new C1G1G<C1G1A>() { // from class: X.0php
                        @Override // X.C1G1G
                        public final C1G1A create() {
                            return new C1526100pht(str, null);
                        }

                        @Override // X.C1G1G
                        public final C1G1A create(Object obj) {
                            PiaCustomContext piaCustomContext;
                            String str2 = str;
                            C1526050pho c1526050pho = null;
                            if ((obj instanceof PiaCustomContext) && (piaCustomContext = (PiaCustomContext) obj) != null) {
                                c1526050pho = (C1526050pho) piaCustomContext.get(C1526050pho.class);
                            }
                            return new C1526100pht(str2, c1526050pho);
                        }
                    };
                    c1gba.LIZIZ = new C1G1G() { // from class: X.0pab
                        @Override // X.C1G1G
                        public final Object create() {
                            if (IConditionCallKt.enablePiaUa() && Intrinsics.areEqual(str, "webcast")) {
                                InterfaceC1521590pac interfaceC1521590pac = (InterfaceC1521590pac) ServiceCenter.Companion.instance().get(str, InterfaceC1521590pac.class);
                                if (interfaceC1521590pac == null) {
                                    return null;
                                }
                                return interfaceC1521590pac.LJJJJLI();
                            }
                            if (c1507610pE4.LIZ.length() == 0) {
                                ApplicationDepend applicationDependLIZ = AnnieXRuntime.LIZ();
                                String strLJFF = applicationDependLIZ.LIZ;
                                if (strLJFF == null) {
                                    strLJFF = applicationDependLIZ.LJFF();
                                    applicationDependLIZ.LIZ = strLJFF;
                                }
                                if (Intrinsics.areEqual(str, "webcast") && !StringsKt__StringsKt.contains$default((CharSequence) strLJFF, (CharSequence) "WebcastSDK", false, 2, (Object) null)) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(strLJFF);
                                    sb2.append(" WebcastSDK/unknown");
                                    return StringBuilderCache.release(sb2);
                                }
                                return strLJFF;
                            }
                            return c1507610pE4.LIZ;
                        }

                        @Override // X.C1G1G
                        public final Object create(Object obj) {
                            return create();
                        }
                    };
                    interfaceC1483060oaT.LIZ(c1gba);
                }
            }
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.web.pi.PiaHelper", "ensurePiaEnvInit", "java/lang/NullPointerException", ProfileManager.VERSION);
            BulletLogger.INSTANCE.printLog("init PiaEnv failed", LogLevel.E, "XWebKit");
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0WA3] */
    public static C0WA3 LIZLLL(final WebResourceResponse webResourceResponse, final LoadFrom loadFrom) {
        Intrinsics.checkNotNullParameter(webResourceResponse, "<this>");
        Intrinsics.checkNotNullParameter(loadFrom, "loadFrom");
        return new C0WAR() { // from class: X.0WA3
            @Override // X.C0WAR
            public final LoadFrom LIZ() {
                return loadFrom;
            }

            @Override // X.C0WAR
            public final String LIZIZ() {
                return webResourceResponse.getEncoding();
            }

            @Override // X.C0WAR
            public final InputStream getData() {
                return webResourceResponse.getData();
            }

            @Override // X.C0WAR
            public final Map<String, String> getHeaders() {
                return webResourceResponse.getResponseHeaders();
            }

            @Override // X.C0WAR
            public final String getMimeType() {
                return webResourceResponse.getMimeType();
            }

            @Override // X.C0WAR
            public final int getStatusCode() {
                return webResourceResponse.getStatusCode();
            }

            @Override // X.C0WAR
            public final String getReasonPhrase() {
                String reasonPhrase = webResourceResponse.getReasonPhrase();
                if (reasonPhrase == null) {
                    return "";
                }
                return reasonPhrase;
            }
        };
    }

    public static void LJ(String bid, Map globalProps) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
        C1507610pE4 c1507610pE4 = (C1507610pE4) ((LinkedHashMap) LIZ).get(bid);
        if (c1507610pE4 != null) {
            c1507610pE4.LIZIZ = globalProps;
        }
    }

    public static void LJFF(String bid, String userAgent) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(userAgent, "userAgent");
        C1507610pE4 c1507610pE4 = (C1507610pE4) ((LinkedHashMap) LIZ).get(bid);
        if (c1507610pE4 != null) {
            c1507610pE4.LIZ = userAgent;
        }
    }

    public static void LJI(String url, String bid, String str, SchemaModelUnion schemaModelUnion) {
        String str2;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bid, "bid");
        LIZIZ(bid);
        IPiaLifeCycleService iPiaLifeCycleServiceLIZ = C1526070phq.LIZ();
        if (iPiaLifeCycleServiceLIZ != null) {
            String strLIZJ = LIZJ(bid);
            C1507610pE4 c1507610pE4 = (C1507610pE4) ((LinkedHashMap) LIZ).get(bid);
            if (c1507610pE4 != null) {
                str2 = c1507610pE4.LIZ;
            } else {
                str2 = null;
            }
            iPiaLifeCycleServiceLIZ.LIZ(new PiaCustomContext(new C1526050pho(str, schemaModelUnion, str2)), url, strLIZJ);
        }
    }
}
