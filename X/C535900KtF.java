package X;

import O.O;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KtF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C535900KtF {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZJ("ShareGroupAbility", msg, null);
    }

    public static void LIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenPlatform_");
        sb.append(tag);
        ALog.d(StringBuilderCache.release(sb), msg);
    }

    public static void LIZLLL(String tag, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenPlatform_");
        sb.append(tag);
        ALog.e(StringBuilderCache.release(sb), th);
    }

    public static void LJ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenPlatform_");
        sb.append(tag);
        ALog.i(StringBuilderCache.release(sb), msg);
    }

    public static void LJFF(Object jsonObject, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        new StringBuilder();
        LJ("AUTH_AuthViewModel", O.C(msg, ", $", GsonUtil.toJson(jsonObject)));
    }

    public static void LIZJ(String tag, String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenPlatform_");
        sb.append(tag);
        ALog.e(StringBuilderCache.release(sb), msg, th);
    }
}
