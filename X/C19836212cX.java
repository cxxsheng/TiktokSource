package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12cX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19836212cX {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BDLynx_");
        sb.append(tag);
        LLog.d(StringBuilderCache.release(sb), str);
    }

    public static void LIZIZ(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BDLynx_");
        sb.append(tag);
        LLog.e(StringBuilderCache.release(sb), str);
    }

    public static void LIZJ(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BDLynx_");
        sb.append(tag);
        LLog.i(StringBuilderCache.release(sb), str);
    }
}
