package X;

import Y.ACListenerS50S0200000_38;
import Y.AObjectS175S0100000_38;
import Y.AObjectS304S0100000_13;
import Y.AObjectS327S0100000_38;
import android.app.Activity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.adapter.BlackHolder;
import com.ss.android.ugc.aweme.setting.adapter.NotSeeDailyViewHolder;
import com.ss.android.ugc.aweme.setting.adapter.NotShowDailyViewHolder;
import java.util.List;

/* renamed from: X.10Wh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19301210Wh extends AbstractC19301710Wm<User> {
    public final int A;
    public String B;
    public InterfaceC19301610Wl C;
    public final AObjectS327S0100000_38 D = new AObjectS327S0100000_38(this, 23);
    public C10WY E;
    public final Activity y;
    public final int z;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        return this.z;
    }

    public final void LLLLZLL(AbstractC19301010Wf abstractC19301010Wf) {
        ACListenerS50S0200000_38 aCListenerS50S0200000_38 = new ACListenerS50S0200000_38(this, abstractC19301010Wf, 25);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(abstractC19301010Wf.getLlRoot(), aCListenerS50S0200000_38);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(abstractC19301010Wf.getBlackBtn(), aCListenerS50S0200000_38);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(abstractC19301010Wf.getBlackBtnClick(), aCListenerS50S0200000_38);
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindFooterViewHolder(RecyclerView.ViewHolder viewHolder) {
        String string;
        super.onBindFooterViewHolder(viewHolder);
        TextView textView = (TextView) ((DmtStatusView) viewHolder.itemView).getStatusView(1);
        if (textView != null) {
            if (TextUtils.isEmpty(this.B)) {
                string = this.y.getString(R.string.__res_0x7f116c4a);
            } else {
                string = this.B;
            }
            textView.setText(string);
        }
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) {
        String string;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewGroup.getContext(), R.color.__res_0x7f060198);
        this.b = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(viewGroup);
        AppCompatTextView appCompatTextView = new AppCompatTextView(viewGroup.getContext());
        appCompatTextView.setGravity(17);
        appCompatTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        appCompatTextView.setTextSize(13.0f);
        appCompatTextView.setText(R.string.__res_0x7f116c52);
        AppCompatTextView appCompatTextView2 = new AppCompatTextView(viewGroup.getContext());
        appCompatTextView2.setGravity(17);
        appCompatTextView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        appCompatTextView2.setTextSize(13.0f);
        if (TextUtils.isEmpty(this.B)) {
            string = this.y.getString(R.string.__res_0x7f116c4a);
        } else {
            string = this.B;
        }
        appCompatTextView2.setText(string);
        DmtStatusView dmtStatusView = (DmtStatusView) viewHolderOnCreateFooterViewHolder.itemView;
        DmtStatusView.Builder builderNewBuilder = dmtStatusView.newBuilder();
        builderNewBuilder.setEmptyView(appCompatTextView2);
        dmtStatusView.setBuilder(builderNewBuilder);
        return viewHolderOnCreateFooterViewHolder;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ((AbstractC19301010Wf) viewHolder).bind((User) this.mItems.get(i), this.z, this.A);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d32f8, viewGroup, false);
        if (i == 1) {
            final Activity activity = this.y;
            AbstractC19301010Wf abstractC19301010Wf = new AbstractC19301010Wf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, activity) { // from class: X.10Wj
                @Override // X.AbstractC19301010Wf
                public final void displayBlockStatus() {
                    if (this.mUser.getUserNotShow() == 2) {
                        this.mBlackBtn.setText(R.string.__res_0x7f117f04);
                        this.mBlackBtn.setBackgroundResource(getUnBlockBackgroundResId());
                        this.mBlackBtn.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(AppContextManager.INSTANCE.getApplicationContext().getResources(), R.color.TextPrimary));
                    } else {
                        this.mBlackBtn.setText(getActivity().getString(R.string.__res_0x7f116d3a, C19294910Tw.LIZJ(this.mUser, true, true)));
                        this.mBlackBtn.setBackgroundResource(getBlockBackgroundResId());
                        this.mBlackBtn.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(AppContextManager.INSTANCE.getApplicationContext().getResources(), R.color.__res_0x7f060095));
                    }
                }

                {
                    C556160Lkp.LIZ.LJ(C08CP.LIZ(new AObjectS304S0100000_13(activity, 4)), new AObjectS175S0100000_38(this, 210));
                }
            };
            LLLLZLL(abstractC19301010Wf);
            abstractC19301010Wf.setRemoveListener(this.D);
            return abstractC19301010Wf;
        }
        if (i == 2) {
            final Activity activity2 = this.y;
            AbstractC19301010Wf abstractC19301010Wf2 = new AbstractC19301010Wf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, activity2) { // from class: X.10Wi
                @Override // X.AbstractC19301010Wf
                public final void displayBlockStatus() {
                    if (this.mUser.getUserNotSee() == 1) {
                        this.mBlackBtn.setText(R.string.__res_0x7f117d88);
                        this.mBlackBtn.setBackgroundResource(getUnBlockBackgroundResId());
                        this.mBlackBtn.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getActivity(), R.color.TextPrimary));
                    } else {
                        this.mBlackBtn.setText(getActivity().getString(R.string.__res_0x7f117d84, C19294910Tw.LIZJ(this.mUser, true, true)));
                        this.mBlackBtn.setBackgroundResource(getBlockBackgroundResId());
                        this.mBlackBtn.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(AppContextManager.INSTANCE.getApplicationContext().getResources(), R.color.__res_0x7f060095));
                    }
                }

                {
                    C556160Lkp.LIZ.LJJIZ(C08CP.LIZ(new AObjectS304S0100000_13(activity2, 5)), new AObjectS175S0100000_38(this, 211));
                }
            };
            LLLLZLL(abstractC19301010Wf2);
            abstractC19301010Wf2.setRemoveListener(this.D);
            return abstractC19301010Wf2;
        }
        if (i == 3) {
            NotShowDailyViewHolder notShowDailyViewHolder = new NotShowDailyViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.y);
            LLLLZLL(notShowDailyViewHolder);
            notShowDailyViewHolder.setRemoveListener(this.D);
            return notShowDailyViewHolder;
        }
        if (i == 4) {
            NotSeeDailyViewHolder notSeeDailyViewHolder = new NotSeeDailyViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.y);
            LLLLZLL(notSeeDailyViewHolder);
            notSeeDailyViewHolder.setRemoveListener(this.D);
            return notSeeDailyViewHolder;
        }
        if (i == 3) {
            NotShowDailyViewHolder notShowDailyViewHolder2 = new NotShowDailyViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.y);
            LLLLZLL(notShowDailyViewHolder2);
            return notShowDailyViewHolder2;
        }
        if (i == 4) {
            NotSeeDailyViewHolder notSeeDailyViewHolder2 = new NotSeeDailyViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.y);
            LLLLZLL(notSeeDailyViewHolder2);
            return notSeeDailyViewHolder2;
        }
        BlackHolder blackHolder = new BlackHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.y);
        blackHolder.setRemoveListener(this.D);
        return blackHolder;
    }

    public C19301210Wh(Activity activity, int i, int i2) {
        this.y = activity;
        this.z = i;
        this.A = i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
        if (list.isEmpty()) {
            onBindViewHolder(viewHolder, i);
        } else {
            if (!TextUtils.equals(list.get(0).toString(), "button_status_change") || !(viewHolder instanceof AbstractC19301010Wf)) {
                return;
            }
            ((AbstractC19301010Wf) viewHolder).displayBlockStatus();
        }
    }
}
