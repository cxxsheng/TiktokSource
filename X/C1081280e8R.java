package X;

import android.app.Activity;
import android.app.Dialog;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.LandscapePanelPresenter;
import com.ss.android.ugc.aweme.share.ShareServiceImpl;
import com.ss.android.ugc.aweme.sharefeed.dialog.core.ScrollPresenter;
import com.ss.android.ugc.aweme.sharefeed.dialog.landscape.LandscapeShareDialogPanel;
import com.ss.android.ugc.aweme.sharefeed.mob.AwemeShareMobHelper;
import com.ss.android.ugc.aweme.shareplatform.root.ChannelUiKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.sharer.model.VisualMode;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e8R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1081280e8R extends AbstractC1081430e8g {
    public static final C1081280e8R LIZ = new C1081280e8R();
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"channels", "actions"});
    public static final VisualMode LIZJ = VisualMode.night;

    @Override // X.AbstractC1081430e8g
    public final List<String> LJI() {
        return LIZIZ;
    }

    /* JADX WARN: Type inference failed for: r1v15, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.0e8S, com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel] */
    @Override // X.AbstractC1081430e8g
    public final SharePanelModel LIZJ(C1086920eHX config) {
        boolean z;
        List<ShareChannelModel> arrayList;
        Intrinsics.checkNotNullParameter(config, "config");
        ?? r6 = new SharePanelModel() { // from class: X.0e8S
            @Override // com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel
            public final SharePanelModel LJI(int i, ShareChannelModel channel) {
                Intrinsics.checkNotNullParameter(channel, "channel");
                return this;
            }

            {
                new LandscapePanelPresenter();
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

            public final SharePanelModel LJIILJJIL(SharePanelModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
                super.LJII(R.id.x45, model);
                return this;
            }

            public final SharePanelModel LJIILL(SharePanelModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
                super.LJII(R.id.x5c, model);
                return this;
            }

            @Override // com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel
            public final SharePanelModel LJII(int i, SharePanelModel item) {
                Intrinsics.checkNotNullParameter(item, "item");
                super.LJII(R.id.content, item);
                return this;
            }
        };
        boolean z2 = config.LJFF.getExtras().getBoolean("has_back_button", false);
        config.LJFF.getExtras().putString("schema_type", String.valueOf(config.LJIILIIL));
        String string = config.LJFF.getExtras().getString("panel_name");
        if (string != null && string.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            config.LJFF.getExtras().putString("panel_name", "share_2row_panel");
        }
        config.LJFF.getExtras().putBoolean("is_land", true);
        r6.LJIILL(new C1081220e8L(z2, 2));
        C1067900dmr c1067900dmr = new C1067900dmr(10, 0, 10, 20);
        final SharePackage sharePackage = config.LJFF;
        C1081130e8C c1081130e8C = new C1081130e8C(0, new ScrollPresenter(sharePackage) { // from class: X.0e8U
        }, c1067900dmr, false, 9);
        C1067900dmr c1067900dmr2 = new C1067900dmr(10, 0, 10, 20);
        final SharePackage sharePackage2 = config.LJFF;
        C1081130e8C c1081130e8C2 = new C1081130e8C(0, new ScrollPresenter(sharePackage2) { // from class: X.0e8T
        }, c1067900dmr2, false, 9);
        QModel socialView = ShareServiceImpl.LIZIZ().getSocialView(true, false);
        Intrinsics.checkNotNull(socialView, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel");
        r6.LJIILIIL(c1081130e8C);
        r6.LJIIL(c1081130e8C2);
        r6.LJIILJJIL((SharePanelModel) socialView);
        IExternalExperimentService experimentService = IMProxy.get().getExperimentService();
        Intrinsics.checkNotNullExpressionValue(experimentService, "<get-experimentService>(...)");
        if (experimentService.LJZ() && !experimentService.LJLLI(config.LJIILIIL)) {
            boolean z3 = config.LIZJ;
            List<ShareChannelModel> arrayList2 = config.LJIIZILJ.get("channels");
            if (arrayList2 == null) {
                arrayList2 = new ArrayList<>();
            }
            arrayList = AbstractC1081430e8g.LJFF("channels", arrayList2, z3);
        } else {
            arrayList = config.LJIIZILJ.get("channels");
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
        }
        List<ShareChannelModel> arrayList3 = config.LJIIZILJ.get("actions");
        if (arrayList3 == null) {
            arrayList3 = new ArrayList<>();
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        VisualMode visualMode = LIZJ;
        ChannelUiKey channelUiKey = ChannelUiKey.LANDSCAPE_UI_TYPE_V2;
        LJIIIIZZ(arrayList, c1081130e8C, visualMode, channelUiKey.getKey());
        LJIIIIZZ(arrayList3, c1081130e8C2, visualMode, channelUiKey.getKey());
        AwemeShareMobHelper.LIZ("share_2row_panel", arrayList, true, arrayList3, config.LJIILIIL);
        return r6;
    }

    @Override // X.AbstractC1081430e8g
    public final Dialog LIZLLL(Activity activity, Fragment fragment, int i, SharePanelModel model) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(model, "model");
        LandscapeShareDialogPanel landscapeShareDialogPanel = new LandscapeShareDialogPanel(activity, fragment, i);
        landscapeShareDialogPanel.init(model);
        return landscapeShareDialogPanel;
    }
}
