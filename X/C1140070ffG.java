package X;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.share.panel.viewmodel.SharePanelViewModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService;
import com.ss.android.ugc.campaign.api.coin.bean.CoinReplaceTaskData;
import com.ss.android.ugc.campaign.coin.task.service.CoinShareManagerServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ffG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1140070ffG implements InterfaceC1140080ffH {
    @Override // X.InterfaceC1140080ffH
    public final void LIZ(Context context, SharePanelViewModel viewModel, ImageView ivAwemeRiskWarning, DmtTextView imShareSendToTv, boolean z) {
        InterfaceC1140080ffH interfaceC1140080ffH;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(ivAwemeRiskWarning, "ivAwemeRiskWarning");
        Intrinsics.checkNotNullParameter(imShareSendToTv, "imShareSendToTv");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initHeaderUpdater, awemeRiskWarning: ");
        sb.append(z);
        IMLog.LIZIZ("UpdaterPriorityManager", StringBuilderCache.release(sb));
        if (!z && CoinShareManagerServiceImpl.LJJIJLIJ().LIZ() && !viewModel.q) {
            interfaceC1140080ffH = new InterfaceC1140080ffH() { // from class: X.0ffE
                @Override // X.InterfaceC1140080ffH
                public final void LIZ(Context context2, SharePanelViewModel viewModel2, ImageView ivAwemeRiskWarning2, DmtTextView imShareSendToTv2, boolean z2) {
                    CoinReplaceTaskData coinReplaceTaskDataLIZJ;
                    C1104980ekf c1104980ekfLJ;
                    String strLJFF;
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(viewModel2, "viewModel");
                    Intrinsics.checkNotNullParameter(ivAwemeRiskWarning2, "ivAwemeRiskWarning");
                    Intrinsics.checkNotNullParameter(imShareSendToTv2, "imShareSendToTv");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("update awemeRiskWarning: ");
                    sb2.append(z2);
                    IMLog.i("ShareCoinHeaderUpdater", StringBuilderCache.release(sb2));
                    imShareSendToTv2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f0610e4));
                    imShareSendToTv2.setTypeface(Typeface.defaultFromStyle(1));
                    ICoinShareManagerService iCoinShareManagerServiceLJJIJLIJ = CoinShareManagerServiceImpl.LJJIJLIJ();
                    if (iCoinShareManagerServiceLJJIJLIJ != null && iCoinShareManagerServiceLJJIJLIJ.LIZ() && (coinReplaceTaskDataLIZJ = iCoinShareManagerServiceLJJIJLIJ.LIZJ()) != null && (c1104980ekfLJ = coinReplaceTaskDataLIZJ.LJ()) != null && (strLJFF = c1104980ekfLJ.LJFF()) != null) {
                        imShareSendToTv2.setText(strLJFF);
                    }
                }
            };
        } else {
            interfaceC1140080ffH = new InterfaceC1140080ffH() { // from class: X.0ffF
                @Override // X.InterfaceC1140080ffH
                public final void LIZ(Context context2, SharePanelViewModel viewModel2, ImageView ivAwemeRiskWarning2, DmtTextView imShareSendToTv2, boolean z2) {
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(viewModel2, "viewModel");
                    Intrinsics.checkNotNullParameter(ivAwemeRiskWarning2, "ivAwemeRiskWarning");
                    Intrinsics.checkNotNullParameter(imShareSendToTv2, "imShareSendToTv");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("update awemeRiskWarning: ");
                    sb2.append(z2);
                    IMLog.i("RiskWarningHeaderUpdater", StringBuilderCache.release(sb2));
                    if (z2) {
                        ivAwemeRiskWarning2.setImageDrawable(context2.getResources().getDrawable(R.drawable.__res_0x7f08300d));
                        ivAwemeRiskWarning2.setVisibility(0);
                        imShareSendToTv2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.TextSecondary));
                        imShareSendToTv2.setTypeface(Typeface.defaultFromStyle(0));
                        return;
                    }
                    ivAwemeRiskWarning2.setVisibility(8);
                    imShareSendToTv2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f0610e4));
                    imShareSendToTv2.setTypeface(Typeface.defaultFromStyle(1));
                }
            };
        }
        interfaceC1140080ffH.LIZ(context, viewModel, ivAwemeRiskWarning, imShareSendToTv, z);
    }
}
