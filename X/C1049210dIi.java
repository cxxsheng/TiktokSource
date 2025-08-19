package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.logger.CommentLoggerBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dIi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1049210dIi implements InterfaceC1075250dyi {
    public final Function2<Long, String, Unit> a;
    public long b;
    public long c;
    public boolean d;

    @Override // X.InterfaceC1075250dyi
    public final void start() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.b = System.currentTimeMillis();
        CommentLoggerBuilder commentLoggerBuilderLIZIZ = C1053070dOw.LIZIZ("close_comment start");
        commentLoggerBuilderLIZIZ.LIZLLL = "CloseCommentMobDetector";
        commentLoggerBuilderLIZIZ.LIZLLL();
    }

    @Override // X.InterfaceC1075250dyi
    public final void pause() {
        if (!this.d) {
            return;
        }
        this.d = false;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.b;
        if (jCurrentTimeMillis >= 0) {
            this.c += jCurrentTimeMillis;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("close_comment pause stayTime: ");
        sb.append(this.c);
        CommentLoggerBuilder commentLoggerBuilderLIZIZ = C1053070dOw.LIZIZ(StringBuilderCache.release(sb));
        commentLoggerBuilderLIZIZ.LIZLLL = "CloseCommentMobDetector";
        commentLoggerBuilderLIZIZ.LIZLLL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1049210dIi(Function2<? super Long, ? super String, Unit> sender) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        this.a = sender;
    }

    @Override // X.InterfaceC1075250dyi
    public final void LIZ(String closeType) {
        Intrinsics.checkNotNullParameter(closeType, "closeType");
        if (this.b <= 0) {
            return;
        }
        if (this.d) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.b;
            if (jCurrentTimeMillis >= 0) {
                this.c += jCurrentTimeMillis;
            }
        }
        long j = this.c;
        if (j <= 0) {
            return;
        }
        this.a.invoke(Long.valueOf(j), closeType);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("close_comment end stayTime: ");
        sb.append(this.c);
        CommentLoggerBuilder commentLoggerBuilderLIZIZ = C1053070dOw.LIZIZ(StringBuilderCache.release(sb));
        commentLoggerBuilderLIZIZ.LIZLLL = "CloseCommentMobDetector";
        commentLoggerBuilderLIZIZ.LIZLLL();
        this.b = 0L;
        this.c = 0L;
        this.d = false;
    }
}
