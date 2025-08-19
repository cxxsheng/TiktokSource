package X;

import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import org.json.JSONObject;

/* renamed from: X.0Wdb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public interface InterfaceC831960Wdb extends InterfaceC1563310qfu, InterfaceC1563400qg3 {
    @Deprecated(message = "Only for PIA 1.x, will be removed later.", replaceWith = @ReplaceWith(expression = "null", imports = {}))
    void LJ();

    void sendEvent(String str, Map<String, ? extends Object> map);

    void sendEvent(String str, JSONObject jSONObject);
}
