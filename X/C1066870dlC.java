package X;

import android.app.Activity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.message.model.UrgeUserStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.UserVerify;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0dlC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1066870dlC extends AbstractC1331840keZ<UrgeUserStruct> {
    public final Activity B;
    public C1334180kiL C;
    public AppCompatTextView D;

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void LLLLZI(List<UrgeUserStruct> list) {
        super.LLLLZI(LLLZI(list));
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void setData(List<UrgeUserStruct> list) {
        super.setData(LLLZI(list));
    }

    public final List<UrgeUserStruct> LLLZI(List<UrgeUserStruct> list) {
        ArrayList arrayList = new ArrayList();
        for (UrgeUserStruct urgeUserStruct : list) {
            if (urgeUserStruct != null && (urgeUserStruct.LJI() != null || urgeUserStruct.isDividerType)) {
                arrayList.add(urgeUserStruct);
            }
        }
        return arrayList;
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (i == 0 && this.x != null) {
            return AbstractC1331840keZ.A;
        }
        if (this.mShowFooter && i == getItemCount() - 1) {
            return 20000;
        }
        if (this.x != null && i != 0) {
            i--;
        }
        if (((UrgeUserStruct) this.mItems.get(i)).isDividerType) {
            return 1;
        }
        return 0;
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewGroup.getContext(), R.color.__res_0x7f060198);
        this.b = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(viewGroup);
        AppCompatTextView appCompatTextView = new AppCompatTextView(viewGroup.getContext());
        this.D = appCompatTextView;
        appCompatTextView.setGravity(17);
        this.D.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        this.D.setTextSize(13.0f);
        this.D.setText(R.string.__res_0x7f11226e);
        DmtStatusView dmtStatusView = (DmtStatusView) viewHolderOnCreateFooterViewHolder.itemView;
        DmtStatusView.Builder builderNewBuilder = dmtStatusView.newBuilder();
        builderNewBuilder.setEmptyView(this.D);
        dmtStatusView.setBuilder(builderNewBuilder);
        this.C = (C1334180kiL) viewHolderOnCreateFooterViewHolder;
        return viewHolderOnCreateFooterViewHolder;
    }

    public C1066870dlC(Activity activity, String str) {
        this.B = activity;
    }

    @Override // X.AbstractC1331840keZ
    public final RecyclerView.ViewHolder LLLLZLLIL(int i, ViewGroup viewGroup) throws Throwable {
        if (i == 1) {
            return new ViewOnClickListenerC1286404tv(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d052a, viewGroup, false));
        }
        return new ViewOnClickListenerC1070380dqr(this.B, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d0528, viewGroup, false));
    }

    @Override // X.AbstractC1331840keZ
    public final void LLLLZLL(int i, RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof ViewOnClickListenerC1070380dqr) {
            UrgeUserStruct urgeUserStruct = (UrgeUserStruct) this.mItems.get(i);
            ViewOnClickListenerC1070380dqr viewOnClickListenerC1070380dqr = (ViewOnClickListenerC1070380dqr) viewHolder;
            viewOnClickListenerC1070380dqr.getClass();
            if (urgeUserStruct != null && urgeUserStruct.LJI() != null) {
                User userLJI = urgeUserStruct.LJI();
                viewOnClickListenerC1070380dqr.g = userLJI;
                viewOnClickListenerC1070380dqr.c.setUserData(new UserVerify(userLJI.getAvatarThumb(), viewOnClickListenerC1070380dqr.g.getCustomVerify(), viewOnClickListenerC1070380dqr.g.getEnterpriseVerifyReason(), Integer.valueOf(viewOnClickListenerC1070380dqr.g.getVerificationType()), viewOnClickListenerC1070380dqr.g.getWeiboVerify(), viewOnClickListenerC1070380dqr.g.getAccountCertInfoStruct()));
                String strLIZIZ = urgeUserStruct.LIZIZ();
                viewOnClickListenerC1070380dqr.f.setText(strLIZIZ);
                if (TextUtils.isEmpty(strLIZIZ)) {
                    viewOnClickListenerC1070380dqr.f.setVisibility(8);
                } else {
                    viewOnClickListenerC1070380dqr.f.setVisibility(0);
                }
                viewOnClickListenerC1070380dqr.d.setText(viewOnClickListenerC1070380dqr.g.getNickname());
                viewOnClickListenerC1070380dqr.e.setText(PlatformAbility.LIZIZ.getLegacy().LJJIFFI(viewOnClickListenerC1070380dqr.a, urgeUserStruct.LJ()));
            }
        }
    }
}
