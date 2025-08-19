package X;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.forward.comment.longpress.item.ForwardCommentAsStoryHelper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import java.io.File;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dly, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1067350dly {
    public final FragmentActivity LIZ;
    public Bitmap LIZIZ;
    public boolean LIZJ;

    public C1067350dly(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
    }

    public final void LIZ(Context context, Comment comment, Aweme aweme, String str, Map<String, String> map) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.LIZ).getPath());
        sb.append("/comment/cache/images");
        sb.append(File.separator);
        sb.append("to_forward_comment_image.png");
        String strRelease = StringBuilderCache.release(sb);
        if (this.LIZJ) {
            if (!ToolsExternalBusinessServiceImpl.LJJJJZI().LJJIJ(this.LIZIZ, strRelease)) {
                CrashlyticsWrapper.log(6, "ForwardCommentAsStoryPresenter", "forward comment as story: saveBitmap failed");
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("forward comment as story: saveBitmap into path: ");
            sb2.append(strRelease);
            CrashlyticsWrapper.log(3, "ForwardCommentAsStoryPresenter", StringBuilderCache.release(sb2));
            CrashlyticsWrapper.log(4, "ForwardCommentAsStoryPresenter", "pull up forward comment dialog with image");
            ForwardCommentAsStoryHelper.LIZIZ(context, comment, aweme, str, map);
            return;
        }
        CrashlyticsWrapper.log(4, "ForwardCommentAsStoryPresenter", "pull up forward comment dialog with image");
        ForwardCommentAsStoryHelper.LIZIZ(context, comment, aweme, str, map);
    }
}
