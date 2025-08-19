package X;

import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.wallet.ui.WalletActivity;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0jtP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1302600jtP implements InterfaceC1302610jtQ {
    public final /* synthetic */ WalletActivity LIZ;

    public C1302600jtP(WalletActivity walletActivity) {
        this.LIZ = walletActivity;
    }

    public final void LIZ(final String str) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "WalletActivity$1_onResult_handler");
        transmitHandler.post(new Runnable() { // from class: X.0jtO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadFragment: lynxWalletPageUrl: ");
                sb.append(str);
                ALog.i("WalletActivity", StringBuilderCache.release(sb));
                WalletActivity walletActivity = this.b.LIZ;
                String str2 = str;
                walletActivity.getClass();
                C793650Uy0 c793650Uy0 = new C793650Uy0();
                c793650Uy0.LJFF("wallet_url", str2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("wallet_rd_container_created", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.wallet.ui.WalletActivity", "com.ss.android.ugc.aweme.wallet.ui.WalletActivity", "reportWalletContainer", "(Ljava/lang/String;)V", "0");
                if (!TextUtils.isEmpty(str)) {
                    if (((Boolean) LiveOuterService.LLLLLLIL().getLive().getLiveSettingValue("wallet_home_use_wallet_activity", Boolean.TRUE)).booleanValue()) {
                        WalletActivity walletActivity2 = this.b.LIZ;
                        String str3 = str;
                        walletActivity2.getClass();
                        ILiveService liveService = TTLiveService.getLiveService();
                        if (liveService != null) {
                            Fragment liveLynxFragment = liveService.getLiveLynxFragment(walletActivity2, str3);
                            if (liveLynxFragment != null) {
                                LiveHostOuterService.LJ().LJJJJIZL(liveLynxFragment);
                                FragmentTransaction fragmentTransactionBeginTransaction = walletActivity2.getSupportFragmentManager().beginTransaction();
                                fragmentTransactionBeginTransaction.replace(R.id.jio, liveLynxFragment);
                                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                                return;
                            }
                            SmartRouter.buildRoute(walletActivity2, str3).open();
                            walletActivity2.finish();
                            return;
                        }
                        SmartRouter.buildRoute(walletActivity2, str3).open();
                        walletActivity2.finish();
                        return;
                    }
                    WalletActivity walletActivity3 = this.b.LIZ;
                    String str4 = str;
                    walletActivity3.getClass();
                    SmartRouter.buildRoute(walletActivity3, str4).open();
                    walletActivity3.finish();
                    return;
                }
                ALog.e("WalletActivity", "failed to read lynxWalletPageUrl, finish");
                this.b.LIZ.finish();
            }
        });
    }
}
