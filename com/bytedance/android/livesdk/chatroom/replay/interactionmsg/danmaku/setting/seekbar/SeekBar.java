package com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.setting.seekbar;

import X.C0X29;
import X.C2370311Hjm;
import Y.AUListenerS234S0100000_52;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.setting.seekbar.RangeSeekBar;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.setting.seekbar.SeekBar;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.text.DecimalFormat;
import t.TimonTransmit;

/* loaded from: classes49.dex */
public final class SeekBar {
    public int LIZ;
    public int LIZIZ;
    public boolean LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public float LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public int LJIILJJIL;
    public int LJIILL;
    public int LJIILLIIL;
    public int LJIIZILJ;
    public int LJIJ;
    public int LJIJI;
    public float LJIJJ;
    public int LJIJJLI;
    public int LJIL;
    public int LJJ;
    public int LJJI;
    public float LJJIFFI;
    public float LJJII;
    public boolean LJJIII;
    public final boolean LJJIIJ;
    public Bitmap LJJIIJZLJL;
    public Bitmap LJJIIZ;
    public Bitmap LJJIIZI;
    public ValueAnimator LJJIJ;
    public String LJJIJIIJI;
    public boolean LJJIJIIJIL;
    public final RangeSeekBar LJJIJL;
    public String LJJIJLIJ;
    public DecimalFormat LJJJIL;
    public int LJJJJ;
    public int LJJJJI;
    public boolean LJJIJIL = true;
    public final Path LJJIL = new Path();
    public final Rect LJJIZ = new Rect();
    public final Rect LJJJ = new Rect();
    public final Paint LJJJI = new Paint(1);

    public final Context LIZJ() {
        return this.LJJIJL.getContext();
    }

    public final float LJFF() {
        return this.LJIJI * this.LJIJJ;
    }

    public final float LJI() {
        return this.LJIJ * this.LJIJJ;
    }

    public final Resources LJ() {
        if (LIZJ() != null) {
            return LIZJ().getResources();
        }
        return null;
    }

    public final void LJII() {
        int i = this.LJI;
        if (i != 0) {
            this.LJI = i;
            this.LJJIIZI = BitmapFactory.decodeResource(LJ(), i);
        }
        LJIIL(this.LJIILLIIL, this.LJIJ, this.LJIJI);
        int i2 = this.LJIIZILJ;
        int i3 = this.LJIJ;
        int i4 = this.LJIJI;
        if (i2 != 0 && LJ() != null) {
            this.LJIIZILJ = i2;
            this.LJJIIZ = C0X29.LIZJ(i3, i4, LJ().getDrawable(i2, null));
        }
    }

    public final void LJIIIIZZ() {
        this.LJJJJ = this.LJIJ;
        this.LJJJJI = this.LJIJI;
        if (this.LIZLLL == -1) {
            this.LIZLLL = C0X29.LJ(this.LJIIIIZZ, "8").height() + this.LJIILJJIL + this.LJIILL;
        }
        if (this.LJII <= 0) {
            this.LJII = this.LJIJ / 4;
        }
    }

    public final void LJIIIZ() {
        ValueAnimator valueAnimator = this.LJJIJ;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.LJJII, 0.0f);
        this.LJJIJ = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS234S0100000_52(this, 0));
            TimonTransmit.android_animation_Animator_addListener(this.LJJIJ, new AnimatorListenerAdapter() { // from class: X.1Hjn
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    SeekBar seekBar = this.a;
                    seekBar.LJJII = 0.0f;
                    RangeSeekBar rangeSeekBar = seekBar.LJJIJL;
                    if (rangeSeekBar != null) {
                        rangeSeekBar.invalidate();
                    }
                }
            });
            this.LJJIJ.start();
        }
    }

    public final int LIZLLL() {
        int i;
        int iHeight = this.LIZLLL;
        if (iHeight > 0) {
            if (this.LJJIIZI != null) {
                i = this.LJFF;
            } else {
                iHeight += this.LJII;
                i = this.LJFF;
            }
        } else if (this.LJJIIZI != null) {
            iHeight = C0X29.LJ(this.LJIIIIZZ, "8").height() + this.LJIILJJIL + this.LJIILL;
            i = this.LJFF;
        } else {
            iHeight = C0X29.LJ(this.LJIIIIZZ, "8").height() + this.LJIILJJIL + this.LJIILL + this.LJFF;
            i = this.LJII;
        }
        return iHeight + i;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000b A[PHI: r1
      0x000b: PHI (r1v1 float) = (r1v0 float), (r1v2 float) binds: [B:3:0x0003, B:5:0x0009] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(float r3) {
        /*
            r2 = this;
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto Lb
            r1 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto Lc
        Lb:
            r3 = r1
        Lc:
            r2.LJJIFFI = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.setting.seekbar.SeekBar.LJIILIIL(float):void");
    }

    public final void LJIIJJI(boolean z) {
        int i = this.LIZ;
        if (i != 0) {
            if (i != 1) {
                if (i != 2 && i != 3) {
                    return;
                }
                this.LJJIII = true;
                return;
            }
            this.LJJIII = false;
            return;
        }
        this.LJJIII = z;
    }

    public final void LIZIZ(Canvas canvas) {
        int iWidth;
        int iHeight;
        int i;
        if (!this.LJJIJIL) {
            return;
        }
        canvas.save();
        canvas.translate(((int) (this.LJJIJL.getProgressWidth() * this.LJJIFFI)) + this.LJIJJLI, 0.0f);
        Paint paint = this.LJJJI;
        String str = this.LJJIJIIJI;
        C2370311Hjm[] rangeSeekBarState = this.LJJIJL.getRangeSeekBarState();
        if (TextUtils.isEmpty(str)) {
            if (this.LJJIIJ) {
                DecimalFormat decimalFormat = this.LJJJIL;
                if (decimalFormat != null) {
                    str = decimalFormat.format(rangeSeekBarState[0].LIZIZ);
                } else {
                    str = rangeSeekBarState[0].LIZ;
                }
            } else {
                DecimalFormat decimalFormat2 = this.LJJJIL;
                if (decimalFormat2 != null) {
                    str = decimalFormat2.format(rangeSeekBarState[1].LIZIZ);
                } else {
                    str = rangeSeekBarState[1].LIZ;
                }
            }
        }
        String str2 = this.LJJIJLIJ;
        if (str2 != null) {
            str = String.format(str2, str);
        }
        if (this.LJJIII && !TextUtils.isEmpty(str)) {
            paint.setTextSize(this.LJIIIIZZ);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(this.LJIIJJI);
            paint.getTextBounds(str, 0, str.length(), this.LJJIZ);
            int iWidth2 = this.LJJIZ.width() + this.LJIIL + this.LJIILIIL;
            int i2 = this.LJ;
            if (i2 <= iWidth2) {
                i2 = iWidth2;
            }
            int iHeight2 = this.LJJIZ.height() + this.LJIILJJIL + this.LJIILL;
            int i3 = this.LIZLLL;
            if (i3 <= iHeight2) {
                i3 = iHeight2;
            }
            Rect rect = this.LJJJ;
            int i4 = this.LJJJJ;
            int i5 = (int) ((i4 / 2.0f) - (i2 / 2.0f));
            rect.left = i5;
            rect.right = i5 + i2;
            int i6 = this.LIZIZ;
            if (i6 == 0) {
                rect.top = ((this.LJJI - this.LJJJJI) - i3) - this.LJFF;
            } else {
                rect.top = this.LJJI + ((this.LJJJJI - this.LJIJI) / 2) + this.LJFF;
            }
            int i7 = rect.top;
            int i8 = i7 + i3;
            rect.bottom = i8;
            if (this.LJJIIZI == null && this.LIZJ) {
                int i9 = i4 / 2;
                int i10 = this.LJII;
                int i11 = i9 - i10;
                int i12 = i9 + i10;
                if (i6 == 0) {
                    i = i8 - i10;
                    rect.top = i7 - i10;
                    rect.bottom = i;
                    i7 = i8;
                } else {
                    i = i7 + i10;
                    rect.top = i;
                    rect.bottom = i8 + i10;
                }
                this.LJJIL.reset();
                this.LJJIL.moveTo(i9, i7);
                float f = i;
                this.LJJIL.lineTo(i11, f);
                this.LJJIL.lineTo(i12, f);
                this.LJJIL.close();
                canvas.drawPath(this.LJJIL, paint);
            }
            int iLIZIZ = C0X29.LIZIZ(LIZJ(), 1.0f);
            int iWidth3 = (((this.LJJJ.width() / 2) - ((int) (this.LJJIJL.getProgressWidth() * this.LJJIFFI))) - this.LJJIJL.getProgressLeft()) + iLIZIZ;
            int iWidth4 = (((this.LJJJ.width() / 2) - ((int) (this.LJJIJL.getProgressWidth() * (1.0f - this.LJJIFFI)))) - this.LJJIJL.getProgressPaddingRight()) + iLIZIZ;
            if (iWidth3 > 0) {
                Rect rect2 = this.LJJJ;
                rect2.left += iWidth3;
                rect2.right += iWidth3;
            } else if (iWidth4 > 0) {
                Rect rect3 = this.LJJJ;
                rect3.left -= iWidth4;
                rect3.right -= iWidth4;
            }
            Bitmap bitmap = this.LJJIIZI;
            if (bitmap != null) {
                Rect rect4 = this.LJJJ;
                try {
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.int13.dan.set.see.Utils", "drabit", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (NinePatch.isNinePatchChunk(bitmap.getNinePatchChunk())) {
                    NinePatch.isNinePatchChunk(bitmap.getNinePatchChunk());
                    new NinePatch(bitmap, bitmap.getNinePatchChunk(), null).draw(canvas, rect4);
                } else {
                    canvas.drawBitmap(bitmap, rect4.left, rect4.top, paint);
                }
            } else if (this.LIZJ) {
                if (this.LJIIJ > 0.0f) {
                    RectF rectF = new RectF(this.LJJJ);
                    float f2 = this.LJIIJ;
                    canvas.drawRoundRect(rectF, f2, f2, paint);
                } else {
                    canvas.drawRect(this.LJJJ, paint);
                }
            }
            int i13 = this.LJIIL;
            if (i13 > 0) {
                iWidth = this.LJJJ.left + i13;
            } else {
                int i14 = this.LJIILIIL;
                if (i14 > 0) {
                    iWidth = (this.LJJJ.right - i14) - this.LJJIZ.width();
                } else {
                    iWidth = ((i2 - this.LJJIZ.width()) / 2) + this.LJJJ.left;
                }
            }
            if (this.LJIILJJIL > 0) {
                iHeight = this.LJJJ.top + this.LJJIZ.height() + this.LJIILJJIL;
            } else if (this.LJIILL > 0) {
                iHeight = (this.LJJJ.bottom - this.LJJIZ.height()) - this.LJIILL;
            } else {
                iHeight = (this.LJJJ.bottom - ((i3 - this.LJJIZ.height()) / 2)) + 1;
            }
            paint.setColor(this.LJIIIZ);
            canvas.drawText(str, iWidth, iHeight, paint);
        }
        if (this.LJJIJIIJIL) {
            Bitmap bitmap2 = this.LJJIIZ;
            if (bitmap2 != null) {
                canvas.drawBitmap(bitmap2, 0.0f, this.LJJIJL.getProgressTop() + ((this.LJJIJL.getProgressHeight() - this.LJJJJI) / 2.0f), (Paint) null);
            } else {
                this.LJJJI.setColor(-1);
                float progressTop = this.LJJIJL.getProgressTop() + ((this.LJJIJL.getProgressHeight() - this.LJIJI) / 2.0f);
                canvas.drawOval(new RectF(0.0f, progressTop, this.LJJJJ + 0.0f, this.LJJJJI + progressTop), this.LJJJI);
            }
        } else {
            Bitmap bitmap3 = this.LJJIIJZLJL;
            if (bitmap3 != null) {
                canvas.drawBitmap(bitmap3, 0.0f, this.LJJIJL.getProgressTop() + ((this.LJJIJL.getProgressHeight() - this.LJIJI) / 2.0f), (Paint) null);
            } else {
                this.LJJJI.setColor(-1);
                float progressTop2 = this.LJJIJL.getProgressTop() + ((this.LJJIJL.getProgressHeight() - this.LJIJI) / 2.0f);
                canvas.drawOval(new RectF(0.0f, progressTop2, this.LJIJ + 0.0f, this.LJIJI + progressTop2), this.LJJJI);
            }
        }
        canvas.restore();
    }

    public final boolean LIZ(float f, float f2) {
        int progressWidth = (int) (this.LJJIJL.getProgressWidth() * this.LJJIFFI);
        if (f > this.LJIJJLI + progressWidth && f < this.LJIL + progressWidth && f2 > this.LJJ && f2 < this.LJJI) {
            return true;
        }
        return false;
    }

    public final void LJIIJ(int i, int i2) {
        LJIIIIZZ();
        LJII();
        float f = i;
        this.LJIJJLI = (int) (f - (LJI() / 2.0f));
        this.LJIL = (int) (f + (LJI() / 2.0f));
        int i3 = this.LJIJI / 2;
        this.LJJ = i2 - i3;
        this.LJJI = i2 + i3;
    }

    public final void LJIIL(int i, int i2, int i3) {
        if (i != 0 && LJ() != null && i2 > 0 && i3 > 0) {
            this.LJIILLIIL = i;
            this.LJJIIJZLJL = C0X29.LIZJ(i2, i3, LJ().getDrawable(i, null));
        }
    }

    public SeekBar(RangeSeekBar rangeSeekBar, AttributeSet attributeSet, boolean z) {
        this.LJJIJL = rangeSeekBar;
        this.LJJIIJ = z;
        TypedArray typedArrayObtainStyledAttributes = LIZJ().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040b49, R.attr.__res_0x7f040b4c, R.attr.__res_0x7f040b4e, R.attr.__res_0x7f040b50, R.attr.__res_0x7f040b51, R.attr.__res_0x7f040b52, R.attr.__res_0x7f040b55, R.attr.__res_0x7f040b56, R.attr.__res_0x7f040b57, R.attr.__res_0x7f040b58, R.attr.__res_0x7f040b59, R.attr.__res_0x7f040b5c, R.attr.__res_0x7f040b5e, R.attr.__res_0x7f040b5f, R.attr.__res_0x7f040b61, R.attr.__res_0x7f040b64, R.attr.__res_0x7f040b65, R.attr.__res_0x7f040b66, R.attr.__res_0x7f040b67, R.attr.__res_0x7f040b68, R.attr.__res_0x7f040b6b, R.attr.__res_0x7f040b6c, R.attr.__res_0x7f040b6e, R.attr.__res_0x7f040b6f, R.attr.__res_0x7f040b70, R.attr.__res_0x7f040b71, R.attr.__res_0x7f040b72, R.attr.__res_0x7f040b73, R.attr.__res_0x7f040b74, R.attr.__res_0x7f040b75, R.attr.__res_0x7f040b76, R.attr.__res_0x7f040b77, R.attr.__res_0x7f040b79, R.attr.__res_0x7f040b7a, R.attr.__res_0x7f040b7b, R.attr.__res_0x7f040b7c, R.attr.__res_0x7f040b7d, R.attr.__res_0x7f040b7e, R.attr.__res_0x7f040b7f, R.attr.__res_0x7f040b80, R.attr.__res_0x7f040b81, R.attr.__res_0x7f040b82, R.attr.__res_0x7f040b83, R.attr.__res_0x7f040b84, R.attr.__res_0x7f040b85, R.attr.__res_0x7f040b86, R.attr.__res_0x7f040b87, R.attr.__res_0x7f040b88, R.attr.__res_0x7f040b89, R.attr.__res_0x7f040b8a});
        if (typedArrayObtainStyledAttributes != null) {
            this.LJFF = (int) typedArrayObtainStyledAttributes.getDimension(6, 0.0f);
            this.LJI = typedArrayObtainStyledAttributes.getResourceId(3, 0);
            this.LIZ = typedArrayObtainStyledAttributes.getInt(12, 1);
            this.LIZIZ = typedArrayObtainStyledAttributes.getInt(14, 0);
            this.LIZJ = typedArrayObtainStyledAttributes.getBoolean(4, true);
            this.LIZLLL = typedArrayObtainStyledAttributes.getLayoutDimension(5, -1);
            this.LJ = typedArrayObtainStyledAttributes.getLayoutDimension(16, -1);
            this.LJIIIIZZ = (int) typedArrayObtainStyledAttributes.getDimension(15, C0X29.LIZIZ(LIZJ(), 14.0f));
            this.LJIIIZ = typedArrayObtainStyledAttributes.getColor(13, -1);
            this.LJIIJJI = typedArrayObtainStyledAttributes.getColor(2, -65536);
            this.LJIIL = (int) typedArrayObtainStyledAttributes.getDimension(8, 0.0f);
            this.LJIILIIL = (int) typedArrayObtainStyledAttributes.getDimension(9, 0.0f);
            this.LJIILJJIL = (int) typedArrayObtainStyledAttributes.getDimension(10, 0.0f);
            this.LJIILL = (int) typedArrayObtainStyledAttributes.getDimension(7, 0.0f);
            this.LJII = (int) typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
            this.LJIILLIIL = typedArrayObtainStyledAttributes.getResourceId(36, 0);
            this.LJIIZILJ = typedArrayObtainStyledAttributes.getResourceId(38, 0);
            this.LJIJ = (int) typedArrayObtainStyledAttributes.getDimension(40, C0X29.LIZIZ(LIZJ(), 26.0f));
            this.LJIJI = (int) typedArrayObtainStyledAttributes.getDimension(37, C0X29.LIZIZ(LIZJ(), 26.0f));
            this.LJIJJ = typedArrayObtainStyledAttributes.getFloat(39, 1.0f);
            this.LJIIJ = typedArrayObtainStyledAttributes.getDimension(11, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
        }
        LJII();
        LJIIIIZZ();
    }
}
