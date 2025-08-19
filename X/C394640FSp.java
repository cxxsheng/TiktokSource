package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelStoreOwner;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FSp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C394640FSp {
    public final Context LIZ;
    public ViewModelStoreOwner LIZIZ;
    public FragmentManager LIZJ;
    public Fragment LIZLLL;
    public final Map<Class<?>, Map<Integer, Object>> LJ;

    public final FragmentManager LIZIZ() {
        FragmentManager fragmentManager = this.LIZJ;
        if (fragmentManager != null) {
            return fragmentManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fragmentManager");
        return null;
    }

    public C394640FSp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LJ = new LinkedHashMap();
    }

    public final <T> T LIZ(Class<?> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Map map = (Map) ((LinkedHashMap) this.LJ).get(clazz);
        if (map == null || map.values().isEmpty()) {
            return null;
        }
        T t2 = (T) map.get(-1);
        if (t2 == null && (t2 = (T) CollectionsKt___CollectionsKt.first(map.values())) == null) {
            return null;
        }
        return t2;
    }
}
