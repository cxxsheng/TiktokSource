package X;

import android.content.Context;
import android.content.res.Resources;
import com.dy.resources.TypedArrayPool;
import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* renamed from: X.0jCZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1276040jCZ {
    public static int LIZ;
    public static int LIZIZ;
    public static final Object LIZJ = new Object();
    public static final LinkedHashMap<Integer, C1276070jCc> LIZLLL = new LinkedHashMap<>();
    public static final HashSet<Integer> LJ = new HashSet<>();

    public static void LIZ(Context context) {
        if (LIZ == 1 && C1014220cOH.LIZIZ) {
            Resources resources = context.getResources();
            TypedArrayPool typedArrayPool = new TypedArrayPool(5, new C1276060jCb(resources));
            try {
                Field declaredField = Resources.class.getDeclaredField("mTypedArrayPool");
                declaredField.setAccessible(true);
                declaredField.set(resources, typedArrayPool);
            } catch (Exception unused) {
            }
        }
    }
}
