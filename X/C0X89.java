package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X89, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X89 {
    public static final Keva LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("danmaku_guide_shown_counter", 0);
    public final C0X8C LIZ;
    public final C830460WbB LIZIZ;
    public final String LIZJ;

    public C0X89(C0X8C guideDanmakuBean) {
        Intrinsics.checkNotNullParameter(guideDanmakuBean, "guideDanmakuBean");
        this.LIZ = guideDanmakuBean;
        Keva keva = LIZLLL;
        Intrinsics.checkNotNullExpressionValue(keva, "keva");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("guide_shown_");
        sb.append(guideDanmakuBean.LIZLLL());
        this.LIZIZ = new C830460WbB(guideDanmakuBean.LIZJ().LIZJ(), keva, StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("guide_exit_time_");
        sb2.append(guideDanmakuBean.LIZLLL());
        this.LIZJ = StringBuilderCache.release(sb2);
    }
}
