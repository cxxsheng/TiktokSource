package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.poi.anchor.settings.InjectParamConfig;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jmc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1298390jmc {
    public final Map<String, Object> LIZ = new LinkedHashMap();
    public final List<InjectParamConfig> LIZIZ = new ArrayList();
    public final List<InjectParamConfig> LIZJ = new ArrayList();

    public final void LIZ(Object value, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ.put(key, value);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addParamPool: key = ");
        sb.append(key);
        sb.append(" ,value = ");
        sb.append(value);
        ALog.d("PoiPublishLynxParamsInjector", StringBuilderCache.release(sb));
    }
}
