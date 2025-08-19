package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AYh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2185441AYh {
    public static volatile long LIZIZ;
    public static volatile C2185441AYh LIZJ;
    public final Keva LIZ;

    public C2185441AYh() {
        GsonUtil.LIZ.getClass();
        GsonUtil.LIZJ();
        Context contextLIZJ = C1740710vI2.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("red_packet_");
        sb.append(LIZIZ);
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(contextLIZJ, StringBuilderCache.release(sb), 0), "getRepoFromSp(...)");
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(C1740710vI2.LIZJ(), "red_packet_bydid", 0);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp, "getRepoFromSp(...)");
        this.LIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp;
        LIZIZ = C568800MCl.LIZLLL();
    }

    public final String LIZ(String coverId) {
        Intrinsics.checkNotNullParameter(coverId, "coverId");
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_card_video_addr");
        sb.append(coverId);
        String string = keva.getString(StringBuilderCache.release(sb), "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final void LIZIZ(String coverId, String videoAddr) {
        Intrinsics.checkNotNullParameter(coverId, "coverId");
        Intrinsics.checkNotNullParameter(videoAddr, "videoAddr");
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_card_video_addr");
        sb.append(coverId);
        keva.storeString(StringBuilderCache.release(sb), videoAddr);
    }
}
