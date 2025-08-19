package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0BOo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C291670BOo extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final boolean a;
    public final List<C19509011Ef> b = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    public C291670BOo(boolean z) {
        this.a = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        C19508611Eb c19508611Eb;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C19509011Ef c19509011Ef = (C19509011Ef) CollectionsKt___CollectionsKt.getOrNull(this.b, i);
        if (c19509011Ef != null) {
            View view = holder.itemView;
            if ((view instanceof C19508611Eb) && (c19508611Eb = (C19508611Eb) view) != null) {
                c19508611Eb.LIZ(c19509011Ef);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        int iRoundToInt;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final C19508611Eb c19508611Eb = new C19508611Eb(context);
        if (this.a) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 144, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 172, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c19508611Eb, new ViewGroup.LayoutParams(iRoundToInt, -2));
        return new RecyclerView.ViewHolder(c19508611Eb) { // from class: X.0BOp
        };
    }
}
