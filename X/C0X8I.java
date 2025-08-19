package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X8I, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X8I {
    public static final Keva LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("danmaku_guide_frequency_counter", 0);
    public final C0X8C LIZ;
    public final String LIZIZ;
    public volatile List<Long> LIZJ;

    public final List<Long> LIZ() {
        byte[] bytes = LIZLLL.getBytes(this.LIZIZ, new byte[0]);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bytes);
        ArrayList arrayList = new ArrayList();
        while (byteBufferWrap.hasRemaining()) {
            if (byteBufferWrap.remaining() >= 8) {
                arrayList.add(Long.valueOf(byteBufferWrap.getLong()));
            } else {
                byteBufferWrap.position(byteBufferWrap.limit());
                EnsureManager.ensureNotReachHere();
            }
        }
        return arrayList;
    }

    public C0X8I(C0X8C guideDanmakuBean) {
        Intrinsics.checkNotNullParameter(guideDanmakuBean, "guideDanmakuBean");
        this.LIZ = guideDanmakuBean;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_guides_shown_");
        sb.append(guideDanmakuBean.LIZLLL());
        this.LIZIZ = StringBuilderCache.release(sb);
    }
}
