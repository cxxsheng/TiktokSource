package X;

import kotlin.Deprecated;
import kotlin.ReplaceWith;
import org.json.JSONObject;

/* renamed from: X.0Zjl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public interface InterfaceC912220Zjl {
    @Deprecated(message = "methodName is deprecated, Use onMessage(message: JSONObject?) instead", replaceWith = @ReplaceWith(expression = "onMessage(message: JSONObject?)", imports = {}))
    JSONObject onMessage(String str, JSONObject jSONObject);

    JSONObject onMessage(JSONObject jSONObject);
}
