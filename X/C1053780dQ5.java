package X;

import Y.ACallableS2S1200100_24;
import androidx.core.util.Consumer;
import bolts.Task;
import com.ss.android.ugc.aweme.comment.list.event.CustomEventDispatcherKt;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.CommentListFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dQ5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1053780dQ5 implements InterfaceC1054140dQf {
    public static final C1053780dQ5 LIZ = new C1053780dQ5();
    public static long LIZIZ;

    @Override // X.InterfaceC1054140dQf
    public final void LIZ(final CommentListFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        InterfaceC1043530d9Y interfaceC1043530d9YZV = fragment.zV();
        if (interfaceC1043530d9YZV != null) {
            CustomEventDispatcherKt.LIZIZ(interfaceC1043530d9YZV, C1054090dQa.class, fragment, new Consumer() { // from class: X.0dPw
                @Override // androidx.core.util.Consumer
                public final void accept(Object obj) {
                    String seriesId;
                    Aweme awemeLIZIZ;
                    Aweme awemeLIZIZ2;
                    CommentListFragment commentListFragment = fragment;
                    long j = C1053780dQ5.LIZIZ;
                    if (j > 0) {
                        CommentRoot<?> commentRoot = commentListFragment.k;
                        Boolean boolValueOf = null;
                        if (commentRoot != null && (awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRoot)) != null) {
                            seriesId = awemeLIZIZ2.getSeriesId();
                        } else {
                            seriesId = null;
                        }
                        CommentRoot<?> commentRoot2 = commentListFragment.k;
                        if (commentRoot2 != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot2)) != null) {
                            boolValueOf = Boolean.valueOf(awemeLIZIZ.isSeriesAweme());
                        }
                        if (seriesId != null) {
                            Task.callInBackground(new ACallableS2S1200100_24(commentListFragment, j, boolValueOf, seriesId, 0));
                            C1053780dQ5.LIZIZ = 0L;
                        }
                    }
                }
            });
        }
    }
}
