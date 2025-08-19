package X;

import android.content.Context;
import android.view.KeyEvent;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.tempo2.TempoTemplateCard;
import com.bytedance.locallife.tempo2.engine.TempoEngine;
import com.bytedance.locallife.tempo2.node.BaseProtoNode;
import com.bytedance.locallife.tempo2.node.StretchNode;
import com.bytedance.locallife.tempo2.tree.StretchTree;
import com.bytedance.locallife.tempo2.view.holder.NodeHolder;
import com.bytedance.locallife.tempo2.view.holder.NodeViewHolder;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS182S0400000_37;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yfZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1870620yfZ extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static int f;
    public final NodeViewHolder a;
    public TempoTemplateCard b;
    public boolean c;
    public final Map<String, Integer> d;
    public final Map<Integer, AbstractC1870310yf4> e;

    public final StretchNode LLLLJI() {
        InterfaceC1871030ygE interfaceC1871030ygE;
        KeyEvent.Callback callbackLJIILL = this.a.LJIILL();
        if (!(callbackLJIILL instanceof InterfaceC1871030ygE) || (interfaceC1871030ygE = (InterfaceC1871030ygE) callbackLJIILL) == null) {
            return null;
        }
        return interfaceC1871030ygE.getNodeData();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<String> childrenIdList;
        StretchNode stretchNodeLLLLJI = LLLLJI();
        if (stretchNodeLLLLJI != null && (childrenIdList = stretchNodeLLLLJI.getChildrenIdList()) != null) {
            int size = childrenIdList.size();
            if (this.c) {
                return UserPublishActiveness.INVALID_VALUE;
            }
            return size;
        }
        return 0;
    }

    public C1870620yfZ(NodeViewHolder nodeSwiperViewHolder) {
        Intrinsics.checkNotNullParameter(nodeSwiperViewHolder, "nodeSwiperViewHolder");
        this.a = nodeSwiperViewHolder;
        this.d = new LinkedHashMap();
        this.e = new LinkedHashMap();
    }

    public final int LLLLL(int i) {
        int size;
        StretchNode stretchNodeLLLLJI = LLLLJI();
        if (stretchNodeLLLLJI == null || (size = stretchNodeLLLLJI.getChildrenIdList().size()) == 0) {
            return i;
        }
        return i % size;
    }

    public final StretchNode LLLLIL(int i) {
        TempoTemplateCard tempoTemplateCard;
        StretchTree stretchTree;
        Map<String, StretchNode> nodeMap;
        StretchNode stretchNodeLLLLJI = LLLLJI();
        if (stretchNodeLLLLJI == null || (tempoTemplateCard = this.b) == null || (stretchTree = tempoTemplateCard.LJIIIIZZ) == null || (nodeMap = stretchTree.getNodeMap()) == null) {
            return null;
        }
        return nodeMap.get(stretchNodeLLLLJI.getChildrenIdList().get(CollectionsKt__CollectionsKt.getLastIndex(stretchNodeLLLLJI.getChildrenIdList()) - i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        String id;
        String tagName;
        BaseProtoNode protoNode;
        int iLLLLL = LLLLL(i);
        TempoTemplateCard tempoTemplateCard = this.b;
        if (tempoTemplateCard == null) {
            int i2 = f;
            f = i2 + 1;
            return i2;
        }
        StretchNode stretchNodeLLLLIL = LLLLIL(iLLLLL);
        if (stretchNodeLLLLIL == null || (protoNode = stretchNodeLLLLIL.getProtoNode()) == null || (id = protoNode.getId()) == null) {
            id = "";
        }
        Integer num = (Integer) ((LinkedHashMap) this.d).get(id);
        if (num != null) {
            return num.intValue();
        }
        int i3 = f;
        f = i3 + 1;
        Map<Integer, AbstractC1870310yf4> map = this.e;
        Integer numValueOf = Integer.valueOf(i3);
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        if (linkedHashMap.get(numValueOf) == null) {
            TempoEngine tempoEngine = tempoTemplateCard.LIZJ.LIZ;
            if (stretchNodeLLLLIL != null) {
                tagName = stretchNodeLLLLIL.getTagName();
            } else {
                tagName = null;
            }
            linkedHashMap.put(numValueOf, tempoEngine.LIZLLL(tagName));
        }
        this.d.put(id, Integer.valueOf(i3));
        return i3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        NodeHolder nodeHolderLIZ;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        AbstractC1870310yf4 abstractC1870310yf4 = (AbstractC1870310yf4) ((LinkedHashMap) this.e).get(Integer.valueOf(i));
        if (abstractC1870310yf4 != null) {
            Intrinsics.checkNotNullExpressionValue(context, "context");
            nodeHolderLIZ = abstractC1870310yf4.LIZ(context);
        } else {
            nodeHolderLIZ = null;
        }
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return new C1870610yfY(nodeHolderLIZ, context, this.a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        StretchTree stretchTree;
        Intrinsics.checkNotNullParameter(holder, "holder");
        int iLLLLL = LLLLL(i);
        if (holder instanceof C1870610yfY) {
            TempoTemplateCard tempoTemplateCard = this.b;
            if (tempoTemplateCard != null) {
                stretchTree = tempoTemplateCard.LJIIIIZZ;
            } else {
                stretchTree = null;
            }
            StretchNode stretchNodeLLLLIL = LLLLIL(LLLLL(iLLLLL));
            if (stretchNodeLLLLIL != null) {
                C1870610yfY c1870610yfY = (C1870610yfY) holder;
                TempoTemplateCard tempoTemplateCard2 = this.b;
                c1870610yfY.getClass();
                if (tempoTemplateCard2 != null && stretchTree != null) {
                    TempoEngine tempoEngine = tempoTemplateCard2.LIZJ.LIZ;
                    Iterator<Map.Entry<String, Map<Integer, NodeHolder>>> it = c1870610yfY.d.entrySet().iterator();
                    while (it.hasNext()) {
                        for (Map.Entry<Integer, NodeHolder> entry : it.next().getValue().entrySet()) {
                            NodeHolder value = entry.getValue();
                            if (value != null) {
                                value.LJ();
                            }
                            NodeHolder value2 = entry.getValue();
                            if (value2 != null) {
                                value2.LJIIL();
                            }
                        }
                    }
                    NodeHolder nodeHolder = c1870610yfY.a;
                    if (nodeHolder != null) {
                        nodeHolder.LJIIL();
                    }
                    C1870610yfY.i2(stretchTree, stretchNodeLLLLIL, new ALambdaS182S0400000_37(stretchNodeLLLLIL, c1870610yfY, tempoEngine, tempoTemplateCard2, 2));
                }
            }
        }
    }
}
