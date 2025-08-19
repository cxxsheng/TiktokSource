package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import org.json.JSONObject;

/* renamed from: X.0GQX, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GQX {
    public static final Keva LIZ = Keva.getRepo("aigc_ugc_fusion_tools_keva");

    public static void LIZ(C419510GQg c419510GQg) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        JSONObject jSONObject;
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        Keva keva = LIZ;
        if (keva != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fusion_tools_page_input");
            sb.append(currentUserID);
            String strRelease = StringBuilderCache.release(sb);
            if (c419510GQg == null || (jSONObject = FormatExtensionKtKt.toJSONObject(c419510GQg)) == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            }
            keva.storeString(strRelease, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
    }
}
