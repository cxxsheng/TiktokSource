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
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.interact.ext.StickerItemModelExtKt;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SVY, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SVY implements Cloneable, C0SWV<C726520SVb> {
    public static final Keva s = Keva.getRepo("screen_adapt_repo");

    /* renamed from: t, reason: collision with root package name */
    public static final float f2193t = UIUtils.dip2Px(CukaieManifest.LIZ(), 44.0f);
    public static final int u = (int) UIUtils.dip2Px(CukaieManifest.LIZ(), 12.0f);
    public final StickerItemModel c;
    public final C718760S1f d;
    public boolean e;
    public TextPaint g;
    public String i;
    public RectF l;

    /* renamed from: m, reason: collision with root package name */
    public RectF f2194m;
    public Matrix n;
    public float a = 0.15f;
    public float b = 3.0f;
    public final Paint f = new Paint();
    public final Rect h = new Rect();
    public boolean j = true;
    public final PointF[] k = {new PointF(), new PointF(), new PointF(), new PointF()};
    public final PointF[] o = new PointF[4];
    public float p = 1.0f;
    public boolean q = false;
    public boolean r = false;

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
        return new C726520SVb(stickerItemModel.startTime, stickerItemModel.endTime, stickerItemModel.rotateAngle, stickerItemModel.scale, stickerItemModel.currentOffsetX, stickerItemModel.currentOffsetY);
    }

    public final void LJIILL() {
        RectF rectF = this.f2194m;
        float f = rectF.left;
        int i = u;
        rectF.left = f - i;
        rectF.right += i;
        rectF.top -= i;
        rectF.bottom += i;
    }

    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.sti13", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final boolean LJIILIIL() {
        if (this.c.isLyric() || this.c.isSubtitle() || StickerItemModelExtKt.LJ(this.c) || StickerItemModelExtKt.LIZJ(this.c)) {
            return false;
        }
        return true;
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
        if (!(obj instanceof C0SVY)) {
            return false;
        }
        return this.c.equals(((C0SVY) obj).c);
    }

    public final void LJIJJLI(int i) {
        if (this.q) {
            this.a = 0.5f;
            this.b = 3.0f;
        } else {
            if (!this.c.isMagnifier()) {
                return;
            }
            float f = f2193t;
            StickerItemModel stickerItemModel = this.c;
            this.a = Math.max(f / stickerItemModel.initWidth, f / stickerItemModel.initHeight);
            this.b = i / this.c.initWidth;
        }
    }

    @Override // X.C0SX1
    public final void setAlpha(boolean z) {
        if (z) {
            C715310Ruw.LIZLLL("infosep#resetAlpha", this.d.LJ, new AObjectS308S0100000_17(this, 3));
        } else {
            C715310Ruw.LIZLLL("infosep#setEditAlpha", this.d.LJ, new AObjectS308S0100000_17(this, 6));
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
            C726710SVu.LIZ(this.l.centerX(), this.l.centerY(), (float) Math.toRadians(this.c.rotateAngle), pointF5);
        }
        PointF[] pointFArr2 = this.k;
        pointFArr2[0].x -= f;
        pointFArr2[1].x -= f;
        pointFArr2[2].x -= f;
        pointFArr2[3].x -= f;
        return pointFArr2;
    }

    public final void LJIJJ(float f) {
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
        this.f2194m.set(this.l);
        LJIILL();
        this.j = false;
    }

    public final void LJIIZILJ(float f, float f2) {
        this.n.postTranslate(f, f2);
        this.l.offset(f, f2);
        this.f2194m.offset(f, f2);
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
            C726710SVu.LIZ(this.l.centerX(), this.l.centerY(), (float) Math.toRadians(this.c.rotateAngle), pointF3);
            pointF3.x -= f;
            pointF3.y -= f2;
        }
        return pointFArr;
    }

    @Override // X.C0SWV
    public final void LIZJ(InterfaceC726530SVc interfaceC726530SVc, int i, int i2) {
        C726520SVb c726520SVb = (C726520SVb) interfaceC726530SVc;
        C718760S1f c718760S1f = this.d;
        c718760S1f.LJIIJJI(this, c726520SVb.a, c726520SVb.b);
        StickerItemModel stickerItemModel = this.c;
        float f = stickerItemModel.rotateAngle;
        float f2 = stickerItemModel.scale;
        c718760S1f.LIZLLL(this, (c726520SVb.e - stickerItemModel.currentOffsetX) * i, (c726520SVb.f - stickerItemModel.currentOffsetY) * i2);
        c718760S1f.LJ(this, c726520SVb.c - f);
        c718760S1f.LJFF(this, c726520SVb.d / f2);
    }

    public C0SVY(Context context, StickerItemModel stickerItemModel, C718760S1f c718760S1f) {
        this.c = stickerItemModel;
        String str = stickerItemModel.extra;
        if (!TextUtils.isEmpty(str)) {
            try {
                this.i = (String) ((HashMap) C09E0.LIZ().fromJson(str, HashMap.class)).get("author_name");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.sti13", "inaut2", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        this.d = c718760S1f;
        this.f.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061bee));
        this.f.setStyle(Paint.Style.STROKE);
        this.f.setAntiAlias(true);
        this.f.setStrokeWidth(2.0f);
        TextPaint textPaint = new TextPaint();
        this.g = textPaint;
        textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.white));
        new Paint().setColor(-65536);
    }

    public final boolean LJIIJJI(float f, float f2, int i, int i2, int i3, int i4) {
        StickerItemModel stickerItemModel = this.c;
        float f3 = stickerItemModel.initWidth;
        float f4 = ((i * f) - (f3 / 2.0f)) + i3;
        float f5 = stickerItemModel.initHeight;
        float f6 = ((i2 * f2) - (f5 / 2.0f)) + i4;
        this.l = new RectF(f4, f6, f3 + f4, f5 + f6);
        this.n = new Matrix();
        LJIJJLI(i);
        RectF rectF = new RectF(this.l);
        this.f2194m = rectF;
        rectF.width();
        LJIILL();
        int i5 = 0;
        do {
            PointF[] pointFArr = this.o;
            if (pointFArr[i5] == null) {
                pointFArr[i5] = new PointF();
            }
            i5++;
        } while (i5 < 4);
        return true;
    }
}
