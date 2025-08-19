package X;

import android.content.Context;
import com.bytedance.push.settings.ILocalSettings;
import com.bytedance.push.settings.ISettings;

/* renamed from: X.0HTK, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HTK {
    public static final C0HCN LIZ;
    public static final C0HTJ LIZIZ;
    public static final C0HTI LIZJ;

    static {
        C0HCN c0hcn = new C0HCN();
        LIZ = c0hcn;
        LIZIZ = new C0HTJ(c0hcn);
        LIZJ = new C0HTI();
    }

    public static <T> T LIZ(Context context, Class<T> cls) {
        if (ISettings.class.isAssignableFrom(cls)) {
            return (T) LIZJ.LIZJ(context, cls);
        }
        if (ILocalSettings.class.isAssignableFrom(cls)) {
            return (T) LIZIZ.LIZIZ(context, cls);
        }
        throw new IllegalArgumentException("tClass must be child of ISettings or ILocalSettings");
    }
}
