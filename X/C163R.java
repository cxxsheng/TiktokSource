package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.163R, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C163R {
    public final int LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public int LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public final String LJIIL;

    public C163R() {
        String tabStyle = String.valueOf(ABManager.getInstance().getIntValue(true, "poi_collect_tab_style", 31744, 0));
        Intrinsics.checkNotNullParameter(tabStyle, "tabStyle");
        this.LIZ = 0;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = 0;
        this.LJIIJ = null;
        this.LJIIJJI = null;
        this.LJIIL = tabStyle;
    }

    public final Map<String, Object> LIZ() {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("cursor", Integer.valueOf(this.LIZ));
        linkedHashMap.put("count", 12);
        String str2 = this.LIZIZ;
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("page_key", str2);
        String str3 = this.LJIIJJI;
        if (str3 != null) {
            linkedHashMap.put("is_profile_explore_style", str3);
        }
        linkedHashMap.put("poi_collect_tab_style", this.LJIIL);
        String str4 = this.LJFF;
        if (str4 != null) {
            linkedHashMap.put("selector_type1", str4);
        }
        String str5 = this.LJI;
        if (str5 != null) {
            linkedHashMap.put("selector_type2", str5);
        }
        String str6 = this.LJII;
        if (str6 != null) {
            linkedHashMap.put("selector_type2_v2", str6);
        }
        String str7 = this.LJIIIIZZ;
        if (str7 != null) {
            linkedHashMap.put("selector_typecode", str7);
        }
        String str8 = this.LJIIJ;
        if (str8 != null) {
            linkedHashMap.put("shortcut_selector_json", str8);
        }
        String str9 = this.LIZJ;
        if (str9 != null) {
            linkedHashMap.put("previous_enter_from", str9);
        }
        linkedHashMap.put("poi_collect_sort_type", Integer.valueOf(this.LJIIIZ));
        String str10 = this.LIZLLL;
        if (str10 != null) {
            linkedHashMap.put("sec_user_id", str10);
        }
        String str11 = this.LJ;
        if (str11 != null) {
            linkedHashMap.put("to_user_id", str11);
        }
        linkedHashMap.put("is_guest_access", Boolean.FALSE);
        Object obj = linkedHashMap.get("to_user_id");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str) && !Intrinsics.areEqual(str, AccountProxyService.userService().getCurUserId())) {
            linkedHashMap.put("is_guest_access", Boolean.TRUE);
        }
        linkedHashMap.put("display_style", 1);
        linkedHashMap.put("poi_collect_optimize_style", 2);
        linkedHashMap.put("source", "0");
        linkedHashMap.put("groupon_card_v2", ProfileManager.VERSION);
        return linkedHashMap;
    }
}
