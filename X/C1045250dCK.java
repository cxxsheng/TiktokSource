package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListRecyclerViewModel;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.realtree.defaultprocessor.DefaultCommentRealTreeInsertProcessor;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.vtree.CommentVTree;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dCK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1045250dCK implements InterfaceC1045530dCm {
    @Override // X.InterfaceC1045530dCm
    public DefaultCommentRealTreeInsertProcessor LIZIZ(Class clazz, CommentListRecyclerViewModel recyclerAbility) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(recyclerAbility, "recyclerAbility");
        if (Intrinsics.areEqual(clazz, InterfaceC1045630dCw.class)) {
            return new DefaultCommentRealTreeInsertProcessor(recyclerAbility);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clazz: ");
        sb.append(clazz);
        sb.append(" not found");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1045530dCm
    public InterfaceC1045570dCq LIZ(Class clazz, String sessionId, CommentVTree vTree, InterfaceC1045490dCi eventEmitAdapter) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(vTree, "vTree");
        Intrinsics.checkNotNullParameter(eventEmitAdapter, "eventEmitAdapter");
        if (Intrinsics.areEqual(clazz, InterfaceC1045580dCr.class)) {
            return new C1045170dCC(eventEmitAdapter);
        }
        if (Intrinsics.areEqual(clazz, InterfaceC1045590dCs.class)) {
            return new C1045140dC9(eventEmitAdapter);
        }
        if (Intrinsics.areEqual(clazz, InterfaceC1045780dDB.class)) {
            return new C1043670d9m(sessionId, eventEmitAdapter, vTree);
        }
        if (Intrinsics.areEqual(clazz, InterfaceC1045790dDC.class)) {
            return new C1045180dCD(eventEmitAdapter);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clazz: ");
        sb.append(clazz);
        sb.append(" not found");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
