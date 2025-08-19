package X;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.AppContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12b0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public abstract class AbstractC19826712b0 implements AppContext {
    public boolean LIZ;
    public String LIZIZ;

    @Override // com.ss.android.common.AppContext
    public final String getAbClient() {
        return null;
    }

    @Override // com.ss.android.common.AppContext
    public final String getAbFeature() {
        return null;
    }

    @Override // com.ss.android.common.AppContext
    public final long getAbFlag() {
        return 0L;
    }

    @Override // com.ss.android.common.AppContext
    public final String getAbGroup() {
        return null;
    }

    @Override // com.ss.android.common.AppContext
    public final int getAid() {
        return AppContextManager.INSTANCE.getAppId();
    }

    @Override // com.ss.android.common.AppContext
    public final String getAppName() {
        return AppContextManager.INSTANCE.getAppName();
    }

    @Override // com.ss.android.common.AppContext
    public final String getChannel() {
        return AppContextManager.INSTANCE.getChannel();
    }

    @Override // com.ss.android.common.AppContext
    public final Context getContext() {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    @Override // com.ss.android.common.AppContext
    public final String getFeedbackAppKey() {
        return AppContextManager.INSTANCE.getFeedbackAppKey();
    }

    @Override // com.ss.android.common.AppContext
    public final String getManifestVersion() {
        return AppContextManager.INSTANCE.getBussinessVersionName();
    }

    @Override // com.ss.android.common.AppContext
    public final int getManifestVersionCode() {
        return (int) AppContextManager.INSTANCE.getVersionCode();
    }

    @Override // com.ss.android.common.AppContext
    public final String getStringAppName() {
        return AppContextManager.INSTANCE.getStringAppName();
    }

    @Override // com.ss.android.common.AppContext
    public final String getSubChannel() {
        return AppContextManager.INSTANCE.getSubChannel();
    }

    @Override // com.ss.android.common.AppContext
    public final String getTweakedChannel() {
        return AppContextManager.INSTANCE.getTweakedChannel();
    }

    @Override // com.ss.android.common.AppContext
    public final int getUpdateVersionCode() {
        return (int) AppContextManager.INSTANCE.getUpdateVersionCode();
    }

    @Override // com.ss.android.common.AppContext
    public final String getVersion() {
        return AppContextManager.INSTANCE.getBussinessVersionName();
    }

    @Override // com.ss.android.common.AppContext
    public final int getVersionCode() {
        return (int) AppContextManager.INSTANCE.getBussinessVersionCode();
    }

    @Override // com.ss.android.common.AppContext
    public final String getAbVersion() {
        if (this.LIZ) {
            return getVersion();
        }
        return null;
    }

    @Override // com.ss.android.common.AppContext
    public final String getDeviceId() {
        String str = this.LIZIZ;
        if (str != null) {
            return str;
        }
        try {
            Object systemService = AppContextManager.INSTANCE.getApplicationContext().getSystemService("phone");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
            this.LIZIZ = TelephonyManagerEntry.Companion.getDeviceId((TelephonyManager) systemService, TokenCert.Companion.with("bpea-app_log_getDeviceId"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.sta5.con1.AbsAppContext", "gdevid", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (this.LIZIZ == null) {
            this.LIZIZ = "";
        }
        return this.LIZIZ;
    }
}
