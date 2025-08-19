package X;

import com.bytedance.locallife.tempo2.node.StretchNode;
import com.bytedance.locallife.tempo2.tree.StretchTree;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ydl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1869500ydl {
    public final StretchTree LIZ;
    public final Map<String, StretchNode> LIZIZ;
    public final String LIZJ;
    public final List<C1869690ye4> LIZLLL;
    public final List<String> LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1869500ydl) {
            return CheckNpe.checkEqual(((C1869500ydl) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StretchUpdateResult:%s,%s,%s,%s,%s", LIZ());
    }

    public C1869500ydl(StretchTree stretchTree, Map<String, StretchNode> addedTreeNodeMap, String addedTreeRootId, List<C1869690ye4> updateActions, List<String> removedTreeNodeList) {
        Intrinsics.checkNotNullParameter(stretchTree, "stretchTree");
        Intrinsics.checkNotNullParameter(addedTreeNodeMap, "addedTreeNodeMap");
        Intrinsics.checkNotNullParameter(addedTreeRootId, "addedTreeRootId");
        Intrinsics.checkNotNullParameter(updateActions, "updateActions");
        Intrinsics.checkNotNullParameter(removedTreeNodeList, "removedTreeNodeList");
        this.LIZ = stretchTree;
        this.LIZIZ = addedTreeNodeMap;
        this.LIZJ = addedTreeRootId;
        this.LIZLLL = updateActions;
        this.LJ = removedTreeNodeList;
    }
}
