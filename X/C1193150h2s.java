package X;

import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "will be remove, use AnnieX")
/* renamed from: X.0h2s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1193150h2s {
    public static final C1193190h2w LIZ = new C1193190h2w();

    public static boolean LIZ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        C1193190h2w c1193190h2w = LIZ;
        c1193190h2w.getClass();
        List<C1193180h2v> mViewCacheList = c1193190h2w.LIZ;
        Intrinsics.checkNotNullExpressionValue(mViewCacheList, "mViewCacheList");
        synchronized (mViewCacheList) {
            for (C1193180h2v c1193180h2v : c1193190h2w.LIZ) {
                if (Intrinsics.areEqual(c1193180h2v.LIZ, schema) && (!c1193180h2v.LIZIZ.LIZ.isLoading() || !c1193180h2v.LIZIZ.LIZJ)) {
                    return true;
                }
            }
            return false;
        }
    }

    public static void LIZIZ(String schema, C894870Yws bulletView) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(bulletView, "bulletView");
        C1193190h2w c1193190h2w = LIZ;
        c1193190h2w.getClass();
        if (c1193190h2w.LIZ.size() == 15) {
            c1193190h2w.LIZ.remove(0);
        }
        c1193190h2w.LIZ.add(new C1193180h2v(schema, bulletView));
    }
}
