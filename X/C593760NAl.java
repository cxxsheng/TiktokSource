package X;

import com.bytedance.android.ec.hybrid.card.cache.template.LynxCardCacheLoader;
import com.bytedance.android.shopping.mall.homepage.preload.MallPreloadTaskManager$startPreRenderTemplate$1$4;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NAl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C593760NAl extends AbstractC584350MpC {
    public final C0NAM LIZLLL;
    public final List<C0NAV> LJ;
    public final Runnable LJFF;
    public final Lazy LJI;
    public final String LJII;
    public final LynxCardCacheLoader LJIIIIZZ;
    public final AtomicInteger LJIIIZ;
    public final AtomicInteger LJIIJ;

    @Override // X.C0NAF
    public final Object LIZIZ(Map map) {
        return this.LJII;
    }

    public C593760NAl(C0NAM renderCtx, List cardList, MallPreloadTaskManager$startPreRenderTemplate$1$4 mallPreloadTaskManager$startPreRenderTemplate$1$4) {
        Intrinsics.checkNotNullParameter(renderCtx, "renderCtx");
        Intrinsics.checkNotNullParameter(cardList, "cardList");
        this.LIZLLL = renderCtx;
        this.LJ = cardList;
        this.LJFF = mallPreloadTaskManager$startPreRenderTemplate$1$4;
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(325));
        this.LJII = renderCtx.LJIIJ;
        this.LJIIIIZZ = new LynxCardCacheLoader();
        this.LJIIIZ = new AtomicInteger(0);
        this.LJIIJ = new AtomicInteger(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a1 A[Catch: all -> 0x01e5, TryCatch #0 {all -> 0x01e5, blocks: (B:14:0x0080, B:16:0x008b, B:17:0x0090, B:19:0x0099, B:22:0x00a3, B:24:0x00a9, B:26:0x00b7, B:28:0x00bd, B:29:0x00de, B:21:0x00a1), top: B:40:0x0080 }] */
    /* JADX WARN: Type inference failed for: r11v3, types: [com.bytedance.android.ec.hybrid.card.service.ECLynxAnnieXService$preLoad$2$lifecycle$1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0N1F, X.0NAU] */
    /* JADX WARN: Type inference failed for: r2v24, types: [T, android.net.Uri, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(final X.C593770NAm r35, final int r36, final java.lang.String r37, boolean r38) {
        /*
            Method dump skipped, instructions count: 514
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C593760NAl.LJ(X.0NAm, int, java.lang.String, boolean):void");
    }
}
