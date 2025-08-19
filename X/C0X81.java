package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X81, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X81 {
    public static final Keva LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("danmaku_guide_click_counter", 0);
    public final C0X8C LIZ;
    public final C830460WbB LIZIZ;

    public C0X81(C0X8C guideDanmakuBean) {
        Intrinsics.checkNotNullParameter(guideDanmakuBean, "guideDanmakuBean");
        this.LIZ = guideDanmakuBean;
        Keva keva = LIZJ;
        Intrinsics.checkNotNullExpressionValue(keva, "keva");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("guide_click");
        sb.append(guideDanmakuBean.LIZLLL());
        this.LIZIZ = new C830460WbB(guideDanmakuBean.LIZJ().LIZIZ(), keva, StringBuilderCache.release(sb));
    }
}
