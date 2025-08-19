package X;

import Y.ACListenerS2S1200000_4;
import Y.ATListenerS248S0000000_4;
import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.profile.model.SchoolStruct;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0kXr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1327680kXr extends BaseAdapter<SchoolStruct.School> implements InterfaceC1327750kXy {
    public C08TH x;
    public String y;
    public int z = -1;
    public final List<SchoolStruct.School> A = new ArrayList();
    public boolean B = true;

    @Override // X.InterfaceC1327750kXy
    public final void LJJJIL(List<PoiStruct> list) {
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return super.getBasicItemCount() + (this.B ? 1 : 0);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (!this.B || i != 0) {
            return 2;
        }
        return 1;
    }

    @Override // X.InterfaceC1327750kXy
    public final void setKeyword(String str) {
        this.y = str;
        if (TextUtils.isEmpty(str)) {
            this.B = true;
        } else {
            this.B = false;
        }
    }

    public final void LLLLZIL(List<SchoolStruct.School> list) {
        if (list == null) {
            return;
        }
        ((ArrayList) this.A).clear();
        ((ArrayList) this.A).addAll(list);
        notifyDataSetChanged();
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) {
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewGroup.getContext(), R.color.__res_0x7f060198);
        return super.onCreateFooterViewHolder(viewGroup);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) {
        if (i == 1) {
            return new C1327690kXs(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d2b36, viewGroup, false));
        }
        CommonItemView commonItemView = new CommonItemView(viewGroup.getContext(), null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(commonItemView, new ViewGroup.LayoutParams(-1, -2));
        commonItemView.setRightIconRes(0);
        commonItemView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewGroup.getContext(), R.color.__res_0x7f060004));
        PandaViewUtils.LIZ(commonItemView);
        C1327720kXv c1327720kXv = new C1327720kXv(commonItemView);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(c1327720kXv.itemView, new ATListenerS248S0000000_4(1));
        return c1327720kXv;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof C1327720kXv) {
            C1327720kXv c1327720kXv = (C1327720kXv) viewHolder;
            if (this.B) {
                i--;
            }
            String strLIZ = ((SchoolStruct.School) this.mItems.get(i)).LIZ();
            if (!TextUtils.isEmpty(this.y) && strLIZ.contains(this.y)) {
                CommonItemView commonItemView = c1327720kXv.a;
                Context context = c1327720kXv.itemView.getContext();
                String str = this.y;
                SpannableString spannableString = new SpannableString(strLIZ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.Primary2)), strLIZ.indexOf(str), strLIZ.indexOf(str) + str.length(), 0);
                commonItemView.setLeftText(spannableString);
            } else {
                c1327720kXv.a.setLeftText(strLIZ);
            }
            if (this.x != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1327720kXv.itemView, new ACListenerS2S1200000_4(viewHolder, this, strLIZ, 5));
                return;
            }
            return;
        }
        if (!(viewHolder instanceof C1327690kXs)) {
            return;
        }
        if (!CollectionUtils.isEmpty(this.A)) {
            C1327690kXs c1327690kXs = (C1327690kXs) viewHolder;
            List<SchoolStruct.School> list = this.A;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c1327690kXs.a);
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                c1327690kXs.h2(((SchoolStruct.School) it.next()).LIZ(), true);
            }
            return;
        }
        int i2 = this.z;
        if (i2 != 0) {
            if (i2 != 1) {
                C1327690kXs c1327690kXs2 = (C1327690kXs) viewHolder;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c1327690kXs2.a);
                c1327690kXs2.h2(c1327690kXs2.b.getString(R.string.__res_0x7f117a35), false);
                return;
            } else {
                C1327690kXs c1327690kXs3 = (C1327690kXs) viewHolder;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c1327690kXs3.a);
                c1327690kXs3.h2(c1327690kXs3.b.getString(R.string.__res_0x7f117001), true);
                return;
            }
        }
        C1327690kXs c1327690kXs4 = (C1327690kXs) viewHolder;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c1327690kXs4.a);
        c1327690kXs4.h2(c1327690kXs4.b.getString(R.string.__res_0x7f117a35), false);
    }
}
