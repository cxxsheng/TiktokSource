package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07os, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2019507os {
    public static final HashMap<String, WeakReference<Function0<C883220Ye5>>> LIZ = new HashMap<>();

    @JvmStatic
    public static final void LIZ(String aid, String eid, Function0<C883220Ye5> function0) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(eid, "eid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aid);
        sb.append('/');
        sb.append(eid);
        LIZ.put(StringBuilderCache.release(sb), new WeakReference<>(function0));
    }
}
