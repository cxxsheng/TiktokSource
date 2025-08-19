package X;

import android.graphics.Bitmap;
import android.view.View;
import androidx.core.util.Consumer;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.logger.CommentLoggerBuilder;
import com.ss.android.ugc.aweme.comment.services.WatermarkVersion;
import com.ss.android.ugc.aweme.comment.ui.page.watermark.CommentWatermarkHelper;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import kotlin.jvm.internal.ALambdaS549S0200000_24;

/* renamed from: X.0dkg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1066550dkg<T> implements Consumer {
    public final /* synthetic */ WatermarkVersion LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ View LIZJ;

    public C1066550dkg(WatermarkVersion watermarkVersion, String str, View view) {
        this.LIZ = watermarkVersion;
        this.LIZIZ = str;
        this.LIZJ = view;
    }

    @Override // androidx.core.util.Consumer
    public final void accept(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS549S0200000_24(this.LIZJ, bitmap, 35));
            return;
        }
        CommentWatermarkHelper.LIZLLL(this.LIZ, "image_request_error");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request bitmap failed url:");
        sb.append(this.LIZIZ);
        CommentLoggerBuilder commentLoggerBuilderLIZIZ = C1053070dOw.LIZIZ(StringBuilderCache.release(sb));
        commentLoggerBuilderLIZIZ.LJ("CommentWatermarkHelper", "setWatermarkToView");
        commentLoggerBuilderLIZIZ.LIZLLL();
    }
}
