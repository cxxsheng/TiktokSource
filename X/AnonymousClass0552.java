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

/* renamed from: X.0552, reason: invalid class name */
/* loaded from: classes23.dex */
public final class AnonymousClass0552 extends RecyclerView.Adapter<AnonymousClass0555> {
    public final List<AnonymousClass0553> a;
    public final Function1<AnonymousClass0553, Unit> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (TextUtils.isEmpty(this.a.get(i).LIZJ)) {
            return R.layout.__res_0x7f0d0feb;
        }
        return R.layout.__res_0x7f0d0fec;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AnonymousClass0552(List<AnonymousClass0553> data, Function1<? super AnonymousClass0553, Unit> onItemClickListener) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onItemClickListener, "onItemClickListener");
        this.a = data;
        this.b = onItemClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AnonymousClass0555 holder = (AnonymousClass0555) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        TextView textView = holder.a;
        if (textView != null) {
            textView.setText(this.a.get(i).LIZ);
            Integer num = this.a.get(i).LIZIZ;
            if (num != null) {
                textView.setTextColor(num.intValue());
            }
        }
        TextView textView2 = holder.b;
        if (textView2 != null) {
            textView2.setText(this.a.get(i).LIZJ);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        AnonymousClass0555 anonymousClass0555 = new AnonymousClass0555(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS16S0200000_2(this, anonymousClass0555, 1195));
        return anonymousClass0555;
    }
}
