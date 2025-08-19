package X;

import Y.ACListenerS7S0101000_2;
import Y.ATListenerS247S0000000_2;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;

/* renamed from: X.05D3, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05D3 extends BaseAdapter<String> {
    public C05D2 x;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (!(viewHolder instanceof C05D4)) {
            return;
        }
        C05D4 c05d4 = (C05D4) viewHolder;
        c05d4.a.setLeftText((CharSequence) this.mItems.get(i));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c05d4.itemView, new ACListenerS7S0101000_2(i, this, 42));
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) {
        CommonItemView commonItemView = new CommonItemView(viewGroup.getContext(), null);
        commonItemView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewGroup.getContext(), R.color.__res_0x7f060004));
        PandaViewUtils.LIZ(commonItemView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(commonItemView, new ViewGroup.LayoutParams(-1, -2));
        commonItemView.setRightIconRes(0);
        C05D4 c05d4 = new C05D4(commonItemView);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(c05d4.itemView, new ATListenerS247S0000000_2(6));
        return c05d4;
    }
}
