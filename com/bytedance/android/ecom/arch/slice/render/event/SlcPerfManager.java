package com.bytedance.android.ecom.arch.slice.render.event;

import X.C1896240zKt;
import X.C1896280zKx;
import android.os.SystemClock;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig;
import com.bytedance.android.ecom.arch.slice.render.context.SlcHook;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.event.SlcEventHelper;
import com.bytedance.android.ecom.arch.slice.render.event.SlcPerfManager;
import com.bytedance.android.ecom.arch.slice.render.event.performance.SlcCreateViewEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes32.dex */
public final class SlcPerfManager {
    public boolean LIZLLL;
    public final SlcTemplateContext LJFF;
    public SlcCreateViewEvent LIZ = new SlcCreateViewEvent();
    public C1896240zKt LIZIZ = new C1896240zKt();
    public C1896280zKx LIZJ = new C1896280zKx();
    public final SlcPerfManager$createLayoutListener$1 LJ = new SlcPerfManager$createLayoutListener$1(this);

    public final void LIZIZ() {
        C1896240zKt c1896240zKt = new C1896240zKt();
        this.LIZIZ = c1896240zKt;
        c1896240zKt.LIZ = SystemClock.elapsedRealtime();
        this.LIZIZ.LIZJ = this.LJFF.getRenderContext().getInFirstScreen();
        this.LIZIZ.LJ = this.LJFF.getRenderContext().isPreRender();
    }

    public SlcPerfManager(SlcTemplateContext slcTemplateContext) {
        this.LJFF = slcTemplateContext;
    }

    public final void LIZ(boolean z) {
        this.LIZIZ.LIZIZ = SystemClock.elapsedRealtime();
        final C1896240zKt c1896240zKt = this.LIZIZ;
        final SlcRenderContext renderContext = this.LJFF.getRenderContext();
        c1896240zKt.LJIILIIL = z;
        c1896240zKt.LIZLLL = !this.LJFF.inMainThread;
        if (this.LIZIZ.LJ) {
            return;
        }
        SliceRender.INSTANCE.getLogExecutor().execute(new Runnable() { // from class: X.0zKm
            public CallbackRunnable _d_p;
            public final /* synthetic */ String b = "slice_bind_data";

            @Override // java.lang.Runnable
            public final void run() {
                C1896240zKt c1896240zKt2 = c1896240zKt;
                SlcPerfManager slcPerfManager = this;
                SlcTemplateContext slcTemplateContext = slcPerfManager.LJFF;
                boolean hitViewCache = slcPerfManager.LIZ.getHitViewCache();
                Pair[] pairArr = new Pair[12];
                int i = 0;
                pairArr[0] = TuplesKt.to("expr_time", Long.valueOf(c1896240zKt2.LJFF));
                pairArr[1] = TuplesKt.to("bind_time", Long.valueOf(c1896240zKt2.LJII));
                pairArr[2] = TuplesKt.to("diff_time", Long.valueOf(c1896240zKt2.LJIIIIZZ));
                pairArr[3] = TuplesKt.to("text_bind_time", Long.valueOf(c1896240zKt2.LJIIL));
                pairArr[4] = TuplesKt.to("init_elements_time", Long.valueOf(c1896240zKt2.LJIIIZ));
                pairArr[5] = TuplesKt.to("create_view_count", Integer.valueOf(c1896240zKt2.LJIIJ));
                pairArr[6] = TuplesKt.to("create_view_cache_count", Integer.valueOf(c1896240zKt2.LJIIJJI));
                if (slcTemplateContext.getBindCount$slice_render_release() == 1) {
                    i = 1;
                }
                pairArr[7] = TuplesKt.to("is_first_time", Integer.valueOf(i));
                pairArr[8] = TuplesKt.to("first_screen", Integer.valueOf(c1896240zKt2.LIZJ ? 1 : 0));
                pairArr[9] = TuplesKt.to("is_background", Integer.valueOf(c1896240zKt2.LIZLLL ? 1 : 0));
                pairArr[10] = TuplesKt.to("is_pre_render", Integer.valueOf(c1896240zKt2.LJ ? 1 : 0));
                pairArr[11] = TuplesKt.to("hit_view_cache", Integer.valueOf(hitViewCache ? 1 : 0));
                HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
                if (C359450DwK.LIZ.booleanValue()) {
                    mapHashMapOf.put("add_view_time", Long.valueOf(c1896240zKt2.LJI));
                }
                SlcEventHelper slcEventHelper = SlcEventHelper.INSTANCE;
                Long lValueOf = Long.valueOf(c1896240zKt2.LIZIZ - c1896240zKt2.LIZ);
                Boolean boolValueOf = Boolean.valueOf(c1896240zKt2.LJIILIIL);
                slcEventHelper.getClass();
                SlcEventHelper.LIZ(slcTemplateContext, mapHashMapOf, lValueOf, boolValueOf);
                ISliceRenderConfig config = SliceRender.INSTANCE.getConfig();
                if (config != null) {
                    config.logEvent(this.b, mapHashMapOf);
                }
                SlcHook hook = renderContext.getHook();
                if (hook != null) {
                    hook.LIZ(this.b, mapHashMapOf);
                }
            }
        });
    }
}
