package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.fund.redpacket.share.RedPacketSharePackage;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.action.QrCodeSharePlatformAction;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePanelConfig;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15md, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20663215md {
    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static void LIZ(C0KK5 param) {
        Intrinsics.checkNotNullParameter(param, "param");
        Activity activityLIZIZ = AhaUtil.Companion.activity().LIZIZ();
        if (activityLIZIZ == null) {
            return;
        }
        try {
            SharePackage.Builder builder = new SharePackage.Builder();
            builder.itemType("red_packet");
            builder.getClass();
            builder.LIZJ = "分享";
            builder.LIZLLL = "分享";
            builder.LIZIZ = param.LIZ;
            RedPacketSharePackage redPacketSharePackage = new RedPacketSharePackage(builder, param);
            SharePanelConfig.Builder builder2 = new SharePanelConfig.Builder();
            ShareProxyService.shareService().injectUniversalConfig(builder2, activityLIZIZ, true);
            builder2.addSheetAction(new QrCodeSharePlatformAction(56, redPacketSharePackage, null, 0 == true ? 1 : 0, 12));
            builder2.sharePackage(redPacketSharePackage);
            builder2.listener(new C1094410eTc() { // from class: X.0kyW
                @Override // X.C1094410eTc, X.InterfaceC1093660eSP
                public final void LIZJ(InterfaceC1094210eTI channel, boolean z, SharePackage sharePackage, Context context) {
                    Intrinsics.checkNotNullParameter(channel, "channel");
                    Intrinsics.checkNotNullParameter(context, "context");
                }

                @Override // X.C1094410eTc, X.InterfaceC1093650eSO
                public final void LIZLLL(SheetAction action, SharePackage sharePackage, Context context) {
                    Intrinsics.checkNotNullParameter(action, "action");
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    Intrinsics.checkNotNullParameter(context, "context");
                }
            });
            builder2.setSchemeType(56);
            SheetAction sheetAction = (SheetAction) CollectionsKt___CollectionsKt.getOrNull(builder2.build().getActions(), 0);
            if (sheetAction != null) {
                sheetAction.execute(activityLIZIZ, redPacketSharePackage);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.sha.red34", "osh", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
