package X;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceManager;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0ZgC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C910010ZgC {
    public static final <T extends IService> T LIZ(KClass<T> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        Class javaClass = JvmClassMappingKt.getJavaClass((KClass) kClass);
        Intrinsics.checkNotNullParameter(javaClass, "<this>");
        return (T) ServiceManager.getService(javaClass);
    }
}
