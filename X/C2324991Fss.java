package X;

import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.ILiveCommerceService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.util.DataUtil;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fss, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324991Fss {
    public static final Map<Integer, String> LIZ = new LinkedHashMap();
    public static final Map<Integer, String> LIZIZ = new LinkedHashMap();
    public static final Map<Integer, String> LIZJ = new LinkedHashMap();
    public static final Map<Integer, String> LIZLLL = new LinkedHashMap();
    public static final Map<Integer, Integer> LJ = new LinkedHashMap();

    public static void LJFF() {
        ILiveCommerceService iLiveCommerceService = (ILiveCommerceService) ECSdk.INSTANCE.getService(ILiveCommerceService.class);
        if (iLiveCommerceService != null) {
            Object objEmptyList = CollectionsKt__CollectionsKt.emptyList();
            try {
                Object obj = ExperimentEntityUtiilKt.setting("commerce_llm_shopping_guide_preload_gecko", List.class, objEmptyList, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                objEmptyList = obj;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ass1.uti.sch25", "getCOMMERCE_LLM_SHOPPING_GUIDE_PRELOAD_GECKO", "java/lang/Exception", ProfileManager.VERSION);
            }
            iLiveCommerceService.tryPreloadGeckoChannels((List) objEmptyList);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0357 A[Catch: JSONException -> 0x03a4, TryCatch #0 {JSONException -> 0x03a4, blocks: (B:16:0x02f9, B:18:0x0305, B:20:0x031a, B:21:0x0320, B:24:0x0349, B:27:0x0357, B:28:0x0364, B:31:0x036f, B:32:0x0378, B:35:0x0383, B:36:0x038c, B:39:0x0397, B:40:0x03a0), top: B:44:0x02f9 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ() {
        /*
            Method dump skipped, instructions count: 944
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2324991Fss.LJ():void");
    }

    public static int LIZIZ(int i) {
        LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("type:");
        sb.append(i);
        sb.append(", height: ");
        LinkedHashMap linkedHashMap = (LinkedHashMap) LJ;
        sb.append(linkedHashMap.get(Integer.valueOf(i)));
        C2324781FsX.LIZ("SchemaUtil", StringBuilderCache.release(sb));
        Integer num = (Integer) linkedHashMap.get(Integer.valueOf(i));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static String LIZJ(int i) {
        LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("type:");
        sb.append(i);
        sb.append(", schema: ");
        LinkedHashMap linkedHashMap = (LinkedHashMap) LIZ;
        sb.append((String) linkedHashMap.get(Integer.valueOf(i)));
        C2324781FsX.LIZ("SchemaUtil", StringBuilderCache.release(sb));
        return (String) linkedHashMap.get(Integer.valueOf(i));
    }

    public static String LIZLLL(int i) {
        LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("type:");
        sb.append(i);
        sb.append(", TemplateName: ");
        LinkedHashMap linkedHashMap = (LinkedHashMap) LIZLLL;
        sb.append((String) linkedHashMap.get(Integer.valueOf(i)));
        C2324781FsX.LIZ("SchemaUtil", StringBuilderCache.release(sb));
        return (String) linkedHashMap.get(Integer.valueOf(i));
    }

    public static String LJI(ShoppingGuideViewModel shoppingGuideViewModel, String word, String str, String searchEntranceStyle) {
        C2325001Fst c2325001FstLIZIZ;
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(searchEntranceStyle, "searchEntranceStyle");
        InterfaceC2325031Fsw interfaceC2325031FswLIZ = C2325021Fsv.LIZ(shoppingGuideViewModel);
        String str2 = null;
        if (interfaceC2325031FswLIZ != null) {
            c2325001FstLIZIZ = interfaceC2325031FswLIZ.LIZIZ();
        } else {
            c2325001FstLIZIZ = null;
        }
        Uri.Builder builderAppendQueryParameter = Uri.parse("aweme://search").buildUpon().appendQueryParameter("enter_from", C2325021Fsv.LJ(shoppingGuideViewModel)).appendQueryParameter("previous_page", C2325021Fsv.LJ(shoppingGuideViewModel)).appendQueryParameter("enter_method", str);
        if (c2325001FstLIZIZ != null) {
            str2 = c2325001FstLIZIZ.LJ;
        }
        String string = builderAppendQueryParameter.appendQueryParameter("enter_from_second", str2).appendQueryParameter("search_entrance_style", searchEntranceStyle).appendQueryParameter("search_style", "commodity_center").appendQueryParameter("need_prefetch", ProfileManager.VERSION).appendQueryParameter("type", "goods").appendQueryParameter("needBack2Origin", ProfileManager.VERSION).appendQueryParameter("is_direct_jump", ProfileManager.VERSION).appendQueryParameter("should_keep_one_commodity_tab", "0").appendQueryParameter("keyword", word).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static String LIZ(ShoppingGuideViewModel shoppingGuideViewModel, Context context, C2324921Fsl c2324921Fsl, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, long j) {
        C603802Gz c603802Gz;
        C603802Gz c603802Gz2;
        String str11 = str9;
        String str12 = str8;
        String str13 = str7;
        String str14 = str6;
        String str15 = str5;
        String str16 = str4;
        String str17 = str3;
        String str18 = str2;
        String str19 = str;
        String str20 = ProfileManager.VERSION;
        Object obj = "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fecom%2Flynx%2Fecom_llm_shopping_guide%2Ffeedback%2Ftemplate.js&gravity=bottom&height_percent=100&radius=0&type=fullscreen&open_animate=0&add_safe_area_height=1&web_bg_color=%2300000000&disable_input_scroll=1&hide_nav_bar=1&trans_status_bar=1&status_bar_color=black";
        try {
            Object obj2 = ExperimentEntityUtiilKt.setting("commerce_llm_shopping_guide_feedback_schema", String.class, "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fecom%2Flynx%2Fecom_llm_shopping_guide%2Ffeedback%2Ftemplate.js&gravity=bottom&height_percent=100&radius=0&type=fullscreen&open_animate=0&add_safe_area_height=1&web_bg_color=%2300000000&disable_input_scroll=1&hide_nav_bar=1&trans_status_bar=1&status_bar_color=black", Setting.INSTANCE.isSticky());
            if (obj2 == null) {
                Intrinsics.throwNpe();
            }
            obj = obj2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ass1.uti.sch25", "getCOMMERCE_LLM_SHOPPING_GUIDE_FEEDBACK_SCHEMA", "java/lang/Exception", ProfileManager.VERSION);
        }
        C603802Gz c603802Gz3 = new C603802Gz((String) obj);
        String strLIZ = C550160Lb9.LIZ((String) ((LinkedHashMap) c603802Gz3.LIZIZ).get("url"));
        if (strLIZ != null) {
            c603802Gz = new C603802Gz(strLIZ);
        } else {
            c603802Gz = null;
        }
        if (c603802Gz == null) {
            c603802Gz2 = c603802Gz3;
        } else {
            c603802Gz2 = c603802Gz;
        }
        if (str10 != null) {
            str20 = str10;
        }
        c603802Gz2.LIZ("op_type", str20);
        String str21 = "";
        if (str19 == null) {
            str19 = "";
        }
        c603802Gz2.LIZ("message_id", str19);
        if (str18 == null) {
            str18 = "";
        }
        c603802Gz2.LIZ("msg_id", str18);
        if (str17 == null) {
            str17 = "";
        }
        c603802Gz2.LIZ("conversation_id", str17);
        if (str16 == null) {
            str16 = "";
        }
        c603802Gz2.LIZ("session_id", str16);
        if (str15 == null) {
            str15 = "";
        }
        c603802Gz2.LIZ("msg_query_id", str15);
        if (str14 == null) {
            str14 = "";
        }
        c603802Gz2.LIZ("msg_query", str14);
        if (str13 == null) {
            str13 = "";
        }
        c603802Gz2.LIZ("enter_from", str13);
        if (str12 == null) {
            str12 = "";
        }
        c603802Gz2.LIZ("previous_page", str12);
        if (str11 == null) {
            str11 = "";
        }
        c603802Gz2.LIZ("enter_bot_method", str11);
        if (str10 != null) {
            str21 = str10;
        }
        c603802Gz2.LIZ("op_type", str21);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(DataUtil.LIZ(shoppingGuideViewModel, context, c2324921Fsl, null, -1, j));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        c603802Gz2.LIZ("event_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        if (c603802Gz != null) {
            c603802Gz3.LIZ("url", c603802Gz.LIZIZ());
        }
        return c603802Gz3.LIZIZ();
    }
}
