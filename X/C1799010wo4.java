package X;

import O.O;
import android.app.Application;
import android.net.Uri;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.byted.mgl.merge.service.api.privacy.IMglPrivacyService;
import com.byted.mgl.merge.service.api.privacy.device.IPrivacyDeviceInfo;
import com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.excitingvideo.INetworkListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: X.0wo4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1799010wo4 implements INetworkListener {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;

    public final void LIZ() {
        TelephonyManager telephonyManager;
        Application application = BdpBaseApp.getApplication();
        if (application != null && (telephonyManager = (TelephonyManager) application.getSystemService("phone")) != null) {
            IPrivacyDeviceInfo deviceInfoDelegate = ((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getDeviceInfoDelegate();
            PrivacyTokenUtil privacyTokenUtil = PrivacyTokenUtil.INSTANCE;
            String networkOperatorName = deviceInfoDelegate.getNetworkOperatorName(telephonyManager, privacyTokenUtil.getDevInfoToken("de.net.sdk"));
            if (!TextUtils.isEmpty(networkOperatorName)) {
                this.LIZ = Uri.encode(networkOperatorName);
            }
            String networkOperator = ((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getDeviceInfoDelegate().getNetworkOperator(telephonyManager, privacyTokenUtil.getDevInfoToken("de.net.sdk"));
            if (!TextUtils.isEmpty(networkOperator)) {
                this.LIZIZ = Uri.encode(networkOperator);
            }
        }
    }

    public final void LIZIZ() {
        JSONObject jSONObjectLJ = C485620IuL.LJ();
        if (jSONObjectLJ != null) {
            try {
                Iterator<String> itKeys = jSONObjectLJ.keys();
                StringBuilder sb = new StringBuilder();
                if (itKeys != null) {
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        String strOptString = jSONObjectLJ.optString(next);
                        sb.append("&");
                        sb.append(next);
                        sb.append("=");
                        sb.append(strOptString);
                    }
                }
                this.LIZJ = sb.toString();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.min1.ad.sup.adn5", "incomp", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("AdNetworkListener", e);
            }
        }
        BdpLogger.d("AdNetworkListener", jSONObjectLJ);
    }

    public final String LIZJ(String str) {
        synchronized (this) {
            String str2 = this.LIZJ;
            if (str2 == null || !str2.contains("iid")) {
                LIZIZ();
            }
        }
        if (TextUtils.isEmpty(this.LIZ)) {
            LIZ();
        }
        String str3 = this.LIZ;
        if (TextUtils.isEmpty(this.LIZIZ)) {
            LIZ();
        }
        return BdpNetworkManager.with(BdpBaseApp.getApplication()).get(null, O.C(str, "&carrier=", str3, "&mcc_mnc=", this.LIZIZ, this.LIZJ), BdpFromSource.merge).stringBody();
    }

    @Override // com.ss.android.excitingvideo.INetworkListener
    public final void requestGet(final String str, final INetworkListener.NetworkCallback networkCallback) {
        BdpThreadUtil.runOnWorkThread(new Runnable() { // from class: X.0wo5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    final String strLIZJ = this.c.LIZJ(str);
                    C1799010wo4 c1799010wo4 = this.c;
                    final INetworkListener.NetworkCallback networkCallback2 = networkCallback;
                    c1799010wo4.getClass();
                    BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0wo6
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (!TextUtils.isEmpty(strLIZJ)) {
                                networkCallback2.onSuccess(strLIZJ);
                            } else {
                                networkCallback2.onFail(1, "response is empty");
                            }
                        }
                    });
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.min1.ad.sup.AdNetworkListener$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    C1799010wo4 c1799010wo42 = this.c;
                    final INetworkListener.NetworkCallback networkCallback3 = networkCallback;
                    c1799010wo42.getClass();
                    BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0wo7
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            networkCallback3.onFail(2, "http request is error");
                        }
                    });
                }
            }
        });
    }
}
