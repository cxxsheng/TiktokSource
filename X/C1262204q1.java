package X;

import Y.ACListenerS16S0200000_2;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04q1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1262204q1 extends RecyclerView.Adapter<C1262304q2> {
    public final List<C392701Xu> a;
    public final Function1<C392701Xu, Unit> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1262204q1(List<C392701Xu> data, Function1<? super C392701Xu, Unit> function1) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = data;
        this.b = function1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1262304q2 holder = (C1262304q2) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C392701Xu c392701Xu = this.a.get(i);
        TextView textView = holder.a;
        if (textView != null) {
            c392701Xu.getClass();
            textView.setText((CharSequence) null);
        }
        c392701Xu.getClass();
        if (TextUtils.isEmpty(null)) {
            TextView textView2 = holder.b;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView3 = holder.b;
        if (textView3 != null) {
            textView3.setVisibility(0);
        }
        TextView textView4 = holder.b;
        if (textView4 == null) {
            return;
        }
        textView4.setText((CharSequence) null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d027b, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        C1262304q2 c1262304q2 = new C1262304q2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS16S0200000_2(this, c1262304q2, 1199));
        return c1262304q2;
    }
}
