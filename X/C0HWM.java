package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.alliance.settings.AllianceLocalSetting;
import com.bytedance.alliance.settings.AllianceOnlineSettings;
import com.bytedance.alliance.utils.Utils;
import com.bytedance.common.utility.StringUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.0HWM, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HWM implements C0HLS {
    public static final Set<String> LIZIZ = new HashSet(Arrays.asList("com.ss.android.article.news", "com.ss.android.ugc.aweme", "com.ss.android.article.video", "com.ss.android.ugc.aweme.lite", "com.dragon.read", "com.lemon.lv", "com.ss.android.ugc.live", "com.ss.android.article.lite", "com.ss.android.auto", "com.xs.fm"));
    public Context LIZ;

    public C0HWM(Context context) {
        this.LIZ = context;
    }

    public final AllianceLocalSetting LIZJ(Context context) {
        if (context != null) {
            this.LIZ = context;
        }
        return (AllianceLocalSetting) C0HTK.LIZ(this.LIZ, AllianceLocalSetting.class);
    }

    public final AllianceOnlineSettings LIZLLL(Context context) {
        if (context != null) {
            this.LIZ = context;
        }
        return (AllianceOnlineSettings) C0HTK.LIZ(this.LIZ, AllianceOnlineSettings.class);
    }

    public final Set<String> LIZIZ(Context context) {
        if (context != null) {
            this.LIZ = context;
        }
        HashSet hashSet = new HashSet();
        String strLJJLIIIJJI = LIZLLL(this.LIZ).LJJLIIIJJI();
        if (!TextUtils.isEmpty(strLJJLIIIJJI)) {
            List<String> listLJIJI = Utils.LJIJI(strLJJLIIIJJI);
            if (!((ArrayList) listLJIJI).isEmpty()) {
                hashSet.addAll(listLJIJI);
            }
            return hashSet;
        }
        hashSet.add("keep_alive_try_success");
        hashSet.add("keep_alive_from");
        hashSet.add("push_show_ug");
        hashSet.add("pull_request");
        hashSet.add("pull_request_result");
        hashSet.add("pull_start");
        hashSet.add("red_badge_show");
        hashSet.add("alliance_receive_message");
        hashSet.add("bdpush_hw_user_type_mark_result");
        return hashSet;
    }

    public final void LIZ(Context context, String str, String str2) {
        if (context != null) {
            this.LIZ = context;
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            Map mapStringToMap = StringUtils.stringToMap(LIZJ(context).LLLFFI(), new LinkedHashMap());
            if (mapStringToMap == null) {
                mapStringToMap = new LinkedHashMap();
            }
            if (!mapStringToMap.containsKey(str)) {
                mapStringToMap.put(str, str2);
            }
            LIZJ(context).LLJZ(StringUtils.mapToString(mapStringToMap));
        }
    }
}
