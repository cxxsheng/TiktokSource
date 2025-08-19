package X;

import android.os.Bundle;
import android.os.Parcelable;
import com.google.gson.internal.LinkedTreeMap;
import java.io.Serializable;
import java.util.Map;

/* renamed from: X.0QMA, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QMA {
    public static final void LIZ(Bundle bundle, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                bundle.putString(str, (String) value);
            } else if (value instanceof Integer) {
                bundle.putInt(str, ((Number) value).intValue());
            } else if (value instanceof Double) {
                bundle.putDouble(str, ((Number) value).doubleValue());
            } else if (value instanceof Float) {
                bundle.putFloat(str, ((Number) value).floatValue());
            } else if (value instanceof Long) {
                bundle.putLong(str, ((Number) value).longValue());
            } else if (value instanceof LinkedTreeMap) {
                bundle.putString(str, C1192580h1x.LIZIZ.toJson(value));
            } else if (value instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) value);
            } else if (value instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) value);
            }
        }
    }
}
