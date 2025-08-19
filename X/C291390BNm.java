package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Switch;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ktv.common.tuningpanel.model.TuningButtonType;
import com.bytedance.android.live.ktv.common.tuningpanel.tuningbutton.view.TuningButtonListViewHolder;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BNm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C291390BNm extends RecyclerView.Adapter<TuningButtonListViewHolder> implements InterfaceC291430BNq {
    public final C0B90 a;
    public final boolean b;
    public final List<C291400BNn> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    public final void LLLLIL(List<C291400BNn> buttonList) {
        Intrinsics.checkNotNullParameter(buttonList, "buttonList");
        ((ArrayList) this.c).clear();
        ((ArrayList) this.c).addAll(buttonList);
        CollectionsKt__MutableCollectionsJVMKt.sortWith(this.c, new Comparator() { // from class: X.0BNp
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((C291400BNn) obj).LIZ.getValue() - ((C291400BNn) obj2).LIZ.getValue();
            }
        });
        notifyDataSetChanged();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0022, code lost:
    
        ((java.util.ArrayList) r4.c).add(r5);
        kotlin.collections.CollectionsKt__MutableCollectionsJVMKt.sortWith(r4.c, X.C291410BNo.a);
        notifyDataSetChanged();
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0033, code lost:
    
        return;
     */
    @Override // X.InterfaceC291430BNq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIJ(X.C291400BNn r5) {
        /*
            r4 = this;
            java.lang.String r0 = "tuningButtonData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.List<X.0BNn> r0 = r4.c
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r3 = r0.iterator()
        Ld:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L22
            java.lang.Object r2 = r3.next()
            r0 = r2
            X.0BNn r0 = (X.C291400BNn) r0
            com.bytedance.android.live.ktv.common.tuningpanel.model.TuningButtonType r1 = r0.LIZ
            com.bytedance.android.live.ktv.common.tuningpanel.model.TuningButtonType r0 = r5.LIZ
            if (r1 != r0) goto Ld
            if (r2 != 0) goto L33
        L22:
            java.util.List<X.0BNn> r0 = r4.c
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r5)
            java.util.List<X.0BNn> r1 = r4.c
            X.0BNo<T> r0 = new java.util.Comparator() { // from class: X.0BNo
                static {
                    /*
                        X.0BNo r0 = new X.0BNo
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0BNo<T>) X.0BNo.a X.0BNo
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C291410BNo.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C291410BNo.<init>():void");
                }

                @Override // java.util.Comparator
                public final int compare(java.lang.Object r3, java.lang.Object r4) {
                    /*
                        r2 = this;
                        X.0BNn r3 = (X.C291400BNn) r3
                        X.0BNn r4 = (X.C291400BNn) r4
                        com.bytedance.android.live.ktv.common.tuningpanel.model.TuningButtonType r0 = r3.LIZ
                        int r1 = r0.getValue()
                        com.bytedance.android.live.ktv.common.tuningpanel.model.TuningButtonType r0 = r4.LIZ
                        int r0 = r0.getValue()
                        int r1 = r1 - r0
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C291410BNo.compare(java.lang.Object, java.lang.Object):int");
                }
            }
            kotlin.collections.CollectionsKt.sortWith(r1, r0)
            r4.notifyDataSetChanged()
        L33:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C291390BNm.LJJLIIJ(X.0BNn):void");
    }

    public C291390BNm(C0B90 tuningButtonCallback, boolean z) {
        Intrinsics.checkNotNullParameter(tuningButtonCallback, "tuningButtonCallback");
        this.a = tuningButtonCallback;
        this.b = z;
        this.c = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        TextView textView;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3d7e, parent, false);
        if (this.b && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cj7)) != null) {
            textView.setTextSize(13.0f);
        }
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
        return new TuningButtonListViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        View view;
        float f;
        boolean z;
        String str;
        TuningButtonListViewHolder holder = (TuningButtonListViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C291400BNn c291400BNn = (C291400BNn) ((ArrayList) this.c).get(i);
        holder.b = c291400BNn;
        TextView textView = (TextView) holder.c.getValue();
        if (textView != null) {
            if (c291400BNn != null) {
                str = c291400BNn.LIZIZ;
            } else {
                str = null;
            }
            textView.setText(str);
        }
        Switch r1 = (Switch) holder.e.getValue();
        if (r1 != null) {
            if (c291400BNn != null) {
                z = c291400BNn.LIZJ;
            } else {
                z = false;
            }
            r1.setChecked(z);
        }
        View view2 = (View) holder.e.getValue();
        if (view2 != null) {
            if (c291400BNn != null) {
                f = c291400BNn.LJ;
            } else {
                f = 1.0f;
            }
            view2.setAlpha(f);
        }
        if (holder.a.LIZIZ() && i % 2 != 0 && (view = (View) holder.f.getValue()) != null) {
            view.setVisibility(0);
        }
    }

    @Override // X.InterfaceC291430BNq
    public final void LLIIJLIL(Function1<? super C291400BNn, Unit> preHandleButtonData, TuningButtonType tuningButtonType, boolean z) {
        Intrinsics.checkNotNullParameter(preHandleButtonData, "preHandleButtonData");
        Intrinsics.checkNotNullParameter(tuningButtonType, "tuningButtonType");
        Iterator it = ((ArrayList) this.c).iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (tuningButtonType == ((C291400BNn) next).LIZ) {
                if (i >= 0 && i < ((ArrayList) this.c).size()) {
                    C291400BNn c291400BNn = new C291400BNn(((C291400BNn) ((ArrayList) this.c).get(i)).LIZ, ((C291400BNn) ((ArrayList) this.c).get(i)).LIZIZ, ((C291400BNn) ((ArrayList) this.c).get(i)).LIZJ, ((C291400BNn) ((ArrayList) this.c).get(i)).LIZLLL, ((C291400BNn) ((ArrayList) this.c).get(i)).LJ, 32);
                    preHandleButtonData.invoke(((ArrayList) this.c).get(i));
                    if (!z) {
                        C291400BNn c291400BNn2 = (C291400BNn) ((ArrayList) this.c).get(i);
                        if (c291400BNn.LIZJ == c291400BNn2.LIZJ && c291400BNn.LJ == c291400BNn2.LJ && Intrinsics.areEqual(c291400BNn.LIZIZ, c291400BNn2.LIZIZ) && c291400BNn.LIZ == c291400BNn2.LIZ && c291400BNn.LIZLLL == c291400BNn2.LIZLLL) {
                            return;
                        }
                    }
                    notifyItemChanged(i);
                    return;
                }
                return;
            }
            i = i2;
        }
    }
}
