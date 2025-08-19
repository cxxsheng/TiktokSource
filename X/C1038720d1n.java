package X;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d1n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1038720d1n {
    public final Aweme LIZ;
    public final VideoCommentPageParam LIZIZ;
    public final ViewGroup LIZJ;
    public final InterfaceC1049520dJD LIZLLL;
    public final LifecycleOwner LJ;
    public final Function0<Unit> LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1038720d1n) {
            return CheckNpe.checkEqual(((C1038720d1n) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CreateParam:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1038720d1n(Aweme aweme, VideoCommentPageParam param, ViewGroup rootView, InterfaceC1049520dJD commentInputManager, Fragment lifecycleOwner, Function0 hideCommentPage) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(commentInputManager, "commentInputManager");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(hideCommentPage, "hideCommentPage");
        this.LIZ = aweme;
        this.LIZIZ = param;
        this.LIZJ = rootView;
        this.LIZLLL = commentInputManager;
        this.LJ = lifecycleOwner;
        this.LJFF = hideCommentPage;
    }
}
