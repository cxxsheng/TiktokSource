package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0dh5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1064320dh5 {
    public static String LIZ(AbstractC1064350dh8 abstractC1064350dh8, AbstractC1064280dh1 abstractC1064280dh1) throws JSONException {
        String strLIZ;
        JSONObject jSONObject = new JSONObject();
        String str = abstractC1064350dh8.LIZJ;
        if (str != null && str.length() > 0) {
            jSONObject.put("cid", str);
        }
        abstractC1064350dh8.LIZ();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        if (abstractC1064280dh1 != null) {
            strLIZ = abstractC1064280dh1.LIZ();
        } else {
            strLIZ = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        sb.append(' ');
        sb.append(strLIZ);
        return StringBuilderCache.release(sb);
    }
}
