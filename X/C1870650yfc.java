package X;

import android.content.Context;
import android.view.KeyEvent;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aweme.evil.Card;
import com.bytedance.ies.ugc.aweme.evil.engine.EvilEngine;
import com.bytedance.ies.ugc.aweme.evil.node.EvilProtoNode;
import com.bytedance.ies.ugc.aweme.evil.node.EvilStretchNode;
import com.bytedance.ies.ugc.aweme.evil.tree.EvilStretchTree;
import com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS182S0400000_37;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yfc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1870650yfc extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static int f;
    public Card a;
    public boolean b;
    public final Map<String, Integer> c;
    public final Map<Integer, AbstractC1868520ycB> d;
    public final AbstractC1870930yg4 e;

    public final EvilStretchNode LLLLJI() {
        KeyEvent.Callback callbackLJIL = this.e.LJIL();
        if (!(callbackLJIL instanceof InterfaceC1872570yii)) {
            callbackLJIL = null;
        }
        InterfaceC1872570yii interfaceC1872570yii = (InterfaceC1872570yii) callbackLJIL;
        if (interfaceC1872570yii == null) {
            return null;
        }
        return interfaceC1872570yii.getNodeData();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<String> childrenIdList;
        EvilStretchNode evilStretchNodeLLLLJI = LLLLJI();
        if (evilStretchNodeLLLLJI != null && (childrenIdList = evilStretchNodeLLLLJI.getChildrenIdList()) != null) {
            int size = childrenIdList.size();
            if (this.b) {
                return UserPublishActiveness.INVALID_VALUE;
            }
            return size;
        }
        return 0;
    }

    public C1870650yfc(AbstractC1870930yg4 nodeSwiperViewHolder) {
        Intrinsics.checkNotNullParameter(nodeSwiperViewHolder, "nodeSwiperViewHolder");
        this.e = nodeSwiperViewHolder;
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
    }

    public final int LLLLL(int i) {
        int size;
        EvilStretchNode evilStretchNodeLLLLJI = LLLLJI();
        if (evilStretchNodeLLLLJI == null || (size = evilStretchNodeLLLLJI.getChildrenIdList().size()) == 0) {
            return i;
        }
        return i % size;
    }

    public final EvilStretchNode LLLLIL(int i) {
        Card card;
        EvilStretchTree evilStretchTreeLJ;
        Map<String, EvilStretchNode> nodeMap;
        EvilStretchNode evilStretchNodeLLLLJI = LLLLJI();
        if (evilStretchNodeLLLLJI == null || (card = this.a) == null || (evilStretchTreeLJ = card.LJ()) == null || (nodeMap = evilStretchTreeLJ.getNodeMap()) == null) {
            return null;
        }
        return nodeMap.get(evilStretchNodeLLLLJI.getChildrenIdList().get(CollectionsKt__CollectionsKt.getLastIndex(evilStretchNodeLLLLJI.getChildrenIdList()) - i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        String id;
        String tagName;
        EvilProtoNode protoNode;
        int iLLLLL = LLLLL(i);
        Card card = this.a;
        if (card != null) {
            EvilStretchNode evilStretchNodeLLLLIL = LLLLIL(iLLLLL);
            if (evilStretchNodeLLLLIL == null || (protoNode = evilStretchNodeLLLLIL.getProtoNode()) == null || (id = protoNode.getId()) == null) {
                id = "";
            }
            Integer num = (Integer) ((LinkedHashMap) this.c).get(id);
            if (num != null) {
                return num.intValue();
            }
            int i2 = f;
            f = i2 + 1;
            Map<Integer, AbstractC1868520ycB> map = this.d;
            Integer numValueOf = Integer.valueOf(i2);
            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
            if (linkedHashMap.get(numValueOf) == null) {
                EvilEngine evilEngine = card.LJIIJ.LJFF;
                if (evilStretchNodeLLLLIL != null) {
                    tagName = evilStretchNodeLLLLIL.getTagName();
                } else {
                    tagName = null;
                }
                linkedHashMap.put(numValueOf, evilEngine.LJ(tagName));
            }
            this.c.put(id, Integer.valueOf(i2));
            return i2;
        }
        int i3 = f;
        f = i3 + 1;
        return i3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        NodeHolder nodeHolderLIZ;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        AbstractC1868520ycB abstractC1868520ycB = (AbstractC1868520ycB) ((LinkedHashMap) this.d).get(Integer.valueOf(i));
        if (abstractC1868520ycB != null) {
            Intrinsics.checkNotNullExpressionValue(context, "context");
            nodeHolderLIZ = abstractC1868520ycB.LIZ(context);
        } else {
            nodeHolderLIZ = null;
        }
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return new C1870640yfb(nodeHolderLIZ, context, this.e);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        EvilStretchTree evilStretchTreeLJ;
        Intrinsics.checkNotNullParameter(holder, "holder");
        int iLLLLL = LLLLL(i);
        if (holder instanceof C1870640yfb) {
            Card card = this.a;
            if (card != null) {
                evilStretchTreeLJ = card.LJ();
            } else {
                evilStretchTreeLJ = null;
            }
            EvilStretchNode evilStretchNodeLLLLIL = LLLLIL(LLLLL(iLLLLL));
            if (evilStretchNodeLLLLIL != null) {
                C1870640yfb c1870640yfb = (C1870640yfb) holder;
                Card card2 = this.a;
                c1870640yfb.getClass();
                if (card2 != null && evilStretchTreeLJ != null) {
                    EvilEngine evilEngine = card2.LJIIJ.LJFF;
                    Iterator<Map.Entry<String, Map<Integer, NodeHolder>>> it = c1870640yfb.a.entrySet().iterator();
                    while (it.hasNext()) {
                        for (Map.Entry<Integer, NodeHolder> entry : it.next().getValue().entrySet()) {
                            NodeHolder value = entry.getValue();
                            if (value != null) {
                                value.LJI();
                            }
                            NodeHolder value2 = entry.getValue();
                            if (value2 != null) {
                                value2.LJJ();
                            }
                        }
                    }
                    NodeHolder nodeHolder = c1870640yfb.b;
                    if (nodeHolder != null) {
                        nodeHolder.LJJ();
                    }
                    C1870640yfb.i2(evilStretchTreeLJ, evilStretchNodeLLLLIL, new ALambdaS182S0400000_37(c1870640yfb, evilStretchNodeLLLLIL, evilEngine, card2, 1));
                }
            }
        }
    }
}
