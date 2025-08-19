package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.locallife.tempo2.engine.TempoEngine;
import com.bytedance.locallife.tempo2.node.BaseProtoNode;
import com.bytedance.locallife.tempo2.node.StretchNode;
import com.bytedance.locallife.tempo2.tree.StretchTree;
import com.bytedance.locallife.tempo2.view.holder.NodeHolder;
import com.bytedance.locallife.tempo2.view.holder.NodeViewHolder;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yfY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1870610yfY extends RecyclerView.ViewHolder {
    public final NodeHolder a;
    public final Context b;
    public final NodeViewHolder c;
    public final ConcurrentHashMap<String, Map<Integer, NodeHolder>> d;

    public final NodeHolder h2(StretchNode stretchNode, TempoEngine tempoEngine) {
        String id;
        NodeHolder nodeHolderLIZ;
        ConcurrentHashMap<String, Map<Integer, NodeHolder>> concurrentHashMap = this.d;
        BaseProtoNode protoNode = stretchNode.getProtoNode();
        NodeHolder nodeHolderLIZ2 = null;
        if (protoNode != null) {
            id = protoNode.getId();
        } else {
            id = null;
        }
        Map<Integer, NodeHolder> mapMutableMapOf = concurrentHashMap.get(id);
        if (mapMutableMapOf == null) {
            Pair[] pairArr = new Pair[1];
            Integer numValueOf = Integer.valueOf(stretchNode.getChildIndex());
            AbstractC1870310yf4 abstractC1870310yf4LIZLLL = tempoEngine.LIZLLL(stretchNode.getTagName());
            if (abstractC1870310yf4LIZLLL != null) {
                nodeHolderLIZ = abstractC1870310yf4LIZLLL.LIZ(this.b);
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
        Integer numValueOf2 = Integer.valueOf(stretchNode.getChildIndex());
        NodeHolder nodeHolder = map.get(numValueOf2);
        if (nodeHolder == null) {
            AbstractC1870310yf4 abstractC1870310yf4LIZLLL2 = tempoEngine.LIZLLL(stretchNode.getTagName());
            if (abstractC1870310yf4LIZLLL2 != null) {
                nodeHolderLIZ2 = abstractC1870310yf4LIZLLL2.LIZ(this.b);
            }
            map.put(numValueOf2, nodeHolderLIZ2);
            nodeHolder = nodeHolderLIZ2;
        }
        return nodeHolder;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1870610yfY(NodeHolder nodeHolder, Context context, NodeViewHolder swiperViewHolder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(swiperViewHolder, "swiperViewHolder");
        View view = (nodeHolder == null || (view = nodeHolder.LJIILL()) == null) ? new View(context) : view;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, -1));
        super(view);
        this.a = nodeHolder;
        this.b = context;
        this.c = swiperViewHolder;
        this.d = new ConcurrentHashMap<>();
    }

    public static void i2(StretchTree stretchTree, StretchNode stretchNode, Function2 function2) {
        if (stretchNode != null) {
            Iterator<T> it = stretchNode.getChildrenIdList().iterator();
            while (it.hasNext()) {
                i2(stretchTree, stretchTree.getNodeMap().get(it.next()), function2);
            }
            StretchNode stretchNode2 = stretchTree.getNodeMap().get(stretchNode.getParentId());
            if (stretchNode2 != null) {
                function2.invoke(stretchNode2, stretchNode);
            }
        }
    }
}
