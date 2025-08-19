package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BAX, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BAX extends RecyclerView.Adapter<C0BAY> {
    public C0BAW a;
    public final List<C0BVP> b = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3850, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C0BAY(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x008e  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r6, int r7) {
        /*
            r5 = this;
            X.0BAY r6 = (X.C0BAY) r6
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            android.view.View r0 = r6.itemView
            android.content.Context r1 = r0.getContext()
            r0 = 2131106967(0x7f061c97, float:1.78265E38)
            int r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor1(r1, r0)
            java.util.List<X.0BVP> r0 = r5.b
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r3 = r0.get(r7)
            X.0BVP r3 = (X.C0BVP) r3
            android.widget.TextView r1 = r6.a
            java.lang.String r0 = r3.LIZIZ()
            r1.setText(r0)
            java.lang.Integer r4 = r3.LIZLLL()
            r3 = 2131107186(0x7f061d72, float:1.7826944E38)
            if (r4 == 0) goto L8e
            int r1 = r4.intValue()
            r0 = 1
            if (r1 != r0) goto L6a
            android.widget.Button r1 = r6.b
            android.view.View r0 = r6.itemView
            android.content.Context r0 = r0.getContext()
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor1(r0, r3)
            r1.setTextColor(r0)
            android.widget.Button r1 = r6.b
            java.lang.String r0 = "连接中..."
            r1.setText(r0)
        L4d:
            android.widget.Button r0 = r6.b
            android.graphics.drawable.Drawable r1 = r0.getBackground()
            java.lang.String r0 = "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            android.graphics.drawable.GradientDrawable r1 = (android.graphics.drawable.GradientDrawable) r1
            r1.setColor(r2)
            android.widget.Button r2 = r6.b
            Y.ACListenerS10S0101000_6 r1 = new Y.ACListenerS10S0101000_6
            r0 = 13
            r1.<init>(r5, r7, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            return
        L6a:
            int r1 = r4.intValue()
            r0 = 2
            if (r1 != r0) goto L8e
            android.widget.Button r1 = r6.b
            java.lang.String r0 = "断开连接"
            r1.setText(r0)
            android.widget.Button r1 = r6.b
            r0 = -15329245(0xffffffffff161823, float:-1.9950952E38)
            r1.setTextColor(r0)
            android.view.View r0 = r6.itemView
            android.content.Context r1 = r0.getContext()
            r0 = 2131100943(0x7f06050f, float:1.7814282E38)
            int r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor1(r1, r0)
            goto L4d
        L8e:
            android.widget.Button r1 = r6.b
            android.view.View r0 = r6.itemView
            android.content.Context r0 = r0.getContext()
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor1(r0, r3)
            r1.setTextColor(r0)
            android.widget.Button r1 = r6.b
            java.lang.String r0 = "连接"
            r1.setText(r0)
            goto L4d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0BAX.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
