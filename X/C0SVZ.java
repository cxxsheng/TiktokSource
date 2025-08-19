package X;

import Y.AObjectS308S0100000_17;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SVZ, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SVZ implements Cloneable, C0SWV<C726510SVa> {
    public static final Keva q = Keva.getRepo("screen_adapt_repo");
    public static final float r;
    public static final int s;
    public final StickerItemModel c;
    public final C0SE6 d;
    public boolean e;
    public TextPaint g;
    public String i;
    public RectF l;

    /* renamed from: m, reason: collision with root package name */
    public RectF f2195m;
    public Matrix n;
    public float a = 0.15f;
    public float b = 3.0f;
    public final Paint f = new Paint();
    public final Rect h = new Rect();
    public boolean j = true;
    public final PointF[] k = {new PointF(), new PointF(), new PointF(), new PointF()};
    public final PointF[] o = new PointF[4];
    public float p = 1.0f;

    @Override // X.C0SWV
    public final int LJFF() {
        return this.c.uiStartTime;
    }

    @Override // X.C0SWV
    public final int getStartTime() {
        return this.c.startTime;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // X.C0SWV
    public final InterfaceC726530SVc LJIIIIZZ() {
        StickerItemModel stickerItemModel = this.c;
        return new C726510SVa(stickerItemModel.startTime, stickerItemModel.endTime, stickerItemModel.rotateAngle, stickerItemModel.scale, stickerItemModel.currentOffsetX, stickerItemModel.currentOffsetY);
    }

    public final void LJIIJJI() {
        RectF rectF = this.f2195m;
        float f = rectF.left;
        int i = s;
        rectF.left = f - i;
        rectF.right += i;
        rectF.top -= i;
        rectF.bottom += i;
    }

    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.edi.st.inf3.sti13", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    static {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        r = UIUtils.dip2Px(appContextManager.getApplicationContext(), 44.0f);
        s = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 12.0f);
    }

    @Override // X.C0SWV
    public final int LIZIZ(int i) {
        return this.c.uiEndTime;
    }

    @Override // X.C0SWV
    public final int LJII(int i) {
        return this.c.endTime;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0SVZ)) {
            return false;
        }
        return this.c.equals(((C0SVZ) obj).c);
    }

    public final void LJIIZILJ(int i) {
        if (this.c.isMagnifier()) {
            float f = r;
            StickerItemModel stickerItemModel = this.c;
            this.a = Math.max(f / stickerItemModel.initWidth, f / stickerItemModel.initHeight);
            this.b = i / this.c.initWidth;
        }
    }

    @Override // X.C0SX1
    public final void setAlpha(boolean z) {
        if (z) {
            C0SEB.LIZ("infosep#resetAlpha", this.d.LJ, new AObjectS308S0100000_17(this, 50));
        } else {
            C0SEB.LIZ("infosep#setEditAlpha", this.d.LJ, new AObjectS308S0100000_17(this, 35));
        }
    }

    public final PointF[] LIZ(float f) {
        PointF[] pointFArr = this.k;
        PointF pointF = pointFArr[0];
        RectF rectF = this.l;
        float f2 = rectF.left;
        pointF.x = f2;
        float f3 = rectF.top;
        pointF.y = f3;
        PointF pointF2 = pointFArr[1];
        float f4 = rectF.right;
        pointF2.x = f4;
        pointF2.y = f3;
        PointF pointF3 = pointFArr[2];
        pointF3.x = f4;
        float f5 = rectF.bottom;
        pointF3.y = f5;
        PointF pointF4 = pointFArr[3];
        pointF4.x = f2;
        pointF4.y = f5;
        for (PointF pointF5 : pointFArr) {
            C726700SVt.LIZ(this.l.centerX(), this.l.centerY(), (float) Math.toRadians(this.c.rotateAngle), pointF5);
        }
        PointF[] pointFArr2 = this.k;
        pointFArr2[0].x -= f;
        pointFArr2[1].x -= f;
        pointFArr2[2].x -= f;
        pointFArr2[3].x -= f;
        return pointFArr2;
    }

    public final void LJIILL(float f) {
        this.p *= f;
        this.n.postScale(f, f, this.l.centerX(), this.l.centerY());
        RectF rect = this.l;
        Intrinsics.checkNotNullParameter(rect, "rect");
        float fWidth = rect.width();
        float fHeight = rect.height();
        float f2 = (f * fWidth) - fWidth;
        float f3 = 2;
        float f4 = f2 / f3;
        float f5 = ((f * fHeight) - fHeight) / f3;
        rect.left -= f4;
        rect.top -= f5;
        rect.right += f4;
        rect.bottom += f5;
        this.f2195m.set(this.l);
        LJIIJJI();
        this.j = false;
    }

    public final void LJIILIIL(float f, float f2) {
        this.n.postTranslate(f, f2);
        this.l.offset(f, f2);
        this.f2195m.offset(f, f2);
        this.j = false;
    }

    public final PointF[] LJIIIZ(float f, float f2) {
        int length = this.o.length;
        PointF[] pointFArr = new PointF[length];
        for (int i = 0; i < length; i++) {
            PointF pointF = new PointF();
            pointFArr[i] = pointF;
            PointF pointF2 = this.o[i];
            pointF.x = pointF2.x;
            pointF.y = pointF2.y;
        }
        for (int i2 = 0; i2 < length; i2++) {
            PointF pointF3 = pointFArr[i2];
            C726700SVt.LIZ(this.l.centerX(), this.l.centerY(), (float) Math.toRadians(this.c.rotateAngle), pointF3);
            pointF3.x -= f;
            pointF3.y -= f2;
        }
        return pointFArr;
    }

    @Override // X.C0SWV
    public final void LIZJ(InterfaceC726530SVc interfaceC726530SVc, int i, int i2) {
        C726510SVa c726510SVa = (C726510SVa) interfaceC726530SVc;
        C0SE6 c0se6 = this.d;
        c0se6.LJII(this, c726510SVa.a, c726510SVa.b);
        StickerItemModel stickerItemModel = this.c;
        float f = stickerItemModel.rotateAngle;
        float f2 = stickerItemModel.scale;
        c0se6.LIZLLL(this, (c726510SVa.e - stickerItemModel.currentOffsetX) * i, (c726510SVa.f - stickerItemModel.currentOffsetY) * i2);
        c0se6.LJ(this, c726510SVa.c - f);
        float f3 = c726510SVa.d / f2;
        if (this.c.isMagnifier()) {
            c0se6.LJIIIZ(this, f3, this.a, this.b);
        } else {
            c0se6.LJIIIZ(this, f3, this.a, Float.MAX_VALUE);
        }
    }

    public C0SVZ(Context context, StickerItemModel stickerItemModel, C0SE6 c0se6) {
        new TextPaint();
        this.c = stickerItemModel;
        String str = stickerItemModel.extra;
        if (!TextUtils.isEmpty(str)) {
            try {
                this.i = (String) ((HashMap) C09E0.LIZ().fromJson(str, HashMap.class)).get("author_name");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.edi.st.inf3.sti13", "inaut2", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        this.d = c0se6;
        this.f.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061b21));
        this.f.setStyle(Paint.Style.STROKE);
        this.f.setAntiAlias(true);
        this.f.setStrokeWidth(2.0f);
        TextPaint textPaint = new TextPaint();
        this.g = textPaint;
        textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0600b5));
        new Paint().setColor(-65536);
    }
}
