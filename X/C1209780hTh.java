package X;

import Y.ATListenerS632S0100000_26;
import android.content.Context;
import android.text.Layout;
import android.text.Spannable;
import android.text.style.BackgroundColorSpan;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;

/* renamed from: X.0hTh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1209780hTh {
    public Context LIZ;
    public final C1208530hRg LIZIZ;
    public TextView LIZJ;
    public Spannable LIZLLL;
    public int LJ;
    public C1209790hTi LJFF;
    public C1209790hTi LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public InterfaceC1209840hTn LJIIJ;
    public ViewTreeObserverOnScrollChangedListenerC1209810hTk LJIIJJI;
    public InterfaceC1209750hTe LJIIL;
    public C1209760hTf LJIILIIL;
    public BackgroundColorSpan LJIILJJIL;
    public final C1209830hTm LJIIIZ = new C1209830hTm();
    public final boolean LJIILL = C1211300hW9.LIZIZ();
    public final C1208640hRr LJIILLIIL = new OnBreakPointChangeListener() { // from class: X.0hRr
        @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
        public final void onChange(BreakPointUpdate breakPointUpdate) {
            this.a.LIZ();
        }
    };

    public final void LIZ() {
        this.LJII = false;
        Spannable spannable = this.LIZLLL;
        if (spannable != null) {
            spannable.removeSpan(this.LJIILJJIL);
        }
        C1209830hTm c1209830hTm = this.LJIIIZ;
        c1209830hTm.LIZJ = null;
        c1209830hTm.LIZ = -1;
        c1209830hTm.LIZIZ = -1;
        this.LIZJ.invalidate();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(this.LJFF.a);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(this.LJI.a);
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        C1208640hRr c1208640hRr = this.LJIILLIIL;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJI(c1208640hRr);
    }

    public final void LIZLLL() {
        int lineBottom;
        int lineBottom2;
        int lineTop;
        int lineBottom3;
        int primaryHorizontal;
        if (!this.LJII) {
            return;
        }
        int primaryHorizontal2 = -1;
        if (this.LJIIJ != null) {
            C1209830hTm c1209830hTm = this.LJIIIZ;
            if (c1209830hTm.LIZ != -1 && c1209830hTm.LIZIZ != -1) {
                Spannable spannable = this.LIZLLL;
                C1209830hTm c1209830hTm2 = this.LJIIIZ;
                spannable.subSequence(c1209830hTm2.LIZ, c1209830hTm2.LIZIZ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.LIZJ, new int[2]);
                Layout layout = this.LIZJ.getLayout();
                if (layout == null) {
                    lineBottom = -1;
                } else {
                    lineBottom = layout.getLineBottom(layout.getLineForOffset(this.LJIIIZ.LIZ));
                }
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.LIZJ, iArr);
                Layout layout2 = this.LIZJ.getLayout();
                if (layout2 == null) {
                    lineBottom2 = -1;
                } else {
                    lineBottom2 = layout2.getLineBottom(layout2.getLineForOffset(this.LJIIIZ.LIZIZ)) + iArr[1];
                }
                Layout layout3 = this.LIZJ.getLayout();
                if (layout3 == null) {
                    lineTop = -1;
                } else {
                    lineTop = layout3.getLineTop(layout3.getLineForOffset(this.LJIIIZ.LIZ));
                }
                Layout layout4 = this.LIZJ.getLayout();
                if (layout4 == null) {
                    lineBottom3 = -1;
                } else {
                    lineBottom3 = layout4.getLineBottom(layout4.getLineForOffset(this.LJIIIZ.LIZIZ));
                }
                int i = this.LJIIIZ.LIZ;
                Layout layout5 = this.LIZJ.getLayout();
                if (layout5 == null) {
                    primaryHorizontal = -1;
                } else {
                    primaryHorizontal = (int) layout5.getPrimaryHorizontal(i);
                }
                int i2 = this.LJIIIZ.LIZIZ;
                Layout layout6 = this.LIZJ.getLayout();
                if (layout6 != null) {
                    primaryHorizontal2 = (int) layout6.getPrimaryHorizontal(i2);
                }
                int i3 = this.LJIIIZ.LIZ;
                C1206380hOD c1206380hOD = new C1206380hOD(lineBottom, lineBottom2, primaryHorizontal, primaryHorizontal2);
                C1206380hOD c1206380hOD2 = new C1206380hOD(lineTop, lineBottom3, primaryHorizontal, primaryHorizontal2);
                InterfaceC1209840hTn interfaceC1209840hTn = this.LJIIJ;
                Math.min(this.LJFF.p, this.LJI.p);
                Math.max(this.LJFF.p, this.LJI.p);
                interfaceC1209840hTn.LIZ(c1206380hOD, c1206380hOD2);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.0hTk] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0hRr] */
    public C1209780hTh(C1208530hRg c1208530hRg) {
        this.LIZIZ = c1208530hRg;
        TextView textView = c1208530hRg.LIZ;
        this.LIZJ = textView;
        this.LIZ = textView.getContext();
        this.LJFF = new C1209790hTi(this, true);
        this.LJI = new C1209790hTi(this, false);
        this.LJFF.a.setTouchInterceptor(new ATListenerS632S0100000_26(this, 17));
        this.LJI.a.setTouchInterceptor(new ATListenerS632S0100000_26(this, 18));
        this.LJI.a.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.0hTj
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                C1209780hTh c1209780hTh = this.a;
                c1209780hTh.LJII = false;
                Spannable spannable = c1209780hTh.LIZLLL;
                if (spannable != null) {
                    spannable.removeSpan(c1209780hTh.LJIILJJIL);
                }
                C1209830hTm c1209830hTm = c1209780hTh.LJIIIZ;
                c1209830hTm.LIZJ = null;
                c1209830hTm.LIZ = -1;
                c1209830hTm.LIZIZ = -1;
                c1209780hTh.LIZJ.invalidate();
                InterfaceC1209840hTn interfaceC1209840hTn = this.a.LJIIJ;
                if (interfaceC1209840hTn != null) {
                    interfaceC1209840hTn.onSelectCancel();
                }
            }
        });
        this.LJIIJJI = new ViewTreeObserver.OnScrollChangedListener() { // from class: X.0hTk
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                C1209780hTh c1209780hTh = this.a;
                C1209790hTi c1209790hTi = c1209780hTh.LJFF;
                if (c1209790hTi != null) {
                    c1209790hTi.LJ();
                }
                C1209790hTi c1209790hTi2 = c1209780hTh.LJI;
                if (c1209790hTi2 != null) {
                    c1209790hTi2.LJ();
                }
                C1209790hTi c1209790hTi3 = c1209780hTh.LJFF;
                if (c1209790hTi3 != null && c1209780hTh.LJI != null && c1209790hTi3.getVisibility() == 4 && c1209780hTh.LJI.getVisibility() == 4) {
                    c1209780hTh.LIZ();
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(this.LIZJ.getViewTreeObserver(), this.LJIIJJI);
    }

    public final void LJ(int i, int i2) {
        if (!this.LJII) {
            IMLog.i("not showing ignore position");
            return;
        }
        if (i != -1) {
            this.LJIIIZ.LIZ = i;
        }
        if (i2 != -1) {
            this.LJIIIZ.LIZIZ = i2;
        }
        C1209830hTm c1209830hTm = this.LJIIIZ;
        int i3 = c1209830hTm.LIZ;
        int i4 = c1209830hTm.LIZIZ;
        if (i3 > i4) {
            c1209830hTm.LIZ = i4;
            c1209830hTm.LIZIZ = i3;
        }
        Spannable spannable = this.LIZLLL;
        if (spannable != null) {
            c1209830hTm.LIZJ = spannable.subSequence(c1209830hTm.LIZ, c1209830hTm.LIZIZ).toString();
            this.LIZLLL.removeSpan(this.LJIILJJIL);
            Spannable spannable2 = this.LIZLLL;
            BackgroundColorSpan backgroundColorSpan = this.LJIILJJIL;
            C1209830hTm c1209830hTm2 = this.LJIIIZ;
            spannable2.setSpan(backgroundColorSpan, c1209830hTm2.LIZ, c1209830hTm2.LIZIZ, 33);
            this.LIZJ.invalidate();
        }
    }

    public static boolean LIZJ(int i, int i2, View view) {
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        int i3 = iArr[0];
        int i4 = iArr[1];
        int width = view.getWidth() + i3;
        int height = view.getHeight() + i4;
        if (i < i3 || i > width || i2 < i4 || i2 > height) {
            return false;
        }
        return true;
    }

    public final boolean LIZIZ(TextView textView, Spannable spannable, float f, float f2) {
        Layout layout = textView.getLayout();
        if (layout == null) {
            return false;
        }
        BackgroundColorSpan[] backgroundColorSpanArr = (BackgroundColorSpan[]) spannable.getSpans(0, spannable.length(), BackgroundColorSpan.class);
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(textView, iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        int width = this.LJFF.getWidth();
        int height = this.LJFF.getHeight();
        int width2 = this.LJI.getWidth();
        int height2 = this.LJI.getHeight();
        if (backgroundColorSpanArr.length <= 0) {
            return false;
        }
        BackgroundColorSpan backgroundColorSpan = backgroundColorSpanArr[0];
        int spanStart = spannable.getSpanStart(backgroundColorSpan);
        int spanEnd = spannable.getSpanEnd(backgroundColorSpan);
        float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
        float primaryHorizontal2 = layout.getPrimaryHorizontal(spanEnd);
        float lineTop = layout.getLineTop(layout.getLineForOffset(spanStart));
        float f3 = i2;
        float f4 = lineTop + f3;
        float lineBottom = layout.getLineBottom(layout.getLineForOffset(spanEnd)) + f3;
        float f5 = i;
        float f6 = primaryHorizontal + f5;
        float f7 = primaryHorizontal2 + f5;
        float f8 = height;
        if (lineBottom - f4 < f8) {
            if (f <= f6 - width || f >= f7 + width2 || f2 <= f4 || f2 >= lineBottom + f8) {
                return false;
            }
            return true;
        }
        if ((f2 <= f4 || f2 - f4 > f8 || f < f6 - width) && ((f2 >= lineBottom || lineBottom - f2 > height2 || f > f7 + width2) && (f2 < f4 + f8 || f2 > lineBottom - height2))) {
            return false;
        }
        return true;
    }
}
