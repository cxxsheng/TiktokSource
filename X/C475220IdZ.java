package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.base.MiniAppContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IdZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C475220IdZ {
    public static String LIZ(MiniAppContext appContext, String str) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(appContext.getAppInfo().getAppId());
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
