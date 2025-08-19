package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18XX, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18XX implements InterfaceC21341818Xd {
    @Override // X.InterfaceC21341818Xd
    public final void LIZ(InterfaceC21342018Xf downloadInfo, String localPath, C21341918Xe downloadFlags) {
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        Intrinsics.checkNotNullParameter(downloadFlags, "downloadFlags");
    }

    @Override // X.InterfaceC21341818Xd
    public final boolean LIZIZ(InterfaceC21342018Xf downloadInfo, String localPath, C21341918Xe downloadFlags) {
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        Intrinsics.checkNotNullParameter(downloadFlags, "downloadFlags");
        return true;
    }

    @Override // X.InterfaceC21341818Xd
    public final void LIZLLL(InterfaceC21342018Xf downloadInfo, String localPath, C21341918Xe downloadFlags) {
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        Intrinsics.checkNotNullParameter(downloadFlags, "downloadFlags");
    }

    public static void LJFF(long j, String str) {
        Object objCreateFailure;
        if (str.length() == 0) {
            return;
        }
        File file = new File(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("unzip");
        String strRelease = StringBuilderCache.release(sb);
        File file2 = new File(strRelease);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("unzip_temp");
        String strRelease2 = StringBuilderCache.release(sb2);
        File file3 = new File(strRelease2);
        try {
            if (file3.exists()) {
                C1759730vmi.LIZ(file3);
            }
            if (file.exists()) {
                if (!file2.exists() || !file2.isDirectory()) {
                    if (file2.exists()) {
                        C1759730vmi.LIZ(file2);
                    }
                    if (!C1787070wUo.LJFF(str, strRelease2)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    } else if (!file3.renameTo(file2)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                        C1759730vmi.LIZ(file2);
                    } else {
                        C18XQ.LJI().getClass();
                        C18XQ.LIZ(j, strRelease);
                    }
                }
                C1759730vmi.LIZ(file3);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ad.spl.co.pre1.do.CompressFileDownloadObserver", "checkAndUnzip", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            C1759730vmi.LIZ(file2);
            C1759730vmi.LIZ(file3);
        }
    }

    @Override // X.InterfaceC21341818Xd
    public final void LIZJ(InterfaceC21342018Xf downloadInfo, String localPath, C21341918Xe downloadFlags) {
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        Intrinsics.checkNotNullParameter(downloadFlags, "downloadFlags");
        LJFF(downloadFlags.LIZJ, localPath);
    }

    @Override // X.InterfaceC21341818Xd
    public final void LJ(InterfaceC21342018Xf downloadInfo, String localPath, C21341918Xe downloadFlags) {
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        Intrinsics.checkNotNullParameter(downloadFlags, "downloadFlags");
        LJFF(downloadFlags.LIZJ, localPath);
    }
}
