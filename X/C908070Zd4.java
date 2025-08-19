package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zd4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C908070Zd4 {
    public final String LIZ;
    public final Map<String, String> LIZIZ;

    public C908070Zd4() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewSourcePayLoadContent[");
        sb.append(hashCode());
        sb.append(']');
        this.LIZ = StringBuilderCache.release(sb);
        this.LIZIZ = new LinkedHashMap();
    }

    public final Object LIZ(Class clazz, Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        String str = (String) ((LinkedHashMap) this.LIZIZ).get(key);
        if (str == null) {
            String str2 = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("return default value for key:");
            sb.append(key);
            sb.append(", value:");
            sb.append(obj);
            sb.append(",caz null content");
            ALogger.d(str2, StringBuilderCache.release(sb));
            return obj;
        }
        Object objFromJson = GsonProtectorUtils.fromJson(GsonHelper.get(), str, (Class<Object>) clazz);
        if (objFromJson == null) {
            String str3 = this.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("return default value for key:");
            sb2.append(key);
            sb2.append(", value:");
            sb2.append(obj);
            sb2.append(",caz null value");
            ALogger.d(str3, StringBuilderCache.release(sb2));
            return obj;
        }
        return objFromJson;
    }
}
