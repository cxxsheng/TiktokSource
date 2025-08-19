package X;

import android.text.TextUtils;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;

/* renamed from: X.0g70, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1157270g70 extends C1157280g71 {
    public static HashMap LIZ() {
        C1158610g9A appExtraConfig = LuckyCatConfigManager.getInstance().getAppExtraConfig();
        if (appExtraConfig == null) {
            return null;
        }
        String str = appExtraConfig.LJJIII;
        String str2 = appExtraConfig.LJJII;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (LuckyCatConfigManager.getInstance().isDebug()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(LuckyCatConfigManager.getInstance().getAppContext(), R.string.__res_0x7f1122c4, 0));
            }
            return null;
        }
        if (!TextUtils.isEmpty(str)) {
            HashMap map = new HashMap();
            map.put("X-TT-ENV", str);
            map.put("X-USE-PPE", ProfileManager.VERSION);
            return map;
        }
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        HashMap map2 = new HashMap();
        map2.put("X-TT-ENV", str2);
        return map2;
    }
}
