package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cNd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC1013820cNd<T> {
    public T LIZ = null;

    public abstract T LIZJ(String str);

    public T LIZIZ(Object value) {
        String str;
        Intrinsics.checkNotNullParameter(value, "value");
        if (!(value instanceof String) || (str = (String) value) == null) {
            return null;
        }
        return LIZJ(str);
    }

    public final void LIZ(Bundle data, String key, T t2) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = data.get(key);
        if (obj != null) {
            T tLIZIZ = LIZIZ(obj);
            this.LIZ = tLIZIZ;
            if (tLIZIZ != null) {
                return;
            }
            String value = obj.toString();
            Intrinsics.checkNotNullParameter(value, "value");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("parse value:");
            sb.append(value);
            sb.append(" for key:");
            sb.append(key);
            sb.append(" with error");
            C2126308Eo.LIZ("DitoContainerParam", StringBuilderCache.release(sb));
        }
        this.LIZ = t2;
    }
}
