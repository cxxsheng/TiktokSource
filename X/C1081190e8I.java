package X;

import android.app.Activity;
import android.app.Dialog;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService;
import com.ss.android.ugc.aweme.longervideo.service.LongerVideoProxyService;
import com.ss.android.ugc.aweme.sharefeed.dialog.landscape.LandscapeShareDialogPanel;
import com.ss.android.ugc.aweme.sharefeed.mob.AwemeShareMobHelper;
import com.ss.android.ugc.aweme.shareplatform.root.ChannelUiKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.sharer.model.VisualMode;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e8I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1081190e8I extends AbstractC1081430e8g {
    public static final C1081190e8I LIZ = new C1081190e8I();
    public static final List<String> LIZIZ;
    public static final VisualMode LIZJ;

    @Override // X.AbstractC1081430e8g
    public final List<String> LJI() {
        return LIZIZ;
    }

    static {
        LongerVideoProxyService.landscapeService().LJIIL();
        LIZIZ = CollectionsKt__CollectionsJVMKt.listOf("channels");
        LIZJ = VisualMode.night;
    }

    /* JADX WARN: Type inference failed for: r1v11, types: [T, kotlin.Unit] */
    @Override // X.AbstractC1081430e8g
    public final SharePanelModel LIZJ(C1086920eHX config) {
        List<ShareChannelModel> arrayList;
        Intrinsics.checkNotNullParameter(config, "config");
        C1069120dop c1069120dop = new C1069120dop(0, 3);
        C1066920dlH c1066920dlH = new C1066920dlH();
        c1069120dop.LJIILIIL(c1066920dlH);
        config.LJFF.getExtras().putString("schema_type", String.valueOf(config.LJIILIIL));
        config.LJFF.getExtras().putString("panel_name", "share_3row_panel");
        config.LJFF.getExtras().putBoolean("is_land", true);
        IExternalExperimentService experimentService = IMProxy.get().getExperimentService();
        Intrinsics.checkNotNullExpressionValue(experimentService, "<get-experimentService>(...)");
        if (IMProxy.get().getExperimentService().LJZ() && !experimentService.LJLLI(config.LJIILIIL)) {
            boolean z = config.LIZJ;
            List<ShareChannelModel> arrayList2 = config.LJIIZILJ.get("channels");
            if (arrayList2 == null) {
                arrayList2 = new ArrayList<>();
            }
            arrayList = AbstractC1081430e8g.LJFF("channels", arrayList2, z);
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
        LJIIIIZZ(arrayList, c1066920dlH, LIZJ, ChannelUiKey.LANDSCAPE_UI_TYPE.getKey());
        LongerVideoProxyService.landscapeService().LJIIL();
        AwemeShareMobHelper.LIZ("share_3row_panel", arrayList, true, arrayList3, config.LJIILIIL);
        return c1069120dop;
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
