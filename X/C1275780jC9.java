package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotAdUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jC9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1275780jC9<T> implements Observer {
    public static final C1275780jC9<T> a = new C1275780jC9<>();

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C21337218Vj c21337218Vj = (C21337218Vj) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("splash state: ");
        sb.append(c21337218Vj.LIZ);
        C1267060iy5.LIZ(StringBuilderCache.release(sb));
        String str = c21337218Vj.LIZ;
        if (Intrinsics.areEqual(str, "Showing")) {
            SnapShotAdUtil.LIZ = true;
            return;
        }
        if (!Intrinsics.areEqual(str, "Gone")) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("splash state GONE，hasSplashShown: ");
        sb2.append(SnapShotAdUtil.LIZ);
        C1267060iy5.LIZ(StringBuilderCache.release(sb2));
        SnapShotAdUtil.LIZIZ = SnapShotAdUtil.LIZ;
        SnapShotAdUtil.LIZ = false;
    }
}
