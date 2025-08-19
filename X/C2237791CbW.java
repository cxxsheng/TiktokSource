package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CbW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2237791CbW implements C11GY {
    public final Map<Class<? extends AbstractC2237801CbX>, AbstractC2237801CbX> LIZ = new LinkedHashMap();
    public final String LIZIZ = "FormatLiveTaskGraph";

    @Override // X.C11GY
    public final void LIZ(Class<? extends AbstractC2237801CbX> task, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(task, "task");
        AbstractC2237801CbX abstractC2237801CbX = (AbstractC2237801CbX) ((LinkedHashMap) this.LIZ).get(task);
        if (abstractC2237801CbX != null) {
            String str = this.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("run task ");
            sb.append(task.getName());
            ALogger.i(str, StringBuilderCache.release(sb));
            abstractC2237801CbX.LIZ(map);
        }
    }
}
