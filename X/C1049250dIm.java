package X;

import androidx.lifecycle.Lifecycle;
import com.ss.android.ugc.aweme.comment.commentlist.panel.CommentListFragmentPanel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dIm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1049250dIm implements InterfaceC1049220dIj {
    public final CommentListFragmentPanel LIZ;
    public final List<InterfaceC1049260dIn> LIZIZ = new ArrayList();

    @Override // X.InterfaceC1049220dIj
    public final void Vi() {
        C1049200dIh c1049200dIh;
        CommentListFragmentPanel commentListFragmentPanel = this.LIZ;
        if (commentListFragmentPanel != null && (c1049200dIh = commentListFragmentPanel.g) != null) {
            c1049200dIh.start();
        }
    }

    @Override // X.InterfaceC1049220dIj
    public final void Yi() {
        C1049200dIh c1049200dIh;
        CommentListFragmentPanel commentListFragmentPanel = this.LIZ;
        if (commentListFragmentPanel != null && (c1049200dIh = commentListFragmentPanel.g) != null) {
            c1049200dIh.pause();
        }
    }

    @Override // X.InterfaceC1049220dIj
    public final void onDestroy() {
        C1049200dIh c1049200dIh;
        CommentListFragmentPanel commentListFragmentPanel = this.LIZ;
        if (commentListFragmentPanel != null && (c1049200dIh = commentListFragmentPanel.g) != null) {
            c1049200dIh.LIZ("other_type");
        }
    }

    @Override // X.InterfaceC1049220dIj
    public final void onResume() {
        C1049200dIh c1049200dIh;
        CommentListFragmentPanel commentListFragmentPanel = this.LIZ;
        if (commentListFragmentPanel != null && (c1049200dIh = commentListFragmentPanel.g) != null) {
            c1049200dIh.start();
        }
    }

    @Override // X.InterfaceC1049220dIj
    public final void onStart() {
        C1049200dIh c1049200dIh;
        CommentListFragmentPanel commentListFragmentPanel = this.LIZ;
        if (commentListFragmentPanel != null && (c1049200dIh = commentListFragmentPanel.g) != null) {
            c1049200dIh.start();
        }
    }

    @Override // X.InterfaceC1049220dIj
    public final void onStop() {
        C1049200dIh c1049200dIh;
        CommentListFragmentPanel commentListFragmentPanel = this.LIZ;
        if (commentListFragmentPanel != null && (c1049200dIh = commentListFragmentPanel.g) != null) {
            c1049200dIh.LIZ("other_type");
        }
    }

    @Override // X.InterfaceC1049220dIj
    public void onInnerFlowLifeCycleEvent(Lifecycle.Event event) {
        C1049240dIl.onInnerFlowLifeCycleEvent(this, event);
    }

    public C1049250dIm(CommentListFragmentPanel commentListFragmentPanel) {
        this.LIZ = commentListFragmentPanel;
    }

    @Override // X.InterfaceC1049220dIj
    public final void Wi(String closeType) {
        C1049200dIh c1049200dIh;
        Intrinsics.checkNotNullParameter(closeType, "closeType");
        List<InterfaceC1049260dIn> list = this.LIZIZ;
        if (!(list instanceof Collection) || !((ArrayList) list).isEmpty()) {
            Iterator it = ((ArrayList) list).iterator();
            if (it.hasNext()) {
                ((InterfaceC1049260dIn) it.next()).LIZ();
                return;
            }
        }
        CommentListFragmentPanel commentListFragmentPanel = this.LIZ;
        if (commentListFragmentPanel != null && (c1049200dIh = commentListFragmentPanel.g) != null) {
            c1049200dIh.LIZ(closeType);
        }
    }

    @Override // X.InterfaceC1049220dIj
    public final void Xi(String closeType, C03B7 trackParams) {
        Intrinsics.checkNotNullParameter(closeType, "closeType");
        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
    }
}
