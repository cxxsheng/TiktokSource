package X;

import Y.ACListenerS17S0200000_3;
import Y.ACListenerS41S0100000_3;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ott.sourceui.api.bean.CastSelectionItemData;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wpm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C839510Wpm extends RecyclerView.Adapter<C839530Wpo> {
    public final List<CastSelectionItemData> a;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public C839510Wpm(List<CastSelectionItemData> itemDataList) {
        Intrinsics.checkNotNullParameter(itemDataList, "itemDataList");
        this.a = itemDataList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0622, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        return new C839530Wpo((ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C839530Wpo holder = (C839530Wpo) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        CastSelectionItemData itemData = this.a.get(i);
        holder.getClass();
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Drawable icon = itemData.getIcon();
        if (icon != null) {
            holder.a.setImageDrawable(icon);
        }
        String title = itemData.getTitle();
        if (title != null) {
            holder.b.setText(title);
        }
        Boolean bool = itemData.getSwitch();
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            holder.c.setVisibility(0);
            holder.c.setChecked(Intrinsics.areEqual(itemData.getSwitchStatus(), bool2));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.c, new ACListenerS17S0200000_3(itemData, holder, 84));
            holder.d.setVisibility(8);
            holder.e.setVisibility(8);
            return;
        }
        holder.c.setVisibility(8);
        String subTitle = itemData.getSubTitle();
        if (subTitle != null) {
            holder.d.setVisibility(0);
            holder.d.setText(subTitle);
        }
        Drawable subTitleIcon = itemData.getSubTitleIcon();
        if (subTitleIcon != null) {
            holder.e.setImageDrawable(subTitleIcon);
            holder.e.setVisibility(0);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS41S0100000_3(itemData, 397));
    }
}
