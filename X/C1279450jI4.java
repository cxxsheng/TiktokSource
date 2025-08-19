package X;

import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.timonbase.TMEnv;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jI4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1279450jI4 {
    public static final C1279450jI4 LIZ = new C1279450jI4();

    public static File LIZ(String str) {
        Application application = TMEnv.LJ;
        if (application == null) {
            Intrinsics.throwNpe();
        }
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(application), "timon_process_killer/process_record");
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0070 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LIZIZ(java.io.File r11, kotlin.jvm.functions.Function2<? super java.nio.channels.FileChannel, ? super java.io.RandomAccessFile, kotlin.Unit> r12) {
        /*
            Method dump skipped, instructions count: 215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1279450jI4.LIZIZ(java.io.File, kotlin.jvm.functions.Function2):void");
    }
}
