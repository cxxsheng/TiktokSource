package X;

import Y.ACListenerS16S0200000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.model.CategoryNode;
import com.bytedance.android.live.broadcast.api.model.CategoryScene;
import com.bytedance.android.live.broadcast.category.ui.CategoryViewHolder;
import com.bytedance.android.live.broadcast.category.viewmodel.PreviewCategoryViewModel;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05cc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1433905cc extends C0XF0<CategoryNode, CategoryViewHolder> {
    public final PreviewCategoryViewModel b;
    public final CategoryScene c;
    public final boolean d;

    public C1433905cc(PreviewCategoryViewModel previewCategoryViewModel, CategoryScene scene) {
        Intrinsics.checkNotNullParameter(previewCategoryViewModel, "previewCategoryViewModel");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.b = previewCategoryViewModel;
        this.c = scene;
        this.d = true;
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d385f, parent, false);
        PreviewCategoryViewModel previewCategoryViewModel = this.b;
        CategoryScene categoryScene = this.c;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new CategoryViewHolder(previewCategoryViewModel, categoryScene, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.d);
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, CategoryNode categoryNode) {
        Long l;
        CategoryViewHolder holder = (CategoryViewHolder) viewHolder;
        CategoryNode item = categoryNode;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getClass();
        Long l2 = item.categoryId;
        CategoryNode categoryNode2 = (CategoryNode) holder.d.getValue();
        if (categoryNode2 != null) {
            l = categoryNode2.categoryId;
        } else {
            l = null;
        }
        if (Intrinsics.areEqual(l2, l)) {
            holder.itemView.setBackgroundResource(R.drawable.__res_0x7f086138);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.c8d);
            if (textView != null) {
                textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061d03));
            }
        } else if (holder.c) {
            holder.itemView.setBackgroundResource(R.drawable.__res_0x7f086139);
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.c8d);
            if (textView2 != null) {
                textView2.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061e81));
            }
        } else {
            holder.itemView.setBackgroundResource(R.drawable.__res_0x7f086137);
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.c8d);
            if (textView3 != null) {
                textView3.setTextColor(C1621630sBy.LJ(R.color.white));
            }
        }
        if (item.isNewCategory) {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.r4y)).setVisibility(0);
        } else {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.r4y)).setVisibility(8);
        }
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.c8d);
        if (textView4 != null) {
            textView4.setText(item.title);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.c8d);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(holder, item, 50));
        }
    }
}
