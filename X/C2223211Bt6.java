package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ttreader.tttext.dyreader.JavaDrawerCallback;
import com.ttreader.tttext.dyreader.JavaFontManager;
import com.ttreader.tttext.dyreader.TTTextDefinition;
import java.io.ByteArrayInputStream;
import java.io.IOException;

/* renamed from: X.1Bt6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2223211Bt6 {
    public final Canvas LIZ;
    public final C2222871BsY LIZIZ;
    public final JavaDrawerCallback LIZJ;
    public final Paint LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public long LJI;

    public final void LIZ(byte[] bArr) {
        this.LIZJ.OnPreDrawBuffer(bArr);
        C21749519xS c21749519xS = new C21749519xS(new ByteArrayInputStream(bArr));
        while (c21749519xS.available() > 0) {
            try {
                LIZIZ(c21749519xS);
            } catch (Throwable th) {
                this.LIZJ.HandleDrawException(th);
                return;
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:44:0x00a9. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0144  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Paint LIZJ(X.C21749519xS r6) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2223211Bt6.LIZJ(X.19xS):android.graphics.Paint");
    }

    public final void LIZIZ(C21749519xS c21749519xS) throws IOException {
        TTTextDefinition.FontWeight fontWeight;
        TTTextDefinition.FontStyle fontStyle;
        switch (C2223251BtA.LIZ[TTTextDefinition.LIZLLL[c21749519xS.LIZIZ()].ordinal()]) {
            case 3:
                this.LIZ.save();
                break;
            case 4:
                this.LIZ.restore();
                break;
            case 6:
                this.LIZ.translate(c21749519xS.readFloat() * C2223181Bt3.LIZ, c21749519xS.readFloat() * C2223181Bt3.LIZ);
                break;
            case 7:
                this.LIZ.scale(c21749519xS.readFloat(), c21749519xS.readFloat());
                break;
            case 8:
                this.LIZ.rotate(c21749519xS.readFloat());
                break;
            case 9:
                this.LIZ.skew(c21749519xS.readFloat() * C2223181Bt3.LIZ, c21749519xS.readFloat() * C2223181Bt3.LIZ);
                break;
            case 10:
                this.LIZ.clipRect(c21749519xS.readFloat() * C2223181Bt3.LIZ, c21749519xS.readFloat() * C2223181Bt3.LIZ, c21749519xS.readFloat() * C2223181Bt3.LIZ, c21749519xS.readFloat() * C2223181Bt3.LIZ);
                break;
            case 11:
                c21749519xS.readFloat();
                c21749519xS.readFloat();
                c21749519xS.readFloat();
                c21749519xS.readFloat();
                break;
            case 12:
                int i = c21749519xS.readInt();
                float f = c21749519xS.readFloat() * C2223181Bt3.LIZ;
                float f2 = c21749519xS.readFloat() * C2223181Bt3.LIZ;
                float f3 = c21749519xS.readFloat() * C2223181Bt3.LIZ;
                float f4 = c21749519xS.readFloat() * C2223181Bt3.LIZ;
                Paint paint = new Paint();
                paint.setColor(i);
                paint.setStyle(Paint.Style.FILL);
                this.LIZ.drawRect(f, f2, f3, f4, paint);
                break;
            case 13:
                c21749519xS.readFloat();
                c21749519xS.readFloat();
                c21749519xS.readFloat();
                c21749519xS.readFloat();
                c21749519xS.readFloat();
                c21749519xS.readFloat();
                c21749519xS.readInt();
                LIZJ(c21749519xS);
                break;
            case 14:
                this.LIZ.drawLine(c21749519xS.readFloat() * C2223181Bt3.LIZ, c21749519xS.readFloat() * C2223181Bt3.LIZ, c21749519xS.readFloat() * C2223181Bt3.LIZ, c21749519xS.readFloat() * C2223181Bt3.LIZ, LIZJ(c21749519xS));
                break;
            case 15:
                c21749519xS.readFloat();
                c21749519xS.readFloat();
                c21749519xS.readFloat();
                c21749519xS.readFloat();
                LIZJ(c21749519xS);
                break;
            case 16:
                Path path = new Path();
                LIZLLL(path, c21749519xS);
                path.close();
                this.LIZ.drawPath(path, LIZJ(c21749519xS));
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                this.LIZ.drawRect(c21749519xS.readFloat() * C2223181Bt3.LIZ, c21749519xS.readFloat() * C2223181Bt3.LIZ, c21749519xS.readFloat() * C2223181Bt3.LIZ, c21749519xS.readFloat() * C2223181Bt3.LIZ, LIZJ(c21749519xS));
                break;
            case 18:
                this.LIZ.drawText(c21749519xS.LIZ(), c21749519xS.readFloat() * C2223181Bt3.LIZ, c21749519xS.readFloat() * C2223181Bt3.LIZ, LIZJ(c21749519xS));
                break;
            case 19:
                c21749519xS.readFloat();
                c21749519xS.readFloat();
                c21749519xS.readFloat();
                c21749519xS.readFloat();
                c21749519xS.readFloat();
                c21749519xS.readFloat();
                c21749519xS.readFloat();
                LIZJ(c21749519xS);
                break;
            case 20:
                c21749519xS.readInt();
                break;
            case 21:
                int i2 = c21749519xS.readInt();
                byte[] bArr = new byte[i2];
                c21749519xS.read(bArr, 0, i2);
                float f5 = c21749519xS.readFloat() * C2223181Bt3.LIZ;
                float f6 = c21749519xS.readFloat() * C2223181Bt3.LIZ;
                float f7 = c21749519xS.readFloat() * C2223181Bt3.LIZ;
                float f8 = c21749519xS.readFloat() * C2223181Bt3.LIZ;
                Paint paintLIZJ = LIZJ(c21749519xS);
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArr, 0, i2);
                this.LIZ.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray, new Rect(0, 0, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray.getHeight()), new Rect((int) f5, (int) f6, (int) f7, (int) f8), paintLIZJ);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                this.LIZ.drawCircle(c21749519xS.readFloat() * C2223181Bt3.LIZ, c21749519xS.readFloat() * C2223181Bt3.LIZ, c21749519xS.readFloat() * C2223181Bt3.LIZ, LIZJ(c21749519xS));
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                long j = c21749519xS.readLong();
                int i3 = c21749519xS.readInt();
                for (int i4 = 0; i4 < i3; i4++) {
                    c21749519xS.readInt();
                    c21749519xS.readFloat();
                }
                c21749519xS.readFloat();
                Paint paintLIZJ2 = LIZJ(c21749519xS);
                int i5 = (int) j;
                if (this.LJ) {
                    fontWeight = TTTextDefinition.FontWeight.kBold_700;
                } else {
                    fontWeight = TTTextDefinition.FontWeight.kNormal_400;
                }
                if (this.LJFF) {
                    fontStyle = TTTextDefinition.FontStyle.kItalic;
                } else {
                    fontStyle = TTTextDefinition.FontStyle.kNormal;
                }
                JavaFontManager.ApplyFont(paintLIZJ2, i5, fontWeight, fontStyle);
                break;
            case 24:
                int i6 = c21749519xS.readInt();
                byte[] bArr2 = new byte[i6];
                c21749519xS.read(bArr2, 0, i6);
                float f9 = c21749519xS.readFloat() * C2223181Bt3.LIZ;
                float f10 = c21749519xS.readFloat() * C2223181Bt3.LIZ;
                float f11 = c21749519xS.readFloat() * C2223181Bt3.LIZ;
                float f12 = c21749519xS.readFloat() * C2223181Bt3.LIZ;
                float f13 = c21749519xS.readFloat() * C2223181Bt3.LIZ;
                float f14 = c21749519xS.readFloat() * C2223181Bt3.LIZ;
                float f15 = c21749519xS.readFloat() * C2223181Bt3.LIZ;
                float f16 = c21749519xS.readFloat() * C2223181Bt3.LIZ;
                Paint paintLIZJ3 = LIZJ(c21749519xS);
                this.LIZ.drawBitmap(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArr2, 0, i6), new Rect((int) f9, (int) f10, (int) f11, (int) f12), new Rect((int) f13, (int) f14, (int) f15, (int) f16), paintLIZJ3);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                int i7 = c21749519xS.readInt();
                float f17 = c21749519xS.readFloat() * C2223181Bt3.LIZ;
                float f18 = c21749519xS.readFloat() * C2223181Bt3.LIZ;
                float f19 = c21749519xS.readFloat() * C2223181Bt3.LIZ;
                float f20 = c21749519xS.readFloat() * C2223181Bt3.LIZ;
                LIZJ(c21749519xS);
                JavaDrawerCallback javaDrawerCallback = this.LIZJ;
                if (javaDrawerCallback != null) {
                    javaDrawerCallback.DrawRunDelegate(this.LIZ, this.LIZIZ.LJFF(i7), new Rect((int) f17, (int) f18, (int) f19, (int) f20));
                    break;
                }
                break;
            case 26:
                int i8 = c21749519xS.readInt();
                float f21 = c21749519xS.readFloat() * C2223181Bt3.LIZ;
                float f22 = c21749519xS.readFloat() * C2223181Bt3.LIZ;
                float f23 = c21749519xS.readFloat() * C2223181Bt3.LIZ;
                float f24 = c21749519xS.readFloat() * C2223181Bt3.LIZ;
                LIZJ(c21749519xS);
                JavaDrawerCallback javaDrawerCallback2 = this.LIZJ;
                if (javaDrawerCallback2 != null) {
                    javaDrawerCallback2.DrawBackgroundDelegate(this.LIZIZ.LJFF(i8), new Rect((int) f21, (int) f22, (int) (f21 + f23), (int) (f22 + f24)));
                    break;
                }
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                int i9 = c21749519xS.readInt();
                JavaDrawerCallback javaDrawerCallback3 = this.LIZJ;
                if (javaDrawerCallback3 != null) {
                    javaDrawerCallback3.DrawTexture(i9);
                    break;
                }
                break;
        }
    }

    public static void LIZLLL(Path path, C21749519xS c21749519xS) throws IOException {
        int i = C2223251BtA.LIZJ[TTTextDefinition.LJ[c21749519xS.LIZIZ()].ordinal()];
        int i2 = 0;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            int i3 = c21749519xS.readInt();
                            while (i2 < i3) {
                                LIZLLL(path, c21749519xS);
                                i2++;
                            }
                            return;
                        }
                        return;
                    }
                    path.moveTo(c21749519xS.readFloat() * C2223181Bt3.LIZ, c21749519xS.readFloat() * C2223181Bt3.LIZ);
                    return;
                }
                int i4 = c21749519xS.readInt();
                PointF[] pointFArr = new PointF[i4];
                for (int i5 = 0; i5 < i4; i5++) {
                    pointFArr[i5] = new PointF(c21749519xS.readFloat() * C2223181Bt3.LIZ, c21749519xS.readFloat() * C2223181Bt3.LIZ);
                }
                if (i4 == 2) {
                    PointF pointF = pointFArr[0];
                    float f = pointF.x;
                    float f2 = pointF.y;
                    PointF pointF2 = pointFArr[1];
                    path.quadTo(f, f2, pointF2.x, pointF2.y);
                    return;
                }
                if (i4 >= 3) {
                    PointF pointF3 = pointFArr[0];
                    float f3 = pointF3.x;
                    float f4 = pointF3.y;
                    PointF pointF4 = pointFArr[1];
                    float f5 = pointF4.x;
                    float f6 = pointF4.y;
                    PointF pointF5 = pointFArr[2];
                    path.cubicTo(f3, f4, f5, f6, pointF5.x, pointF5.y);
                    return;
                }
                return;
            }
            c21749519xS.readFloat();
            c21749519xS.readFloat();
            c21749519xS.readFloat();
            c21749519xS.readFloat();
            c21749519xS.readFloat();
            c21749519xS.readFloat();
            c21749519xS.readFloat();
            return;
        }
        int i6 = c21749519xS.readInt();
        while (i2 < i6) {
            path.lineTo(c21749519xS.readFloat() * C2223181Bt3.LIZ, c21749519xS.readFloat() * C2223181Bt3.LIZ);
            i2++;
        }
    }

    public C2223211Bt6(Canvas canvas, C2222871BsY c2222871BsY, JavaDrawerCallback javaDrawerCallback) {
        Paint paint = new Paint();
        this.LIZLLL = paint;
        this.LIZ = canvas;
        this.LIZIZ = c2222871BsY;
        this.LIZJ = javaDrawerCallback;
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeWidth(0.0f);
        paint.setColor(0);
        paint.setTextSize(0.0f);
        this.LJ = false;
        this.LJFF = false;
        paint.setAntiAlias(true);
    }
}
