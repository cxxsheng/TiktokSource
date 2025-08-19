package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hJ5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1203200hJ5 extends RecyclerView.Adapter<C1203230hJ8> {
    public final Function3<Integer, View, C1203220hJ7, Unit> a;
    public final List<C1203220hJ7> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    public final void LLLLIL(List<C1203220hJ7> list) {
        ((ArrayList) this.b).clear();
        List<C1203220hJ7> list2 = this.b;
        if (list == null) {
            list = new ArrayList<>();
        }
        ((ArrayList) list2).addAll(list);
        notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1203200hJ5(Context context, Function3<? super Integer, ? super View, ? super C1203220hJ7, Unit> function3) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = function3;
        this.b = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2ee9, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1203230hJ8(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00bb  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r9, int r10) {
        /*
            r8 = this;
            X.0hJ8 r9 = (X.C1203230hJ8) r9
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            int r3 = r9.getAdapterPosition()
            java.util.List<X.0hJ7> r0 = r8.b
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = r0.get(r3)
            X.0hJ7 r0 = (X.C1203220hJ7) r0
            java.lang.Integer r4 = r0.LIZLLL
            java.lang.String r6 = "<get-requirementSelectedWrapper>(...)"
            r7 = 1
            java.lang.String r5 = "<get-requirementUnSelectedWrapper>(...)"
            r2 = 0
            if (r4 == 0) goto Lbb
            java.util.List<X.0hJ7> r0 = r8.b
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = r0.get(r3)
            X.0hJ7 r0 = (X.C1203220hJ7) r0
            java.util.List r0 = r0.LIZ()
            if (r0 == 0) goto Lb8
            int r0 = r0.size()
        L33:
            kotlin.ranges.IntRange r1 = kotlin.ranges.RangesKt.until(r2, r0)
            int r0 = r4.intValue()
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto Lbb
            android.widget.LinearLayout r0 = r9.a
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r6)
            com.bytedance.dux.tools.ViewExtensionsKt.LJIIJJI(r0, r7)
            android.widget.LinearLayout r0 = r9.d
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
            com.bytedance.dux.tools.ViewExtensionsKt.LJIIJJI(r0, r2)
            android.widget.TextView r2 = r9.c
            java.util.List<X.0hJ7> r0 = r8.b
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = r0.get(r3)
            X.0hJ7 r0 = (X.C1203220hJ7) r0
            java.util.List r1 = r0.LIZ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            int r0 = r4.intValue()
            java.lang.Object r0 = r1.get(r0)
            t2 r0 = (defpackage.t2) r0
            java.lang.String r0 = r0.LIZ()
            r2.setText(r0)
        L75:
            android.widget.TextView r2 = r9.b
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.util.List<X.0hJ7> r0 = r8.b
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = r0.get(r3)
            X.0hJ7 r0 = (X.C1203220hJ7) r0
            java.lang.String r0 = r0.LIZJ()
            r1.append(r0)
            r0 = 65306(0xff1a, float:9.1513E-41)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.setText(r0)
            android.widget.TextView r1 = r9.e
            java.util.List<X.0hJ7> r0 = r8.b
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = r0.get(r3)
            X.0hJ7 r0 = (X.C1203220hJ7) r0
            java.lang.String r0 = r0.LIZJ()
            r1.setText(r0)
            android.view.View r2 = r9.itemView
            Y.ACListenerS8S0101000_3 r1 = new Y.ACListenerS8S0101000_3
            r0 = 5
            r1.<init>(r8, r3, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            return
        Lb8:
            r0 = -1
            goto L33
        Lbb:
            android.widget.LinearLayout r0 = r9.d
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
            com.bytedance.dux.tools.ViewExtensionsKt.LJIIJJI(r0, r7)
            android.widget.LinearLayout r0 = r9.a
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r6)
            com.bytedance.dux.tools.ViewExtensionsKt.LJIIJJI(r0, r2)
            goto L75
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1203200hJ5.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
