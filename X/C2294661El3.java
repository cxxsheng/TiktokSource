package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.view.View;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.TextSelectHelper;

/* renamed from: X.1El3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2294661El3 extends View {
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
    public int f4846m;
    public boolean n;
    public final int[] o;
    public int p;
    public int q;
    public final int[] r;
    public final /* synthetic */ TextSelectHelper s;

    @Override // android.view.View
    public final boolean performClick() {
        return super.performClick();
    }

    public final int LIZJ() {
        return this.r[1] + this.s.LIZJ.getPaddingTop();
    }

    public final int LIZIZ() {
        return (this.r[0] - this.f) + this.s.LIZJ.getPaddingLeft();
    }

    public final void LJ() {
        TextView textView = this.s.LIZJ;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(textView, this.o);
        }
        int[] iArr = this.o;
        int i = iArr[0] + this.p;
        int i2 = iArr[1] + this.q;
        int[] iArr2 = {i, i2};
        LIZ(i, i2);
        PopupWindow popupWindow = this.a;
        popupWindow.update(iArr2[0], iArr2[1], popupWindow.getWidth(), this.a.getHeight(), true);
    }

    public final void LIZLLL() {
        int i;
        int i2;
        Layout layout = this.s.LIZJ.getLayout();
        if (layout == null) {
            return;
        }
        if (this.g) {
            i = this.s.LJIIIIZZ.start;
        } else {
            i = this.s.LJIIIIZZ.end;
        }
        int lineForOffset = layout.getLineForOffset(i);
        int primaryHorizontal = (int) layout.getPrimaryHorizontal(i);
        int lineTop = ((layout.getLineTop(lineForOffset) + layout.getLineBottom(lineForOffset)) / 2) - this.f;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.s.LIZJ, this.r);
        if (this.g) {
            i2 = this.d;
        } else {
            i2 = 0;
        }
        int i3 = primaryHorizontal - i2;
        int iLIZIZ = LIZIZ() + i3;
        int iLIZJ = LIZJ() + lineTop;
        int[] iArr = this.r;
        this.p = iLIZIZ - iArr[0];
        this.q = iLIZJ - iArr[1];
        LIZ(iLIZIZ, iLIZJ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this.a, this.s.LIZJ, 0, i3 + LIZIZ(), lineTop + LIZJ());
    }

    public final void LJFF() {
        int primaryHorizontal;
        int lineTop;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.s.LIZJ, this.r);
        CharSequence text = this.s.LIZJ.getText();
        Layout layout = this.s.LIZJ.getLayout();
        if (layout == null) {
            return;
        }
        if (this.g) {
            int i = this.s.LJIIIIZZ.start;
            primaryHorizontal = (((int) layout.getPrimaryHorizontal(i)) - this.d) + LIZIZ();
            int lineForOffset = layout.getLineForOffset(i);
            lineTop = (((layout.getLineTop(lineForOffset) + layout.getLineBottom(lineForOffset)) / 2) + LIZJ()) - this.f;
        } else {
            int i2 = this.s.LJIIIIZZ.end;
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
            this.s.LJIIIIZZ.end = i2;
            primaryHorizontal = ((int) layout.getPrimaryHorizontal(i2)) + LIZIZ();
            int lineForOffset2 = layout.getLineForOffset(i2);
            lineTop = (((layout.getLineTop(lineForOffset2) + layout.getLineBottom(lineForOffset2)) / 2) + LIZJ()) - this.f;
        }
        int[] iArr = this.r;
        this.p = primaryHorizontal - iArr[0];
        this.q = lineTop - iArr[1];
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

    /* JADX WARN: Removed duplicated region for block: B:58:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0175  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        /*
            Method dump skipped, instructions count: 540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2294661El3.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void LIZ(int i, int i2) {
        TextSelectHelper textSelectHelper = this.s;
        InterfaceC2294701El7 interfaceC2294701El7 = textSelectHelper.LJIIJJI;
        if (interfaceC2294701El7 == null) {
            setVisibility(0);
            return;
        }
        if (textSelectHelper.LJIIL == null) {
            textSelectHelper.LJIIL = interfaceC2294701El7.getPositionLimit();
        }
        C2294691El6 c2294691El6 = this.s.LJIIL;
        if (c2294691El6 != null && i >= Integer.MIN_VALUE && i <= Integer.MAX_VALUE && i2 >= c2294691El6.LIZ && i2 <= c2294691El6.LIZIZ) {
            setVisibility(0);
        } else {
            setVisibility(4);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2294661El3(TextSelectHelper textSelectHelper, boolean z) {
        super(textSelectHelper.LIZ);
        this.s = textSelectHelper;
        int i = (int) (textSelectHelper.LIZIZ.LIZLLL / 2.0f);
        this.c = i;
        int i2 = i * 2;
        this.d = i2;
        int i3 = i * 2;
        this.e = i3;
        int iDp2px = UnitUtils.dp2px(10.0d);
        this.f = iDp2px;
        this.o = new int[2];
        this.r = new int[2];
        this.g = z;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(textSelectHelper.LIZIZ.LIZIZ);
        PopupWindow popupWindow = new PopupWindow(this);
        this.a = popupWindow;
        popupWindow.setClippingEnabled(false);
        popupWindow.setWidth(i2 + (iDp2px * 2));
        popupWindow.setHeight(i3 + (iDp2px * 2));
        popupWindow.setTouchable(true);
        popupWindow.setOutsideTouchable(true);
        invalidate();
    }
}
