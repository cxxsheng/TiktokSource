package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.c2page.impl.service.C2CardServiceImpl;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.1B8e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2204131B8e {
    public static final Integer LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        KClass<?> kClassLJI = C2CardServiceImpl.LJIILIIL().LJI(str);
        if (kClassLJI == null) {
            return null;
        }
        C1B7U c1b7u = C1B7U.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(JvmClassMappingKt.getJavaClass((KClass) kClassLJI).getName());
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        c1b7u.getClass();
        return Integer.valueOf(C1B7U.LIZIZ(strRelease));
    }
}
