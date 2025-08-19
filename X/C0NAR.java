package X;

import com.bytedance.android.ec.hybrid.card.cache.template.LynxCardCacheLoader;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.monitor.ECHybridMonitorUtil;
import com.bytedance.android.shopping.mall.homepage.preload.MallPreloadTaskManager$startPreRenderTemplate$1$5;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0NAR, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NAR extends AbstractC584350MpC {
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

    public C0NAR(C0NAM renderCtx, List cardList, MallPreloadTaskManager$startPreRenderTemplate$1$5 mallPreloadTaskManager$startPreRenderTemplate$1$5) {
        Intrinsics.checkNotNullParameter(renderCtx, "renderCtx");
        Intrinsics.checkNotNullParameter(cardList, "cardList");
        this.LIZLLL = renderCtx;
        this.LJ = cardList;
        this.LJFF = mallPreloadTaskManager$startPreRenderTemplate$1$5;
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(324));
        this.LJII = renderCtx.LJIIJ;
        this.LJIIIIZZ = new LynxCardCacheLoader();
        this.LJIIIZ = new AtomicInteger(0);
        this.LJIIJ = new AtomicInteger(0);
    }

    public final void LJ(final C593770NAm c593770NAm, final int i, final String str) {
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBE c0nbe = C0NBE.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadInner start, timestamp = ");
        sb.append(System.currentTimeMillis());
        sb.append(", itemType = ");
        sb.append(i);
        sb.append(", itemID = ");
        sb.append(str);
        sb.append(", schema = ");
        sb.append(c593770NAm.LIZ);
        ECMallLogUtil.LIZLLL(c0nbe, StringBuilderCache.release(sb));
        this.LJIIIZ.incrementAndGet();
        this.LJIIIIZZ.LIZ(c593770NAm, new C0NBF(this) { // from class: X.0NAS
            public final /* synthetic */ C0NAR LIZLLL;

            @Override // X.C0NBF
            public final void LIZ(C593850NAu c593850NAu) throws JSONException {
                Object obj;
                Runnable runnable;
                Runnable runnable2;
                Lazy lazy2 = ECMallLogUtil.LIZ;
                C0NBE c0nbe2 = C0NBE.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("start save cache, timestamp = ");
                sb2.append(System.currentTimeMillis());
                sb2.append(", itemType = ");
                sb2.append(i);
                sb2.append(", itemID = ");
                sb2.append(str);
                sb2.append(", schema = ");
                sb2.append(c593770NAm.LIZ);
                ECMallLogUtil.LIZLLL(c0nbe2, StringBuilderCache.release(sb2));
                if (c593850NAu != null && c593850NAu.LJIIIIZZ) {
                    C0NAR c0nar = this.LIZLLL;
                    int i2 = i;
                    String str2 = str;
                    String str3 = c0nar.LJII;
                    if (str3 != null) {
                        C0N18 c0n18 = C0N18.LIZ;
                        String str4 = c0nar.LIZLLL.LIZIZ;
                        c0n18.getClass();
                        C0N18.LIZLLL(str3, str4, i2, str2, c593850NAu);
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("save cache success, timestamp = ");
                    sb3.append(System.currentTimeMillis());
                    sb3.append(", itemType = ");
                    sb3.append(i);
                    sb3.append(", itemID = ");
                    sb3.append(str);
                    sb3.append(", schema = ");
                    sb3.append(c593770NAm.LIZ);
                    ECMallLogUtil.LIZLLL(c0nbe2, StringBuilderCache.release(sb3));
                    ECHybridMonitorUtil eCHybridMonitorUtil = ECHybridMonitorUtil.INSTANCE;
                    String strValueOf = String.valueOf(i);
                    eCHybridMonitorUtil.getClass();
                    ECHybridMonitorUtil.LIZJ("create", "success", false, strValueOf, false);
                    if (this.LIZLLL.LJIIIZ.get() == this.LIZLLL.LJIIJ.incrementAndGet() && (runnable2 = this.LIZLLL.LJFF) != null) {
                        runnable2.run();
                        return;
                    }
                    return;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("save cache failed, timestamp = ");
                sb4.append(System.currentTimeMillis());
                sb4.append(", itemType = ");
                sb4.append(i);
                sb4.append(", itemID = ");
                sb4.append(str);
                sb4.append(", schema = ");
                if (c593850NAu == null || (obj = c593850NAu.LIZIZ) == null) {
                    obj = c593770NAm.LIZ;
                }
                sb4.append(obj);
                ECMallLogUtil.LIZLLL(c0nbe2, StringBuilderCache.release(sb4));
                ECHybridMonitorUtil eCHybridMonitorUtil2 = ECHybridMonitorUtil.INSTANCE;
                String strValueOf2 = String.valueOf(i);
                eCHybridMonitorUtil2.getClass();
                ECHybridMonitorUtil.LIZJ("create", "failed", false, strValueOf2, false);
                if (this.LIZLLL.LJIIIZ.get() != this.LIZLLL.LJIIJ.incrementAndGet() || (runnable = this.LIZLLL.LJFF) == null) {
                    return;
                }
                runnable.run();
            }

            {
                this.LIZLLL = this;
            }
        });
    }
}
