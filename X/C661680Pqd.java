package X;

import android.animation.AnimatorSet;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pqd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C661680Pqd extends AbstractC657220PjR {
    public final float LJIIL;
    public final float LJIILIIL;
    public AnimatorSet LJIJI;
    public AnimatorSet LJIJJ;
    public final float LJIIJ = UtilityKotlinExtentionsKt.LJIIIZ(96);
    public final float LJIIJJI = UtilityKotlinExtentionsKt.LJIIIZ(56);
    public final C661820Pqr LJIILJJIL = new C661820Pqr();
    public final C661820Pqr LJIILL = new C661820Pqr();
    public final C661830Pqs LJIILLIIL = new C661830Pqs();
    public final C661830Pqs LJIIZILJ = new C661830Pqs();
    public final C661820Pqr LJIJ = new C661820Pqr();

    /* JADX WARN: Removed duplicated region for block: B:110:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x061f  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0720  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x072e  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x076a  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0791  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x07b8  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x07df  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0810  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0821  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x082f  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x083f  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0843  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a9  */
    @Override // X.AbstractC657220PjR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C656340Pi1 r23, java.lang.Long r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 2390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C661680Pqd.LIZIZ(X.0Pi1, java.lang.Long, boolean):void");
    }

    @Override // X.AbstractC657220PjR
    public final void LJ() {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        super.LJ();
        AnimatorSet animatorSet3 = this.LJIJI;
        if (animatorSet3 != null && animatorSet3.isRunning() && (animatorSet2 = this.LJIJI) != null) {
            animatorSet2.cancel();
        }
        AnimatorSet animatorSet4 = this.LJIJJ;
        if (animatorSet4 != null && animatorSet4.isRunning() && (animatorSet = this.LJIJJ) != null) {
            animatorSet.cancel();
        }
    }

    @Override // X.AbstractC657220PjR
    public final void LJFF() {
        AnimatorSet animatorSet = this.LJIJI;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.LJIJJ;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.LJIILJJIL.LIZ();
        this.LJIILL.LIZ();
        this.LJIILLIIL.LIZ();
        this.LJIIZILJ.LIZ();
        this.LJIJ.LIZ();
    }

    public C661680Pqd() {
        float f = 10;
        this.LJIIL = UtilityKotlinExtentionsKt.LJIIIZ(f);
        this.LJIILIIL = UtilityKotlinExtentionsKt.LJIIIZ(f);
    }

    @Override // X.InterfaceC657240PjT
    public final void LIZ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.LJIILJJIL.LIZIZ(canvas);
        this.LJIILL.LIZIZ(canvas);
        this.LJIJ.LIZIZ(canvas);
        this.LJIILLIIL.LIZIZ(canvas);
        this.LJIIZILJ.LIZIZ(canvas);
    }

    @Override // X.AbstractC657220PjR
    public final void LIZLLL(InterfaceC656350Pi2 model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LJ = model;
        float f = this.LIZ;
        float f2 = this.LJIIJJI;
        float f3 = f - f2;
        float f4 = this.LIZIZ;
        float f5 = f4 - this.LJIIJ;
        float f6 = this.LJIIL;
        float f7 = f5 - f6;
        float f8 = f2 + f3;
        float f9 = f4 - f6;
        this.LJIILL.LJII.set(f5, f3, f4, f8);
        this.LJIILJJIL.LJII.set(f7, f3, f9, f8);
        this.LJIJ.LJII.set(f7, f3, f9, f8);
        this.LJIILJJIL.LJIIJJI = true;
        this.LJIJ.LJIIJJI = true;
        C661830Pqs c661830Pqs = this.LJIILLIIL;
        float f10 = this.LJIILIIL;
        c661830Pqs.LJIILIIL = f10;
        c661830Pqs.LJIIL.setTextSize(f10);
        C661830Pqs c661830Pqs2 = this.LJIIZILJ;
        float f11 = this.LJIILIIL;
        c661830Pqs2.LJIILIIL = f11;
        c661830Pqs2.LJIIL.setTextSize(f11);
        this.LJIILLIIL.LJIIL.setColor(-1);
        this.LJIIZILJ.LJIIL.setColor(-1);
        try {
            Typeface typefaceCreate = Typeface.create(Typeface.createFromAsset(C442650HHg.LIZ().getAssets(), "font/ttlive_ktv_midi_combo_font.ttf"), 2);
            C661830Pqs c661830Pqs3 = this.LJIILLIIL;
            Intrinsics.checkNotNull(typefaceCreate);
            c661830Pqs3.getClass();
            Intrinsics.checkNotNullParameter(typefaceCreate, "<set-?>");
            c661830Pqs3.LJIIJJI = typefaceCreate;
            C661830Pqs c661830Pqs4 = this.LJIIZILJ;
            c661830Pqs4.getClass();
            c661830Pqs4.LJIIJJI = typefaceCreate;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.v.ktv26", "oatt", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load font asset exception: ");
            sb.append(e.getMessage());
            ALogger.e("KtvRoomMidiHitDisplayView", StringBuilderCache.release(sb));
        }
        float fMeasureText = this.LJIILLIIL.LJIIL.measureText("x444");
        Paint.FontMetrics fontMetrics = this.LJIILLIIL.LJIIL.getFontMetrics();
        float f12 = (fontMetrics.bottom - fontMetrics.top) + fontMetrics.leading;
        float f13 = this.LIZIZ;
        float f14 = this.LJIIL;
        float f15 = (f13 - fMeasureText) - f14;
        float f16 = this.LIZ;
        float f17 = (f16 - f12) - f14;
        float f18 = f13 - f14;
        float f19 = f16 - f14;
        this.LJIILLIIL.LJII.set(f15, f17, f18, f19);
        this.LJIIZILJ.LJII.set(f15, f17, f18, f19);
    }

    public final void LJIIIIZZ(Bitmap bitmap, String str) {
        this.LJIILL.LJI = true;
        C661820Pqr c661820Pqr = this.LJIILL;
        c661820Pqr.LJIILJJIL = str;
        c661820Pqr.LIZLLL(bitmap);
        AnimatorSet animatorSet = this.LJIJI;
        if (animatorSet != null) {
            animatorSet.start();
        }
    }
}
