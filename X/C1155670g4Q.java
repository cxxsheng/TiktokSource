package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogALog;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0g4Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1155670g4Q {

    @SerializedName("stages")
    public final Map<String, String> LIZ = new LinkedHashMap();

    public final Map<String, String> LIZ() {
        return this.LIZ;
    }

    public final void LIZIZ(String str, String str2) {
        if (str2 == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pushStage error: name: ");
            sb.append(str);
            sb.append(" sessionId: ");
            sb.append(str2);
            LuckyDogALog.i("LuckyDogDyLogger", StringBuilderCache.release(sb));
            return;
        }
        this.LIZ.put(str, str2);
    }
}
