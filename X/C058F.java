package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.058F, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C058F extends RecyclerView.Adapter<C058G> {
    public List<? extends C058H> a = CollectionsKt__CollectionsKt.emptyList();
    public Function1<? super C058H, Unit> b;
    public C058H c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e7e, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C058G(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String str;
        C058G vh = (C058G) viewHolder;
        Intrinsics.checkNotNullParameter(vh, "vh");
        C058H item = this.a.get(i);
        Function1<? super C058H, Unit> function1 = this.b;
        C058H c058h = this.c;
        vh.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        boolean z = item instanceof C058I;
        int i2 = R.color.__res_0x7f0611e8;
        if (z) {
            vh.a.setText("*NONE*");
            DmtTextView dmtTextView = vh.a;
            Context context = vh.itemView.getContext();
            if (c058h != null) {
                i2 = R.color.__res_0x7f0603d9;
            }
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i2));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(vh.b, new ACListenerS16S0200000_2(function1, item, 735));
            return;
        }
        DmtTextView dmtTextView2 = vh.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(item.LIZIZ);
        sb.append(']');
        sb.append(item.LIZ);
        dmtTextView2.setText(StringBuilderCache.release(sb));
        DmtTextView dmtTextView3 = vh.a;
        Context context2 = vh.itemView.getContext();
        String str2 = item.LIZIZ;
        if (c058h != null) {
            str = c058h.LIZIZ;
        } else {
            str = null;
        }
        if (!StringsKt__StringsJVMKt.equals(str2, str, true)) {
            i2 = R.color.__res_0x7f0603d9;
        }
        dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, i2));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(vh.b, new ACListenerS16S0200000_2(function1, item, 736));
    }
}
