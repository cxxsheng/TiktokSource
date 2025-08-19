package X;

import com.ss.android.ugc.aweme.feed.model.Video;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0zUd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1902280zUd {
    public final Map<Object, Object> LIZ = new LinkedHashMap();

    public final <T> Video LIZ(Class<T> clazz, T t2) {
        Function1 function1;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Object obj = ((LinkedHashMap) this.LIZ).get(clazz);
        if (obj == null || !TypeIntrinsics.isFunctionOfArity(obj, 1) || (function1 = (Function1) obj) == null) {
            return null;
        }
        return (Video) function1.invoke(t2);
    }
}
