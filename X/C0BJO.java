package X;

import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.filter.view.internal.filterbox.FilterBoxListView;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.tools.view.style.FontType;
import com.ss.android.ugc.tools.view.style.StyleCentre;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BJO, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BJO extends ListAdapter<EffectCategoryModel, C0BJN> {
    public String b;
    public final /* synthetic */ FilterBoxListView c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0BJO(FilterBoxListView filterBoxListView) {
        super(new DiffUtil.ItemCallback<EffectCategoryModel>() { // from class: X.0BJP
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(EffectCategoryModel effectCategoryModel, EffectCategoryModel effectCategoryModel2) {
                EffectCategoryModel p0 = effectCategoryModel;
                EffectCategoryModel p1 = effectCategoryModel2;
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                return Intrinsics.areEqual(p0.getName(), p1.getName());
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(EffectCategoryModel effectCategoryModel, EffectCategoryModel effectCategoryModel2) {
                EffectCategoryModel p0 = effectCategoryModel;
                EffectCategoryModel p1 = effectCategoryModel2;
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                return Intrinsics.areEqual(p0.getName(), p1.getName());
            }
        });
        this.c = filterBoxListView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0292, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        return new C0BJN(this, (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean zAreEqual;
        float f;
        C0BJN viewHolder2 = (C0BJN) viewHolder;
        Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
        EffectCategoryModel item = getItem(i);
        String str = this.b;
        if (str == null) {
            this.b = item.getName();
            zAreEqual = true;
        } else {
            zAreEqual = Intrinsics.areEqual(str, item.getName());
        }
        Intrinsics.checkNotNull(item);
        viewHolder2.getClass();
        viewHolder2.a.setText(item.getName());
        TextView textView = viewHolder2.a;
        if (zAreEqual) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        textView.setAlpha(f);
        if (zAreEqual) {
            TextView textView2 = viewHolder2.a;
            textView2.setTypeface(textView2.getTypeface(), 1);
            return;
        }
        Typeface typefaceLIZ = StyleCentre.LIZ(FontType.MEDIUM.getFONT_NAME());
        if (typefaceLIZ != null) {
            viewHolder2.a.setTypeface(typefaceLIZ);
        } else {
            TextView textView3 = viewHolder2.a;
            textView3.setTypeface(textView3.getTypeface(), 0);
        }
    }
}
