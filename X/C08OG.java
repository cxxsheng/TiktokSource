package X;

import Y.ACListenerS3S0201000_4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.locallife.poi.view.mall.model.FilterLevel;
import com.bytedance.locallife.poi.view.mall.model.MallFilterStruct;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08OG, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08OG extends RecyclerView.Adapter<C2148908Ng> implements InterfaceC2148808Nf {
    public List<MallFilterStruct> a;
    public List<MallFilterStruct> b;
    public C08OH c;
    public MallFilterStruct d;
    public FilterLevel e = FilterLevel.FIRST_LEVEL;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<MallFilterStruct> list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C2148908Ng(parent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        MallFilterStruct mallFilterStruct;
        int i2;
        int i3;
        C2148908Ng holder = (C2148908Ng) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<MallFilterStruct> list = this.a;
        if (list != null && (mallFilterStruct = list.get(i)) != null) {
            Intrinsics.areEqual(mallFilterStruct, this.d);
            FilterLevel level = this.e;
            holder.getClass();
            Intrinsics.checkNotNullParameter(level, "level");
            holder.c.setText(mallFilterStruct.getOptionText());
            TextView textView = holder.c;
            if (textView != null) {
                C09FK.LIZ(textView, 14.0f);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS3S0201000_4(i, holder, mallFilterStruct, 7));
            TextView textView2 = holder.c;
            if (mallFilterStruct.isSelected()) {
                i2 = holder.e;
            } else {
                i2 = holder.d;
            }
            textView2.setTextColor(i2);
            if (level == FilterLevel.FIRST_LEVEL) {
                View view = holder.itemView;
                Context context = holder.a.getContext();
                if (mallFilterStruct.isSelected()) {
                    i3 = R.color.__res_0x7f060225;
                } else {
                    i3 = R.color.__res_0x7f060226;
                }
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i3));
            }
            holder.b = this;
        }
    }

    public final void LLLLIL(List<MallFilterStruct> list, List<MallFilterStruct> list2, FilterLevel level) {
        Intrinsics.checkNotNullParameter(level, "level");
        this.a = list;
        this.e = level;
        this.b = list2;
        if (list != null) {
            for (MallFilterStruct mallFilterStruct : list) {
                if (mallFilterStruct.isSelected()) {
                    this.d = mallFilterStruct;
                    return;
                }
            }
        }
    }

    @Override // X.InterfaceC2148808Nf
    public final void LLLJL(View target, MallFilterStruct item, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(item, "item");
        this.d = item;
        List<MallFilterStruct> list = this.b;
        if (list != null) {
            Iterator<MallFilterStruct> it = list.iterator();
            while (it.hasNext()) {
                List<MallFilterStruct> childOptions = it.next().getChildOptions();
                if (childOptions != null) {
                    Iterator<MallFilterStruct> it2 = childOptions.iterator();
                    while (it2.hasNext()) {
                        it2.next().setSelected(false);
                    }
                }
            }
        }
        List<MallFilterStruct> list2 = this.a;
        if (list2 != null) {
            int size = list2.size();
            for (int i2 = 0; i2 < size; i2++) {
                MallFilterStruct mallFilterStruct = list2.get(i2);
                if (i2 == i) {
                    z = true;
                } else {
                    z = false;
                }
                mallFilterStruct.setSelected(z);
            }
        }
        C08OH c08oh = this.c;
        if (c08oh != null) {
            c08oh.LIZ(target, item);
        }
    }
}
