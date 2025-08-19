package X;

import android.text.TextUtils;
import android.util.LruCache;

/* renamed from: X.12bN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19829012bN {
    public final LruCache<String, Boolean> LIZ = new LruCache<>(128);

    public final boolean LIZ(String str) {
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        synchronized (this) {
            Boolean bool = this.LIZ.get(str);
            if (bool != null && bool.booleanValue()) {
                z = true;
            }
        }
        return z;
    }
}
