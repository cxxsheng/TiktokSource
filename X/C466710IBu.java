package X;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.applog.AppLog;
import com.bytedance.applog.IDataObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.AppContext;
import com.ss.android.deviceregister.DeviceCategory;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.deviceregister.dtrait.constant.DTraitRiskType;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0IBu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C466710IBu implements InterfaceC21649819hN {
    public static volatile boolean LJI;
    public static volatile String[] LJII;
    public static volatile String LJIIIIZZ;
    public static volatile C0I96 LJIIIZ;
    public static volatile boolean LJIIJ;
    public static volatile String LJIIJJI;
    public volatile AppContext LIZ;
    public volatile int LIZIZ;
    public volatile String LIZJ;
    public volatile String LIZLLL;
    public volatile String LJ;
    public volatile boolean LJFF;

    @Override // X.InterfaceC21649819hN
    public final void LIZ(Context context) {
    }

    @Override // X.InterfaceC21649819hN
    public final void LIZLLL(DeviceCategory deviceCategory) {
    }

    @Override // X.InterfaceC21649819hN
    public final boolean LJ(boolean z) {
        return false;
    }

    @Override // X.InterfaceC21649819hN
    public final void LJII(String str) {
    }

    @Override // X.InterfaceC21649819hN
    public final String LJIIIZ(Context context) {
        return null;
    }

    @Override // X.InterfaceC21649819hN
    public final void LJIIJ(boolean z) {
    }

    @Override // X.InterfaceC21649819hN
    public final void LJIIL() {
    }

    @Override // X.InterfaceC21649819hN
    public final void LJIILIIL(String str) {
    }

    @Override // X.InterfaceC21649819hN
    public final void LJIILL() {
    }

    @Override // X.InterfaceC21649819hN
    public final void LJIILLIIL(Context context, String str) {
    }

    @Override // X.InterfaceC21649819hN
    public final void LJIJI(String str) {
    }

    @Override // X.InterfaceC21649819hN
    public final boolean LJJ() {
        return false;
    }

    @Override // X.InterfaceC21649819hN
    public final void LJJIIJ() {
    }

    @Override // X.InterfaceC21649819hN
    public final void LJJIIZI(JSONObject jSONObject) {
    }

    @Override // X.InterfaceC21649819hN
    public final void LJJIJ() {
    }

    @Override // X.InterfaceC21649819hN
    public final void LJJIJIIJI(C0I94 c0i94) {
    }

    @Override // X.InterfaceC21649819hN
    public final void LJJIJL(boolean z) {
    }

    @Override // X.InterfaceC21649819hN
    public final void LJJIJLIJ(boolean z) {
    }

    @Override // X.InterfaceC21649819hN
    public final void LJJIL() {
    }

    @Override // X.InterfaceC21649819hN
    public final void LJJJ(boolean z, long j, InterfaceC466570IBg interfaceC466570IBg) {
    }

    @Override // X.InterfaceC21649819hN
    public final void LJJJIL(boolean z) {
    }

    @Override // X.InterfaceC21649819hN
    public final void LJJJJ(Context context, JSONObject jSONObject) {
    }

    @Override // X.InterfaceC21649819hN
    public final void LJJJJIZL(Bundle bundle) {
    }

    @Override // X.InterfaceC21649819hN
    public final void LJJJJZ() {
    }

    @Override // X.InterfaceC21649819hN
    public final String getRequestId() {
        return null;
    }

    @Override // X.InterfaceC21649819hN
    public final String getSubChannel() {
        return "";
    }

    @Override // X.InterfaceC21649819hN
    public final void init(Context context, boolean z) {
    }

    @Override // X.InterfaceC21649819hN
    public final void onPause() {
    }

    @Override // X.InterfaceC21649819hN
    public final void onResume() {
    }

    @Override // X.InterfaceC21649819hN
    public final String LJIIIIZZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC21649819hN
    public final String LJJIII() {
        return this.LJ;
    }

    @Override // X.InterfaceC21649819hN
    public final boolean isLocalTest() {
        return this.LJFF;
    }

    @Override // X.InterfaceC21649819hN
    public final String LIZJ() {
        return AppLog.getClientUdid();
    }

    @Override // X.InterfaceC21649819hN
    public final String LJJJJZI() {
        return AppLog.getOpenUdid();
    }

    @Override // X.InterfaceC21649819hN
    public final String getDeviceId() {
        return AppLog.getDid();
    }

    @Override // X.InterfaceC21649819hN
    public final String getInstallId() {
        return AppLog.getIid();
    }

    @Override // X.InterfaceC21649819hN
    public final int getAppId() {
        int i = this.LIZIZ;
        if (i <= 0 && this.LIZ != null) {
            return this.LIZ.getAid();
        }
        return i;
    }

    @Override // X.InterfaceC21649819hN
    public final int getVersionCode() {
        if (this.LIZ != null) {
            return this.LIZ.getVersionCode();
        }
        return 0;
    }

    @Override // X.InterfaceC21649819hN
    public final String getVersionName() {
        String version = (String) AppLog.getHeaderValue(Constants.EXTRA_KEY_APP_VERSION, "", String.class);
        if (TextUtils.isEmpty(version) && this.LIZ != null) {
            version = this.LIZ.getVersion();
        }
        if (!TextUtils.equals(version, this.LIZLLL) && !TextUtils.isEmpty(this.LIZLLL)) {
            return this.LIZLLL;
        }
        return version;
    }

    @Override // X.InterfaceC21649819hN
    public final void LJIIZILJ(boolean z) {
        this.LJFF = z;
    }

    @Override // X.InterfaceC21649819hN
    public final void LJJIFFI(String str) {
        LJIIJJI = str;
    }

    @Override // X.InterfaceC21649819hN
    public final void LJJIIJZLJL(String str) {
        this.LIZLLL = str;
    }

    @Override // X.InterfaceC21649819hN
    public final void LJJJI(C0I96 c0i96) {
        LJIIIZ = c0i96;
    }

    @Override // X.InterfaceC21649819hN
    public final void LJJJJJ(int i) {
        this.LIZIZ = i;
    }

    @Override // X.InterfaceC21649819hN
    public final void LJJJJL(String str) {
        this.LJ = str;
    }

    @Override // X.InterfaceC21649819hN
    public final void setAnonymous(boolean z) {
        LJI = z;
    }

    @Override // X.InterfaceC21649819hN
    public final void setChannel(String str) {
        this.LIZJ = str;
    }

    @Override // X.InterfaceC21649819hN
    public final String LJIJ(Context context) {
        return AppLog.getOpenUdid();
    }

    @Override // X.InterfaceC21649819hN
    public final String LJIL(Context context) {
        return C465980I8z.LIZ(context);
    }

    @Override // X.InterfaceC21649819hN
    public final String LJJIIZ(Context context) {
        return AppLog.getClientUdid();
    }

    @Override // X.InterfaceC21649819hN
    public final Map<String, String> LJJIJIL(Context context) {
        return AppLog.getRequestHeader();
    }

    @Override // X.InterfaceC21649819hN
    public final String LJJIZ(Context context) {
        return AppLog.getDid();
    }

    @Override // X.InterfaceC21649819hN
    public final boolean LJJJJI(Context context) {
        return AppLog.isNewUserMode(context);
    }

    @Override // X.InterfaceC21649819hN
    public final String LJJJJLL(Context context) {
        return AppLog.getIid();
    }

    @Override // X.InterfaceC21649819hN
    public final void LIZIZ(Account account) {
        if (AppLog.hasStarted()) {
            AppLog.setAccount(account);
        }
    }

    @Override // X.InterfaceC21649819hN
    public final void LJI(AppContext appContext) {
        this.LIZ = appContext;
        C0IAF.LIZIZ.LIZIZ = new C466720IBv(appContext);
    }

    @Override // X.InterfaceC21649819hN
    public final void LJJII(final DeviceRegisterManager.OnDeviceConfigUpdateListener onDeviceConfigUpdateListener) {
        if (onDeviceConfigUpdateListener == null) {
            return;
        }
        AppLog.addDataObserver(new IDataObserver() { // from class: X.0IB4
            @Override // com.bytedance.applog.IDataObserver
            public final void onAbVidsChange(String str, String str2) {
            }

            @Override // com.bytedance.applog.IDataObserver
            public final void onRemoteAbConfigGet(boolean z, JSONObject jSONObject) {
            }

            @Override // com.bytedance.applog.IDataObserver
            public final void onRemoteConfigGet(boolean z, JSONObject jSONObject) {
            }

            @Override // com.bytedance.applog.IDataObserver
            public final void onIdLoaded(String str, String str2, String str3) {
                onDeviceConfigUpdateListener.onDidLoadLocally(!TextUtils.isEmpty(str));
            }

            @Override // com.bytedance.applog.IDataObserver
            public final void onRemoteIdGet(boolean z, String str, String str2, String str3, String str4, String str5, String str6) {
                onDeviceConfigUpdateListener.onDeviceRegistrationInfoChanged(str2, str4);
                onDeviceConfigUpdateListener.onRemoteConfigUpdate(!TextUtils.isEmpty(str2), TextUtils.isEmpty(str));
            }
        });
    }

    @Override // X.InterfaceC21649819hN
    public final void LJJI(Context context) {
        try {
            C0IAF.LIZIZ();
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.BdtrackerImpl", "tryWaitDeviceIdInit", "java/lang/InterruptedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.InterfaceC21649819hN
    public final String LJJJJJL(Context context) {
        String string = this.LIZJ;
        if (TextUtils.isEmpty(string) && this.LIZ != null) {
            string = this.LIZ.getTweakedChannel();
        }
        if (TextUtils.isEmpty(string)) {
            try {
                string = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), context.getPackageName(), 128).metaData.getString("UMENG_CHANNEL");
                this.LIZJ = string;
                return string;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.dev4.BdtrackerImpl", "gcha2", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return string;
    }

    @Override // X.InterfaceC21649819hN
    public final void LJIIJJI(Context context, String str) {
        AppLog.setUserAgent(str);
    }

    @Override // X.InterfaceC21649819hN
    public final void LJIJJ(Context context, boolean z) {
        AppLog.setNewUserMode(context, z);
    }

    @Override // X.InterfaceC21649819hN
    public final void LJJJJLI(String[] strArr, String[] strArr2) {
        LJII = strArr;
        LJIIIIZZ = strArr2[0];
    }

    @Override // X.InterfaceC21649819hN
    public final void LJIILJJIL(String str, Object obj) {
        HashMap map = new HashMap();
        map.put(str, obj);
        AppLog.setHeaderInfo(map);
    }

    @Override // X.InterfaceC21649819hN
    public final void LJIJJLI(Context context, Map map) {
        if (map != null) {
            AppLog.getSsidGroup(map);
            String userID = AppLog.getUserID();
            if (userID != null) {
                map.put("user_id", userID);
            }
        }
    }

    @Override // X.InterfaceC21649819hN
    public final Map<String, String> LJJIJIIJIL(String str, DTraitRiskType dTraitRiskType, int i) {
        return new HashMap();
    }

    @Override // X.InterfaceC21649819hN
    public final boolean LJFF(Context context, JSONObject jSONObject, boolean z) {
        JSONObject header = AppLog.getHeader();
        if (header != null) {
            C440250H8a.LJ(jSONObject, header);
            return true;
        }
        return false;
    }
}
