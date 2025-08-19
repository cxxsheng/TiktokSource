package X;

import android.graphics.Canvas;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.locallife.tempo2.node.StretchNode;
import com.bytedance.locallife.tempo2.view.DrawDecorator;
import com.bytedance.locallife.tempo2.view.holder.NodeViewHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yjI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1872930yjI {
    /* JADX WARN: Multi-variable type inference failed */
    public static int LIZ(InterfaceC1871030ygE interfaceC1871030ygE) {
        if (interfaceC1871030ygE instanceof View) {
            if (interfaceC1871030ygE instanceof InterfaceC1871460ygv) {
                return ((View) interfaceC1871030ygE).getBaseline();
            }
            return (((View) interfaceC1871030ygE).getMeasuredHeight() * 6) / 7;
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZIZ(InterfaceC1871030ygE interfaceC1871030ygE) {
        Object obj = null;
        if (interfaceC1871030ygE instanceof View) {
            Object tag = ((View) interfaceC1871030ygE).getTag(R.id.dwe);
            if (tag instanceof Boolean) {
                obj = tag;
            }
            Boolean bool = (Boolean) obj;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static StretchNode LJ(InterfaceC1871030ygE interfaceC1871030ygE) {
        Object obj = null;
        if (!(interfaceC1871030ygE instanceof View)) {
            return null;
        }
        Object tag = ((View) interfaceC1871030ygE).getTag(R.id.r_n_res_0x7f0a78b9);
        if (tag instanceof StretchNode) {
            obj = tag;
        }
        return (StretchNode) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static InterfaceC1872950yjK LJFF(InterfaceC1871030ygE interfaceC1871030ygE) {
        Object obj = null;
        if (!(interfaceC1871030ygE instanceof View)) {
            return null;
        }
        Object tag = ((View) interfaceC1871030ygE).getTag(R.id.xz_);
        if (tag instanceof InterfaceC1872950yjK) {
            obj = tag;
        }
        return (InterfaceC1872950yjK) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LJI(InterfaceC1871030ygE interfaceC1871030ygE) {
        Object obj = null;
        if (!(interfaceC1871030ygE instanceof View)) {
            return null;
        }
        Object tag = ((View) interfaceC1871030ygE).getTag(R.id.yld);
        if (tag instanceof String) {
            obj = tag;
        }
        return (String) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static NodeViewHolder LJII(InterfaceC1871030ygE interfaceC1871030ygE) {
        Object obj = null;
        if (!(interfaceC1871030ygE instanceof View)) {
            return null;
        }
        Object tag = ((View) interfaceC1871030ygE).getTag(R.id._4ok_res_0x7f0ac6f3);
        if (tag instanceof NodeViewHolder) {
            obj = tag;
        }
        return (NodeViewHolder) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.locallife.tempo2.view.DrawDecorator LIZJ(X.InterfaceC1871030ygE r4) {
        /*
            boolean r0 = r4 instanceof android.view.View
            r3 = 0
            r2 = 2131373693(0x7f0a2e7d, float:1.8367484E38)
            if (r0 == 0) goto L18
            r0 = r4
            android.view.View r0 = (android.view.View) r0
            java.lang.Object r1 = r0.getTag(r2)
            boolean r0 = r1 instanceof com.bytedance.locallife.tempo2.view.DrawDecorator
            if (r0 == 0) goto L14
            r3 = r1
        L14:
            com.bytedance.locallife.tempo2.view.DrawDecorator r3 = (com.bytedance.locallife.tempo2.view.DrawDecorator) r3
            if (r3 != 0) goto L1d
        L18:
            com.bytedance.locallife.tempo2.view.DrawDecorator r3 = new com.bytedance.locallife.tempo2.view.DrawDecorator
            r3.<init>()
        L1d:
            LJIIZILJ(r4, r2, r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1872930yjI.LIZJ(X.0ygE):com.bytedance.locallife.tempo2.view.DrawDecorator");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZLLL(X.InterfaceC1871030ygE r3) {
        /*
            monitor-enter(r3)
            boolean r0 = r3 instanceof android.view.View     // Catch: java.lang.Throwable -> L21
            r2 = 0
            if (r0 == 0) goto L1e
            r1 = r3
            android.view.View r1 = (android.view.View) r1     // Catch: java.lang.Throwable -> L21
            r0 = 2131412738(0x7f0ac702, float:1.8446677E38)
            java.lang.Object r1 = r1.getTag(r0)     // Catch: java.lang.Throwable -> L21
            boolean r0 = r1 instanceof java.lang.Boolean     // Catch: java.lang.Throwable -> L21
            if (r0 == 0) goto L15
            r2 = r1
        L15:
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: java.lang.Throwable -> L21
            if (r2 == 0) goto L1e
            boolean r0 = r2.booleanValue()     // Catch: java.lang.Throwable -> L21
            goto L1f
        L1e:
            r0 = 0
        L1f:
            monitor-exit(r3)
            return r0
        L21:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1872930yjI.LIZLLL(X.0ygE):boolean");
    }

    public static void LJIILIIL(InterfaceC1871030ygE interfaceC1871030ygE, StretchNode stretchNode) {
        LJIIZILJ(interfaceC1871030ygE, R.id.r_n_res_0x7f0a78b9, stretchNode);
    }

    public static void LJIILJJIL(InterfaceC1871030ygE interfaceC1871030ygE, InterfaceC1872950yjK interfaceC1872950yjK) {
        LJIIZILJ(interfaceC1871030ygE, R.id.xz_, interfaceC1872950yjK);
    }

    public static void LJIILL(InterfaceC1871030ygE interfaceC1871030ygE, String str) {
        LJIIZILJ(interfaceC1871030ygE, R.id.yld, str);
    }

    public static void LJIILLIIL(InterfaceC1871030ygE interfaceC1871030ygE, NodeViewHolder nodeViewHolder) {
        LJIIZILJ(interfaceC1871030ygE, R.id._4ok_res_0x7f0ac6f3, nodeViewHolder);
    }

    public static void LJIIJ(InterfaceC1871030ygE interfaceC1871030ygE, boolean z) {
        NodeViewHolder viewHolder = interfaceC1871030ygE.getViewHolder();
        if (viewHolder != null) {
            viewHolder.LJIILLIIL(z);
        }
    }

    public static void LJIIJJI(InterfaceC1871030ygE interfaceC1871030ygE, boolean z) {
        LJIIZILJ(interfaceC1871030ygE, R.id.dwe, Boolean.valueOf(z));
    }

    public static void LJIIL(InterfaceC1871030ygE interfaceC1871030ygE, boolean z) {
        synchronized (interfaceC1871030ygE) {
            LJIIZILJ(interfaceC1871030ygE, R.id._4oz_res_0x7f0ac702, Boolean.valueOf(z));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIIZILJ(InterfaceC1871030ygE interfaceC1871030ygE, int i, Object obj) {
        if (interfaceC1871030ygE instanceof View) {
            ((View) interfaceC1871030ygE).setTag(i, obj);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIIIIZZ(InterfaceC1871030ygE interfaceC1871030ygE, Canvas canvas, Function1<? super Canvas, Unit> funcBody) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(funcBody, "funcBody");
        try {
            if (interfaceC1871030ygE instanceof View) {
                if (interfaceC1871030ygE.getClipsToBounds()) {
                    canvas.clipRect(((View) interfaceC1871030ygE).getScrollX() + 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY((View) interfaceC1871030ygE) + 0.0f, ((View) interfaceC1871030ygE).getWidth() + ((View) interfaceC1871030ygE).getScrollX(), ((View) interfaceC1871030ygE).getHeight() + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY((View) interfaceC1871030ygE));
                }
                DrawDecorator drawDecorator = interfaceC1871030ygE.getDrawDecorator();
                if (drawDecorator != null) {
                    drawDecorator.LIZ.LIZ(((View) interfaceC1871030ygE).getWidth(), ((View) interfaceC1871030ygE).getHeight(), canvas);
                    drawDecorator.LIZIZ.getClass();
                }
                InterfaceC1872950yjK shaderIDrawer = interfaceC1871030ygE.getShaderIDrawer();
                if (shaderIDrawer != null) {
                    shaderIDrawer.LIZ(((View) interfaceC1871030ygE).getWidth(), ((View) interfaceC1871030ygE).getHeight(), canvas);
                }
                funcBody.invoke(canvas);
                DrawDecorator drawDecorator2 = interfaceC1871030ygE.getDrawDecorator();
                if (drawDecorator2 != null) {
                    int width = ((View) interfaceC1871030ygE).getWidth();
                    int height = ((View) interfaceC1871030ygE).getHeight();
                    drawDecorator2.LIZ.LIZIZ(width, height, canvas);
                    drawDecorator2.LIZIZ.LIZIZ(width, height, canvas);
                }
                InterfaceC1872950yjK shaderIDrawer2 = interfaceC1871030ygE.getShaderIDrawer();
                if (shaderIDrawer2 != null) {
                    shaderIDrawer2.LIZIZ(((View) interfaceC1871030ygE).getWidth(), ((View) interfaceC1871030ygE).getHeight(), canvas);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.v.ITempoView$DefaultImpls", "hookDraw", "java/lang/Throwable", ProfileManager.VERSION);
            if (!interfaceC1871030ygE.getEnableInterceptRequestLayoutFlag()) {
                C1870220yev.LIZJ();
                Ensure.ensureNotReachHere(th);
                return;
            }
            throw th;
        }
    }

    public static void LJIIIZ(InterfaceC1871030ygE interfaceC1871030ygE, int i, int i2, Function2<? super Integer, ? super Integer, Unit> funcBody) {
        Intrinsics.checkNotNullParameter(funcBody, "funcBody");
        try {
            funcBody.invoke(Integer.valueOf(i), Integer.valueOf(i2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.v.ITempoView$DefaultImpls", "hookOnMeasure", "java/lang/Throwable", ProfileManager.VERSION);
            if (!interfaceC1871030ygE.getEnableInterceptRequestLayoutFlag()) {
                C1870220yev.LIZJ();
                Ensure.ensureNotReachHere(th);
                return;
            }
            throw th;
        }
    }
}
