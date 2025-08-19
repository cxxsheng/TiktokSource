package X;

import android.text.TextUtils;
import com.bytedance.geckox.statistic.IStatisticMonitor;
import com.bytedance.lynx.hybrid.utils.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* renamed from: X.0qdv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562080qdv implements IStatisticMonitor {
    public static final C1562080qdv LIZ = new C1562080qdv();

    @Override // com.bytedance.geckox.statistic.IStatisticMonitor
    public final void LIZ(String str, JSONObject jSONObject) {
        if (!TextUtils.isEmpty(str) && jSONObject != null) {
            InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("event:");
            sb.append(str);
            sb.append(",data:");
            sb.append(jSONObject);
            C595820NIj.LIZ(LogLevel.D, StringBuilderCache.release(sb), "GeckoXDepender");
        }
    }
}
