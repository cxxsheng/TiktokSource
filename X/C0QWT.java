package X;

import Y.ACListenerS16S0200000_2;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QWT, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QWT extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Function1<C0U4F, Unit> a;
    public List<? extends C0U4F> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0QWT(Function1<? super C0U4F, Unit> onSelect) {
        Intrinsics.checkNotNullParameter(onSelect, "onSelect");
        this.a = onSelect;
        this.b = CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1526, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C0QWU(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) throws Resources.NotFoundException {
        String str;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof C0QWU) && i < this.b.size()) {
            C0U4F item = this.b.get(i);
            C0QWU c0qwu = (C0QWU) holder;
            c0qwu.getClass();
            Intrinsics.checkNotNullParameter(item, "item");
            TextView textView = c0qwu.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("# ");
            sb.append(item.LIZ.challengeName);
            textView.setText(StringBuilderCache.release(sb));
            long j = item.LIZ.viewCount;
            if (j >= 100000000) {
                String string = c0qwu.itemView.getResources().getString(R.string.__res_0x7f1138a8);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                str = String.format(string, Arrays.copyOf(new Object[]{Double.valueOf(j / 1.0E8d)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            } else if (j >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                String string2 = c0qwu.itemView.getResources().getString(R.string.__res_0x7f1138a9);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                str = String.format(string2, Arrays.copyOf(new Object[]{Double.valueOf(j / 10000.0d)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            } else {
                String string3 = c0qwu.itemView.getResources().getString(R.string.__res_0x7f1138a7);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                str = String.format(string3, Arrays.copyOf(new Object[]{Long.valueOf(j)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            }
            c0qwu.b.setText(str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS16S0200000_2(this, item, 1094));
        }
    }
}
