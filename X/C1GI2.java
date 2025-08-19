package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.fifa.core.IChannelLinkService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GI2, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GI2 {
    public static void LIZJ(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        ALogger.i("ChannelLinkService", info);
    }

    public static String LIZ(ByteBuffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        try {
            Charset charsetForName = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
            CharsetDecoder charsetDecoderNewDecoder = charsetForName.newDecoder();
            Intrinsics.checkNotNullExpressionValue(charsetDecoderNewDecoder, "newDecoder(...)");
            CharBuffer charBufferDecode = charsetDecoderNewDecoder.decode(buffer);
            buffer.flip();
            return charBufferDecode.toString();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.liv1.cha1.ut.cha19", "bytbuftstr", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("byteBufferToString", "byteBufferToString error!", th);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public static IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel LIZIZ(int i) {
        if (i >= 210) {
            return IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel.LEVEL_5;
        }
        if (i >= 165) {
            return IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel.LEVEL_4;
        }
        if (i >= 120) {
            return IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel.LEVEL_3;
        }
        if (i >= 75) {
            return IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel.LEVEL_2;
        }
        if (i >= 25) {
            return IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel.LEVEL_1;
        }
        return IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel.SILENT;
    }
}
