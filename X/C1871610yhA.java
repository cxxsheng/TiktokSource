package X;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.widget.TextView;
import com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder;
import com.bytedance.ies.ugc.aweme.evil.view.holder.TempoYogaNodeHolder;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yhA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1871610yhA extends TempoYogaNodeHolder {
    public Function0<Unit> LJIIL;
    public Function0<Unit> LJIILIIL;
    public final Map<String, NodeHolder> LJIILJJIL;
    public C1871660yhF LJIILL;
    public long LJIILLIIL;
    public long LJIIZILJ;

    @Override // com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder
    public final void LJIILIIL() {
        LJJIJ();
    }

    @Override // com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder
    public final void LJIIJ() {
        C1871660yhF c1871660yhF = this.LJIILL;
        if (c1871660yhF != null) {
            c1871660yhF.LIZ();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder
    public final void LJIIJJI() {
        C1871660yhF c1871660yhF = this.LJIILL;
        if (c1871660yhF != null) {
            c1871660yhF.LIZ();
        }
        this.LJIILL = null;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [X.0yhE, X.0yhF] */
    public final void LJJIJ() {
        final long jCurrentTimeMillis = this.LJIIZILJ - System.currentTimeMillis();
        C1871660yhF c1871660yhF = this.LJIILL;
        if (c1871660yhF != null) {
            c1871660yhF.LIZ();
        }
        final long j = this.LJIILLIIL;
        ?? r5 = new AbstractC1871650yhE(jCurrentTimeMillis, j) { // from class: X.0yhF
            @Override // X.AbstractC1871650yhE
            public final void LIZIZ() {
                this.LJFF.LJJIIJZLJL(0L);
                Function0<Unit> function0 = this.LJFF.LJIILIIL;
                if (function0 != null) {
                    function0.invoke();
                }
            }

            @Override // X.AbstractC1871650yhE
            public final void LIZJ(long j2) {
                this.LJFF.LJJIIJZLJL(j2);
                Function0<Unit> function0 = this.LJFF.LJIIL;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        };
        this.LJIILL = r5;
        synchronized (r5) {
            r5.LIZLLL = false;
            if (r5.LIZ <= 0) {
                r5.LIZIZ();
                return;
            }
            r5.LIZJ = SystemClock.elapsedRealtime() + r5.LIZ;
            HandlerC1871640yhD handlerC1871640yhD = r5.LJ;
            handlerC1871640yhD.sendMessage(handlerC1871640yhD.obtainMessage(1));
        }
    }

    @Override // X.AbstractC1870930yg4, com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder
    public final void LJIIIZ(NodeHolder childViewHolder) {
        Intrinsics.checkNotNullParameter(childViewHolder, "childViewHolder");
        super.LJIIIZ(childViewHolder);
        LJJIIZI(childViewHolder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJIIZI(NodeHolder getCountdownDisplay) {
        Intrinsics.checkNotNullParameter(getCountdownDisplay, "$this$getCountdownDisplay");
        Object obj = ((LinkedHashMap) getCountdownDisplay.LIZLLL).get("countdown-display");
        if (obj != null) {
            this.LJIILJJIL.put(obj, getCountdownDisplay);
        }
        Iterator<NodeHolder> it = getCountdownDisplay.LJI.iterator();
        while (it.hasNext()) {
            LJJIIZI(it.next());
        }
    }

    public final void LJJIIJZLJL(long j) {
        String strValueOf;
        String strValueOf2;
        String strValueOf3;
        String strValueOf4;
        String[] strArr = {"DD", "D"};
        for (int i = 0; i < 2; i++) {
            String str = strArr[i];
            NodeHolder nodeHolder = (NodeHolder) ((LinkedHashMap) this.LJIILJJIL).get(str);
            if (nodeHolder != null) {
                long j2 = 86400000;
                long j3 = j / j2;
                if (j3 < 10 && Intrinsics.areEqual(str, "DD")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('0');
                    sb.append(j3);
                    strValueOf4 = StringBuilderCache.release(sb);
                } else {
                    strValueOf4 = String.valueOf(j3);
                }
                LJJIIZ(strValueOf4, nodeHolder);
                j -= j3 * j2;
            }
        }
        String[] strArr2 = {"HH", "H"};
        int i2 = 0;
        do {
            String str2 = strArr2[i2];
            NodeHolder nodeHolder2 = (NodeHolder) ((LinkedHashMap) this.LJIILJJIL).get(str2);
            if (nodeHolder2 != null) {
                long j4 = 3600000;
                long j5 = j / j4;
                if (j5 < 10 && Intrinsics.areEqual(str2, "HH")) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('0');
                    sb2.append(j5);
                    strValueOf3 = StringBuilderCache.release(sb2);
                } else {
                    strValueOf3 = String.valueOf(j5);
                }
                LJJIIZ(strValueOf3, nodeHolder2);
                j -= j5 * j4;
            }
            i2++;
        } while (i2 < 2);
        String[] strArr3 = {"mm", "m"};
        int i3 = 0;
        do {
            String str3 = strArr3[i3];
            NodeHolder nodeHolder3 = (NodeHolder) ((LinkedHashMap) this.LJIILJJIL).get(str3);
            if (nodeHolder3 != null) {
                long j6 = 60000;
                long j7 = j / j6;
                if (j7 < 10 && Intrinsics.areEqual(str3, "mm")) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append('0');
                    sb3.append(j7);
                    strValueOf2 = StringBuilderCache.release(sb3);
                } else {
                    strValueOf2 = String.valueOf(j7);
                }
                LJJIIZ(strValueOf2, nodeHolder3);
                j -= j7 * j6;
            }
            i3++;
        } while (i3 < 2);
        String[] strArr4 = {"ss", "s"};
        int i4 = 0;
        do {
            String str4 = strArr4[i4];
            NodeHolder nodeHolder4 = (NodeHolder) ((LinkedHashMap) this.LJIILJJIL).get(str4);
            if (nodeHolder4 != null) {
                long j8 = 1000;
                long j9 = j / j8;
                if (j9 < 10 && Intrinsics.areEqual(str4, "ss")) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append('0');
                    sb4.append(j9);
                    strValueOf = StringBuilderCache.release(sb4);
                } else {
                    strValueOf = String.valueOf(j9);
                }
                LJJIIZ(strValueOf, nodeHolder4);
                j -= j9 * j8;
            }
            i4++;
        } while (i4 < 2);
        NodeHolder nodeHolder5 = (NodeHolder) ((LinkedHashMap) this.LJIILJJIL).get(new String[]{"SSS"}[0]);
        if (nodeHolder5 != null) {
            String strValueOf5 = String.valueOf(j);
            if (j < 10) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("00");
                sb5.append(j);
                strValueOf5 = StringBuilderCache.release(sb5);
            } else if (j < 100) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append('0');
                sb6.append(j);
                strValueOf5 = StringBuilderCache.release(sb6);
            }
            LJJIIZ(strValueOf5, nodeHolder5);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1871610yhA(Context context, C1871500ygz widget) {
        super(context, widget);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.LJIILJJIL = new LinkedHashMap();
    }

    public static void LJJIIZ(String str, NodeHolder nodeHolder) {
        if (nodeHolder.LJIL() instanceof TextView) {
            View viewLJIL = nodeHolder.LJIL();
            if (viewLJIL != null) {
                ((TextView) viewLJIL).setText(str);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
        }
    }
}
