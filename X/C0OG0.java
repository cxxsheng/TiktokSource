package X;

import android.view.View;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OG0, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OG0 {
    public static C620570OFo LIZIZ;
    public static boolean LIZJ;
    public static final C0OG0 LIZ = new C0OG0();
    public static final C620890OGu LIZLLL = new C620890OGu();

    public static String LIZ(int i) {
        if (i == 1) {
            return "product";
        }
        if (i > 1) {
            return "scroll";
        }
        return null;
    }

    public static Double LIZIZ() {
        C620570OFo c620570OFo = LIZIZ;
        if (c620570OFo != null) {
            return Double.valueOf(c620570OFo.LIZIZ);
        }
        return null;
    }

    public static void LJIIIZ(BtmModel btmModel, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(btmModel, "btmModel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livesdk_replay_product_entrance_");
        if (z) {
            str = "click";
        } else {
            str = "show";
        }
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        HashMap map = new HashMap();
        map.put("ecom_entrance_form", "replay_list_card");
        LIZJ(strRelease, btmModel.getBtm(), BtmSDK.INSTANCE.getPageId(btmModel.getPageFinder()), map);
    }

    public final void LJII(int i, Long l) {
        C620570OFo c620570OFo = LIZIZ;
        if (c620570OFo != null) {
            c620570OFo.LIZJ = C0HHS.LIZ();
        }
        HashMap map = new HashMap();
        map.put("ecom_entrance_form", "replay_popup_card");
        if (l != null) {
            map.put("explain_replay_play_num", String.valueOf(l.longValue()));
        }
        String strLIZ = LIZ(i);
        if (strLIZ != null) {
            map.put("replay_type", strLIZ);
        }
        getClass();
        LIZJ("livesdk_explain_replay_play", null, null, map);
    }

    public static void LJIIJ(String str, String str2, int i) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        HashMap map = new HashMap();
        map.put("duration", "");
        LIZJ("livesdk_explain_replay_tolive_show", str, str2, map);
    }

    public static void LJIIIIZZ(View view, C619130OAa entry, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(entry, "entry");
        String pageId = BtmSDK.INSTANCE.getPageId(PageFinder.via(view));
        int iLIZ = entry.LIZ();
        String strRelease = null;
        if (iLIZ != 1 && iLIZ != 2) {
            if (iLIZ != 3) {
                if (iLIZ != 4) {
                    str = null;
                } else {
                    str = "a1.b351259.c649203.d697984";
                }
            } else {
                str = "a1.b351259.c649203.d463214";
            }
        } else {
            str = "a1.b351259.c649203.d614470";
        }
        int iLIZ2 = entry.LIZ();
        String str2 = "click";
        if (iLIZ2 != 1 && iLIZ2 != 2) {
            if (iLIZ2 != 3) {
                if (iLIZ2 == 4) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("livesdk_replay_");
                    if (!z) {
                        str2 = "show";
                    }
                    sb.append(str2);
                    sb.append("_cart_entrance");
                    strRelease = StringBuilderCache.release(sb);
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("livesdk_replay_");
                if (!z) {
                    str2 = "show";
                }
                sb2.append(str2);
                sb2.append("_order_entrance");
                strRelease = StringBuilderCache.release(sb2);
            }
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("livesdk_replay_");
            if (!z) {
                str2 = "show";
            }
            sb3.append(str2);
            sb3.append("_consultation_entrance");
            strRelease = StringBuilderCache.release(sb3);
        }
        HashMap map = new HashMap();
        map.put("ecom_entrance_form", "replay_list_card");
        map.put("entry_type", String.valueOf(entry.LIZ()));
        if (strRelease != null) {
            LIZJ(strRelease, str, pageId, map);
        }
    }

    public static void LJIIJJI(BtmModel btmModel, int i, boolean z) {
        String str;
        String str2;
        String str3;
        HashMap<String, String> map;
        String str4;
        HashMap<String, String> map2;
        Intrinsics.checkNotNullParameter(btmModel, "btmModel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livesdk_replay_");
        if (z) {
            str = "click";
        } else {
            str = "show";
        }
        sb.append(str);
        sb.append("_store_entrance");
        String strRelease = StringBuilderCache.release(sb);
        String str5 = "";
        if (i != 1) {
            if (i != 2) {
                str2 = "";
            } else {
                str2 = "window";
            }
        } else {
            str2 = "shop";
        }
        HashMap map3 = new HashMap();
        map3.put("ecom_entrance_form", "replay_list_card");
        map3.put("store_group_type", "live");
        C620570OFo c620570OFo = LIZIZ;
        if (c620570OFo == null || (map2 = c620570OFo.LIZ) == null || (str3 = map2.get("enter_method")) == null) {
            str3 = "";
        }
        map3.put("store_source_method", str3);
        C620570OFo c620570OFo2 = LIZIZ;
        if (c620570OFo2 != null && (map = c620570OFo2.LIZ) != null && (str4 = map.get("enter_from_merge")) != null) {
            str5 = str4;
        }
        map3.put("store_source_page", str5);
        map3.put("entrance_location", "replay_list_card");
        map3.put("store_type", str2);
        LIZJ(strRelease, btmModel.getBtm(), BtmSDK.INSTANCE.getPageId(btmModel.getPageFinder()), map3);
    }

    public static void LIZJ(String str, String str2, String str3, Map map) {
        C0OHA c0ohaLIZ;
        String str4;
        HashMap<String, String> map2;
        C0OG1 c0og1 = LIZLLL.LIZ;
        if (c0og1 != null && (c0ohaLIZ = c0og1.LIZ(str)) != null) {
            C620570OFo c620570OFo = LIZIZ;
            if (c620570OFo != null && (map2 = c620570OFo.LIZ) != null) {
                for (Map.Entry<String, String> entry : map2.entrySet()) {
                    c0ohaLIZ.LIZ(entry.getKey(), entry.getValue());
                }
            }
            if (LIZJ) {
                str4 = ProfileManager.VERSION;
            } else {
                str4 = "0";
            }
            c0ohaLIZ.LIZ("subtitle_status", str4);
            C620570OFo c620570OFo2 = LIZIZ;
            if (c620570OFo2 != null) {
                c0ohaLIZ.LIZ("system_volume_pct", String.valueOf(Double.valueOf(c620570OFo2.LIZIZ).doubleValue()));
            }
            c0ohaLIZ.LIZ("end_volume_pct", String.valueOf(C0HHS.LIZ()));
            if (map != null) {
                for (Map.Entry entry2 : map.entrySet()) {
                    c0ohaLIZ.LIZ((String) entry2.getKey(), (String) entry2.getValue());
                }
            }
            c0ohaLIZ.LJIIIIZZ(str2, str3);
        }
    }

    public static void LJI(Integer num, String cardStatus, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(cardStatus, "cardStatus");
        HashMap map = new HashMap();
        map.put("card_status", cardStatus);
        map.put("ecom_entrance_form", "replay_popup_card");
        if (num != null) {
            map.put("is_replay_default_product", String.valueOf(num.intValue()));
        }
        if (str != null) {
            map.put("replay_type", str);
        }
        LIZJ("livesdk_replay_popup_card_show", str2, str3, map);
    }

    public static void LJ(String clickArea, String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        HashMap map = new HashMap();
        if (str == null) {
            str = "";
        }
        map.put("card_status", str);
        map.put("click_area", clickArea);
        map.put("ecom_entrance_form", "replay_popup_card");
        if (str2 != null) {
            map.put("is_replay_default_product", str2);
        }
        if (str3 != null) {
            map.put("replay_type", str3);
        }
        LIZJ("livesdk_replay_popup_card_click", str4, str5, map);
    }
}
