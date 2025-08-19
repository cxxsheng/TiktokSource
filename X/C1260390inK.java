package X;

import android.content.Context;
import com.bytedance.jarvis.base.exception.UninitializedException;

/* renamed from: X.0inK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1260390inK {
    public static Context LIZ;

    public static Context LIZ() {
        Context context = LIZ;
        if (context != null) {
            return context;
        }
        throw new UninitializedException("GlobalContext");
    }
}
