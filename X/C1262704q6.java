package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04q6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1262704q6 extends RecyclerView.Adapter<C1262804q7> {
    public final List<C1262904q8> a;
    public final Function2<C1262904q8, View, Unit> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<C1262904q8> list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1262704q6(List<C1262904q8> list, Function2<? super C1262904q8, ? super View, Unit> onItemClick) {
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        this.a = list;
        this.b = onItemClick;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d113f, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1262804q7(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003d  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r5, int r6) {
        /*
            r4 = this;
            X.04q7 r5 = (X.C1262804q7) r5
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.List<X.04q8> r0 = r4.a
            r2 = 0
            if (r0 == 0) goto L41
            java.lang.Object r3 = r0.get(r6)
            X.04q8 r3 = (X.C1262904q8) r3
        L12:
            com.bytedance.dux.text.DuxTextView r1 = r5.b
            if (r3 == 0) goto L3f
            java.lang.String r0 = r3.LIZIZ
        L18:
            r1.setText(r0)
            com.bytedance.dux.text.DuxTextView r0 = r5.b
            if (r3 == 0) goto L21
            java.lang.String r2 = r3.LIZIZ
        L21:
            r0.setContentDescription(r2)
            com.bytedance.dux.radio.DuxRadio r2 = r5.c
            if (r3 == 0) goto L3d
            boolean r1 = r3.LIZJ
            r0 = 1
            if (r1 != r0) goto L3d
        L2d:
            r2.setChecked(r0)
            android.view.View r2 = r5.a
            Y.ACListenerS4S0300000_2 r1 = new Y.ACListenerS4S0300000_2
            r0 = 84
            r1.<init>(r2, r4, r3, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            return
        L3d:
            r0 = 0
            goto L2d
        L3f:
            r0 = r2
            goto L18
        L41:
            r3 = r2
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1262704q6.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
