package X;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dop, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1069120dop extends SharePanelModel {
    @Override // com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel
    public final SharePanelModel LJI(int i, ShareChannelModel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        return this;
    }

    public final SharePanelModel LJIIL(SharePanelModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        super.LJII(R.id.t__res_0x7f0a0389, model);
        return this;
    }

    public final SharePanelModel LJIILIIL(SharePanelModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        super.LJII(R.id.dck, model);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel
    public final SharePanelModel LJII(int i, SharePanelModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        super.LJII(R.id.content, item);
        return this;
    }

    public C1069120dop(int i, int i2) {
        QPresenter presenter;
        if ((i2 & 1) != 0) {
            presenter = new QPresenter() { // from class: X.0dof
                @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
                public final void onBind(QModel qModel) {
                    int size;
                    int size2;
                    int i3;
                    ViewGroup.LayoutParams layoutParams;
                    List<ShareChannelModel> list;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    if ((qModel instanceof SharePanelModel) && qModel != null) {
                        SharePanelModel sharePanelModel = (SharePanelModel) qModel;
                        List<ShareChannelModel> list2 = sharePanelModel.LJIIJ().LJIIZILJ.get("actions");
                        if (list2 != null) {
                            size = list2.size();
                        } else {
                            size = 0;
                        }
                        List<ShareChannelModel> list3 = sharePanelModel.LJIIJ().LJIIZILJ.get("channels");
                        if (list3 != null) {
                            size2 = list3.size();
                        } else {
                            size2 = 0;
                        }
                        int iMax = Math.max(size, size2);
                        if (iMax >= 4) {
                            iMax = 4;
                        } else if (iMax == 0) {
                            iMax = 1;
                        }
                        if (iMax == 4) {
                            i3 = 21;
                        } else {
                            i3 = ((346 - (iMax * 64)) - (iMax * 24)) / 2;
                        }
                        double d = i3;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x2i);
                        int iDp2px = UnitUtils.dp2px(d);
                        int iDp2px2 = UnitUtils.dp2px(24.0d);
                        int iDp2px3 = UnitUtils.dp2px(d);
                        int iDp2px4 = UnitUtils.dp2px(24.0d);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(iDp2px, iDp2px2, iDp2px3, iDp2px4);
                        }
                        double d2 = 2;
                        double d3 = (((346 - (d * d2)) / iMax) - 40) / d2;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.divider);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                            layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
                        } else {
                            layoutParams = null;
                        }
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(UnitUtils.dp2px(d3), 0, UnitUtils.dp2px(d3), 0);
                        List<ShareChannelModel> list4 = sharePanelModel.LJIIJ().LJIIZILJ.get("actions");
                        if (list4 != null && list4.size() != 0 && (list = sharePanelModel.LJIIJ().LJIIZILJ.get("channels")) != null && list.size() != 0 && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.divider)) != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                        }
                    }
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.title);
                    if (textView != null) {
                        Resources resources = getQContext().context().getResources();
                        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel");
                        textView.setText(resources.getText(((SharePanelModel) qModel).LJIIJ().LJ));
                    }
                }
            };
        } else {
            presenter = null;
        }
        i = (i2 & 2) != 0 ? R.layout.__res_0x7f0d3399 : i;
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        super(i, presenter, false, 4);
    }
}
