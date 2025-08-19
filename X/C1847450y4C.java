package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ShareScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.ui.IncentiveChatOutSiteShareHelper;
import com.ss.android.ugc.aweme.share.utils.ShareAppJumpUtils;
import com.ss.android.ugc.aweme.share.utils.ShareManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0y4C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1847450y4C implements InterfaceC1845750y1S {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ Context LIZIZ;

    @Override // X.InterfaceC1845750y1S
    public final void onDismiss() {
    }

    @Override // X.InterfaceC1845750y1S
    public final void onShow() {
    }

    public C1847450y4C(String str, Context context) {
        this.LIZ = str;
        this.LIZIZ = context;
    }

    @Override // X.InterfaceC1845750y1S
    public final void LIZ(int i, int i2, boolean z) {
        long j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onConfirm: shareType:");
        sb.append(i);
        sb.append(" dialogType:");
        sb.append(i2);
        IMLog.i("getOnShareCallback", StringBuilderCache.release(sb));
        final InterfaceC1147480frD shareItem = ShareManager.inst().getShareItem(this.LIZ);
        if (!ToolUtils.isInstalledApp(this.LIZIZ, shareItem.getPackageName()) && z) {
            j = 0;
        } else {
            if (i2 == ShareScene.PRIVATE.getValue()) {
                Context context = this.LIZIZ;
                IncentiveChatOutSiteShareHelper.LIZ(context, context.getString(R.string.__res_0x7f11371a));
            } else {
                Context context2 = this.LIZIZ;
                IncentiveChatOutSiteShareHelper.LIZ(context2, context2.getString(R.string.__res_0x7f11371b));
            }
            j = 2000;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "IncentiveChatOutSiteShareHelper$getOnShareCallback$1$onShow$1_onConfirm");
        transmitHandler.postDelayed(new Runnable() { // from class: X.15li
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ShareAppJumpUtils.LIZIZ(shareItem, AppContextManager.INSTANCE.getApplicationContext(), C20657915lm.LIZ());
            }
        }, j);
    }
}
