package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;

/* renamed from: X.0EUc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C369550EUc {
    public final Map<String, JsonElement> LIZ;
    public final Map<String, C0ET8<?>> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C369550EUc(Map<String, ? extends JsonElement> slots) {
        Intrinsics.checkNotNullParameter(slots, "slots");
        this.LIZ = slots;
        this.LIZIZ = new LinkedHashMap();
    }

    public final C0ET8 LIZ(KSerializer kSerializer, String str) {
        JsonElement jsonElement = this.LIZ.get(str);
        if (jsonElement == null) {
            return null;
        }
        C0ET8 c0et8 = (C0ET8) ((LinkedHashMap) this.LIZIZ).get(str);
        if (c0et8 != null) {
            return c0et8;
        }
        C0ET8<?> c0et82 = (C0ET8) ((Json) C369560EUd.LIZ.getValue()).decodeFromJsonElement(kSerializer, jsonElement);
        this.LIZIZ.put(str, c0et82);
        return c0et82;
    }
}
