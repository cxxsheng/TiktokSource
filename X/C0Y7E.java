package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Y7E, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y7E {
    public final ItemMobParam LIZ;
    public final Map<String, Object> LIZIZ;
    public final int LIZJ;
    public final Aweme LIZLLL;
    public final String LJ;

    public final String LIZ() {
        String str;
        Map<String, Object> map = this.LIZIZ;
        Object obj = null;
        if (map != null) {
            obj = map.get("ala_src");
        }
        if (!(obj instanceof String) || (str = (String) obj) == null) {
            return "";
        }
        return str;
    }

    public final String LIZLLL() {
        String str = this.LIZ.LJJIIJZLJL.get("search_result_id");
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String LIZIZ() {
        if (TextUtils.isEmpty(this.LJ)) {
            return "";
        }
        try {
            String str = this.LJ;
            Intrinsics.checkNotNull(str);
            String strOptString = new JSONObject(str).optString("impr_id", "");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            return strOptString;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.foo1.sea179", "imp3id", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    public final String LIZJ() {
        if (!TextUtils.isEmpty(this.LJ)) {
            try {
                String str = this.LJ;
                Intrinsics.checkNotNull(str);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(str));
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.foo1.sea179", "lpb", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        }
        return "";
    }

    public C0Y7E(ItemMobParam itemMobParam, Map<String, ? extends Object> map, int i, Aweme aweme) {
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        this.LIZ = itemMobParam;
        this.LIZIZ = map;
        this.LIZJ = i;
        this.LIZLLL = aweme;
        this.LJ = itemMobParam.LJJIIJZLJL.get("log_pb");
    }
}
