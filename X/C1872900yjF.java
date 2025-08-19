package X;

import android.graphics.Canvas;
import android.graphics.Path;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.evil.node.EvilStretchNode;
import com.bytedance.ies.ugc.aweme.evil.view.DrawDecorator;
import com.facebook.yoga.YogaNode;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yjF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1872900yjF {
    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZ(InterfaceC1872570yii interfaceC1872570yii) {
        Object obj = null;
        if (interfaceC1872570yii instanceof View) {
            Object tag = ((View) interfaceC1872570yii).getTag(R.id.dwe);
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
    public static C1874560ylv LIZJ(InterfaceC1872570yii interfaceC1872570yii) {
        Object obj = null;
        if (!(interfaceC1872570yii instanceof View)) {
            return null;
        }
        Object tag = ((View) interfaceC1872570yii).getTag(R.id.oun);
        if (tag instanceof C1874560ylv) {
            obj = tag;
        }
        return (C1874560ylv) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EvilStretchNode LIZLLL(InterfaceC1872570yii interfaceC1872570yii) {
        Object obj = null;
        if (!(interfaceC1872570yii instanceof View)) {
            return null;
        }
        Object tag = ((View) interfaceC1872570yii).getTag(R.id.r_n_res_0x7f0a78b9);
        if (tag instanceof EvilStretchNode) {
            obj = tag;
        }
        return (EvilStretchNode) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LJ(InterfaceC1872570yii interfaceC1872570yii) {
        Object obj = null;
        if (!(interfaceC1872570yii instanceof View)) {
            return null;
        }
        Object tag = ((View) interfaceC1872570yii).getTag(R.id.yld);
        if (tag instanceof String) {
            obj = tag;
        }
        return (String) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AbstractC1870930yg4 LJFF(InterfaceC1872570yii interfaceC1872570yii) {
        Object obj = null;
        if (!(interfaceC1872570yii instanceof View)) {
            return null;
        }
        Object tag = ((View) interfaceC1872570yii).getTag(R.id._4ok_res_0x7f0ac6f3);
        if (tag instanceof AbstractC1870930yg4) {
            obj = tag;
        }
        return (AbstractC1870930yg4) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.ies.ugc.aweme.evil.view.DrawDecorator LIZIZ(X.InterfaceC1872570yii r4) {
        /*
            boolean r0 = r4 instanceof android.view.View
            r3 = 0
            r2 = 2131373693(0x7f0a2e7d, float:1.8367484E38)
            if (r0 == 0) goto L1c
            r0 = r4
            android.view.View r0 = (android.view.View) r0
            java.lang.Object r1 = r0.getTag(r2)
            boolean r0 = r1 instanceof com.bytedance.ies.ugc.aweme.evil.view.DrawDecorator
            if (r0 == 0) goto L14
            r3 = r1
        L14:
            com.bytedance.ies.ugc.aweme.evil.view.DrawDecorator r3 = (com.bytedance.ies.ugc.aweme.evil.view.DrawDecorator) r3
            if (r3 == 0) goto L1c
        L18:
            LJIILJJIL(r4, r2, r3)
            return r3
        L1c:
            com.bytedance.ies.ugc.aweme.evil.view.DrawDecorator r3 = new com.bytedance.ies.ugc.aweme.evil.view.DrawDecorator
            r3.<init>()
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1872900yjF.LIZIZ(X.0yii):com.bytedance.ies.ugc.aweme.evil.view.DrawDecorator");
    }

    public static void LJIIIIZZ(InterfaceC1872570yii interfaceC1872570yii) {
        YogaNode yogaNode;
        AbstractC1870930yg4 viewHolder = interfaceC1872570yii.getViewHolder();
        if (viewHolder != null && (yogaNode = viewHolder.LIZJ) != null && yogaNode.isMeasureDefined() && (!Intrinsics.areEqual(viewHolder.LJFF().LIZJ.get(), Boolean.TRUE))) {
            viewHolder.LIZJ.dirty();
            viewHolder.LJFF().LIZLLL = true;
        }
    }

    public static void LJIIJ(InterfaceC1872570yii interfaceC1872570yii, C1874560ylv c1874560ylv) {
        LJIILJJIL(interfaceC1872570yii, R.id.oun, c1874560ylv);
    }

    public static void LJIIJJI(InterfaceC1872570yii interfaceC1872570yii, EvilStretchNode evilStretchNode) {
        LJIILJJIL(interfaceC1872570yii, R.id.r_n_res_0x7f0a78b9, evilStretchNode);
    }

    public static void LJIIL(InterfaceC1872570yii interfaceC1872570yii, String str) {
        LJIILJJIL(interfaceC1872570yii, R.id.yld, str);
    }

    public static void LJIILIIL(InterfaceC1872570yii interfaceC1872570yii, AbstractC1870930yg4 abstractC1870930yg4) {
        LJIILJJIL(interfaceC1872570yii, R.id._4ok_res_0x7f0ac6f3, abstractC1870930yg4);
    }

    public static void LJIIIZ(InterfaceC1872570yii interfaceC1872570yii, boolean z) {
        LJIILJJIL(interfaceC1872570yii, R.id.dwe, Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIILJJIL(InterfaceC1872570yii interfaceC1872570yii, int i, Object obj) {
        if (interfaceC1872570yii instanceof View) {
            ((View) interfaceC1872570yii).setTag(i, obj);
        }
    }

    public static void LJII(int i, int i2, Function2 funcBody) {
        Intrinsics.checkNotNullParameter(funcBody, "funcBody");
        funcBody.invoke(Integer.valueOf(i), Integer.valueOf(i2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJI(InterfaceC1872570yii interfaceC1872570yii, Canvas canvas, Function1<? super Canvas, Unit> funcBody) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(funcBody, "funcBody");
        if (interfaceC1872570yii instanceof View) {
            if (interfaceC1872570yii.getClipsToBounds()) {
                View view = (View) interfaceC1872570yii;
                canvas.clipRect(view.getScrollX() + 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view) + 0.0f, view.getWidth() + view.getScrollX(), view.getHeight() + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view));
            }
            DrawDecorator drawDecorator = interfaceC1872570yii.getDrawDecorator();
            if (drawDecorator != null) {
                View view2 = (View) interfaceC1872570yii;
                int width = view2.getWidth();
                int height = view2.getHeight();
                C1872920yjH c1872920yjH = drawDecorator.LIZ;
                c1872920yjH.getClass();
                if (c1872920yjH.LIZ()) {
                    canvas.saveLayer(0.0f, 0.0f, width, height, null);
                }
                drawDecorator.LIZIZ.getClass();
            }
            C1874560ylv linearGradientDrawer = interfaceC1872570yii.getLinearGradientDrawer();
            if (linearGradientDrawer != null) {
                View view3 = (View) interfaceC1872570yii;
                int width2 = view3.getWidth();
                int height2 = view3.getHeight();
                linearGradientDrawer.LIZLLL.setShader(linearGradientDrawer.LIZ(width2, height2));
                canvas.drawRect(0.0f, 0.0f, width2, height2, linearGradientDrawer.LIZLLL);
            }
            funcBody.invoke(canvas);
            DrawDecorator drawDecorator2 = interfaceC1872570yii.getDrawDecorator();
            if (drawDecorator2 != null) {
                View view4 = (View) interfaceC1872570yii;
                int width3 = view4.getWidth();
                int height3 = view4.getHeight();
                C1872920yjH c1872920yjH2 = drawDecorator2.LIZ;
                c1872920yjH2.getClass();
                if (c1872920yjH2.LIZ()) {
                    c1872920yjH2.LIZIZ.reset();
                    c1872920yjH2.LIZJ.reset();
                    Path path = c1872920yjH2.LIZIZ;
                    float f = c1872920yjH2.LIZLLL / 2;
                    float f2 = width3;
                    float f3 = height3;
                    path.addRoundRect(f, f, f2 - f, f3 - f, c1872920yjH2.LIZ, Path.Direction.CCW);
                    c1872920yjH2.LIZJ.addRect(-0.5f, -0.5f, f2 + 0.5f, f3 + 0.5f, Path.Direction.CCW);
                    c1872920yjH2.LIZJ.op(c1872920yjH2.LIZIZ, Path.Op.DIFFERENCE);
                    c1872920yjH2.LJ.setXfermode(c1872920yjH2.LJFF);
                    canvas.drawPath(c1872920yjH2.LIZJ, c1872920yjH2.LJ);
                    c1872920yjH2.LJ.setXfermode(null);
                    canvas.restore();
                }
                C1872730yiy c1872730yiy = drawDecorator2.LIZIZ;
                c1872730yiy.getClass();
                DrawDecorator.BorderStyle borderStyle = c1872730yiy.LIZJ;
                if (borderStyle != null && C1872700yiv.LIZ[borderStyle.ordinal()] == 1) {
                    c1872730yiy.LIZIZ.reset();
                    c1872730yiy.LJFF.setStrokeWidth(c1872730yiy.LIZLLL);
                    c1872730yiy.LJFF.setColor(c1872730yiy.LJ);
                    Path path2 = c1872730yiy.LIZIZ;
                    float f4 = c1872730yiy.LIZLLL / 2;
                    float f5 = f4 + 0.0f;
                    path2.addRoundRect(f5, f5, width3 - f4, height3 - f4, c1872730yiy.LIZ, Path.Direction.CCW);
                    canvas.drawPath(c1872730yiy.LIZIZ, c1872730yiy.LJFF);
                }
            }
            if (interfaceC1872570yii.getLinearGradientDrawer() != null) {
                View view5 = (View) interfaceC1872570yii;
                view5.getWidth();
                view5.getHeight();
            }
        }
    }
}
