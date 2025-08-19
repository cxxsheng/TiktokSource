package X;

import Y.ACallableS414S0100000_27;
import android.content.Context;
import android.os.Message;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.setting.ShareSettingApi;
import com.ss.android.ugc.aweme.setting.ShareSettingSp;
import com.ss.android.ugc.aweme.setting.ShareSettingWrong;
import com.ss.android.ugc.aweme.setting.model.ShareSettings;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.0jhH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1295080jhH implements WeakHandler.IHandler {
    public static C1295080jhH d;
    public final ShareSettingApi a;
    public final WeakHandler b;
    public ShareSettings c;

    public static C1295080jhH LIZJ() {
        if (d == null) {
            synchronized (C1295080jhH.class) {
                if (d == null) {
                    d = new C1295080jhH();
                }
            }
        }
        return d;
    }

    public C1295080jhH() {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "ShareSettingManager_<init>_mHandler");
        this.b = weakHandler;
        this.a = (ShareSettingApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(ShareSettingApi.class);
        Task.callInBackground(new ACallableS414S0100000_27(this, 28));
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        LIZIZ(message.obj);
    }

    public static String LIZ(Context context) {
        InputStream inputStreamOpen = null;
        try {
            inputStreamOpen = context.getAssets().open("shareDefaultSetting.json");
            byte[] bArr = new byte[inputStreamOpen.available()];
            inputStreamOpen.read(bArr);
            String str = new String(bArr, "UTF-8");
            try {
                inputStreamOpen.close();
                return str;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.sha25", "gconfass", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return str;
            }
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sha.sha25", "gconfass", "java/lang/Throwable", ProfileManager.VERSION);
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                        return "";
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sha.sha25", "gconfass", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        return "";
                    }
                }
                return "";
            } catch (Throwable th2) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                        throw th2;
                    } catch (IOException e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sha.sha25", "gconfass", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                        throw th2;
                    }
                }
                throw th2;
            }
        }
    }

    public final void LIZIZ(Object obj) {
        if (obj instanceof Exception) {
            Throwable th = (Throwable) obj;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            Task.callInBackground(new ACallableS414S0100000_27(this, 28));
            ShareSettingWrong.log(th.getMessage());
            return;
        }
        if (obj instanceof ShareSettings) {
            final ShareSettings shareSettings = (ShareSettings) obj;
            if (shareSettings == null) {
                ShareSettingWrong.log("null");
                return;
            }
            if (CollectionUtils.isEmpty(shareSettings.LJJLIIJ())) {
                ShareSettingWrong.log("size0");
            }
            Worker.postWorker(new Runnable() { // from class: X.0jhI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ShareSettingSp.putString(GsonProtectorUtils.toJson(new Gson(), shareSettings));
                    C1295080jhH c1295080jhH = this.b;
                    c1295080jhH.getClass();
                    Task.callInBackground(new ACallableS414S0100000_27(c1295080jhH, 28));
                }
            });
        }
    }
}
