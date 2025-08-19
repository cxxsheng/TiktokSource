package X;

import androidx.collection.RenamedLruCache;
import com.bytedance.ies.ugc.aweme.hunter.background_js.BackgroundRuntimeState;
import com.bytedance.ies.ugc.aweme.hunter.background_js.cache_pool.HunterBackgroundRuntimeCachePool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GSL, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GSL {
    public static final HunterBackgroundRuntimeCachePool LIZ = new HunterBackgroundRuntimeCachePool();

    public static C1GSN LIZ(String schema, C1BZV c1bzv, C1GRD c1grd, C1GRC c1grc) {
        String str;
        String str2;
        C1GSN c1gsn;
        BackgroundRuntimeState backgroundRuntimeState;
        Intrinsics.checkNotNullParameter(schema, "schema");
        long jNanoTime = System.nanoTime();
        HunterBackgroundRuntimeCachePool hunterBackgroundRuntimeCachePool = LIZ;
        if (c1grd == null || (str = c1grd.LIZ) == null) {
            str = schema;
        }
        hunterBackgroundRuntimeCachePool.getClass();
        Reference reference = (Reference) ((RenamedLruCache) hunterBackgroundRuntimeCachePool.LIZ.getValue()).get(str);
        if (reference != null && (c1gsn = (C1GSN) reference.get()) != null && ((backgroundRuntimeState = c1gsn.k) == BackgroundRuntimeState.INIT || backgroundRuntimeState == BackgroundRuntimeState.LOADING || backgroundRuntimeState == BackgroundRuntimeState.SUCCESS)) {
            return c1gsn;
        }
        final C1GSN c1gsn2 = new C1GSN(schema, c1bzv, c1grd, c1grc);
        if (c1grd != null && (str2 = c1grd.LIZ) != null) {
            schema = str2;
        }
        ((RenamedLruCache) hunterBackgroundRuntimeCachePool.LIZ.getValue()).put(schema, new WeakReference(c1gsn2));
        C1802810wuC.LIZJ(new Runnable() { // from class: X.1GSM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                c1gsn2.LIZJ();
            }
        });
        c1gsn2.o = ((System.nanoTime() - jNanoTime) / 1000) / 1000.0d;
        return c1gsn2;
    }
}
