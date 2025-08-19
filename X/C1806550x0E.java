package X;

import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.se.share.ShareRequester;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.network.BdpRequestHelper;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.option.share.ShareInfoModel;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AFLambdaS448S0000000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0x0E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1806550x0E {
    public final InterfaceC1806660x0P LIZ;
    public final C1807180x1F LIZIZ;

    public C1806550x0E(C1806630x0M c1806630x0M, C1807180x1F c1807180x1F, C1807100x17 c1807100x17) {
        this.LIZ = c1806630x0M;
        this.LIZIZ = c1807180x1F;
        c1807180x1F.LIZLLL = c1807100x17;
    }

    public final void LIZ(BdpAppContext bdpAppContext, ShareInfoModel shareInfoModel, String str) {
        String str2;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("ShareInfoConverter", "convertShareInfo shareInfoModel:", shareInfoModel, "sharePosition:", str);
        }
        if (TextUtils.equals(shareInfoModel.innerChannel, UGCMonitor.TYPE_VIDEO) && shareInfoModel.isExtraContainVideoPath()) {
            str2 = UGCMonitor.TYPE_SHORT_VIDEO;
        } else {
            str2 = shareInfoModel.innerChannel;
        }
        ShareInfoModel.ShareExtraInfoModel extra = shareInfoModel.getExtra();
        InnerEventHelper.mpPublishClick(bdpAppContext, str, str2, extra.getAliasId(), extra.getCutTemplateId(), extra.hasDefaultBgm(), extra.getAnchorType());
        if (!TextUtils.isEmpty(shareInfoModel.imageUrl) && !AbstractC1806690x0S.LJIIJJI(shareInfoModel)) {
            ShareRequester shareRequester = new ShareRequester(bdpAppContext);
            String imgUrl = shareInfoModel.imageUrl;
            Intrinsics.checkNotNullParameter(imgUrl, "imgUrl");
            shareInfoModel.imageUrl = (String) shareRequester.LJIILLIIL(0, imgUrl, false).map(AFLambdaS448S0000000_35.get$arr$(2)).getOrNull(5L, TimeUnit.SECONDS);
        }
        NetResult<ShareInfoModel> orNull = new ShareRequester(bdpAppContext).LJIILL(shareInfoModel, ImSdkSlowDbOpCostLimitSettings.DEFAULT).getOrNull(ImSdkSlowDbOpCostLimitSettings.DEFAULT, TimeUnit.MILLISECONDS);
        if (orNull == null) {
            BdpLogger.e("ShareInfoConverter", "get shareInfo return null");
            this.LIZIZ.LIZ("fail", "get shareInfo return null");
            ((C1806630x0M) this.LIZ).LIZ.LIZLLL("get shareInfo return null");
            return;
        }
        ShareInfoModel shareInfoModel2 = orNull.data;
        if (shareInfoModel2 == null) {
            ErrorInfo errorInfo = orNull.errInfo;
            String strBuildNativeErrorMsg = errorInfo.msg;
            if (errorInfo.errCode == DefLocalErrorCode.netError.code) {
                strBuildNativeErrorMsg = errorInfo.netMsg;
            }
            Throwable th = errorInfo.tr;
            if (th != null) {
                BdpRequestHelper bdpRequestHelper = BdpRequestHelper.INSTANCE;
                int iBuildNativeErrorCode = bdpRequestHelper.buildNativeErrorCode(th);
                if (iBuildNativeErrorCode == -1) {
                    strBuildNativeErrorMsg = "net error";
                } else {
                    strBuildNativeErrorMsg = bdpRequestHelper.buildNativeErrorMsg(iBuildNativeErrorCode);
                }
            }
            this.LIZIZ.LIZ("fail", strBuildNativeErrorMsg);
            ((C1806630x0M) this.LIZ).LIZ.LJFF(errorInfo);
            BdpLogger.e("ShareInfoConverter", "get shareInfo fail, server error");
            return;
        }
        shareInfoModel2.from = shareInfoModel.from;
        final ShareInfoModel shareInfoModel3 = shareInfoModel2;
        C1807180x1F c1807180x1F = this.LIZIZ;
        c1807180x1F.getClass();
        BdpThreadUtil.runOnUIThread(new RunnableC1807220x1J(c1807180x1F));
        final C1806630x0M c1806630x0M = (C1806630x0M) this.LIZ;
        c1806630x0M.LIZ.LIZJ = true;
        BdpPool.postMain(new Runnable() { // from class: X.0x0J
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                LJII(shareInfoModel3, false);
            }
        });
    }
}
