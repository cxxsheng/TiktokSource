package com.bytedance.android.bcm.api;

import X.InterfaceC2303361Ez5;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class BcmSDK {
    public static final InterfaceC2303361Ez5 LIZ;
    public static final BcmSDK LIZIZ = new BcmSDK();

    static {
        InterfaceC2303361Ez5 interfaceC2303361Ez5;
        Object objNewInstance;
        try {
            try {
                Constructor constructor = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.bcm.impl.BcmServiceImpl").getDeclaredConstructor(new Class[0]);
                Intrinsics.checkExpressionValueIsNotNull(constructor, "constructor");
                constructor.setAccessible(true);
                objNewInstance = constructor.newInstance(new Object[0]);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.bc.api.BcmSDK", "cser", "java/lang/Throwable", ProfileManager.VERSION);
                interfaceC2303361Ez5 = new InterfaceC2303361Ez5() { // from class: X.1Eye
                    @Override // X.InterfaceC2303361Ez5
                    public final void appendPageParams(PageFinder pageFinder, String str, BcmParams bcmParams) {
                    }

                    @Override // X.InterfaceC2303361Ez5
                    public final void appendUnitParams(PageFinder pageFinder, String str, BcmParams bcmParams) {
                    }

                    @Override // X.InterfaceC2303361Ez5
                    public final void configBusiness(String str, C2303171Eym c2303171Eym) {
                    }

                    @Override // X.InterfaceC2303361Ez5
                    public final BcmRawChain getBcmChainByBtmModel(BtmModel btmModel, List<String> list, int i, boolean z) {
                        return null;
                    }

                    @Override // X.InterfaceC2303361Ez5
                    public final BcmRawChain getBcmChainByFinder(PageFinder pageFinder, List<String> list, int i, boolean z) {
                        return null;
                    }

                    @Override // X.InterfaceC2303361Ez5
                    public final BcmRawChain getBcmChainByToken(String str, List<String> list, int i, boolean z) {
                        return null;
                    }

                    @Override // X.InterfaceC2303361Ez5
                    public final List<Object> getBcmParamValues(String str, String str2) {
                        return null;
                    }

                    @Override // X.InterfaceC2303361Ez5
                    public final void init() {
                    }

                    @Override // X.InterfaceC2303361Ez5
                    public final void registerExtraChecker(InterfaceC2302101Ex3 interfaceC2302101Ex3) {
                    }

                    @Override // X.InterfaceC2303361Ez5
                    public final boolean registerPageParamsProvider(PageFinder pageFinder, InterfaceC1175480gaN interfaceC1175480gaN) {
                        return false;
                    }

                    @Override // X.InterfaceC2303361Ez5
                    public final void setBcmPageParams(PageFinder pageFinder, BcmParams bcmParams, boolean z) {
                    }

                    @Override // X.InterfaceC2303361Ez5
                    public final boolean setBcmParams(PageFinder pageFinder, Map<String, ? extends Object> map) {
                        return false;
                    }

                    @Override // X.InterfaceC2303361Ez5
                    public final boolean setBcmParamsV2(PageFinder pageFinder, Map<String, ? extends Object> map) {
                        return false;
                    }

                    @Override // X.InterfaceC2303361Ez5
                    public final void setPageEventParams(PageFinder pageFinder, Map<String, ? extends Object> map) {
                    }

                    @Override // X.InterfaceC2303361Ez5
                    public final void setPageParams(PageFinder pageFinder, String str, BcmParams bcmParams) {
                    }

                    @Override // X.InterfaceC2303361Ez5
                    public final void setUnitParams(PageFinder pageFinder, String str, BcmParams bcmParams) {
                    }

                    @Override // X.InterfaceC2303361Ez5
                    public final void setUnitParamsV2(PageFinder pageFinder, Map<String, ? extends Object> map) {
                    }
                };
                LIZ = interfaceC2303361Ez5;
                return;
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.bc.api.BcmSDK", "cser", "java/lang/Throwable", ProfileManager.VERSION);
            interfaceC2303361Ez5 = new InterfaceC2303361Ez5() { // from class: X.1Eye
                @Override // X.InterfaceC2303361Ez5
                public final void appendPageParams(PageFinder pageFinder, String str, BcmParams bcmParams) {
                }

                @Override // X.InterfaceC2303361Ez5
                public final void appendUnitParams(PageFinder pageFinder, String str, BcmParams bcmParams) {
                }

                @Override // X.InterfaceC2303361Ez5
                public final void configBusiness(String str, C2303171Eym c2303171Eym) {
                }

                @Override // X.InterfaceC2303361Ez5
                public final BcmRawChain getBcmChainByBtmModel(BtmModel btmModel, List<String> list, int i, boolean z) {
                    return null;
                }

                @Override // X.InterfaceC2303361Ez5
                public final BcmRawChain getBcmChainByFinder(PageFinder pageFinder, List<String> list, int i, boolean z) {
                    return null;
                }

                @Override // X.InterfaceC2303361Ez5
                public final BcmRawChain getBcmChainByToken(String str, List<String> list, int i, boolean z) {
                    return null;
                }

                @Override // X.InterfaceC2303361Ez5
                public final List<Object> getBcmParamValues(String str, String str2) {
                    return null;
                }

                @Override // X.InterfaceC2303361Ez5
                public final void init() {
                }

                @Override // X.InterfaceC2303361Ez5
                public final void registerExtraChecker(InterfaceC2302101Ex3 interfaceC2302101Ex3) {
                }

                @Override // X.InterfaceC2303361Ez5
                public final boolean registerPageParamsProvider(PageFinder pageFinder, InterfaceC1175480gaN interfaceC1175480gaN) {
                    return false;
                }

                @Override // X.InterfaceC2303361Ez5
                public final void setBcmPageParams(PageFinder pageFinder, BcmParams bcmParams, boolean z) {
                }

                @Override // X.InterfaceC2303361Ez5
                public final boolean setBcmParams(PageFinder pageFinder, Map<String, ? extends Object> map) {
                    return false;
                }

                @Override // X.InterfaceC2303361Ez5
                public final boolean setBcmParamsV2(PageFinder pageFinder, Map<String, ? extends Object> map) {
                    return false;
                }

                @Override // X.InterfaceC2303361Ez5
                public final void setPageEventParams(PageFinder pageFinder, Map<String, ? extends Object> map) {
                }

                @Override // X.InterfaceC2303361Ez5
                public final void setPageParams(PageFinder pageFinder, String str, BcmParams bcmParams) {
                }

                @Override // X.InterfaceC2303361Ez5
                public final void setUnitParams(PageFinder pageFinder, String str, BcmParams bcmParams) {
                }

                @Override // X.InterfaceC2303361Ez5
                public final void setUnitParamsV2(PageFinder pageFinder, Map<String, ? extends Object> map) {
                }
            };
            LIZ = interfaceC2303361Ez5;
            return;
        }
        if (objNewInstance != null) {
            interfaceC2303361Ez5 = (InterfaceC2303361Ez5) objNewInstance;
            LIZ = interfaceC2303361Ez5;
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.bcm.api.inner.IBcmService");
    }

    @JvmStatic
    public static final void setUnitParams(PageFinder pageFinder, Map<String, ? extends Object> map) {
        LIZ.setUnitParamsV2(pageFinder, map);
    }

    @Deprecated(message = "biz out of use")
    @JvmStatic
    public static final BcmRawChain LIZ(PageFinder pageFinder, List<String> list, int i) {
        return LIZ.getBcmChainByFinder(pageFinder, list, i, false);
    }

    public static void LIZIZ(PageFinder pageFinder, BcmParams bcmParams, boolean z) {
        LIZ.setBcmPageParams(pageFinder, bcmParams, z);
    }

    @JvmStatic
    public static final void appendPageParams(PageFinder pageFinder, String str, BcmParams bcmParams) {
        LIZ.appendPageParams(pageFinder, str, bcmParams);
    }

    @JvmStatic
    public static final void setPageParams(PageFinder pageFinder, String str, BcmParams bcmParams) {
        LIZ.setPageParams(pageFinder, str, bcmParams);
    }

    @JvmStatic
    public static final void setUnitParams(PageFinder pageFinder, String str, BcmParams bcmParams) {
        LIZ.setUnitParams(pageFinder, str, bcmParams);
    }
}
