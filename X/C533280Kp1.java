package X;

import android.os.Bundle;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.sticker.channel.download.DownloadCallback;
import com.ss.android.ugc.aweme.sticker.channel.download.FileUrlModel;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kp1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C533280Kp1 {
    public static final C539780KzV LIZ = new C539780KzV(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2268221DjV.LIZIZ()), "tc_effect"), new C539820KzZ());

    public static void LIZ(FileUrlModel fileModel, Bundle bundle, DownloadCallback downloadCallback) {
        Intrinsics.checkNotNullParameter(fileModel, "fileModel");
        LIZ.download(fileModel, bundle, downloadCallback);
    }
}
