package X;

import com.ss.android.ugc.aweme.comment.logger.CommentLoggerBuilder;
import com.ss.android.ugc.aweme.comment.logger.LoggerLevel;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dOw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1053070dOw {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final CommentLoggerBuilder LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        return new CommentLoggerBuilder(msg, LoggerLevel.ERROR);
    }

    @JvmStatic
    public static final CommentLoggerBuilder LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        return new CommentLoggerBuilder(msg, LoggerLevel.INFO);
    }
}
