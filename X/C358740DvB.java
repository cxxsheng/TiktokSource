package X;

import android.content.Context;
import com.bytedance.android.ec.core.legacy.StatusBarUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DvB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C358740DvB {
    public final String LIZ;
    public final Map<String, Map<String, Object>> LIZIZ;

    public C358740DvB(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = C357840Dtj.LIZLLL(Integer.valueOf(StatusBarUtils.getStatusBarHeight(context))).toString();
        this.LIZIZ = new LinkedHashMap();
    }

    public final void LIZ(Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        for (Map.Entry entry : ((LinkedHashMap) this.LIZIZ).entrySet()) {
            if (((Map) entry.getValue()).containsKey("counter_active")) {
                ((Map) entry.getValue()).put("counter_active", value);
            }
        }
    }
}
