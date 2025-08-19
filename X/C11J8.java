package X;

import com.bytedance.commerce.base.context.ApplicationUtil;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.opt.doframe.DoFrameBalancer;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ab.MallBoostAB;

/* renamed from: X.11J8, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11J8 implements InterfaceC585290Mqi {
    public static final C11J8 LIZ = new C11J8();

    public static void LIZ() {
        if (!MallBoostAB.LIZ()) {
            return;
        }
        if (((Boolean) MallBoostAB.LJIIIIZZ.getValue()).booleanValue()) {
            DoFrameBalancer.LIZ.LIZLLL("mall_home_enter", new C19522311Ji());
        }
        if (((Boolean) MallBoostAB.LIZJ.getValue()).booleanValue()) {
            C11LT.LIZ(new String[]{"start_jit_block"}, 5000L, null, 4);
        }
    }

    @Override // X.InterfaceC585290Mqi
    public final void onScrollStateChanged(int i) {
        if (!MallBoostAB.LIZ()) {
            return;
        }
        if (i == 0) {
            if (((Boolean) MallBoostAB.LJI.getValue()).booleanValue()) {
                C11LT.LIZ(new String[]{"stop_gc_block"}, 0L, null, 6);
            }
            if (((Boolean) MallBoostAB.LIZLLL.getValue()).booleanValue()) {
                C11LT.LIZ(new String[]{"stop_log_block"}, 0L, null, 6);
            }
            if (((Boolean) MallBoostAB.LIZIZ.getValue()).booleanValue()) {
                C11LT.LIZ(new String[]{"stop_jit_block"}, 0L, null, 6);
            }
            if (((Boolean) MallBoostAB.LJIIIZ.getValue()).booleanValue()) {
                C11LT.LIZ(new String[]{"reset_thread_priority"}, 0L, null, 6);
            }
            if (((Boolean) MallBoostAB.LJIIJ.getValue()).booleanValue()) {
                C11LT.LIZ(new String[]{"reset_play_thread_priority"}, 0L, null, 6);
            }
            if (((Boolean) MallBoostAB.LJIIJJI.getValue()).booleanValue()) {
                C11LT.LIZ(new String[]{"reset_bind_big_core"}, 0L, null, 6);
            }
            if (((Boolean) MallBoostAB.LJFF.getValue()).booleanValue()) {
                C11LT.LIZ(new String[]{"reset_cpu_boost"}, 0L, null, 6);
            }
            if (((Boolean) MallBoostAB.LJ.getValue()).booleanValue()) {
                C11LT.LIZ(new String[]{"reset_gpu_boost"}, 0L, null, 6);
            }
            if (((Boolean) MallBoostAB.LJII.getValue()).booleanValue()) {
                DoFrameBalancer.LJ("mall_home_scrolling");
                return;
            }
            return;
        }
        if (((Boolean) MallBoostAB.LJ.getValue()).booleanValue()) {
            C11LT.LIZ(new String[]{"gpu_boost"}, 0L, null, 6);
        }
        if (((Boolean) MallBoostAB.LJFF.getValue()).booleanValue()) {
            C11LT.LIZ(new String[]{"cpu_boost"}, 0L, null, 6);
        }
        if (((Boolean) MallBoostAB.LJI.getValue()).booleanValue()) {
            C11LT.LIZ(new String[]{"start_gc_block"}, 0L, null, 6);
        }
        if (((Boolean) MallBoostAB.LIZIZ.getValue()).booleanValue()) {
            C11LT.LIZ(new String[]{"start_jit_block"}, 0L, null, 6);
        }
        if (((Boolean) MallBoostAB.LIZLLL.getValue()).booleanValue()) {
            C11LT.LIZ(new String[]{"start_log_block"}, 0L, null, 6);
        }
        if (((Boolean) MallBoostAB.LJIIIZ.getValue()).booleanValue()) {
            C11LT.LIZ(new String[]{"thread_priority"}, 0L, ApplicationUtil.INSTANCE.getApplication(), 2);
        }
        if (((Boolean) MallBoostAB.LJIIJ.getValue()).booleanValue()) {
            C11LT.LIZ(new String[]{"play_thread_priority"}, 0L, null, 6);
        }
        if (((Boolean) MallBoostAB.LJIIJJI.getValue()).booleanValue()) {
            C11LT.LIZ(new String[]{"bind_big_core"}, 0L, null, 6);
        }
        if (!((Boolean) MallBoostAB.LJII.getValue()).booleanValue()) {
            return;
        }
        DoFrameBalancer.LIZ.LIZLLL("mall_home_scrolling", new C19522311Ji());
    }
}
