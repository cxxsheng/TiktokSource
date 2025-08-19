package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.07Dr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1869207Dr {
    public static boolean LIZ;
    public static final Map<String, String> LIZIZ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("1455_new_no_rebate_channel", "task_130004");
        linkedHashMap.put("ad_reward_stream", "inspire_task");
        linkedHashMap.put("ad_reward_link_single", "live_cell");
        linkedHashMap.put("ad_reward_link_single", "video_head");
        linkedHashMap.put("ad_reward_link_stream", "live_cell");
        linkedHashMap.put("ad_reward_link_stream", "video_head");
        LIZIZ = linkedHashMap;
    }

    @JvmStatic
    public static final boolean LIZJ() {
        Long lLIZ;
        C1869607Dv c1869607DvLIZIZ = LIZIZ();
        if (c1869607DvLIZIZ == null) {
            return false;
        }
        LIZ = true;
        C1869507Du c1869507DuLIZIZ = c1869607DvLIZIZ.LIZIZ();
        if (c1869507DuLIZIZ == null || (lLIZ = c1869507DuLIZIZ.LIZ()) == null || ((int) (lLIZ.longValue() - new Date().getTime())) < 1000) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void LIZLLL() {
        String strLIZJ;
        C1869507Du c1869507DuLIZIZ;
        if (LiveFlavorUtils.isDylite && LIZ()) {
            C1869607Dv c1869607DvLIZIZ = LIZIZ();
            if (c1869607DvLIZIZ != null && (c1869507DuLIZIZ = c1869607DvLIZIZ.LIZIZ()) != null) {
                strLIZJ = c1869507DuLIZIZ.LIZJ();
                if (strLIZJ != null && strLIZJ.length() != 0) {
                    return;
                }
            } else {
                strLIZJ = null;
            }
            ToastUtil.centerToast(strLIZJ);
        }
    }

    @JvmStatic
    public static final boolean LIZ() {
        String str;
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        String str2 = "";
        if (!filter.getMap().containsKey("enter_from_merge")) {
            str = "";
        } else {
            str = filter.getMap().get("enter_from_merge");
        }
        if (filter.getMap().containsKey("enter_method")) {
            str2 = filter.getMap().get("enter_method");
        }
        Map<String, String> map = LIZIZ;
        if (!map.containsKey(str) || !StringsKt__StringsJVMKt.equals$default((String) ((LinkedHashMap) map).get(str), str2, false, 2, null)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final C1869607Dv LIZIZ() {
        String strLIZ;
        String str = "ecom_retain_data";
        Map<String, String> map = C1869407Dt.LIZ;
        if (((HashMap) map).containsKey("ecom_retain_data")) {
            strLIZ = C1869407Dt.LIZ("ecom_retain_data");
        } else {
            str = "ad_reward_retain_data";
            if (((HashMap) map).containsKey("ad_reward_retain_data")) {
                strLIZ = C1869407Dt.LIZ("ad_reward_retain_data");
            }
            return null;
        }
        if (strLIZ != null && !StringsKt__StringsKt.isBlank(strLIZ)) {
            try {
                C1869607Dv c1869607Dv = (C1869607Dv) GsonProtectorUtils.fromJson(GsonHelper.get(), strLIZ, C1869607Dv.class);
                c1869607Dv.LIZ = str;
                return c1869607Dv;
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.qui14", "gcon2mem2", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                ALogger.e("QuitRoomUtil", e);
                throw e;
            }
        }
        return null;
    }
}
