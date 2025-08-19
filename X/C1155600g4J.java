package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0g4J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1155600g4J {

    @SerializedName("stages")
    public final Map<String, String> LIZ = new LinkedHashMap();

    public final Map<String, String> LIZ() {
        return this.LIZ;
    }

    public final void LIZIZ(String str) {
        if (str == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pushStage error: name: ");
            sb.append("schema");
            sb.append(" sessionId: ");
            sb.append(str);
            C1160410gC4.LIZJ("LuckyCatDyLogger", StringBuilderCache.release(sb));
            return;
        }
        this.LIZ.put("schema", str);
    }
}
