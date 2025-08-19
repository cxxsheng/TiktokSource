package X;

import android.content.Context;
import android.view.KeyEvent;
import com.bytedance.locallife.tempo2.TempoTemplateCard;
import com.bytedance.locallife.tempo2.node.StretchNode;
import com.bytedance.locallife.tempo2.view.holder.NodeHolder;
import com.bytedance.locallife.tempo2.view.holder.TempoYogaNodeHolder;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ygx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1871480ygx extends TempoYogaNodeHolder {
    public Function1<? super Map<String, ? extends Object>, Unit> LJIILLIIL;
    public Function1<? super Map<String, ? extends Object>, Unit> LJIIZILJ;
    public final Map<String, NodeHolder> LJIJ;
    public C1871550yh4 LJIJI;
    public long LJIJJ;

    @Override // com.bytedance.locallife.tempo2.view.holder.NodeViewHolder, com.bytedance.locallife.tempo2.view.holder.NodeHolder
    public final void LJ() {
        super.LJ();
        C1871550yh4 c1871550yh4 = this.LJIJI;
        if (c1871550yh4 != null) {
            c1871550yh4.LIZ();
        }
    }

    @Override // com.bytedance.locallife.tempo2.view.holder.NodeHolder
    public final void LJIIL() {
        super.LJIIL();
        C1871550yh4 c1871550yh4 = this.LJIJI;
        if (c1871550yh4 != null) {
            c1871550yh4.LIZ();
        }
    }

    @Override // com.bytedance.locallife.tempo2.view.holder.NodeViewHolder, com.bytedance.locallife.tempo2.view.holder.NodeHolder
    public final void LJII(NodeHolder childViewHolder) {
        Intrinsics.checkNotNullParameter(childViewHolder, "childViewHolder");
        super.LJII(childViewHolder);
        LJJIFFI(childViewHolder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJIFFI(NodeHolder nodeHolder) {
        Intrinsics.checkNotNullParameter(nodeHolder, "<this>");
        Object obj = ((LinkedHashMap) nodeHolder.LJIIIZ).get("countdown-display");
        if (obj != null) {
            this.LJIJ.put(obj, nodeHolder);
        }
        Iterator<NodeHolder> it = nodeHolder.LJIIL.iterator();
        while (it.hasNext()) {
            LJJIFFI(it.next());
        }
    }

    public final void LJJ(long j) {
        String strValueOf;
        String strValueOf2;
        String strValueOf3;
        String strValueOf4;
        long j2 = j;
        String[] strArr = {"DD", "D"};
        for (int i = 0; i < 2; i++) {
            String str = strArr[i];
            NodeHolder nodeHolder = (NodeHolder) ((LinkedHashMap) this.LJIJ).get(str);
            if (nodeHolder != null) {
                long j3 = 86400000;
                long j4 = j2 / j3;
                if (j4 < 10 && Intrinsics.areEqual(str, "DD")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('0');
                    sb.append(j4);
                    strValueOf4 = StringBuilderCache.release(sb);
                } else {
                    strValueOf4 = String.valueOf(j4);
                }
                LJJI(nodeHolder, strValueOf4);
                j2 -= j4 * j3;
            }
        }
        String[] strArr2 = {"HH", "H"};
        int i2 = 0;
        do {
            String str2 = strArr2[i2];
            NodeHolder nodeHolder2 = (NodeHolder) ((LinkedHashMap) this.LJIJ).get(str2);
            if (nodeHolder2 != null) {
                long j5 = 3600000;
                long j6 = j2 / j5;
                if (j6 < 10 && Intrinsics.areEqual(str2, "HH")) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('0');
                    sb2.append(j6);
                    strValueOf3 = StringBuilderCache.release(sb2);
                } else {
                    strValueOf3 = String.valueOf(j6);
                }
                LJJI(nodeHolder2, strValueOf3);
                j2 -= j6 * j5;
            }
            i2++;
        } while (i2 < 2);
        String[] strArr3 = {"mm", "m"};
        int i3 = 0;
        do {
            String str3 = strArr3[i3];
            NodeHolder nodeHolder3 = (NodeHolder) ((LinkedHashMap) this.LJIJ).get(str3);
            if (nodeHolder3 != null) {
                long j7 = 60000;
                long j8 = j2 / j7;
                if (j8 < 10 && Intrinsics.areEqual(str3, "mm")) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append('0');
                    sb3.append(j8);
                    strValueOf2 = StringBuilderCache.release(sb3);
                } else {
                    strValueOf2 = String.valueOf(j8);
                }
                LJJI(nodeHolder3, strValueOf2);
                j2 -= j8 * j7;
            }
            i3++;
        } while (i3 < 2);
        String[] strArr4 = {"ss", "s"};
        int i4 = 0;
        do {
            String str4 = strArr4[i4];
            NodeHolder nodeHolder4 = (NodeHolder) ((LinkedHashMap) this.LJIJ).get(str4);
            if (nodeHolder4 != null) {
                long j9 = 1000;
                long j10 = j2 / j9;
                if (j10 < 10 && Intrinsics.areEqual(str4, "ss")) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append('0');
                    sb4.append(j10);
                    strValueOf = StringBuilderCache.release(sb4);
                } else {
                    strValueOf = String.valueOf(j10);
                }
                LJJI(nodeHolder4, strValueOf);
                j2 -= j10 * j9;
            }
            i4++;
        } while (i4 < 2);
        NodeHolder nodeHolder5 = (NodeHolder) ((LinkedHashMap) this.LJIJ).get(new String[]{"SSS"}[0]);
        if (nodeHolder5 != null) {
            String strValueOf5 = String.valueOf(j2);
            if (j2 < 10) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("00");
                sb5.append(j2);
                strValueOf5 = StringBuilderCache.release(sb5);
            } else if (j2 < 100) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append('0');
                sb6.append(j2);
                strValueOf5 = StringBuilderCache.release(sb6);
            }
            LJJI(nodeHolder5, strValueOf5);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1871480ygx(Context context, C1871490ygy widget) {
        super(context, widget);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.LJIJ = new LinkedHashMap();
    }

    public static void LJJI(NodeHolder nodeHolder, String str) {
        if (nodeHolder.LJIILL() instanceof InterfaceC1871460ygv) {
            KeyEvent.Callback callbackLJIILL = nodeHolder.LJIILL();
            Intrinsics.checkNotNull(callbackLJIILL, "null cannot be cast to non-null type com.bytedance.locallife.tempo2.view.text.ITempoText");
            InterfaceC1871460ygv interfaceC1871460ygv = (InterfaceC1871460ygv) callbackLJIILL;
            interfaceC1871460ygv.setVisibility(0);
            interfaceC1871460ygv.setText(str);
        }
    }

    @Override // com.bytedance.locallife.tempo2.view.holder.TempoYogaNodeHolder, com.bytedance.locallife.tempo2.view.holder.NodeViewHolder, com.bytedance.locallife.tempo2.view.holder.NodeHolder
    public final void LJIIJJI(C1869320ydT loadConfig, StretchNode node, TempoTemplateCard tempoTemplateCard) {
        Intrinsics.checkNotNullParameter(loadConfig, "loadConfig");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(tempoTemplateCard, "tempoTemplateCard");
        synchronized (this) {
            super.LJIIJJI(loadConfig, node, tempoTemplateCard);
        }
    }
}
