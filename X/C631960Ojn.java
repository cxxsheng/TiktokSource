package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ojn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C631960Ojn {
    public static final String LIZ(String pinCacheDir) {
        Intrinsics.checkNotNullParameter(pinCacheDir, "pinCacheDir");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(pinCacheDir);
        sb.append(File.separator);
        sb.append(System.currentTimeMillis());
        sb.append("-pin.json");
        return StringBuilderCache.release(sb);
    }

    public static final void LIZIZ(String str, ByteBuffer byteBuffer) {
        if (str != null && byteBuffer != null) {
            FileChannel fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = null;
            try {
                try {
                    fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(new FileOutputStream(str));
                    fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.write(byteBuffer);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.sti17", "wrbytbuffi", "java/lang/Exception", ProfileManager.VERSION);
                    if (fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel == null) {
                        return;
                    }
                }
                fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.close();
            } catch (Throwable th) {
                if (fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel != null) {
                    fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.close();
                }
                throw th;
            }
        }
    }
}
