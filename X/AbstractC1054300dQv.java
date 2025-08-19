package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentEffectEgg;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.model.CommentSurprise;
import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dQv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1054300dQv implements InterfaceC1055830dTO {
    public Comment LIZ() {
        return null;
    }

    public void LIZIZ(PublishMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    public void LIZJ(PublishMobParam publishMobParam) {
    }

    public void LIZLLL(Exception exc, int i, Comment comment) {
    }

    public void LJ(Comment comment) {
    }

    public void LJFF(CommentResponse commentResponse) {
    }

    public void LJI(CommentEffectEgg commentEffectEgg) {
    }

    public void LJII(CommentSurprise commentSurprise) {
    }

    public void LJIIIIZZ(int i, String str) {
    }

    public void LJIIIZ(Comment comment, boolean z) {
    }

    @Override // X.InterfaceC1055830dTO
    public final String getTag() {
        return "commentInputManager_publish";
    }
}
