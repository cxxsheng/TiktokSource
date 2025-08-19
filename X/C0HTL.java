package X;

import android.content.Context;
import com.bytedance.push.settings.ILocalSettings;
import com.bytedance.push.settings.ISettings;

/* renamed from: X.0HTL, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HTL {
    public static final C0HTJ LIZ = new C0HTJ(new C0HCN());
    public static final C0HTI LIZIZ = new C0HTI();

    public static Object LIZ(Context context, Class cls) {
        if (ISettings.class.isAssignableFrom(cls)) {
            return LIZIZ.LIZJ(context, cls);
        }
        if (ILocalSettings.class.isAssignableFrom(cls)) {
            return LIZ.LIZIZ(context, cls);
        }
        throw new IllegalArgumentException("tClass must be child of ISettings or ILocalSettings");
    }
}
