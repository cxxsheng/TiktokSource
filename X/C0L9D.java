package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L9D, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L9D {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shareDailyNewStyleLog ");
        sb.append(msg);
        ToolsLogUtil.d(c1776250wDM, StringBuilderCache.release(sb));
    }

    public static void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("storyOptimize ");
        sb.append(msg);
        ToolsLogUtil.d(c1776250wDM, StringBuilderCache.release(sb));
    }

    public static void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stream-edit ");
        sb.append(msg);
        ToolsLogUtil.d(c1776250wDM, StringBuilderCache.release(sb));
    }
}
