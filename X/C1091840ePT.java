package X;

import android.app.Dialog;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.hamlet.impl.share.WorldSharePackage;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivity;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ImChannel;
import com.ss.android.ugc.aweme.share.CommonSharePanel;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ePT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1091840ePT {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(WorldActivity activity, String image, String imExtra, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(imExtra, "imExtra");
        SharePackage.Builder builder = new SharePackage.Builder();
        builder.itemType("pic");
        Bundle bundle = builder.LJIIJ;
        UrlModel urlModel = new UrlModel();
        urlModel.setUri(image);
        bundle.putSerializable("video_cover", urlModel);
        WorldSharePackage worldSharePackage = new WorldSharePackage(builder);
        Bundle extras = worldSharePackage.getExtras();
        extras.putString("enter_from", "hamlet_world");
        extras.putString("im_extra", imExtra);
        final CommonSharePanel.Builder builder2 = new CommonSharePanel.Builder(activity, worldSharePackage, C1087670eIk.LIZ(null, null, -1));
        ShareDependService.LIZ.getClass();
        ImChannel imChannelLJJJI = C1081320e8V.LIZ().LJJJI(worldSharePackage, "hamlet_world", -1, null);
        if (imChannelLJJJI != null) {
            builder2.LIZIZ(imChannelLJJJI);
        }
        builder2.LJ = z;
        builder2.LJFF = true;
        CommonSharePanel commonSharePanel = new CommonSharePanel(builder2) { // from class: X.0ePU
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(builder2);
                Intrinsics.checkNotNullParameter(builder2, "builder");
            }
        };
        AFLambdaS382S0000000_24 cb = AFLambdaS382S0000000_24.get$arr$(88);
        Intrinsics.checkNotNullParameter(cb, "cb");
        SharePanelModel sharePanelModelInvoke = commonSharePanel.LIZIZ.invoke(commonSharePanel.LIZJ);
        sharePanelModelInvoke.l = commonSharePanel.LIZ;
        C1086920eHX c1086920eHX = commonSharePanel.LIZJ;
        Intrinsics.checkNotNullParameter(c1086920eHX, "<set-?>");
        sharePanelModelInvoke.n = c1086920eHX;
        if (commonSharePanel.LJFF) {
            Dialog dialogLJJJ = ShareUtilImpl.LJJJLIIL().LJJJ(commonSharePanel.LJ, R.style.__res_0x7f12083f, sharePanelModelInvoke);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialogLJJJ);
            cb.invoke(dialogLJJJ);
            return;
        }
        commonSharePanel.LIZ(cb);
    }
}
