package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.comment.model.CommentFoldTipsStruct;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentVHHelper;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d9i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1043630d9i implements InterfaceC1031220cph {
    public final Fragment a;
    public final C1043750d9u b;

    public C1043630d9i(FragmentActivity activity, Fragment fragment) {
        C1043750d9u c1043750d9uLIZIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = fragment;
        if (fragment != null) {
            c1043750d9uLIZIZ = C1037980d0b.LIZ(fragment);
        } else {
            c1043750d9uLIZIZ = C1037980d0b.LIZIZ(activity);
        }
        this.b = c1043750d9uLIZIZ;
    }

    @Override // X.InterfaceC1031220cph
    public final void LJJIIJ(CommentFoldTipsStruct commentFoldTipsStruct, C1040860d5F c1040860d5F) {
        CommentVHHelper.LIZIZ(this.a);
        this.b.o.setValue(new Pair<>(commentFoldTipsStruct, c1040860d5F));
    }
}
