package com.bytedance.android.live.soloktv.template.midi;

import X.C1621630sBy;
import X.C656340Pi1;
import X.C660360PoV;
import X.C661070Ppe;
import X.C661150Ppm;
import X.C668970Q5s;
import Y.AConsumerS102S0100000_15;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.animation.Interpolator;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.bytedance.ies.videoclip.api.player.IPlayer;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S0100506_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class MidiScoreTextRender {
    public final String LIZ;
    public final float LIZIZ;
    public int LIZJ;
    public float LIZLLL;
    public final TextPaint LJ;
    public final Rect LJFF;
    public final RectF LJI;
    public final RectF LJII;
    public Disposable LJIIIIZZ;
    public final Bitmap LJIIIZ;
    public final Bitmap LJIIJ;
    public Bitmap LJIIJJI;
    public float LJIIL;
    public String LJIILIIL;
    public final Interpolator LJIILJJIL;
    public String LJIILL;
    public Bitmap LJIILLIIL;
    public final Canvas LJIIZILJ;

    public void LIZ(C660360PoV context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public void LJI(IPlayer.PlayerStatus playerStatus) {
    }

    public final void LJII() {
        this.LIZLLL = -1.0f;
        this.LIZJ = -1;
        this.LJIIL = 1.0f;
        this.LJIILIIL = "评分";
        this.LJIIJJI = this.LJIIIZ;
    }

    private final void LIZLLL(C661070Ppe c661070Ppe) {
        Bitmap bitmap = this.LJIIJJI;
        if (bitmap != null) {
            c661070Ppe.LIZ.LIZLLL(bitmap, this.LJFF, this.LJI);
        }
    }

    public final void LJIIIZ(C656340Pi1 scoreInfo) {
        Intrinsics.checkNotNullParameter(scoreInfo, "scoreInfo");
        int i = this.LIZJ;
        int i2 = scoreInfo.LJ;
        if (i != i2 && scoreInfo.LIZJ >= 0.0f) {
            float f = scoreInfo.LIZLLL;
            if (f > 0.0f && i2 >= 0) {
                LJIIJ(this.LIZLLL, f);
                this.LIZJ = scoreInfo.LJ;
            }
        }
    }

    public MidiScoreTextRender(RectF midiRect) {
        Intrinsics.checkNotNullParameter(midiRect, "midiRect");
        this.LIZ = "MidiScoreTextRender";
        this.LIZIZ = C668970Q5s.LJJI();
        this.LIZJ = -1;
        this.LIZLLL = -1.0f;
        TextPaint textPaint = new TextPaint();
        this.LJ = textPaint;
        Rect rect = new Rect();
        this.LJFF = rect;
        RectF rectF = new RectF();
        this.LJI = rectF;
        this.LJII = new RectF();
        this.LJIIL = 1.0f;
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11afb1);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        this.LJIILIIL = strLJJIII;
        float f = midiRect.top;
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.33f, 0.0f, 0.67f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        this.LJIILJJIL = interpolatorCreate;
        this.LJIIZILJ = new Canvas();
        textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff"));
        textPaint.setTextSize(27.0f);
        textPaint.setAntiAlias(true);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create(Typeface.DEFAULT, 2));
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086dee);
        this.LJIIIZ = bitmapDecodeResource;
        this.LJIIJ = BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086ded);
        this.LJIIJJI = bitmapDecodeResource;
        rectF.top = 0.0f;
        rectF.left = 0.0f;
        rectF.right = 172.0f;
        rectF.bottom = f;
        rect.top = 0;
        rect.left = 0;
        rect.right = (int) 172.0f;
        rect.bottom = (int) f;
    }

    private final void LJ(C661070Ppe c661070Ppe) {
        Bitmap bitmap = this.LJIILLIIL;
        this.LJII.set(0.0f, 0.0f, this.LJIIL * this.LJI.width(), this.LJIIL * this.LJI.height());
        if (Intrinsics.areEqual(this.LJIILIIL, this.LJIILL) && bitmap != null) {
            c661070Ppe.LIZ.LIZLLL(bitmap, this.LJFF, this.LJII);
            return;
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((int) this.LJI.width(), (int) this.LJI.height(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        this.LJIIZILJ.setBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        float fCenterX = this.LJI.centerX();
        Paint.FontMetrics fontMetrics = this.LJ.getFontMetrics();
        RectF rectF = this.LJI;
        this.LJIIZILJ.drawText(this.LJIILIIL, fCenterX, ((rectF.top + (rectF.height() / 2.0f)) - (fontMetrics.top / 2.0f)) - (fontMetrics.bottom / 2.0f), this.LJ);
        c661070Ppe.LIZ.LIZLLL(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, this.LJFF, this.LJII);
        this.LJIILLIIL = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        this.LJIILL = this.LJIILIIL;
    }

    private final void LJIIJ(float f, float f2) {
        if (f != f2 && f2 > 0.0f) {
            float f3 = this.LIZIZ;
            if (f < f3 && f2 >= f3) {
                this.LJIIJJI = this.LJIIJ;
            }
            if (f >= f3 && f2 < f3) {
                this.LJIIJJI = this.LJIIIZ;
            }
            this.LIZLLL = f2;
            LJIIIIZZ(f, f2);
        }
    }

    private final void LJIIIIZZ(float f, float f2) {
        Disposable disposable;
        Disposable disposable2 = this.LJIIIIZZ;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LJIIIIZZ) != null) {
            disposable.dispose();
        }
        this.LJIIIIZZ = Observable.interval(33L, TimeUnit.MILLISECONDS).doOnSubscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 347), 155)).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS0S0100506_15(600L, this, 280L, 1.0f, 1.3f, 480L, 120L, 1.3f, 1.0f, 280L, f, f2, 0), 155));
    }

    public final float LJFF(float f, float f2, float f3) {
        return f2 + ((f3 - f2) * this.LJIILJJIL.getInterpolation(f));
    }

    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    public void LIZIZ(C661070Ppe subLayerCanvas, C661150Ppm config, long j) {
        Intrinsics.checkNotNullParameter(subLayerCanvas, "subLayerCanvas");
        Intrinsics.checkNotNullParameter(config, "config");
        LIZLLL(subLayerCanvas);
        LJ(subLayerCanvas);
    }
}
