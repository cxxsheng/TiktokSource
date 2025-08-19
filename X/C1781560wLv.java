package X;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.webkit.ValueCallback;
import androidx.core.content.FileProvider;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.security.android.polaris.PolarisFile;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.IOException;

/* renamed from: X.0wLv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1781560wLv implements C0J12 {
    public ValueCallback<Uri[]> LIZ;
    public String LIZIZ;
    public boolean LIZJ;
    public final Activity LIZLLL;
    public final String LJ;

    public final Intent LIZ() throws IOException {
        Uri uriFromFile;
        Application application = BdpBaseApp.getApplication();
        String str = this.LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(System.currentTimeMillis());
        sb.append(".jpg");
        File file = new File(str, StringBuilderCache.release(sb));
        if (!file.exists()) {
            try {
                file.getParentFile().mkdirs();
                file.createNewFile();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.app.med.bdp125", "ccamint2", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("BdpFileChooseHandlerImp", e);
            }
        }
        if (Build.VERSION.SDK_INT >= 24) {
            uriFromFile = FileProvider.getUriForFile(application, ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getFileProvider(), file);
        } else {
            uriFromFile = Uri.fromFile(file);
        }
        this.LIZIZ = file.getAbsolutePath();
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("output", uriFromFile);
        return intent;
    }

    public static Intent LIZJ(String str) {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("*");
        intent.setType(StringBuilderCache.release(sb));
        return intent;
    }

    public final Intent LIZIZ(Intent... intentArr) {
        Intent intent = new Intent("android.intent.action.CHOOSER");
        intent.putExtra("android.intent.extra.INITIAL_INTENTS", intentArr);
        intent.putExtra("android.intent.extra.TITLE", UIUtils.getString(this.LIZLLL, R.string.__res_0x7f110c8e));
        return intent;
    }

    public C1781560wLv(Activity activity) {
        this.LIZLLL = activity;
        Application application = BdpBaseApp.getApplication();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(application));
        sb.append(File.separator);
        sb.append("tmpimages");
        this.LJ = StringBuilderCache.release(sb);
    }

    public final void LJ(Uri uri) {
        ValueCallback<Uri[]> valueCallback = this.LIZ;
        if (valueCallback != null) {
            if (uri != null) {
                String scheme = uri.getScheme();
                if ("file".equalsIgnoreCase(scheme) && uri.getPath() != null) {
                    String absolutePath = new File(uri.getPath()).getAbsolutePath();
                    if (PolarisFile.LJ(this.LIZLLL.getApplicationContext(), absolutePath)) {
                        if (PolarisFile.LIZJ(absolutePath, this.LJ) != null) {
                            this.LIZ.onReceiveValue(new Uri[]{uri});
                        }
                    } else {
                        this.LIZ.onReceiveValue(new Uri[0]);
                    }
                }
                if (MiPushMessage.KEY_CONTENT.equalsIgnoreCase(scheme)) {
                    this.LIZ.onReceiveValue(new Uri[]{uri});
                }
            } else {
                valueCallback.onReceiveValue(new Uri[0]);
            }
        }
        this.LIZ = null;
        this.LIZJ = false;
    }

    public final void LIZLLL(int i, Intent intent) {
        Uri uriFromFile = null;
        if (i == 0 && this.LIZJ) {
            this.LIZJ = false;
            LJ(null);
            return;
        }
        if ((intent == null || i != -1 || (uriFromFile = intent.getData()) == null) && i == -1) {
            File file = new File(this.LIZIZ);
            if (file.exists()) {
                uriFromFile = Uri.fromFile(file);
                this.LIZLLL.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", uriFromFile));
            }
        }
        LJ(uriFromFile);
    }
}
