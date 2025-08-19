package X;

import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OEe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C620210OEe {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        ECLogService eCLogService = ECLogService.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExplainPlayback_");
        sb.append("ExplainPlaybackPresenter");
        eCLogService.tag(StringBuilderCache.release(sb)).d(message);
    }

    public static void LIZIZ(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        ECLogService eCLogService = ECLogService.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExplainPlayback_");
        sb.append(tag);
        eCLogService.tag(StringBuilderCache.release(sb)).i(message);
    }
}
