package X;

import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentChangeEvent;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.vtree.CommentVTree;
import com.ss.android.ugc.aweme.comment.model.Comment;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dCD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1045180dCD implements InterfaceC1045790dDC {
    public final InterfaceC1045490dCi<CommentChangeEvent> LIZ;

    @Override // X.InterfaceC1045570dCq
    public final void LIZ() {
    }

    public C1045180dCD(InterfaceC1045490dCi<CommentChangeEvent> eventEmitAdapter) {
        Intrinsics.checkNotNullParameter(eventEmitAdapter, "eventEmitAdapter");
        this.LIZ = eventEmitAdapter;
    }

    @Override // X.InterfaceC1045570dCq
    public final void LIZJ(C08TW event, CommentVTree vTree) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(vTree, "vTree");
        LJFF(event, vTree);
    }

    public String LJ(CommentVTree vTree, Comment comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        Intrinsics.checkNotNullParameter(vTree, "vTree");
        return C1047880dGZ.LJ(comment);
    }

    public final void LJFF(C08TW event, CommentVTree vTree) {
        C0IU0 c0iu0;
        Map<String, List<AbstractC1046500dEL>> map;
        Set<String> setKeySet;
        List<AbstractC1046500dEL> list;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(vTree, "vTree");
        if (event instanceof C1044510dB8) {
            Comment comment = ((C1044510dB8) event).LIZIZ;
            if (vTree.LJIIJJI(comment)) {
                vTree.LJIILL(comment);
                return;
            }
            String strLJ = LJ(vTree, comment);
            if (strLJ == null) {
                return;
            }
            vTree.LJIILLIIL(comment, strLJ);
            return;
        }
        if (event instanceof C1044520dB9) {
            Comment comment2 = ((C1044520dB9) event).LIZIZ.comment;
            if (comment2 == null) {
                return;
            }
            if (vTree.LJIIJJI(comment2)) {
                vTree.LJIILL(comment2);
                return;
            }
            String strLJ2 = LJ(vTree, comment2);
            if (strLJ2 == null) {
                return;
            }
            vTree.LJIILLIIL(comment2, strLJ2);
            return;
        }
        if (!(event instanceof C0IU0) || (map = (c0iu0 = (C0IU0) event).LIZIZ) == null || (setKeySet = map.keySet()) == null) {
            return;
        }
        int i = 0;
        for (C1045200dCF c1045200dCF : vTree.LIZIZ) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C1045200dCF c1045200dCF2 = c1045200dCF;
            String cid = c1045200dCF2.LIZ.getCid();
            if (setKeySet.contains(cid) && (list = c0iu0.LIZIZ.get(cid)) != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((AbstractC1046500dEL) it.next()).LIZ(c1045200dCF2.LIZ);
                }
            }
            i = i2;
        }
        this.LIZ.LIZ(c0iu0);
    }
}
