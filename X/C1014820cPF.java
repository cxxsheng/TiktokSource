package X;

import com.bytedance.android.locallife.core.service.LifeServiceManager;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cPF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1014820cPF {
    public static final /* synthetic */ int LIZ = 0;

    public static Object LIZ(Class clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
        if (LifeServiceManager.LIZ.get(clazz) != null) {
            return LifeServiceManager.LIZ(clazz);
        }
        return null;
    }
}
