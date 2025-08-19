package X;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.14RI, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14RI {
    public static final Map<Resources.Theme, C14RI> LJ = new ConcurrentHashMap();
    public final Context LIZ;
    public final Resources.Theme LIZIZ;
    public Resources.Theme LIZJ;
    public final Map<C14RE, TypedArray> LIZLLL = new ConcurrentHashMap();

    public C14RI(Context context) {
        this.LIZ = context;
        this.LIZIZ = context.getTheme();
    }
}
