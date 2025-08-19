package X;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareExperimentImpl;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.share.ShareServiceImpl;
import com.ss.android.ugc.aweme.sharefeed.dialog.core.ScrollPresenter;
import com.ss.android.ugc.aweme.sharefeed.mob.AwemeShareMobHelper;
import com.ss.android.ugc.aweme.shareplatform.root.ChannelUiKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.shareplatform.ui.CommonShareDialogPanel;
import com.ss.android.ugc.aweme.shareplatform.ui.ShareDialogPanelWithPad;
import com.ss.android.ugc.aweme.sharer.model.VisualMode;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.bottomoftitle.SharePanelBottomOfTitleViewTag;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e8i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1081450e8i extends AbstractC1081430e8g {
    public static final C1081450e8i LIZ = new C1081450e8i();
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"channels", "actions"});

    @Override // X.AbstractC1081430e8g
    public final List<String> LJI() {
        return LIZIZ;
    }

    /* JADX WARN: Type inference failed for: r0v36, types: [T, kotlin.Unit] */
    @Override // X.AbstractC1081430e8g
    public final SharePanelModel LIZJ(C1086920eHX config) {
        C1081210e8K c1081210e8K;
        List<ShareChannelModel> listLJ;
        VisualMode visualMode;
        Intrinsics.checkNotNullParameter(config, "config");
        final boolean zEnableElderMode = C20647415k5.LIZIZ.enableElderMode();
        C1069100don c1069100don = new C1069100don(0, new QPresenter() { // from class: X.0e8v
            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                SharePanelModel sharePanelModel;
                C1086920eHX c1086920eHXLJIIJ;
                List<ShareChannelModel> list;
                if ((qModel instanceof SharePanelModel) && (sharePanelModel = (SharePanelModel) qModel) != null && (c1086920eHXLJIIJ = sharePanelModel.LJIIJ()) != null) {
                    if (ShareExperimentImpl.LJIILIIL().LJI()) {
                        List<ShareChannelModel> list2 = c1086920eHXLJIIJ.LJIIZILJ.get("channels");
                        if (list2 == null || list2.isEmpty()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x42).setVisibility(8);
                        }
                    } else if (c1086920eHXLJIIJ.LIZJ || (list = c1086920eHXLJIIJ.LJIIZILJ.get("channels")) == null || list.isEmpty()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x42).setVisibility(8);
                    }
                    List<ShareChannelModel> list3 = c1086920eHXLJIIJ.LJIIZILJ.get("actions");
                    if (list3 == null || list3.isEmpty()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x4t).setVisibility(8);
                    }
                }
            }
        }, zEnableElderMode, 3);
        final SharePackage sharePackage = config.LJFF;
        C1081130e8C c1081130e8C = new C1081130e8C(0, new ScrollPresenter(sharePackage) { // from class: X.0e8k
            @Override // com.ss.android.ugc.aweme.sharefeed.dialog.core.ScrollPresenter
            public final void V(RecyclerView recycleView) {
                int iLIZIZ;
                Intrinsics.checkNotNullParameter(recycleView, "recycleView");
                C1081450e8i c1081450e8i = C1081450e8i.LIZ;
                boolean z = zEnableElderMode;
                c1081450e8i.getClass();
                if (z && C20647415k5.LIZIZ.enableElderMode()) {
                    iLIZIZ = C1098904Bk.LIZIZ(97);
                } else {
                    iLIZIZ = C1098904Bk.LIZIZ(87);
                }
                C20647315k4.LIZLLL(recycleView, null, null, Integer.valueOf(iLIZIZ), false);
            }
        }, null, zEnableElderMode, 5);
        final SharePackage sharePackage2 = config.LJFF;
        C1081130e8C c1081130e8C2 = new C1081130e8C(0, new ScrollPresenter(sharePackage2) { // from class: X.0e8j
            @Override // com.ss.android.ugc.aweme.sharefeed.dialog.core.ScrollPresenter
            public final void V(RecyclerView recycleView) {
                int iLIZIZ;
                Intrinsics.checkNotNullParameter(recycleView, "recycleView");
                C1081450e8i c1081450e8i = C1081450e8i.LIZ;
                boolean z = zEnableElderMode;
                c1081450e8i.getClass();
                if (z && C20647415k5.LIZIZ.enableElderMode()) {
                    iLIZIZ = C1098904Bk.LIZIZ(103);
                } else {
                    iLIZIZ = C1098904Bk.LIZIZ(87);
                }
                C20647315k4.LIZLLL(recycleView, null, null, Integer.valueOf(iLIZIZ), false);
            }
        }, null, zEnableElderMode, 5);
        QModel socialView = ShareServiceImpl.LIZIZ().getSocialView(false, zEnableElderMode);
        c1069100don.LJII(R.id.x42, c1081130e8C);
        c1069100don.LJII(R.id.x4t, c1081130e8C2);
        if ((socialView instanceof SharePanelModel) && socialView != null) {
            SharePanelModel model = (SharePanelModel) socialView;
            Intrinsics.checkNotNullParameter(model, "model");
            c1069100don.LJII(R.id.x5f, model);
        }
        if (IMProxy.get().getExperimentService().LJJLIIIJJI()) {
            c1081210e8K = new C1081210e8K(R.layout.__res_0x7f0d33dc, null, zEnableElderMode, 62);
        } else {
            c1081210e8K = new C1081210e8K(0, null, zEnableElderMode, 63);
        }
        c1069100don.LJII(R.id.x5d, c1081210e8K);
        c1069100don.LJII(R.id.x4u, new SharePanelModel(0, new QPresenter() { // from class: X.0dqV
            public C1086920eHX a;

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onUnBind() {
                SharePanelBottomOfTitleViewTag sharePanelBottomOfTitleViewTag;
                C1086920eHX c1086920eHX = this.a;
                if (c1086920eHX != null && (sharePanelBottomOfTitleViewTag = c1086920eHX.LJIILLIIL) != null) {
                    Map<SharePanelBottomOfTitleViewTag, View> map = C1070150dqU.LIZ;
                    if (map.containsKey(sharePanelBottomOfTitleViewTag)) {
                        map.remove(sharePanelBottomOfTitleViewTag);
                    }
                }
                super.onUnBind();
            }

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                SharePanelModel sharePanelModel;
                View view;
                Dialog dialog;
                C1086920eHX c1086920eHXLJIIJ;
                if (qModel == null || !(qModel instanceof SharePanelModel) || (view = (sharePanelModel = (SharePanelModel) qModel).g) == null || (dialog = sharePanelModel.e) == null || (c1086920eHXLJIIJ = sharePanelModel.LJIIJ()) == null) {
                    return;
                }
                this.a = c1086920eHXLJIIJ;
                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x4u);
                if (viewGroup == null) {
                    return;
                }
                C1086920eHX c1086920eHX = this.a;
                Intrinsics.checkNotNull(c1086920eHX);
                SharePanelBottomOfTitleViewTag sharePanelBottomOfTitleViewTag = c1086920eHX.LJIILLIIL;
                C1086920eHX c1086920eHX2 = this.a;
                Intrinsics.checkNotNull(c1086920eHX2);
                View viewLIZ = C1070150dqU.LIZ(sharePanelBottomOfTitleViewTag, c1086920eHX2.LJFF, getQContext().context(), dialog, true);
                if (viewLIZ != null && viewLIZ.getParent() == null) {
                    viewGroup.addView(viewLIZ);
                }
            }
        }, false, 5));
        IExternalExperimentService experimentService = IMProxy.get().getExperimentService();
        Intrinsics.checkNotNullExpressionValue(experimentService, "<get-experimentService>(...)");
        if (experimentService.LJZ() && !experimentService.LJLLI(config.LJIILIIL)) {
            boolean z = config.LIZJ;
            List<ShareChannelModel> arrayList = config.LJIIZILJ.get("channels");
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            listLJ = AbstractC1081430e8g.LJFF("channels", arrayList, z);
        } else {
            boolean z2 = config.LIZJ;
            List<ShareChannelModel> arrayList2 = config.LJIIZILJ.get("channels");
            if (arrayList2 == null) {
                arrayList2 = new ArrayList<>();
            }
            listLJ = AbstractC1081430e8g.LJ(arrayList2, z2);
        }
        boolean z3 = config.LIZJ;
        List<ShareChannelModel> arrayList3 = config.LJIIZILJ.get("actions");
        if (arrayList3 == null) {
            arrayList3 = new ArrayList<>();
        }
        List<ShareChannelModel> listLJ2 = AbstractC1081430e8g.LJ(arrayList3, z3);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        SharePackage sharePackage3 = config.LJFF;
        Intrinsics.checkNotNullParameter(sharePackage3, "<this>");
        if (sharePackage3.getExtras().getBoolean("is_use_dark_mode_force", false) || TiktokSkinHelper.isNightMode()) {
            visualMode = VisualMode.night;
        } else {
            visualMode = VisualMode.light;
        }
        ChannelUiKey channelUiKey = ChannelUiKey.COMMON_HOR_TYPE;
        LJIIIIZZ(listLJ, c1081130e8C, visualMode, channelUiKey.getKey());
        LJIIIIZZ(listLJ2, c1081130e8C2, visualMode, channelUiKey.getKey());
        AwemeShareMobHelper.LIZ("share_3row_panel", listLJ, false, listLJ2, config.LJIILIIL);
        return c1069100don;
    }

    @Override // X.AbstractC1081430e8g
    public final Dialog LIZLLL(Activity activity, Fragment fragment, int i, SharePanelModel model) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(model, "model");
        ShareDialogPanelWithPad shareDialogPanelWithPad = new ShareDialogPanelWithPad(activity, fragment, PadCustomViewServiceImpl.LIZIZ().LJIIIIZZ(i, false));
        CommonShareDialogPanel.init$default(shareDialogPanelWithPad, model, 0, 2, null);
        return shareDialogPanelWithPad;
    }
}
