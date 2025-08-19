package X;

import Y.ACListenerS7S0101000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import defpackage.a3;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04qG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1263704qG extends RecyclerView.Adapter<C1263804qH> {
    public final Context a;
    public final List<a3> b;
    public final Function2<Integer, a3, Unit> c;
    public Integer d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    public final Pair<Integer, a3> LLLLIL() {
        Integer num = this.d;
        if (num != null) {
            int iIntValue = num.intValue();
            return TuplesKt.to(Integer.valueOf(iIntValue), CollectionsKt___CollectionsKt.getOrNull(this.b, iIntValue));
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2ee7, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1263804qH(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1263804qH holder = (C1263804qH) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        int adapterPosition = holder.getAdapterPosition();
        Integer num = this.d;
        if (num != null && adapterPosition == num.intValue()) {
            holder.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f0617ed));
            holder.a.setBackgroundResource(R.drawable.__res_0x7f08539a);
        } else {
            holder.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f06186b));
            holder.a.setBackgroundResource(R.drawable.__res_0x7f08535c);
        }
        holder.a.setText(this.b.get(adapterPosition).LIZLLL());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.a, new ACListenerS7S0101000_2(adapterPosition, this, 43));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1263704qG(Context context, List<a3> genreList, Function2<? super Integer, ? super a3, Unit> function2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(genreList, "genreList");
        this.a = context;
        this.b = genreList;
        this.c = function2;
        for (Object obj : genreList) {
            if (Intrinsics.areEqual(((a3) obj).LJ(), Boolean.TRUE)) {
                if (obj != null) {
                    this.d = Integer.valueOf(this.b.indexOf(obj));
                    return;
                }
                return;
            }
        }
    }
}
