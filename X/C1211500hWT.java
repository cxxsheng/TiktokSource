package X;

import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.settings.SearchBcmChainSettings;
import com.ss.android.ugc.aweme.settings.SearchBcmEnterFromSecondConfig;
import com.ss.android.ugc.aweme.settings.SearchBcmEnterFromSecondSettings;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0hWT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1211500hWT {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ() {
        boolean z;
        BcmRawChain bcmRawChainLIZ;
        String pageId;
        String pageId2;
        List<SearchBcmEnterFromSecondConfig> whiteList = SearchBcmEnterFromSecondSettings.getWhiteList();
        List<String> blackList = SearchBcmEnterFromSecondSettings.getBlackList();
        int stepNum = SearchBcmEnterFromSecondSettings.getStepNum();
        if (whiteList != null && !whiteList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z && stepNum > 0 && (bcmRawChainLIZ = BcmSDK.LIZ(null, CollectionsKt__CollectionsKt.arrayListOf("ecom_entrance"), 20)) != null) {
            for (BcmRawChain.Item item : bcmRawChainLIZ.getList()) {
                stepNum--;
                if (blackList != null) {
                    for (Object obj : blackList) {
                        if (BtmSDK.INSTANCE.removeBcmChainPageId()) {
                            pageId2 = BtmExtKt.getBtmABC0D0(item.getBtm());
                        } else {
                            pageId2 = item.getPageId();
                        }
                        if (pageId2 != null && pageId2.equals(obj) && stepNum >= 0) {
                            return null;
                        }
                    }
                }
                if (whiteList != null) {
                    for (SearchBcmEnterFromSecondConfig searchBcmEnterFromSecondConfig : whiteList) {
                        if (BtmSDK.INSTANCE.removeBcmChainPageId()) {
                            pageId = BtmExtKt.getBtmABC0D0(item.getBtm());
                        } else {
                            pageId = item.getPageId();
                        }
                        if (pageId != null && pageId.equals(searchBcmEnterFromSecondConfig.getPageId()) && stepNum >= 0) {
                            String enterFromSecond = searchBcmEnterFromSecondConfig.getEnterFromSecond();
                            if (enterFromSecond == null) {
                                return "";
                            }
                            return enterFromSecond;
                        }
                    }
                }
            }
        }
        return null;
    }

    @JvmStatic
    public static final String LIZIZ() {
        String string;
        List<BcmRawChain.Item> list;
        try {
            if (!SearchBcmChainSettings.LIZ()) {
                return "";
            }
            BcmRawChain bcmChainByFinder = BtmSDK.INSTANCE.getBcmChainByFinder((PageFinder) null, 20, false);
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            if (bcmChainByFinder != null) {
                try {
                    List<BcmRawChain.Item> list2 = bcmChainByFinder.getList();
                    if (list2 != null) {
                        Iterator<T> it = list2.iterator();
                        while (it.hasNext()) {
                            jSONArray.put(LIZJ((BcmRawChain.Item) it.next()));
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bc.sea66", "gcubccha6", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            jSONObject.put("chain", jSONArray);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (bcmChainByFinder != null && (list = bcmChainByFinder.getList()) != null) {
                string = Integer.valueOf(list.size()).toString();
            } else {
                string = null;
            }
            eventMapBuilderNewBuilder.appendParamIfNotNull("size", string);
            eventMapBuilderNewBuilder.appendParamIfNotNull("bcm_chain", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("report_search_bcm_chain", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bcm.SearchBcmEnterFromSecondManager", "com.ss.android.ugc.aweme.bcm.SearchBcmEnterFromSecondManager", "getCurrentBcmChain", "()Ljava/lang/String;", ProfileManager.VERSION);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bc.sea66", "gcubccha6", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public static JSONObject LIZJ(BcmRawChain.Item item) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("btm", item.getBtm());
            jSONObject.put("btm_show_id", item.getBtmShowId());
            return jSONObject;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bc.sea66", "ittjson", "java/lang/Throwable", ProfileManager.VERSION);
                return jSONObject;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bc.sea66", "ittjson", "java/lang/Exception", ProfileManager.VERSION);
                return jSONObject;
            }
        }
    }

    public static boolean LIZLLL(String str, String str2) {
        List<String> blackEnterFromList = SearchBcmEnterFromSecondSettings.getBlackEnterFromList();
        List<String> secondFromPattern = SearchBcmEnterFromSecondSettings.getSecondFromPattern();
        if ((str == null || blackEnterFromList == null || !blackEnterFromList.contains(str)) && str2 != null && secondFromPattern != null) {
            Iterator<T> it = secondFromPattern.iterator();
            while (it.hasNext()) {
                if (StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) it.next(), false, 2, (Object) null)) {
                    return true;
                }
            }
        }
        return false;
    }
}
