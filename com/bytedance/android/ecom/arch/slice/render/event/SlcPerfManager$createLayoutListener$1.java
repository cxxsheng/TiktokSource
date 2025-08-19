package com.bytedance.android.ecom.arch.slice.render.event;

import X.C1896280zKx;
import X.InterfaceC1895800zKB;
import X.RunnableC1896260zKv;
import android.os.SystemClock;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* loaded from: classes32.dex */
public final class SlcPerfManager$createLayoutListener$1 implements InterfaceC1895800zKB {
    public final /* synthetic */ SlcPerfManager LIZ;

    @Override // X.InterfaceC1895800zKB
    public final void onStart() {
        SlcPerfManager slcPerfManager = this.LIZ;
        if (slcPerfManager.LIZLLL) {
            return;
        }
        slcPerfManager.LIZJ = new C1896280zKx();
        this.LIZ.LIZJ.LIZ = SystemClock.elapsedRealtime();
        SlcPerfManager slcPerfManager2 = this.LIZ;
        slcPerfManager2.LIZJ.LJI = slcPerfManager2.LJFF.getRenderContext().getInFirstScreen();
        SlcPerfManager slcPerfManager3 = this.LIZ;
        slcPerfManager3.LIZJ.LJII = slcPerfManager3.LJFF.getRenderContext().isPreRender();
        this.LIZ.LJFF.setMeasureCount$slice_render_release(0);
        this.LIZ.LJFF.setMeasureOptCount$slice_render_release(0);
    }

    public SlcPerfManager$createLayoutListener$1(SlcPerfManager slcPerfManager) {
        this.LIZ = slcPerfManager;
    }

    @Override // X.InterfaceC1895800zKB
    public final void LIZ(final boolean z) {
        SlcPerfManager slcPerfManager = this.LIZ;
        if (slcPerfManager.LIZLLL) {
            if (z) {
                slcPerfManager.LIZLLL = false;
                return;
            }
            return;
        }
        slcPerfManager.LIZJ.LIZIZ = SystemClock.elapsedRealtime();
        SlcPerfManager slcPerfManager2 = this.LIZ;
        final C1896280zKx c1896280zKx = slcPerfManager2.LIZJ;
        c1896280zKx.LIZLLL = slcPerfManager2.LJFF.getRenderContext().getEnableMeasureTwiceOpt();
        c1896280zKx.LJ = this.LIZ.LJFF.getMeasureCount$slice_render_release();
        c1896280zKx.LJFF = this.LIZ.LJFF.getMeasureOptCount$slice_render_release();
        if (c1896280zKx.LJII) {
            return;
        }
        SlcPerfManager slcPerfManager3 = this.LIZ;
        Function0<Map<String, ? extends Object>> function0 = new Function0<Map<String, ? extends Object>>() { // from class: com.bytedance.android.ecom.arch.slice.render.event.SlcPerfManager$createLayoutListener$1$onEnd$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke() {
                C1896280zKx c1896280zKx2 = c1896280zKx;
                c1896280zKx2.LIZJ = z;
                SlcTemplateContext slcTemplateContext = this.this$0.LIZ.LJFF;
                HashMap map = new HashMap();
                map.put("is_layout", Integer.valueOf(c1896280zKx2.LIZJ ? 1 : 0));
                map.put("twice_measure_opt", Integer.valueOf(c1896280zKx2.LIZLLL ? 1 : 0));
                map.put("first_screen", Integer.valueOf(c1896280zKx2.LJI ? 1 : 0));
                map.put("is_pre_render", Integer.valueOf(c1896280zKx2.LJII ? 1 : 0));
                map.put("measure_count", Integer.valueOf(c1896280zKx2.LJ));
                map.put("measure_opt_count", Integer.valueOf(c1896280zKx2.LJFF));
                SlcEventHelper slcEventHelper = SlcEventHelper.INSTANCE;
                Long lValueOf = Long.valueOf(c1896280zKx2.LIZIZ - c1896280zKx2.LIZ);
                slcEventHelper.getClass();
                SlcEventHelper.LIZ(slcTemplateContext, map, lValueOf, null);
                return map;
            }
        };
        SliceRender.INSTANCE.getLogExecutor().execute(new RunnableC1896260zKv(slcPerfManager3.LJFF.getRenderContext(), function0, "slice_layout"));
    }
}
