package X;

import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.initializer.StorageManagerService;
import com.ss.android.ugc.aweme.port.internal.VideoRecordPreferences;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mAb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1390140mAb {
    public static final String LIZ;

    static {
        String absolutePath = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2268221DjV.LIZIZ()), "hdr_filter").getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        LIZ = absolutePath;
        File file = new File(absolutePath);
        if (!file.exists()) {
            file.mkdirs();
        }
        boolean zExists = new File(absolutePath, "content.json").exists();
        C841800WtT c841800WtT = new C841800WtT(0);
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        VideoRecordPreferences videoRecordPreferences = (VideoRecordPreferences) c841800WtT.LIZ(applicationLIZIZ, VideoRecordPreferences.class);
        if (videoRecordPreferences.getHDRFilterModelVersion(-1) == 3 && zExists) {
            return;
        }
        try {
            InputStream inputStreamOpen = C2268221DjV.LIZIZ().getAssets().open("HDR_Filter.zip");
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            C0HQ2.LJ(inputStreamOpen, absolutePath);
            videoRecordPreferences.setHDRFilterModelVersion(3);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.aut6.aut67", "trcopres2", "java/io/IOException", ProfileManager.VERSION);
            StorageManagerService.LIZ().showStorageFullDialog();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
