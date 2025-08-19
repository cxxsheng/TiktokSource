package X;

import androidx.core.util.Consumer;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.logger.CommentLoggerBuilder;
import com.ss.android.ugc.aweme.comment.services.WatermarkVersion;
import com.ss.android.ugc.aweme.comment.ui.page.watermark.CommentWatermarkHelper;

/* renamed from: X.0dkf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1066540dkf<T> implements Consumer {
    public final /* synthetic */ WatermarkVersion LIZ;
    public final /* synthetic */ String LIZIZ;

    public C1066540dkf(WatermarkVersion watermarkVersion, String str) {
        this.LIZ = watermarkVersion;
        this.LIZIZ = str;
    }

    @Override // androidx.core.util.Consumer
    public final void accept(Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        CommentWatermarkHelper.LIZLLL(this.LIZ, "image_request_error");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request bitmap failed throwable:");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        sb.append(" url:");
        sb.append(this.LIZIZ);
        CommentLoggerBuilder commentLoggerBuilderLIZ = C1053070dOw.LIZ(StringBuilderCache.release(sb));
        commentLoggerBuilderLIZ.LJ("CommentWatermarkHelper", "setWatermarkToView");
        commentLoggerBuilderLIZ.LIZLLL();
    }
}
