package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManager;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dO0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1052490dO0 extends ViewModel {
    public final String a;
    public final C1052480dNz b;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        C1052480dNz c1052480dNz = this.b;
        c1052480dNz.LJ = null;
        c1052480dNz.LJFF = null;
        c1052480dNz.LJIIJJI = null;
        c1052480dNz.LJIIL = null;
        CommentInputManager commentInputManager = c1052480dNz.LIZ;
        if (commentInputManager != null) {
            commentInputManager.destroy();
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0dO1] */
    public C1052490dO0(FragmentActivity activity, String awemeId) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        this.a = awemeId;
        activity.hashCode();
        this.b = new C1052480dNz(activity, new AbstractC1055390dSg() { // from class: X.0dO1
            @Override // X.AbstractC1055390dSg
            public final InterfaceC1052840dOZ LIZ() {
                return null;
            }

            @Override // X.AbstractC1055390dSg
            public final String LJ() {
                return "";
            }

            @Override // X.AbstractC1055390dSg
            public final Integer LIZJ() {
                return 2;
            }

            @Override // X.AbstractC1055390dSg
            public final Aweme LIZIZ() {
                Aweme aweme = new Aweme();
                aweme.setAid(this.LIZ.a);
                aweme.getAwemeControl().setCanComment(true);
                return aweme;
            }
        }, CommentPublishScene.HYBRID);
    }
}
