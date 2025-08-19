package X;

import android.content.Context;
import android.media.MediaScannerConnection;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0HJF, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0HJF implements MediaScannerConnection.MediaScannerConnectionClient {
    public MediaScannerConnection LIZ;
    public final String LIZIZ;

    public static void LIZ(MediaScannerConnection mediaScannerConnection, String str) {
        if (HeliosOptimize.shouldSkip(104400, mediaScannerConnection)) {
            mediaScannerConnection.scanFile(str, "image/*");
            return;
        }
        Object[] objArr = {str, "image/*"};
        if (HeliosOptimize.shouldSkip(104400, mediaScannerConnection, objArr)) {
            mediaScannerConnection.scanFile(str, "image/*");
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Ljava/lang/String;)V");
        extraInfo.setHashTokenValue(-2122159575);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(104400, "android/media/MediaScannerConnection", "scanFile", mediaScannerConnection, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        mediaScannerConnection.scanFile(str, "image/*");
    }

    @Override // android.media.MediaScannerConnection.MediaScannerConnectionClient
    public final void onMediaScannerConnected() {
        try {
            LIZ(this.LIZ, this.LIZIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.uti.too52", "omedsca3con42", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public C0HJF(Context context, String str) {
        this.LIZIZ = str;
    }

    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
    public final void onScanCompleted(String str, Uri uri) {
        MediaScannerConnection mediaScannerConnection = this.LIZ;
        if (mediaScannerConnection != null) {
            if (mediaScannerConnection.isConnected()) {
                this.LIZ.disconnect();
            }
            this.LIZ = null;
        }
    }
}
