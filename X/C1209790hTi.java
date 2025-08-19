package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.view.View;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;

/* renamed from: X.0hTi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1209790hTi extends View {
    public final PopupWindow a;
    public final Paint b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public boolean g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f3074m;
    public final int[] n;
    public int o;
    public int p;
    public final int[] q;
    public final /* synthetic */ C1209780hTh r;

    @Override // android.view.View
    public final boolean performClick() {
        return super.performClick();
    }

    public final int LIZIZ() {
        return (this.q[0] - this.f) + this.r.LIZJ.getPaddingLeft();
    }

    public final int LIZJ() {
        return this.q[1] + this.r.LIZJ.getPaddingTop() + this.c;
    }

    public final void LJ() {
        TextView textView = this.r.LIZJ;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(textView, this.n);
        }
        int[] iArr = this.n;
        int i = iArr[0] + this.o;
        int i2 = iArr[1] + this.p;
        int[] iArr2 = {i, i2};
        LIZ(i, i2);
        PopupWindow popupWindow = this.a;
        popupWindow.update(iArr2[0], iArr2[1], popupWindow.getWidth(), this.a.getHeight(), true);
    }

    public final void LIZLLL() {
        int i;
        int i2;
        Layout layout = this.r.LIZJ.getLayout();
        if (layout == null) {
            return;
        }
        if (this.g) {
            i = this.r.LJIIIZ.LIZ;
        } else {
            i = this.r.LJIIIZ.LIZIZ;
        }
        int lineForOffset = layout.getLineForOffset(i);
        int primaryHorizontal = (int) layout.getPrimaryHorizontal(i);
        int lineTop = ((layout.getLineTop(lineForOffset) + layout.getLineBottom(lineForOffset)) / 2) - this.f;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.r.LIZJ, this.q);
        if (this.g) {
            i2 = this.d;
        } else {
            i2 = 0;
        }
        int i3 = primaryHorizontal - i2;
        int iLIZIZ = LIZIZ() + i3;
        int iLIZJ = LIZJ() + lineTop;
        int[] iArr = this.q;
        this.o = iLIZIZ - iArr[0];
        this.p = iLIZJ - iArr[1];
        LIZ(iLIZIZ, iLIZJ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this.a, this.r.LIZJ, 0, i3 + LIZIZ(), lineTop + LIZJ());
    }

    public final void LJFF() {
        int primaryHorizontal;
        int lineTop;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.r.LIZJ, this.q);
        CharSequence text = this.r.LIZJ.getText();
        Layout layout = this.r.LIZJ.getLayout();
        if (layout == null) {
            return;
        }
        if (this.g) {
            int i = this.r.LJIIIZ.LIZ;
            primaryHorizontal = (((int) layout.getPrimaryHorizontal(i)) - this.d) + LIZIZ();
            int lineForOffset = layout.getLineForOffset(i);
            lineTop = (((layout.getLineTop(lineForOffset) + layout.getLineBottom(lineForOffset)) / 2) + LIZJ()) - this.f;
        } else {
            int i2 = this.r.LJIIIZ.LIZIZ;
            while (true) {
                if (i2 > 0) {
                    if ('\n' != text.charAt(i2 - 1)) {
                        break;
                    } else {
                        i2--;
                    }
                } else {
                    i2 = 0;
                    break;
                }
            }
            this.r.LJIIIZ.LIZIZ = i2;
            primaryHorizontal = ((int) layout.getPrimaryHorizontal(i2)) + LIZIZ();
            int lineForOffset2 = layout.getLineForOffset(i2);
            lineTop = (((layout.getLineTop(lineForOffset2) + layout.getLineBottom(lineForOffset2)) / 2) + LIZJ()) - this.f;
        }
        int[] iArr = this.q;
        this.o = primaryHorizontal - iArr[0];
        this.p = lineTop - iArr[1];
        LIZ(primaryHorizontal, lineTop);
        this.a.update(primaryHorizontal, lineTop, -1, -1);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i = this.c;
        int i2 = this.f;
        canvas.drawCircle(i + i2, i2 + i, i, this.b);
        if (this.g) {
            int i3 = this.c;
            canvas.drawRect(i3 + r1, this.f, (i3 * 2) + r1, i3 + r1, this.b);
        } else {
            int i4 = this.f;
            int i5 = this.c;
            canvas.drawRect(i4, i4, i5 + i4, i5 + i4, this.b);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a1  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        /*
            Method dump skipped, instructions count: 614
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1209790hTi.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1209790hTi(C1209780hTh c1209780hTh, boolean z) {
        super(c1209780hTh.LIZ);
        this.r = c1209780hTh;
        int i = (int) (c1209780hTh.LIZIZ.LIZLLL / 2.0f);
        this.c = i;
        int i2 = i * 2;
        this.d = i2;
        int i3 = i * 2;
        this.e = i3;
        int iDp2px = UnitUtils.dp2px(10.0d);
        this.f = iDp2px;
        this.n = new int[2];
        this.q = new int[2];
        this.g = z;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(c1209780hTh.LIZIZ.LIZIZ);
        PopupWindow popupWindow = new PopupWindow(this);
        this.a = popupWindow;
        popupWindow.setClippingEnabled(false);
        popupWindow.setWidth(i2 + (iDp2px * 2));
        popupWindow.setHeight(i3 + (iDp2px * 2));
        popupWindow.setTouchable(true);
        popupWindow.setOutsideTouchable(false);
        invalidate();
    }

    public final void LIZ(int i, int i2) {
        C1209780hTh c1209780hTh = this.r;
        InterfaceC1209750hTe interfaceC1209750hTe = c1209780hTh.LJIIL;
        if (interfaceC1209750hTe == null) {
            setVisibility(0);
            return;
        }
        if (c1209780hTh.LJIILIIL == null) {
            c1209780hTh.LJIILIIL = interfaceC1209750hTe.getPositionLimit();
        }
        C1209760hTf c1209760hTf = this.r.LJIILIIL;
        if (c1209760hTf != null) {
            c1209760hTf.getClass();
            if (i >= Integer.MIN_VALUE) {
                this.r.LJIILIIL.getClass();
                if (i <= Integer.MAX_VALUE) {
                    C1209760hTf c1209760hTf2 = this.r.LJIILIIL;
                    if (i2 >= c1209760hTf2.LIZ && i2 <= c1209760hTf2.LIZIZ) {
                        setVisibility(0);
                        return;
                    }
                }
            }
        }
        setVisibility(4);
    }
}
