package X;

import android.content.Context;
import com.bytedance.dux.toast.DuxToastV2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.merge.CommentListMergeManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForCommentMerge;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cwm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1035610cwm {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Context context, Comment comment) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!CommentFeatureSettingsForCommentMerge.LIZ() || comment == null || !CommentListMergeManager.LJ(comment) || !comment.getBlockReply()) {
            return true;
        }
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, context.getString(R.string.__res_0x7f110a1b), null, null, 0, false, null, false, 252, null);
        return false;
    }
}
