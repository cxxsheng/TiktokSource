package X;

import O.O;
import java.net.URLDecoder;
import org.json.JSONArray;

/* renamed from: X.07eo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1957107eo {
    public static final String LIZ;

    static {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("可重复观看");
        jSONArray.put("不可退款");
        LIZ = O.C("https://lf9-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/live/douyin_entertainment_payment.html?category=5&rights=", URLDecoder.decode(jSONArray.toString()));
    }
}
