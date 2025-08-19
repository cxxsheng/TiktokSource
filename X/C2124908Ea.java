package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Ea, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2124908Ea {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Object obj, String msg) {
        String simpleName;
        StringBuilder sb = StringBuilderCache.get();
        Integer numValueOf = null;
        if (obj != null) {
            simpleName = obj.getClass().getSimpleName();
        } else {
            simpleName = null;
        }
        sb.append(simpleName);
        if (obj != null) {
            numValueOf = Integer.valueOf(obj.hashCode());
        }
        sb.append(numValueOf);
        String strRelease = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("LiveTab_");
        sb2.append(strRelease);
        ALog.i(StringBuilderCache.release(sb2), msg);
    }
}
