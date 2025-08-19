package X;

import com.bytedance.android.annie.param.AnnieXLiveContext;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XNP, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XNP {
    public static final String LIZJ(AnnieXLiveContext annieXLiveContext) {
        String string;
        StringBuilder sb = new StringBuilder("[");
        if (annieXLiveContext == null || (string = Integer.valueOf(annieXLiveContext.hashCode()).toString()) == null) {
            string = "unknown";
        }
        sb.append(string);
        sb.append(']');
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "stringBuilder.toString()");
        return string2;
    }

    public static final void LIZ(HybridLogger hybridLogger, String tag, String msg, AnnieXLiveContext annieXLiveContext) {
        Intrinsics.checkNotNullParameter(hybridLogger, "<this>");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZJ(annieXLiveContext));
        sb.append(msg);
        hybridLogger.e(tag, StringBuilderCache.release(sb), null, null);
    }

    public static final void LIZIZ(HybridLogger hybridLogger, String tag, String msg, AnnieXLiveContext annieXLiveContext) {
        Intrinsics.checkNotNullParameter(hybridLogger, "<this>");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZJ(annieXLiveContext));
        sb.append(msg);
        hybridLogger.i(tag, StringBuilderCache.release(sb), null, null);
    }
}
