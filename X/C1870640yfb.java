package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.evil.engine.EvilEngine;
import com.bytedance.ies.ugc.aweme.evil.node.EvilProtoNode;
import com.bytedance.ies.ugc.aweme.evil.node.EvilStretchNode;
import com.bytedance.ies.ugc.aweme.evil.tree.EvilStretchTree;
import com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yfb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1870640yfb extends RecyclerView.ViewHolder {
    public final ConcurrentHashMap<String, Map<Integer, NodeHolder>> a;
    public final NodeHolder b;
    public final Context c;
    public final AbstractC1870930yg4 d;

    public final NodeHolder h2(EvilStretchNode evilStretchNode, EvilEngine evilEngine) {
        String id;
        NodeHolder nodeHolderLIZ;
        ConcurrentHashMap<String, Map<Integer, NodeHolder>> concurrentHashMap = this.a;
        EvilProtoNode protoNode = evilStretchNode.getProtoNode();
        NodeHolder nodeHolderLIZ2 = null;
        if (protoNode != null) {
            id = protoNode.getId();
        } else {
            id = null;
        }
        Map<Integer, NodeHolder> mapMutableMapOf = concurrentHashMap.get(id);
        if (mapMutableMapOf == null) {
            Pair[] pairArr = new Pair[1];
            Integer numValueOf = Integer.valueOf(evilStretchNode.getChildIndex());
            AbstractC1868520ycB abstractC1868520ycBLJ = evilEngine.LJ(evilStretchNode.getTagName());
            if (abstractC1868520ycBLJ != null) {
                nodeHolderLIZ = abstractC1868520ycBLJ.LIZ(this.c);
            } else {
                nodeHolderLIZ = null;
            }
            pairArr[0] = TuplesKt.to(numValueOf, nodeHolderLIZ);
            mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            Map<Integer, NodeHolder> mapPutIfAbsent = concurrentHashMap.putIfAbsent(id, mapMutableMapOf);
            if (mapPutIfAbsent != null) {
                mapMutableMapOf = mapPutIfAbsent;
            }
        }
        Intrinsics.checkNotNullExpressionValue(mapMutableMapOf, "nodeHolderMap.getOrPut(s…)\n            )\n        }");
        Map<Integer, NodeHolder> map = mapMutableMapOf;
        Integer numValueOf2 = Integer.valueOf(evilStretchNode.getChildIndex());
        NodeHolder nodeHolder = map.get(numValueOf2);
        if (nodeHolder == null) {
            AbstractC1868520ycB abstractC1868520ycBLJ2 = evilEngine.LJ(evilStretchNode.getTagName());
            if (abstractC1868520ycBLJ2 != null) {
                nodeHolderLIZ2 = abstractC1868520ycBLJ2.LIZ(this.c);
            }
            map.put(numValueOf2, nodeHolderLIZ2);
            nodeHolder = nodeHolderLIZ2;
        }
        return nodeHolder;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1870640yfb(NodeHolder nodeHolder, Context context, AbstractC1870930yg4 swiperViewHolder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(swiperViewHolder, "swiperViewHolder");
        View view = (nodeHolder == null || (view = nodeHolder.LJIL()) == null) ? new View(context) : view;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, -1));
        super(view);
        this.b = nodeHolder;
        this.c = context;
        this.d = swiperViewHolder;
        this.a = new ConcurrentHashMap<>();
    }

    public static void i2(EvilStretchTree evilStretchTree, EvilStretchNode evilStretchNode, Function2 function2) {
        if (evilStretchNode != null) {
            Iterator<T> it = evilStretchNode.getChildrenIdList().iterator();
            while (it.hasNext()) {
                i2(evilStretchTree, evilStretchTree.getNodeMap().get(it.next()), function2);
            }
            EvilStretchNode evilStretchNode2 = evilStretchTree.getNodeMap().get(evilStretchNode.getSuperNodeId());
            if (evilStretchNode2 != null) {
                function2.invoke(evilStretchNode2, evilStretchNode);
            }
        }
    }
}
