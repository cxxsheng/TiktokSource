package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.campaign.api.coin.ICoinGlobalManager;
import com.ss.android.ugc.campaign.coin.manager.CoinGlobalManager;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONObject;

/* renamed from: X.0eox, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1107640eox {
    public static boolean LIZ;
    public static boolean LIZIZ;

    public static void LIZIZ(Boolean bool, String str) {
        Object objValueOf;
        C1107600eot c1107600eot;
        if (!LIZ) {
            LIZ = true;
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            campaignLogger.i("CoinTechEventHelper", "pendant eventCoinViewException result=".concat(str));
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            c793650Uy0.LJFF("exception_type", str);
            c793650Uy0.LIZJ(bool, "isCoinPendantViewNull");
            ICoinGlobalManager iCoinGlobalManagerLIZ = CoinGlobalManager.LIZ();
            if (iCoinGlobalManagerLIZ != null) {
                objValueOf = Boolean.valueOf(iCoinGlobalManagerLIZ.isCoinVisible());
            } else {
                objValueOf = "";
            }
            c793650Uy0.LIZJ(objValueOf, "is_visible");
            ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
            Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(C0UKK.class));
            if (obj == null) {
                campaignLogger.e("CampaignServiceManager", O.C("inject not found: ", Reflection.getOrCreateKotlinClass(C0UKK.class).getQualifiedName()));
            }
            Object value = null;
            if (!(obj instanceof C0UKK)) {
                obj = null;
            }
            InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
            if (interfaceC1103330ei0 != null && (c1107600eot = (C1107600eot) interfaceC1103330ei0.getValue()) != null) {
                Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC786540UmX.class));
                if (obj2 == null) {
                    campaignLogger.e("CampaignServiceManager", O.C("inject not found: ", Reflection.getOrCreateKotlinClass(InterfaceC786540UmX.class).getQualifiedName()));
                }
                if (!(obj2 instanceof InterfaceC786540UmX)) {
                    obj2 = null;
                }
                InterfaceC1103330ei0 interfaceC1103330ei02 = (InterfaceC1103330ei0) obj2;
                if (interfaceC1103330ei02 != null) {
                    value = interfaceC1103330ei02.getValue();
                }
                Intrinsics.checkNotNull(c793650Uy0);
                if (value != null) {
                    try {
                        String jSONString = FormatExtensionKtKt.toJSONString(value);
                        if (jSONString.length() > 0) {
                            JSONObject jSONObject = new JSONObject(jSONString);
                            Iterator<String> itKeys = jSONObject.keys();
                            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                c793650Uy0.LIZJ(jSONObject.get(next), next);
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.cam.tec2.coi23", "agolfeatp", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                c793650Uy0.LIZLLL("pendant_id", c1107600eot.LJI());
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("coin_tech_view_exception", c793650Uy0.LIZ, "com.ss.android.ugc.campaign.tech.CoinTechEventHelper", "com.ss.android.ugc.campaign.tech.CoinTechEventHelper$CoinViewException", "pendantEventCoinViewException", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "0");
        }
    }

    public static void LIZ(Boolean bool, String str, String result) {
        Object objValueOf;
        Intrinsics.checkNotNullParameter(result, "result");
        if (Intrinsics.areEqual(str, "pendant")) {
            LIZIZ(bool, result);
            return;
        }
        if (LIZIZ) {
            return;
        }
        LIZIZ = true;
        CampaignLogger.INSTANCE.i("CoinTechEventHelper", "eventSidebarViewException result=".concat(result));
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("exception_type", result);
        c793650Uy0.LIZJ(bool, "isCoinPendantViewNull");
        ICoinGlobalManager iCoinGlobalManagerLIZ = CoinGlobalManager.LIZ();
        if (iCoinGlobalManagerLIZ != null) {
            objValueOf = Boolean.valueOf(iCoinGlobalManagerLIZ.isCoinVisible());
        } else {
            objValueOf = "";
        }
        c793650Uy0.LIZJ(objValueOf, "is_visible");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("sidebar_tech_view_exception", c793650Uy0.LIZ, "com.ss.android.ugc.campaign.tech.CoinTechEventHelper", "com.ss.android.ugc.campaign.tech.CoinTechEventHelper$CoinViewException", "sidebarEventCoinViewException", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "0");
    }
}
