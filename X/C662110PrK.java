package X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.aweme.R;
import com.ss.bytedance.ies.videoclip.api.player.IPlayer;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PrK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C662110PrK {
    public final RectF LIZ;
    public final float LIZIZ;
    public final C660950PpS LIZJ;
    public C656340Pi1 LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final Bitmap LJI;
    public final C660940PpR LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final Bitmap LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public final int LJIILJJIL;
    public final Rect LJIILL;
    public final RectF LJIILLIIL;
    public final RectF LJIIZILJ;
    public final RectF LJIJ;
    public int LJIJI;
    public final C662540Ps1 LJIJJ;
    public boolean LJIJJLI;
    public float LJIL;
    public boolean LJJ;
    public long LJJI;
    public final int LJJIFFI;
    public Bitmap LJJII;
    public final RectF LJJIII;
    public final RectF LJJIIJ;
    public boolean LJJIIJZLJL;
    public Bitmap LJJIIZ;
    public float LJJIIZI;
    public final RectF LJJIJ;
    public final RectF LJJIJIIJI;
    public Bitmap LJJIJIIJIL;
    public Bitmap LJJIJIL;
    public Bitmap LJJIJL;
    public Bitmap LJJIJLIJ;
    public Bitmap LJJIL;
    public final Interpolator LJJIZ;
    public final Interpolator LJJJ;
    public final C662030PrC LJJJI;
    public final float LJJJIL;
    public final Rect LJJJJ;
    public final float LJJJJI;
    public final Rect LJJJJIZL;
    public final float LJJJJJ;
    public final int LJJJJJL;
    public final TextPaint LJJJJL;
    public int LJJJJLI;
    public long LJJJJLL;
    public final List<Bitmap> LJJJJZ;
    public final List<Bitmap> LJJJJZI;
    public final List<Bitmap> LJJJLIIL;
    public final List<Bitmap> LJJJLL;
    public final List<Pair<Integer, Integer>> LJJJLZIJ;
    public final SecureRandom LJJJZ;
    public final int LJJL;
    public final int LJJLI;
    public final int LJJLIIIIJ;
    public final int LJJLIIIJ;
    public final int LJJLIIIJILLIZJL;
    public long LJJLIIIJJI;
    public final float LJJLIIIJJIZ;
    public float LJJLIIIJL;
    public final CopyOnWriteArrayList<C662020PrB> LJJLIIIJLJLI;
    public C2376211HtI LJJLIIIJLLLLLLLZ;
    public C2376211HtI LJJLIIJ;
    public C2376141HtB LJJLIL;
    public C2376211HtI LJJLJ;
    public C2376211HtI LJJLJLI;
    public C2376211HtI LJJLL;

    private final int LJIJI() {
        return 4;
    }

    public void LIZ(C660360PoV context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public void LJJIFFI(IPlayer.PlayerStatus playerStatus) {
    }

    private final Bitmap LJJI() {
        return this.LJJIJLIJ;
    }

    private final int LJIILJJIL() {
        return C668970Q5s.LJIJJLI();
    }

    private final PointF LJJ() {
        float f = this.LJJLIIIJJIZ;
        int i = this.LJJL;
        return new PointF(f - i, this.LJJLIIIJL - i);
    }

    private final void LJJIIZ() {
        C2376211HtI c2376211HtI = this.LJJLJ;
        if (c2376211HtI != null && c2376211HtI.LIZJ()) {
            return;
        }
        C2376211HtI c2376211HtI2 = this.LJJLJLI;
        if (c2376211HtI2 != null && c2376211HtI2.LIZJ()) {
            return;
        }
        LJJIJL();
    }

    private final int LJFF() {
        boolean z;
        float f;
        int i;
        int iLIZ = this.LJIIJJI;
        int i2 = this.LJIIL % this.LJ;
        this.LJIIL = i2 + 1;
        if (i2 != 0) {
            z = false;
        } else {
            z = true;
        }
        C656340Pi1 c656340Pi1 = this.LIZLLL;
        if (c656340Pi1 != null) {
            f = c656340Pi1.LIZ;
        } else {
            f = -1.0f;
        }
        C660950PpS c660950PpS = this.LIZJ;
        if (f >= c660950PpS.LIZIZ && f <= c660950PpS.LIZ) {
            this.LJIILIIL = 0;
        } else {
            int i3 = this.LJIILIIL + 1;
            this.LJIILIIL = i3;
            if (i3 < this.LJFF) {
                return iLIZ;
            }
        }
        if (z) {
            iLIZ = c660950PpS.LIZ((int) f) - this.LJIILJJIL;
            if (!this.LJIJJLI && (i = this.LJIIJJI) != iLIZ) {
                this.LJIJJLI = true;
                LJJIJIIJIL(i, iLIZ);
            }
        }
        return iLIZ;
    }

    private final void LJJIIZI() {
        C2376211HtI c2376211HtI = this.LJJLIIIJLLLLLLLZ;
        if (c2376211HtI != null) {
            c2376211HtI.cancel();
        }
        C2376211HtI c2376211HtI2 = this.LJJLIIJ;
        if (c2376211HtI2 != null) {
            c2376211HtI2.cancel();
        }
        float f = this.LJIL;
        final float f2 = 0.0f;
        if (f <= 0.0f) {
            f2 = 1.0f;
        }
        C2376211HtI c2376211HtILJJI = C2376211HtI.LJJI(f, f2);
        this.LJJLIIIJLLLLLLLZ = c2376211HtILJJI;
        c2376211HtILJJI.v = true;
        c2376211HtILJJI.LJJIIJ(500L);
        C2376211HtI c2376211HtI3 = this.LJJLIIIJLLLLLLLZ;
        if (c2376211HtI3 != null) {
            c2376211HtI3.LJIILIIL(new InterfaceC662580Ps5() { // from class: X.0Prq
                @Override // X.InterfaceC662580Ps5
                public final void LIZ(C2376211HtI c2376211HtI4) {
                    Float f3;
                    Object objLJIJJLI = c2376211HtI4.LJIJJLI();
                    if ((objLJIJJLI instanceof Float) && (f3 = (Float) objLJIJJLI) != null) {
                        this.LIZ.LJIL = f3.floatValue();
                    }
                }
            });
        }
        C2376211HtI c2376211HtI4 = this.LJJLIIIJLLLLLLLZ;
        if (c2376211HtI4 != null) {
            c2376211HtI4.LIZ(new AbstractC662570Ps4() { // from class: X.0Prz
                @Override // X.AbstractC662570Ps4, X.InterfaceC2376201HtH
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC2376201HtH
                public final void LIZLLL(AbstractC2376131HtA abstractC2376131HtA) {
                    C662110PrK c662110PrK = this.LIZ;
                    c662110PrK.LJJ = false;
                    c662110PrK.LJIL = f2;
                }
            });
        }
        C2376211HtI c2376211HtI5 = this.LJJLIIIJLLLLLLLZ;
        if (c2376211HtI5 != null) {
            c2376211HtI5.LJIIJJI();
        }
    }

    private final void LJJIJ() {
        C2376211HtI c2376211HtI = this.LJJLIIIJLLLLLLLZ;
        if (c2376211HtI != null) {
            c2376211HtI.cancel();
        }
        C2376211HtI c2376211HtI2 = this.LJJLIIJ;
        if (c2376211HtI2 != null) {
            c2376211HtI2.cancel();
        }
        C2376211HtI c2376211HtILJJI = C2376211HtI.LJJI(this.LJIL, 0.0f);
        this.LJJLIIJ = c2376211HtILJJI;
        c2376211HtILJJI.v = true;
        c2376211HtILJJI.LJJIIJ(500L);
        C2376211HtI c2376211HtI3 = this.LJJLIIJ;
        if (c2376211HtI3 != null) {
            c2376211HtI3.LJIILIIL(new InterfaceC662580Ps5() { // from class: X.0Prr
                @Override // X.InterfaceC662580Ps5
                public final void LIZ(C2376211HtI c2376211HtI4) {
                    Float f;
                    Object objLJIJJLI = c2376211HtI4.LJIJJLI();
                    if ((objLJIJJLI instanceof Float) && (f = (Float) objLJIJJLI) != null) {
                        this.LIZ.LJIL = f.floatValue();
                    }
                }
            });
        }
        C2376211HtI c2376211HtI4 = this.LJJLIIJ;
        if (c2376211HtI4 != null) {
            c2376211HtI4.LIZ(new AbstractC662570Ps4() { // from class: X.0Ps0
                @Override // X.AbstractC662570Ps4, X.InterfaceC2376201HtH
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC2376201HtH
                public final void LIZLLL(AbstractC2376131HtA abstractC2376131HtA) {
                    C662110PrK c662110PrK = this.LIZ;
                    c662110PrK.LJJ = false;
                    c662110PrK.LJIL = 0.0f;
                }
            });
        }
        C2376211HtI c2376211HtI5 = this.LJJLIIJ;
        if (c2376211HtI5 != null) {
            c2376211HtI5.LJIIJJI();
        }
    }

    private final void LJJIJL() {
        C2376211HtI c2376211HtILJJI = C2376211HtI.LJJI(0.0f, 1.0f);
        c2376211HtILJJI.v = true;
        c2376211HtILJJI.LJJIIJ(2000L);
        c2376211HtILJJI.LJIIIZ(new LinearInterpolator());
        c2376211HtILJJI.LJIILIIL(new InterfaceC662580Ps5() { // from class: X.0Prt
            @Override // X.InterfaceC662580Ps5
            public final void LIZ(C2376211HtI c2376211HtI) {
                Float f;
                Object objLJIJJLI = c2376211HtI.LJIJJLI();
                if ((objLJIJJLI instanceof Float) && (f = (Float) objLJIJJLI) != null) {
                    this.LIZ.LJJIIZI = f.floatValue();
                }
            }
        });
        c2376211HtILJJI.LIZ(new AbstractC662570Ps4() { // from class: X.0Prw
            @Override // X.InterfaceC2376201HtH
            public final void LIZLLL(AbstractC2376131HtA abstractC2376131HtA) {
                C2376211HtI c2376211HtI;
                C662110PrK c662110PrK = this.LIZ;
                if (c662110PrK.LJJIIJZLJL && (c2376211HtI = c662110PrK.LJJLJLI) != null) {
                    c2376211HtI.LJIIJJI();
                }
            }
        });
        this.LJJLJ = c2376211HtILJJI;
        C2376211HtI c2376211HtILJJI2 = C2376211HtI.LJJI(1.0f, 0.0f);
        c2376211HtILJJI2.v = true;
        c2376211HtILJJI2.LJJIIJ(2000L);
        c2376211HtILJJI2.LJIIIZ(new LinearInterpolator());
        c2376211HtILJJI2.LJIILIIL(new InterfaceC662580Ps5() { // from class: X.0Pru
            @Override // X.InterfaceC662580Ps5
            public final void LIZ(C2376211HtI c2376211HtI) {
                Float f;
                Object objLJIJJLI = c2376211HtI.LJIJJLI();
                if ((objLJIJJLI instanceof Float) && (f = (Float) objLJIJJLI) != null) {
                    this.LIZ.LJJIIZI = f.floatValue();
                }
            }
        });
        c2376211HtILJJI2.LIZ(new AbstractC662570Ps4() { // from class: X.0Prx
            @Override // X.InterfaceC2376201HtH
            public final void LIZLLL(AbstractC2376131HtA abstractC2376131HtA) {
                C2376211HtI c2376211HtI;
                C662110PrK c662110PrK = this.LIZ;
                if (c662110PrK.LJJIIJZLJL && (c2376211HtI = c662110PrK.LJJLJ) != null) {
                    c2376211HtI.LJIIJJI();
                }
            }
        });
        this.LJJLJLI = c2376211HtILJJI2;
        C2376211HtI c2376211HtI = this.LJJLJ;
        if (c2376211HtI != null) {
            c2376211HtI.LJIIJJI();
        }
    }

    public final void LJJII() {
        this.LIZLLL = null;
        this.LJIIJJI = 0;
        this.LJIIL = 0;
        this.LJIILIIL = 0;
        this.LJJJJLI = -1;
        this.LJJJJLL = 0L;
        this.LJIL = 0.0f;
        this.LJJI = 0L;
        Iterator<C662020PrB> it = this.LJJLIIIJLJLI.iterator();
        while (it.hasNext()) {
            C662020PrB next = it.next();
            next.getClass();
            C2376141HtB c2376141HtB = next.LJIIIZ;
            if (c2376141HtB != null) {
                c2376141HtB.cancel();
            }
        }
        this.LJJLIIIJLJLI.clear();
        this.LJJIIZI = 0.0f;
        this.LJJ = false;
        this.LJJI = 0L;
        this.LJIJJLI = false;
        this.LJJIIJZLJL = false;
        C662030PrC c662030PrC = this.LJJJI;
        c662030PrC.LIZLLL = null;
        c662030PrC.LJ = null;
        c662030PrC.LJFF = 0.0f;
        c662030PrC.LJI = 0.0f;
        c662030PrC.LJII = 0.0f;
        c662030PrC.LJIIIIZZ = 0;
        c662030PrC.LJIIIZ = 0.0f;
        c662030PrC.LJIIJJI = 0.0f;
        c662030PrC.LJIIL = 0.0f;
        c662030PrC.LJIILIIL = 0.0f;
        C2376211HtI c2376211HtI = this.LJJLIIIJLLLLLLLZ;
        if (c2376211HtI != null) {
            c2376211HtI.cancel();
        }
        C2376211HtI c2376211HtI2 = this.LJJLIIJ;
        if (c2376211HtI2 != null) {
            c2376211HtI2.cancel();
        }
        C2376141HtB c2376141HtB2 = this.LJJLIL;
        if (c2376141HtB2 != null) {
            c2376141HtB2.cancel();
        }
        C2376211HtI c2376211HtI3 = this.LJJLJ;
        if (c2376211HtI3 != null) {
            c2376211HtI3.cancel();
        }
        C2376211HtI c2376211HtI4 = this.LJJLJLI;
        if (c2376211HtI4 != null) {
            c2376211HtI4.cancel();
        }
        C2376211HtI c2376211HtI5 = this.LJJLL;
        if (c2376211HtI5 != null) {
            c2376211HtI5.cancel();
        }
    }

    public final void LJJIJLIJ(C656340Pi1 scoreInfo) {
        Intrinsics.checkNotNullParameter(scoreInfo, "scoreInfo");
        this.LIZLLL = scoreInfo;
    }

    private final void LJIIJ(C661070Ppe c661070Ppe) {
        Bitmap bitmap;
        if (this.LJIL > 0.0f && (bitmap = this.LJJII) != null) {
            RectF rectF = this.LJJIII;
            rectF.left = 0.0f;
            rectF.top = 0.0f;
            rectF.right = bitmap.getWidth();
            rectF.bottom = bitmap.getHeight();
            RectF rectF2 = this.LJJIIJ;
            rectF2.left = 0.0f;
            RectF rectF3 = this.LIZ;
            rectF2.top = rectF3.top;
            rectF2.right = this.LIZIZ;
            rectF2.bottom = rectF3.bottom;
            C662540Ps1 c662540Ps1 = this.LJIJJ;
            c662540Ps1.LIZ = this.LJIL;
            c661070Ppe.LIZ.LJ(bitmap, this.LJJIII, rectF2, c662540Ps1);
        }
    }

    private final List<Bitmap> LJIJJ(Integer num) {
        if (num != null) {
            if (num.intValue() != 1 && num.intValue() != 2) {
                if (num.intValue() == 3) {
                    if (this.LJJIIJZLJL) {
                        return this.LJJJJZI;
                    }
                    return this.LJJJLIIL;
                }
            } else {
                return this.LJJJLL;
            }
        }
        return this.LJJJJZ;
    }

    private final void LIZJ(C661070Ppe c661070Ppe) {
        int iIntValue;
        C656340Pi1 c656340Pi1 = this.LIZLLL;
        if (c656340Pi1 == null) {
            return;
        }
        Integer num = c656340Pi1.LJFF;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        int i = c656340Pi1.LJI;
        int i2 = this.LJJJJLI;
        int i3 = c656340Pi1.LJ;
        if (i2 != i3 && c656340Pi1.LIZLLL > 0.0f && i3 >= 0) {
            if (iIntValue == 3) {
                if (!this.LJJIIJZLJL && i >= C668970Q5s.LJIL()) {
                    this.LJJIIJZLJL = true;
                }
            } else if (iIntValue != 3 && this.LJJIIJZLJL && i < C668970Q5s.LJIL()) {
                this.LJJIIJZLJL = false;
            }
            if (this.LJJIIJZLJL) {
                LJJIIZ();
            } else {
                C2376211HtI c2376211HtI = this.LJJLJ;
                if (c2376211HtI != null) {
                    c2376211HtI.cancel();
                }
                C2376211HtI c2376211HtI2 = this.LJJLJLI;
                if (c2376211HtI2 != null) {
                    c2376211HtI2.cancel();
                }
                this.LJJIIZI = 0.0f;
            }
            LJJIJIL(Integer.valueOf(iIntValue), i);
            this.LJJJJLI = c656340Pi1.LJ;
            this.LJIJI = iIntValue;
        }
        LJIIIIZZ(c661070Ppe);
        LJIIL(c661070Ppe);
    }

    private final void LJIIIIZZ(C661070Ppe c661070Ppe) {
        Bitmap bitmap;
        if (this.LJJIIZI > 0.0f && (bitmap = this.LJJIIZ) != null) {
            RectF rectF = this.LJJIJ;
            rectF.left = 0.0f;
            rectF.top = 0.0f;
            rectF.right = bitmap.getWidth();
            rectF.bottom = bitmap.getHeight();
            RectF rectF2 = this.LJJIJIIJI;
            RectF rectF3 = this.LIZ;
            rectF2.left = rectF3.left;
            rectF2.top = rectF3.top;
            rectF2.right = rectF3.right;
            rectF2.bottom = rectF3.bottom;
            C662540Ps1 c662540Ps1 = this.LJIJJ;
            c662540Ps1.LIZ = this.LJJIIZI;
            c661070Ppe.LIZ.LJ(bitmap, this.LJJIJ, rectF2, c662540Ps1);
        }
    }

    public final Bitmap LJJIL(Bitmap bitmap) {
        if (bitmap.getHeight() <= this.LIZ.height()) {
            return bitmap;
        }
        float fHeight = this.LIZ.height();
        C653560PdX.LIZ.getClass();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale((((bitmap.getWidth() / bitmap.getHeight()) * fHeight) * 1.0f) / width, (fHeight * 1.0f) / height);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, width, height, matrix, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    private final void LJIIJJI(C661070Ppe c661070Ppe) {
        Bitmap bitmap;
        Iterator<C662020PrB> it = this.LJJLIIIJLJLI.iterator();
        while (it.hasNext()) {
            C662020PrB next = it.next();
            if (next != null && (bitmap = next.LIZIZ) != null) {
                try {
                    float f = this.LIZ.top;
                    float fFloatValue = next.LIZJ.getFirst().floatValue() * next.LJI;
                    float fFloatValue2 = next.LIZJ.getSecond().floatValue() * next.LJII;
                    float f2 = next.LJ;
                    float f3 = fFloatValue / 2.0f;
                    float f4 = (next.LJFF - (fFloatValue2 / 2.0f)) + f;
                    RectF rectF = new RectF(f2 - f3, f4, f2 + f3, fFloatValue2 + f4);
                    this.LJIJJ.LIZ = next.LJIIIIZZ;
                    c661070Ppe.LIZ.LJ(bitmap, new RectF(0.0f, 0.0f, next.LIZJ.getFirst().intValue(), next.LIZJ.getSecond().intValue()), rectF, this.LJIJJ);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.sol.tem.mid1.mid5", "drapar18", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    private final void LJIIL(C661070Ppe c661070Ppe) {
        C662030PrC c662030PrC = this.LJJJI;
        Bitmap bitmap = c662030PrC.LIZLLL;
        if (bitmap != null && c662030PrC.LJII > 0.0f) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            float f = height;
            if (f < this.LIZ.height()) {
                float fHeight = (this.LIZ.height() - f) / 2.0f;
                Rect rect = this.LJJJJ;
                RectF rectF = this.LIZ;
                int i = (int) (rectF.right - this.LJJJIL);
                rect.right = i;
                int i2 = (int) (rectF.top + fHeight);
                rect.top = i2;
                rect.left = i - width;
                rect.bottom = i2 + height;
            } else {
                Rect rect2 = this.LJJJJ;
                RectF rectF2 = this.LIZ;
                int i3 = (int) (rectF2.right - this.LJJJIL);
                rect2.right = i3;
                rect2.top = (int) rectF2.top;
                rect2.left = i3 - width;
                rect2.bottom = (int) rectF2.bottom;
            }
            int iWidth = this.LJJJJ.width();
            int iHeight = this.LJJJJ.height();
            float f2 = iWidth;
            C662030PrC c662030PrC2 = this.LJJJI;
            float f3 = c662030PrC2.LJFF * f2;
            float f4 = iHeight;
            float f5 = c662030PrC2.LJI * f4;
            RectF rectF3 = c662030PrC2.LIZIZ;
            Rect rect3 = this.LJJJJ;
            float f6 = rect3.left;
            rectF3.left = ((f2 - f3) / 2.0f) + f6;
            float f7 = rect3.top;
            rectF3.top = ((f4 - f5) / 2.0f) + f7;
            rectF3.right = f6 + f3;
            rectF3.bottom = f7 + f5;
            this.LJIJJ.LIZ = c662030PrC2.LJII;
            c662030PrC2.LIZ.set(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
            C662030PrC c662030PrC3 = this.LJJJI;
            Bitmap bitmap2 = c662030PrC3.LJ;
            if (bitmap2 != null && c662030PrC3.LJIILIIL > 0.0f) {
                c662030PrC3.LIZJ.set(0.0f, 0.0f, bitmap2.getWidth(), bitmap2.getHeight());
                C662540Ps1 c662540Ps1 = this.LJIJJ;
                C662030PrC c662030PrC4 = this.LJJJI;
                c662540Ps1.LIZ = c662030PrC4.LJIILIIL;
                c661070Ppe.LIZ.LJ(bitmap2, c662030PrC4.LIZJ, c662030PrC4.LIZIZ, c662540Ps1);
            }
            C1H1H c1h1h = c661070Ppe.LIZ;
            C662030PrC c662030PrC5 = this.LJJJI;
            c1h1h.LJ(bitmap, c662030PrC5.LIZ, c662030PrC5.LIZIZ, this.LJIJJ);
        }
        C662030PrC c662030PrC6 = this.LJJJI;
        int i4 = c662030PrC6.LJIIIIZZ;
        if (i4 > 0) {
            float f8 = c662030PrC6.LJIIJ;
            if (f8 > 0.0f) {
                LJIIIZ(c661070Ppe, f8, i4, c662030PrC6.LJIIIZ);
            }
            C662030PrC c662030PrC7 = this.LJJJI;
            float f9 = c662030PrC7.LJIIL;
            if (f9 > 0.0f) {
                LJIIIZ(c661070Ppe, f9, c662030PrC7.LJIIIIZZ, c662030PrC7.LJIIJJI);
            }
        }
    }

    private final void LJIILIIL(C661070Ppe c661070Ppe) {
        float f = this.LJIIJJI + this.LIZ.top;
        int width = this.LJI.getWidth();
        int height = this.LJI.getHeight();
        int width2 = this.LJIIJ.getWidth();
        int height2 = this.LJIIJ.getHeight();
        float f2 = this.LIZIZ;
        RectF rectF = this.LIZ;
        c661070Ppe.LIZ.LJFF(f2, rectF.top, f2, rectF.bottom, this.LJII);
        Rect rect = this.LJIILL;
        rect.left = 0;
        rect.top = 0;
        rect.right = width;
        rect.bottom = height;
        RectF rectF2 = this.LJIILLIIL;
        float f3 = this.LIZIZ;
        float f4 = width;
        float f5 = f3 - (f4 / 2.0f);
        rectF2.left = f5;
        rectF2.top = f;
        rectF2.right = f5 + f4;
        rectF2.bottom = height + f;
        float f6 = this.LJIL;
        if (f6 > 0.0f) {
            RectF rectF3 = this.LJIIZILJ;
            rectF3.left = 0.0f;
            rectF3.top = 0.0f;
            rectF3.right = width2;
            rectF3.bottom = height2;
            float f7 = this.LJIIIIZZ;
            float f8 = f3 - f7;
            RectF rectF4 = this.LJIJ;
            rectF4.left = f8;
            int i = this.LJIIIZ;
            float f9 = f + ((height - i) / 2.0f);
            rectF4.top = f9;
            rectF4.right = f8 + f7;
            rectF4.bottom = f9 + i;
            C662540Ps1 c662540Ps1 = this.LJIJJ;
            c662540Ps1.LIZ = f6;
            c661070Ppe.LIZ.LJ(this.LJIIJ, rectF3, rectF4, c662540Ps1);
        }
        c661070Ppe.LIZ.LIZLLL(this.LJI, this.LJIILL, this.LJIILLIIL);
    }

    private final int LJIIZILJ(int i, int i2) {
        return (int) Math.sqrt((i * i) + (i2 * i2));
    }

    private final double LJIILLIIL(PointF pointF, PointF pointF2) {
        float f = pointF.x;
        float f2 = pointF2.x;
        float f3 = (f - f2) * (f - f2);
        float f4 = pointF.y;
        float f5 = pointF2.y;
        return Math.sqrt(f3 + ((f4 - f5) * (f4 - f5)));
    }

    private final void LJ(C661070Ppe c661070Ppe, int i) {
        C656340Pi1 c656340Pi1 = this.LIZLLL;
        if (c656340Pi1 != null) {
            float f = c656340Pi1.LIZ;
            if (f > 0.0f) {
                float f2 = c656340Pi1.LIZIZ;
                if (f2 > 0.0f) {
                    float fAbs = Math.abs(f - f2);
                    int i2 = C660820PpF.LIZ;
                    if (fAbs <= C660820PpF.LJII) {
                        long j = this.LJJJJLL % C660820PpF.LJIIIZ;
                        this.LJJJJLL = 1 + j;
                        if (j == 0) {
                            LJJIJIIJI(i, Integer.valueOf(this.LJIJI));
                        }
                    }
                }
            }
        }
        LJIIJJI(c661070Ppe);
    }

    private final PointF LJIILL(PointF pointF, PointF pointF2) {
        int iNextInt;
        float f = pointF.x - pointF2.x;
        int i = (int) ((pointF.y - pointF2.y) + 1);
        if (i > 0) {
            iNextInt = this.LJJJZ.nextInt(i);
        } else {
            iNextInt = 0;
        }
        float f2 = pointF2.x + (f / 2);
        int i2 = this.LJJL;
        return new PointF(f2 - i2, (pointF2.y + iNextInt) - i2);
    }

    private final Bitmap LJIJ(Integer num, boolean z) {
        if (num != null) {
            if (num.intValue() == 1) {
                return this.LJJIJIIJIL;
            }
            if (num.intValue() == 2) {
                return this.LJJIJIL;
            }
            if (num.intValue() == 3) {
                if (z) {
                    return this.LJJIJL;
                }
                return this.LJJIL;
            }
            return null;
        }
        return null;
    }

    private final void LJJIJIL(Integer num, int i) {
        Bitmap bitmapLJIJ = LJIJ(num, this.LJJIIJZLJL);
        if (num != null) {
            if (num.intValue() != 1 && num.intValue() != 2) {
                if (num.intValue() == 3) {
                    if (i >= C668970Q5s.LJIL()) {
                        LJJIII(bitmapLJIJ, LJJI(), i);
                        return;
                    } else if (i > 1) {
                        LJJIIJZLJL(bitmapLJIJ, i);
                        return;
                    } else {
                        LJJIIJ(bitmapLJIJ, 2.0f, 1.0f);
                        return;
                    }
                }
                return;
            }
            LJJIIJ(bitmapLJIJ, 1.6f, 1.0f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void LIZLLL(X.C661070Ppe r7, long r8) {
        /*
            r6 = this;
            X.0Pi1 r0 = r6.LIZLLL
            if (r0 != 0) goto L5
            return
        L5:
            float r5 = r0.LIZ
            float r4 = r0.LIZIZ
            r1 = 0
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            r2 = 1
            r3 = 0
            if (r0 <= 0) goto L31
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 <= 0) goto L31
            float r5 = r5 - r4
            float r1 = java.lang.Math.abs(r5)
            int r0 = X.C660820PpF.LIZ
            int r0 = X.C660820PpF.LJII
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 > 0) goto L31
            boolean r0 = r6.LJJ
            if (r0 != 0) goto L2d
            r6.LJJ = r2
            r6.LJJI = r8
            r6.LJJIIZI()
        L2d:
            r6.LJIIJ(r7)
            return
        L31:
            boolean r0 = r6.LJJ
            if (r0 == 0) goto L2d
            long r0 = r6.LJJI
            long r8 = r8 - r0
            int r0 = r6.LJJIFFI
            long r1 = (long) r0
            int r0 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r0 < 0) goto L2d
            r6.LJJ = r3
            r6.LJJIJ()
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C662110PrK.LIZLLL(X.0Ppe, long):void");
    }

    private final void LJJIJIIJIL(final int i, final int i2) {
        long jMax = 100;
        if (i <= i2) {
            jMax = Math.max((long) (Math.abs(i - i2) * 4.0f), 100L);
        }
        C2376211HtI c2376211HtILJJI = C2376211HtI.LJJI(0.0f, 1.0f);
        c2376211HtILJJI.v = true;
        c2376211HtILJJI.LJJIIJ(jMax);
        c2376211HtILJJI.LJIIIZ(new LinearInterpolator());
        c2376211HtILJJI.LJIILIIL(new InterfaceC662580Ps5() { // from class: X.0Prs
            @Override // X.InterfaceC662580Ps5
            public final void LIZ(C2376211HtI c2376211HtI) {
                Float f;
                Object objLJIJJLI = c2376211HtI.LJIJJLI();
                if ((objLJIJJLI instanceof Float) && (f = (Float) objLJIJJLI) != null) {
                    this.LIZ.LJIIJJI = (int) (i + ((i2 - r3) * f.floatValue()));
                }
            }
        });
        c2376211HtILJJI.LIZ(new AbstractC662570Ps4() { // from class: X.0Ps3
            @Override // X.AbstractC662570Ps4, X.InterfaceC2376201HtH
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC2376201HtH
            public final void LIZLLL(AbstractC2376131HtA abstractC2376131HtA) {
                this.LIZ.LJIJJLI = false;
            }
        });
        this.LJJLL = c2376211HtILJJI;
        c2376211HtILJJI.LJIIJJI();
    }

    private final void LJJIIJZLJL(Bitmap bitmap, int i) {
        C2376141HtB c2376141HtB = this.LJJLIL;
        if (c2376141HtB != null && c2376141HtB.LIZJ()) {
            this.LJJJI.LIZLLL = null;
            C2376141HtB c2376141HtB2 = this.LJJLIL;
            if (c2376141HtB2 != null) {
                c2376141HtB2.cancel();
            }
        }
        C662030PrC c662030PrC = this.LJJJI;
        c662030PrC.LIZLLL = bitmap;
        c662030PrC.LJIIIIZZ = i;
        C2376211HtI c2376211HtILJJI = C2376211HtI.LJJI(0.0f, 1.0f);
        c2376211HtILJJI.v = true;
        c2376211HtILJJI.LJJIIJ(300L);
        c2376211HtILJJI.LJIIIZ(new LinearInterpolator());
        c2376211HtILJJI.LJIILIIL(new InterfaceC662580Ps5() { // from class: X.0PrZ
            @Override // X.InterfaceC662580Ps5
            public final void LIZ(C2376211HtI c2376211HtI) {
                Float f;
                Object objLJIJJLI = c2376211HtI.LJIJJLI();
                if ((objLJIJJLI instanceof Float) && (f = (Float) objLJIJJLI) != null) {
                    this.LIZ.LJJJI.LJIIJ = f.floatValue();
                }
            }
        });
        C2376211HtI c2376211HtILJJI2 = C2376211HtI.LJJI(2.0f, 1.0f);
        c2376211HtILJJI2.v = true;
        c2376211HtILJJI2.LJJIIJ(300L);
        c2376211HtILJJI2.LJIIIZ(PathInterpolatorCompat.create(0.63f, 0.0f, 0.8f, 1.0f));
        c2376211HtILJJI2.LJIILIIL(new InterfaceC662580Ps5() { // from class: X.0Pra
            @Override // X.InterfaceC662580Ps5
            public final void LIZ(C2376211HtI c2376211HtI) {
                Float f;
                Object objLJIJJLI = c2376211HtI.LJIJJLI();
                if ((objLJIJJLI instanceof Float) && (f = (Float) objLJIJJLI) != null) {
                    this.LIZ.LJJJI.LJIIIZ = f.floatValue();
                }
            }
        });
        C2376211HtI c2376211HtILJJI3 = C2376211HtI.LJJI(1.0f, 1.3f);
        c2376211HtILJJI3.v = true;
        c2376211HtILJJI3.LJJIIZ(150L);
        c2376211HtILJJI3.LJJIIJ(90L);
        c2376211HtILJJI3.LJIIIZ(PathInterpolatorCompat.create(0.33f, 0.0f, 0.67f, 1.0f));
        c2376211HtILJJI3.LJIILIIL(new InterfaceC662580Ps5() { // from class: X.0PrV
            @Override // X.InterfaceC662580Ps5
            public final void LIZ(C2376211HtI c2376211HtI) {
                Float f;
                Object objLJIJJLI = c2376211HtI.LJIJJLI();
                if ((objLJIJJLI instanceof Float) && (f = (Float) objLJIJJLI) != null) {
                    C662110PrK c662110PrK = this.LIZ;
                    float fFloatValue = f.floatValue();
                    C662030PrC c662030PrC2 = c662110PrK.LJJJI;
                    c662030PrC2.LJFF = fFloatValue;
                    c662030PrC2.LJI = fFloatValue;
                }
            }
        });
        C2376211HtI c2376211HtILJJI4 = C2376211HtI.LJJI(1.3f, 1.0f);
        c2376211HtILJJI4.v = true;
        c2376211HtILJJI4.LJJIIZ(270L);
        c2376211HtILJJI4.LJJIIJ(80L);
        c2376211HtILJJI4.LJIIIZ(PathInterpolatorCompat.create(0.33f, 0.0f, 0.67f, 1.0f));
        c2376211HtILJJI4.LJIILIIL(new InterfaceC662580Ps5() { // from class: X.0PrW
            @Override // X.InterfaceC662580Ps5
            public final void LIZ(C2376211HtI c2376211HtI) {
                Float f;
                Object objLJIJJLI = c2376211HtI.LJIJJLI();
                if ((objLJIJJLI instanceof Float) && (f = (Float) objLJIJJLI) != null) {
                    C662110PrK c662110PrK = this.LIZ;
                    float fFloatValue = f.floatValue();
                    C662030PrC c662030PrC2 = c662110PrK.LJJJI;
                    c662030PrC2.LJFF = fFloatValue;
                    c662030PrC2.LJI = fFloatValue;
                }
            }
        });
        C2376211HtI c2376211HtILJJI5 = C2376211HtI.LJJI(0.0f, 1.0f);
        c2376211HtILJJI5.v = true;
        c2376211HtILJJI5.LJJIIJ(300L);
        c2376211HtILJJI5.LJIIIZ(new LinearInterpolator());
        c2376211HtILJJI5.LJIILIIL(new InterfaceC662580Ps5() { // from class: X.0Prn
            @Override // X.InterfaceC662580Ps5
            public final void LIZ(C2376211HtI c2376211HtI) {
                Float f;
                Object objLJIJJLI = c2376211HtI.LJIJJLI();
                if ((objLJIJJLI instanceof Float) && (f = (Float) objLJIJJLI) != null) {
                    this.LIZ.LJJJI.LJII = f.floatValue();
                }
            }
        });
        C2376211HtI c2376211HtILJJI6 = C2376211HtI.LJJI(1.3f, 1.0f);
        c2376211HtILJJI6.v = true;
        c2376211HtILJJI6.LJJIIZ(270L);
        c2376211HtILJJI6.LJJIIJ(80L);
        c2376211HtILJJI6.LJIIIZ(PathInterpolatorCompat.create(0.33f, 0.0f, 0.67f, 1.0f));
        c2376211HtILJJI6.LJIILIIL(new InterfaceC662580Ps5() { // from class: X.0PrX
            @Override // X.InterfaceC662580Ps5
            public final void LIZ(C2376211HtI c2376211HtI) {
                Float f;
                Object objLJIJJLI = c2376211HtI.LJIJJLI();
                if ((objLJIJJLI instanceof Float) && (f = (Float) objLJIJJLI) != null) {
                    C662110PrK c662110PrK = this.LIZ;
                    float fFloatValue = f.floatValue();
                    C662030PrC c662030PrC2 = c662110PrK.LJJJI;
                    c662030PrC2.LJFF = fFloatValue;
                    c662030PrC2.LJI = fFloatValue;
                }
            }
        });
        C2376211HtI c2376211HtILJJI7 = C2376211HtI.LJJI(1.0f, 0.0f);
        c2376211HtILJJI7.v = true;
        c2376211HtILJJI7.LJJIIZ(1300L);
        c2376211HtILJJI7.LJJIIJ(200L);
        c2376211HtILJJI7.LJIIIZ(PathInterpolatorCompat.create(0.17f, 0.17f, 0.67f, 1.0f));
        c2376211HtILJJI7.LJIILIIL(new InterfaceC662580Ps5() { // from class: X.0PrY
            @Override // X.InterfaceC662580Ps5
            public final void LIZ(C2376211HtI c2376211HtI) {
                Float f;
                Object objLJIJJLI = c2376211HtI.LJIJJLI();
                if ((objLJIJJLI instanceof Float) && (f = (Float) objLJIJJLI) != null) {
                    this.LIZ.LJJJI.LJIIJ = f.floatValue();
                }
            }
        });
        C2376211HtI c2376211HtILJJI8 = C2376211HtI.LJJI(1.0f, 0.0f);
        c2376211HtILJJI8.v = true;
        c2376211HtILJJI8.LJJIIZ(1300L);
        c2376211HtILJJI8.LJJIIJ(200L);
        c2376211HtILJJI8.LJIIIZ(PathInterpolatorCompat.create(0.17f, 0.17f, 0.67f, 1.0f));
        c2376211HtILJJI8.LJIILIIL(new InterfaceC662580Ps5() { // from class: X.0Prm
            @Override // X.InterfaceC662580Ps5
            public final void LIZ(C2376211HtI c2376211HtI) {
                Float f;
                Object objLJIJJLI = c2376211HtI.LJIJJLI();
                if ((objLJIJJLI instanceof Float) && (f = (Float) objLJIJJLI) != null) {
                    this.LIZ.LJJJI.LJII = f.floatValue();
                }
            }
        });
        C2376141HtB c2376141HtB3 = this.LJJLIL;
        if (c2376141HtB3 != null) {
            c2376141HtB3.LJIILL(c2376211HtILJJI, c2376211HtILJJI2, c2376211HtILJJI3, c2376211HtILJJI5, c2376211HtILJJI4, c2376211HtILJJI6, c2376211HtILJJI7, c2376211HtILJJI8);
        }
        C2376141HtB c2376141HtB4 = this.LJJLIL;
        if (c2376141HtB4 != null) {
            c2376141HtB4.LJIIJJI();
        }
    }

    private final void LJJIJIIJI(int i, Integer num) {
        int iLJIJI;
        boolean zNextBoolean;
        int i2;
        int i3;
        long j;
        if (this.LJJIIJZLJL) {
            iLJIJI = LJIILJJIL();
        } else {
            iLJIJI = LJIJI();
        }
        if (this.LJJLIIIJLJLI.size() >= iLJIJI) {
            return;
        }
        this.LJJLIIIJL = i;
        List<Bitmap> listLJIJJ = LJIJJ(num);
        int iNextInt = this.LJJJZ.nextInt(listLJIJJ.size());
        int iNextInt2 = this.LJJJZ.nextInt(((ArrayList) this.LJJJLZIJ).size());
        if (this.LJJIIJZLJL) {
            zNextBoolean = this.LJJJZ.nextBoolean();
        } else {
            zNextBoolean = true;
        }
        if (this.LJJIIJZLJL) {
            i2 = this.LJJLIIIJ;
            i3 = this.LJJLIIIJILLIZJL;
        } else {
            i2 = this.LJJLI;
            i3 = this.LJJLIIIIJ;
        }
        final PointF pointFLJJ = LJJ();
        final PointF pointFLJIL = LJIL(zNextBoolean, i2, i3);
        final PointF pointFLJIILL = LJIILL(pointFLJJ, pointFLJIL);
        if (this.LJJIIJZLJL) {
            j = 2500;
        } else {
            j = 2000;
        }
        long jLJIILLIIL = (long) ((LJIILLIIL(pointFLJJ, pointFLJIL) / LJIIZILJ(i2, i3)) * j);
        this.LJJLIIIJJI = jLJIILLIIL;
        long j2 = jLJIILLIIL / 3;
        long j3 = jLJIILLIIL / 5;
        final C662020PrB c662020PrB = new C662020PrB();
        c662020PrB.LIZIZ = listLJIJJ.get(iNextInt);
        Pair<Integer, Integer> pair = (Pair) ((ArrayList) this.LJJJLZIJ).get(iNextInt2);
        Intrinsics.checkNotNullParameter(pair, "<set-?>");
        c662020PrB.LIZJ = pair;
        c662020PrB.LJ = pointFLJJ.x;
        c662020PrB.LJFF = pointFLJJ.y;
        c662020PrB.LJI = 0.0f;
        c662020PrB.LJII = 0.0f;
        c662020PrB.LJIIIIZZ = 0.0f;
        this.LJJLIIIJLJLI.add(c662020PrB);
        final C2376141HtB c2376141HtB = new C2376141HtB();
        long j4 = this.LJJLIIIJJI - j3;
        C2376211HtI c2376211HtILJJI = C2376211HtI.LJJI(0.0f, 1.0f);
        c2376211HtILJJI.LJJIIJ(j2);
        c2376211HtILJJI.v = true;
        c2376211HtILJJI.LJIILIIL(new InterfaceC662580Ps5() { // from class: X.0Pro
            @Override // X.InterfaceC662580Ps5
            public final void LIZ(C2376211HtI c2376211HtI) {
                Float f;
                Object objLJIJJLI = c2376211HtI.LJIJJLI();
                if ((objLJIJJLI instanceof Float) && (f = (Float) objLJIJJLI) != null) {
                    C662020PrB c662020PrB2 = c662020PrB;
                    float fFloatValue = f.floatValue();
                    c662020PrB2.LJI = fFloatValue;
                    c662020PrB2.LJII = fFloatValue;
                    c662020PrB2.LJIIIIZZ = fFloatValue;
                }
            }
        });
        C2376211HtI c2376211HtILJJI2 = C2376211HtI.LJJI(1.0f, 0.0f);
        c2376211HtILJJI2.LJJIIJ(j3);
        c2376211HtILJJI2.LJJIIZ(j4);
        c2376211HtILJJI2.v = true;
        c2376211HtILJJI2.LJIILIIL(new InterfaceC662580Ps5() { // from class: X.0Prp
            @Override // X.InterfaceC662580Ps5
            public final void LIZ(C2376211HtI c2376211HtI) {
                Float f;
                Object objLJIJJLI = c2376211HtI.LJIJJLI();
                if ((objLJIJJLI instanceof Float) && (f = (Float) objLJIJJLI) != null) {
                    C662020PrB c662020PrB2 = c662020PrB;
                    float fFloatValue = f.floatValue();
                    c662020PrB2.LJI = fFloatValue;
                    c662020PrB2.LJII = fFloatValue;
                    c662020PrB2.LJIIIIZZ = fFloatValue;
                }
            }
        });
        C2376211HtI c2376211HtILJJI3 = C2376211HtI.LJJI(0.0f, 1.0f);
        c2376211HtILJJI3.LJJIIJ(this.LJJLIIIJJI);
        c2376211HtILJJI3.v = true;
        c2376211HtILJJI3.LJIILIIL(new InterfaceC662580Ps5() { // from class: X.0PrT
            @Override // X.InterfaceC662580Ps5
            public final void LIZ(C2376211HtI c2376211HtI) {
                Float f;
                Object objLJIJJLI = c2376211HtI.LJIJJLI();
                if ((objLJIJJLI instanceof Float) && (f = (Float) objLJIJJLI) != null) {
                    C662110PrK c662110PrK = this.LIZ;
                    PointF pointF = pointFLJJ;
                    PointF pointF2 = pointFLJIILL;
                    PointF pointF3 = pointFLJIL;
                    C662020PrB c662020PrB2 = c662020PrB;
                    PointF pointFLIZIZ = c662110PrK.LIZIZ(f.floatValue(), pointF, pointF2, pointF3);
                    c662020PrB2.LJ = pointFLIZIZ.x;
                    c662020PrB2.LJFF = pointFLIZIZ.y;
                }
            }
        });
        c2376141HtB.LIZ(new AbstractC662570Ps4() { // from class: X.0Prv
            @Override // X.AbstractC662570Ps4, X.InterfaceC2376201HtH
            public final void LIZIZ() {
                this.LJJLIIIJLJLI.remove(c662020PrB);
            }

            @Override // X.AbstractC662570Ps4, X.InterfaceC2376201HtH
            public final void LIZJ(AbstractC2376131HtA abstractC2376131HtA) {
                c662020PrB.LJIIIZ = c2376141HtB;
            }

            @Override // X.InterfaceC2376201HtH
            public final void LIZLLL(AbstractC2376131HtA abstractC2376131HtA) {
                this.LJJLIIIJLJLI.remove(c662020PrB);
            }
        });
        c2376141HtB.LJIILL(c2376211HtILJJI, c2376211HtILJJI2, c2376211HtILJJI3);
        c2376141HtB.LJIIJJI();
    }

    private final PointF LJIL(boolean z, int i, int i2) {
        float f;
        int iNextInt = this.LJJJZ.nextInt((i * 2) / 3);
        int iNextInt2 = this.LJJJZ.nextInt(i2);
        if (z) {
            f = ((this.LJJLIIIJL - i2) + iNextInt2) - this.LJJL;
        } else {
            f = this.LJJLIIIJL + i2 + iNextInt2 + this.LJJL;
        }
        return new PointF(((this.LJJLIIIJJIZ - i) + iNextInt) - this.LJJL, f);
    }

    private final void LJJIIJ(Bitmap bitmap, final float f, final float f2) {
        C2376141HtB c2376141HtB = this.LJJLIL;
        if (c2376141HtB != null && c2376141HtB.LIZJ()) {
            return;
        }
        this.LJJJI.LIZLLL = bitmap;
        this.LJJLIL = new C2376141HtB();
        C2376211HtI c2376211HtILJJI = C2376211HtI.LJJI(0.0f, 1.0f);
        c2376211HtILJJI.v = true;
        c2376211HtILJJI.LJJIIJ(200L);
        c2376211HtILJJI.LJIILIIL(new InterfaceC662580Ps5() { // from class: X.0PrL
            @Override // X.InterfaceC662580Ps5
            public final void LIZ(C2376211HtI c2376211HtI) {
                Float f3;
                Object objLJIJJLI = c2376211HtI.LJIJJLI();
                if ((objLJIJJLI instanceof Float) && (f3 = (Float) objLJIJJLI) != null) {
                    C662110PrK c662110PrK = this.LIZ;
                    float f4 = f;
                    float f5 = f2;
                    float fFloatValue = f3.floatValue();
                    float interpolation = c662110PrK.LJJIZ.getInterpolation(fFloatValue);
                    float interpolation2 = c662110PrK.LJJJ.getInterpolation(fFloatValue);
                    C662030PrC c662030PrC = c662110PrK.LJJJI;
                    c662030PrC.LJII = 1.0f * interpolation;
                    float f6 = f4 + ((f5 - f4) * interpolation2);
                    c662030PrC.LJFF = f6;
                    c662030PrC.LJI = f6;
                }
            }
        });
        C2376211HtI c2376211HtILJJI2 = C2376211HtI.LJJI(0.0f, 1.0f);
        c2376211HtILJJI2.v = true;
        c2376211HtILJJI2.LJJIIJ(200L);
        c2376211HtILJJI2.LJJIIZ(1500L);
        c2376211HtILJJI2.LJIILIIL(new InterfaceC662580Ps5() { // from class: X.0Prl
            @Override // X.InterfaceC662580Ps5
            public final void LIZ(C2376211HtI c2376211HtI) {
                Float f3;
                Object objLJIJJLI = c2376211HtI.LJIJJLI();
                if ((objLJIJJLI instanceof Float) && (f3 = (Float) objLJIJJLI) != null) {
                    this.LIZ.LJJJI.LJII = 1 - f3.floatValue();
                }
            }
        });
        C2376141HtB c2376141HtB2 = this.LJJLIL;
        if (c2376141HtB2 != null) {
            c2376141HtB2.LIZ(new AbstractC662570Ps4() { // from class: X.0Pry
                @Override // X.InterfaceC2376201HtH
                public final void LIZLLL(AbstractC2376131HtA abstractC2376131HtA) {
                    this.LIZ.LJJJI.LIZLLL = null;
                }
            });
        }
        C2376141HtB c2376141HtB3 = this.LJJLIL;
        if (c2376141HtB3 != null) {
            c2376141HtB3.LJIILL(c2376211HtILJJI, c2376211HtILJJI2);
        }
        C2376141HtB c2376141HtB4 = this.LJJLIL;
        if (c2376141HtB4 != null) {
            c2376141HtB4.LJIIJJI();
        }
    }

    /* renamed from: LJII, reason: merged with bridge method [inline-methods] */
    public void LJI(C661070Ppe subLayerCanvas, C661150Ppm config, long j) {
        Intrinsics.checkNotNullParameter(subLayerCanvas, "subLayerCanvas");
        Intrinsics.checkNotNullParameter(config, "config");
        if (this.LJJJJIZL.isEmpty()) {
            Rect rect = this.LJJJJIZL;
            RectF rectF = this.LIZ;
            rect.bottom = (int) (rectF.bottom - this.LJJJJI);
            rect.right = (int) (rectF.width() - this.LJJJJI);
        }
        int iLJFF = LJFF();
        try {
            LIZJ(subLayerCanvas);
            LIZLLL(subLayerCanvas, j);
            LJ(subLayerCanvas, iLJFF);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.sol.tem.mid1.mid5", "dra", "java/lang/Exception", ProfileManager.VERSION);
        }
        LJIILIIL(subLayerCanvas);
    }

    public C662110PrK(RectF midiRect, float f, C660950PpS viewMapHelper) {
        Intrinsics.checkNotNullParameter(midiRect, "midiRect");
        Intrinsics.checkNotNullParameter(viewMapHelper, "viewMapHelper");
        this.LIZ = midiRect;
        this.LIZIZ = f;
        this.LIZJ = viewMapHelper;
        this.LJ = C668970Q5s.LJJIJ();
        this.LJFF = C668970Q5s.LJJIJIIJIL();
        this.LJIIIIZZ = 78;
        this.LJIIIZ = 15;
        this.LJIILJJIL = 15;
        this.LJIILL = new Rect();
        this.LJIILLIIL = new RectF();
        this.LJIIZILJ = new RectF();
        this.LJIJ = new RectF();
        this.LJIJJ = new C662540Ps1();
        this.LJJIFFI = 600;
        this.LJJIII = new RectF();
        this.LJJIIJ = new RectF();
        this.LJJIJ = new RectF();
        this.LJJIJIIJI = new RectF();
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.33f, 0.0f, 0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        this.LJJIZ = interpolatorCreate;
        Interpolator interpolatorCreate2 = PathInterpolatorCompat.create(0.18f, 0.0f, 0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate2, "create(...)");
        this.LJJJ = interpolatorCreate2;
        this.LJJJI = new C662030PrC();
        this.LJJJIL = 48.0f;
        this.LJJJJ = new Rect();
        this.LJJJJI = 48.0f;
        this.LJJJJIZL = new Rect();
        this.LJJJJJ = 54.0f;
        this.LJJJJJL = 15;
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        textPaint.setTextSize(54.0f);
        Typeface typefaceCreate = Typeface.create(Typeface.createFromAsset(C442650HHg.LIZ().getAssets(), "font/ttlive_ktv_midi_combo_font.ttf"), 3);
        textPaint.setColor(-1);
        textPaint.setTypeface(typefaceCreate);
        this.LJJJJL = textPaint;
        this.LJJJJLI = -1;
        this.LJJJZ = new SecureRandom();
        this.LJJL = 4;
        this.LJJLI = (int) (0.75f * f);
        this.LJJLIIIIJ = (int) (midiRect.height() * 0.53f);
        this.LJJLIIIJ = (int) (0.85f * f);
        this.LJJLIIIJILLIZJL = (int) (midiRect.height() * 0.71f);
        this.LJJLIIIJJI = 2000L;
        this.LJJLIIIJJIZ = f;
        this.LJJLIIIJLJLI = new CopyOnWriteArrayList<>();
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086de5);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(...)");
        this.LJI = bitmapDecodeResource;
        Bitmap bitmapDecodeResource2 = BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086de6);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource2, "decodeResource(...)");
        this.LJIIJ = bitmapDecodeResource2;
        C660940PpR c660940PpR = new C660940PpR();
        this.LJII = c660940PpR;
        c660940PpR.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#64ffffff");
        c660940PpR.LIZ = 1.5f;
        Bitmap bitmapDecodeResource3 = BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086de0);
        Bitmap bitmapDecodeResource4 = BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086de1);
        Bitmap bitmapDecodeResource5 = BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086de2);
        Bitmap bitmapDecodeResource6 = BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086de3);
        Bitmap bitmapDecodeResource7 = BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086de4);
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNull(bitmapDecodeResource3);
        arrayList.add(bitmapDecodeResource3);
        this.LJJJJZ = arrayList;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(bitmapDecodeResource3);
        this.LJJJLL = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(bitmapDecodeResource3);
        Intrinsics.checkNotNull(bitmapDecodeResource4);
        arrayList3.add(bitmapDecodeResource4);
        Intrinsics.checkNotNull(bitmapDecodeResource5);
        arrayList3.add(bitmapDecodeResource5);
        this.LJJJLIIL = arrayList3;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(bitmapDecodeResource3);
        arrayList4.add(bitmapDecodeResource4);
        arrayList4.add(bitmapDecodeResource5);
        Intrinsics.checkNotNull(bitmapDecodeResource6);
        arrayList4.add(bitmapDecodeResource6);
        Intrinsics.checkNotNull(bitmapDecodeResource7);
        arrayList4.add(bitmapDecodeResource7);
        arrayList4.add(bitmapDecodeResource6);
        arrayList4.add(bitmapDecodeResource7);
        arrayList4.add(bitmapDecodeResource6);
        arrayList4.add(bitmapDecodeResource7);
        this.LJJJJZI = arrayList4;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(new Pair(36, 36));
        this.LJJJLZIJ = arrayList5;
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(new LinearInterpolator());
        arrayList6.add(new AccelerateInterpolator());
        arrayList6.add(new DecelerateInterpolator());
        arrayList6.add(new AccelerateDecelerateInterpolator());
        ImageLoader.LJIJ(C661980Pr7.LIZLLL, new BaseBitmapDataSubscriber() { // from class: X.0PrQ
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
            }

            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
            public final void onNewResultImpl(Bitmap bitmap) {
                Bitmap bitmapCopy;
                if (bitmap != null && (!bitmap.isRecycled()) && (bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, false)) != null) {
                    C662110PrK c662110PrK = this.LIZ;
                    c662110PrK.LJJII = c662110PrK.LJJIL(bitmapCopy);
                }
            }
        });
        ImageLoader.LJIJ(C661980Pr7.LIZIZ, new BaseBitmapDataSubscriber() { // from class: X.0PrR
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
            }

            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
            public final void onNewResultImpl(Bitmap bitmap) {
                Bitmap bitmapCopy;
                if (bitmap != null && (!bitmap.isRecycled()) && (bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, false)) != null) {
                    C662110PrK c662110PrK = this.LIZ;
                    c662110PrK.LJJIIZ = c662110PrK.LJJIL(bitmapCopy);
                }
            }
        });
        ImageLoader.LJIJ(C661980Pr7.LJ, new BaseBitmapDataSubscriber() { // from class: X.0PrS
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
            }

            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
            public final void onNewResultImpl(Bitmap bitmap) {
                Bitmap bitmapCopy;
                if (bitmap != null && (!bitmap.isRecycled()) && (bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, false)) != null) {
                    C662110PrK c662110PrK = this.LIZ;
                    c662110PrK.LJJIJIIJIL = c662110PrK.LJJIL(bitmapCopy);
                }
            }
        });
        ImageLoader.LJIJ(C661980Pr7.LJFF, new BaseBitmapDataSubscriber() { // from class: X.0PrM
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
            }

            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
            public final void onNewResultImpl(Bitmap bitmap) {
                Bitmap bitmapCopy;
                if (bitmap != null && (!bitmap.isRecycled()) && (bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, false)) != null) {
                    C662110PrK c662110PrK = this.LIZ;
                    c662110PrK.LJJIJIL = c662110PrK.LJJIL(bitmapCopy);
                }
            }
        });
        ImageLoader.LJIJ(C661980Pr7.LIZJ, new BaseBitmapDataSubscriber() { // from class: X.0PrN
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
            }

            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
            public final void onNewResultImpl(Bitmap bitmap) {
                Bitmap bitmapCopy;
                if (bitmap != null && (!bitmap.isRecycled()) && (bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, false)) != null) {
                    C662110PrK c662110PrK = this.LIZ;
                    c662110PrK.LJJIJL = c662110PrK.LJJIL(bitmapCopy);
                }
            }
        });
        ImageLoader.LJIJ(C661980Pr7.LIZ, new BaseBitmapDataSubscriber() { // from class: X.0PrO
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
            }

            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
            public final void onNewResultImpl(Bitmap bitmap) {
                Bitmap bitmapCopy;
                if (bitmap != null && (!bitmap.isRecycled()) && (bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, false)) != null) {
                    C662110PrK c662110PrK = this.LIZ;
                    c662110PrK.LJJIJLIJ = c662110PrK.LJJIL(bitmapCopy);
                }
            }
        });
        ImageLoader.LJIJ(C661980Pr7.LJI, new BaseBitmapDataSubscriber() { // from class: X.0PrP
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
            }

            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
            public final void onNewResultImpl(Bitmap bitmap) {
                Bitmap bitmapCopy;
                if (bitmap != null && (!bitmap.isRecycled()) && (bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, false)) != null) {
                    C662110PrK c662110PrK = this.LIZ;
                    c662110PrK.LJJIL = c662110PrK.LJJIL(bitmapCopy);
                }
            }
        });
    }

    private final void LJJIII(Bitmap bitmap, Bitmap bitmap2, int i) {
        C2376141HtB c2376141HtB = this.LJJLIL;
        if (c2376141HtB != null && !c2376141HtB.LIZJ()) {
            this.LJJJI.LIZLLL = null;
            C2376141HtB c2376141HtB2 = this.LJJLIL;
            if (c2376141HtB2 != null) {
                c2376141HtB2.cancel();
            }
        }
        C662030PrC c662030PrC = this.LJJJI;
        c662030PrC.LIZLLL = bitmap;
        c662030PrC.LJIIIIZZ = i;
        c662030PrC.LJ = bitmap2;
        this.LJJLIL = new C2376141HtB();
        C2376211HtI c2376211HtILJJI = C2376211HtI.LJJI(0.0f, 1.0f);
        c2376211HtILJJI.LJJIIZ(400L);
        c2376211HtILJJI.LJJIIJ(300L);
        c2376211HtILJJI.LJIIIZ(new LinearInterpolator());
        c2376211HtILJJI.v = true;
        c2376211HtILJJI.LJIILIIL(new InterfaceC662580Ps5() { // from class: X.0Prj
            @Override // X.InterfaceC662580Ps5
            public final void LIZ(C2376211HtI c2376211HtI) {
                Float f;
                Object objLJIJJLI = c2376211HtI.LJIJJLI();
                if ((objLJIJJLI instanceof Float) && (f = (Float) objLJIJJLI) != null) {
                    this.LIZ.LJJJI.LJIIJ = f.floatValue();
                }
            }
        });
        C2376211HtI c2376211HtILJJI2 = C2376211HtI.LJJI(2.0f, 1.0f);
        c2376211HtILJJI2.LJJIIZ(400L);
        c2376211HtILJJI2.LJJIIJ(300L);
        c2376211HtILJJI2.LJIIIZ(PathInterpolatorCompat.create(0.63f, 0.0f, 0.8f, 1.0f));
        c2376211HtILJJI2.v = true;
        c2376211HtILJJI2.LJIILIIL(new InterfaceC662580Ps5() { // from class: X.0Prk
            @Override // X.InterfaceC662580Ps5
            public final void LIZ(C2376211HtI c2376211HtI) {
                Float f;
                Object objLJIJJLI = c2376211HtI.LJIJJLI();
                if ((objLJIJJLI instanceof Float) && (f = (Float) objLJIJJLI) != null) {
                    this.LIZ.LJJJI.LJIIIZ = f.floatValue();
                }
            }
        });
        C2376211HtI c2376211HtILJJI3 = C2376211HtI.LJJI(1.0f, 0.0f);
        c2376211HtILJJI3.v = true;
        c2376211HtILJJI3.LJJIIZ(1800L);
        c2376211HtILJJI3.LJJIIJ(200L);
        c2376211HtILJJI3.LJIIIZ(PathInterpolatorCompat.create(0.17f, 0.17f, 0.67f, 1.0f));
        c2376211HtILJJI3.LJIILIIL(new InterfaceC662580Ps5() { // from class: X.0Pri
            @Override // X.InterfaceC662580Ps5
            public final void LIZ(C2376211HtI c2376211HtI) {
                Float f;
                Object objLJIJJLI = c2376211HtI.LJIJJLI();
                if ((objLJIJJLI instanceof Float) && (f = (Float) objLJIJJLI) != null) {
                    this.LIZ.LJJJI.LJIIJ = f.floatValue();
                }
            }
        });
        C2376211HtI c2376211HtILJJI4 = C2376211HtI.LJJI(0.0f, 1.0f);
        c2376211HtILJJI4.v = true;
        c2376211HtILJJI4.LJJIIZ(700L);
        c2376211HtILJJI4.LJJIIJ(300L);
        c2376211HtILJJI4.LJIIIZ(new LinearInterpolator());
        c2376211HtILJJI4.LJIILIIL(new InterfaceC662580Ps5() { // from class: X.0Prg
            @Override // X.InterfaceC662580Ps5
            public final void LIZ(C2376211HtI c2376211HtI) {
                Float f;
                Object objLJIJJLI = c2376211HtI.LJIJJLI();
                if ((objLJIJJLI instanceof Float) && (f = (Float) objLJIJJLI) != null) {
                    this.LIZ.LJJJI.LJIIL = f.floatValue();
                }
            }
        });
        C2376211HtI c2376211HtILJJI5 = C2376211HtI.LJJI(1.0f, 0.0f);
        c2376211HtILJJI5.v = true;
        c2376211HtILJJI5.LJJIIZ(700L);
        c2376211HtILJJI5.LJJIIJ(300L);
        c2376211HtILJJI5.LJIIIZ(PathInterpolatorCompat.create(0.17f, 0.17f, 0.67f, 1.0f));
        c2376211HtILJJI5.LJIILIIL(new InterfaceC662580Ps5() { // from class: X.0Prf
            @Override // X.InterfaceC662580Ps5
            public final void LIZ(C2376211HtI c2376211HtI) {
                Float f;
                Object objLJIJJLI = c2376211HtI.LJIJJLI();
                if ((objLJIJJLI instanceof Float) && (f = (Float) objLJIJJLI) != null) {
                    this.LIZ.LJJJI.LJIIL = f.floatValue();
                }
            }
        });
        C2376211HtI c2376211HtILJJI6 = C2376211HtI.LJJI(2.0f, 1.0f);
        c2376211HtILJJI6.v = true;
        c2376211HtILJJI6.LJJIIZ(700L);
        c2376211HtILJJI6.LJJIIJ(300L);
        c2376211HtILJJI6.LJIIIZ(PathInterpolatorCompat.create(0.63f, 0.0f, 0.8f, 1.0f));
        c2376211HtILJJI6.LJIILIIL(new InterfaceC662580Ps5() { // from class: X.0Prh
            @Override // X.InterfaceC662580Ps5
            public final void LIZ(C2376211HtI c2376211HtI) {
                Float f;
                Object objLJIJJLI = c2376211HtI.LJIJJLI();
                if ((objLJIJJLI instanceof Float) && (f = (Float) objLJIJJLI) != null) {
                    this.LIZ.LJJJI.LJIIJJI = f.floatValue();
                }
            }
        });
        C2376211HtI c2376211HtILJJI7 = C2376211HtI.LJJI(3.0f, 1.0f);
        c2376211HtILJJI7.v = true;
        c2376211HtILJJI7.LJJIIZ(200L);
        c2376211HtILJJI7.LJJIIJ(200L);
        c2376211HtILJJI7.LJIIIZ(PathInterpolatorCompat.create(0.18f, 0.0f, 0.0f, 1.0f));
        c2376211HtILJJI7.LJIILIIL(new InterfaceC662580Ps5() { // from class: X.0PrU
            @Override // X.InterfaceC662580Ps5
            public final void LIZ(C2376211HtI c2376211HtI) {
                Float f;
                Object objLJIJJLI = c2376211HtI.LJIJJLI();
                if ((objLJIJJLI instanceof Float) && (f = (Float) objLJIJJLI) != null) {
                    C662110PrK c662110PrK = this.LIZ;
                    float fFloatValue = f.floatValue();
                    C662030PrC c662030PrC2 = c662110PrK.LJJJI;
                    c662030PrC2.LJFF = fFloatValue;
                    c662030PrC2.LJI = fFloatValue;
                }
            }
        });
        C2376211HtI c2376211HtILJJI8 = C2376211HtI.LJJI(0.0f, 1.0f);
        c2376211HtILJJI8.v = true;
        c2376211HtILJJI8.LJJIIZ(200L);
        c2376211HtILJJI8.LJJIIJ(200L);
        c2376211HtILJJI8.LJIIIZ(PathInterpolatorCompat.create(0.33f, 0.0f, 0.0f, 1.0f));
        c2376211HtILJJI8.LJIILIIL(new InterfaceC662580Ps5() { // from class: X.0Pre
            @Override // X.InterfaceC662580Ps5
            public final void LIZ(C2376211HtI c2376211HtI) {
                Float f;
                Object objLJIJJLI = c2376211HtI.LJIJJLI();
                if ((objLJIJJLI instanceof Float) && (f = (Float) objLJIJJLI) != null) {
                    this.LIZ.LJJJI.LJII = f.floatValue();
                }
            }
        });
        C2376211HtI c2376211HtILJJI9 = C2376211HtI.LJJI(1.0f, 0.0f);
        c2376211HtILJJI9.v = true;
        c2376211HtILJJI9.LJJIIZ(1800L);
        c2376211HtILJJI9.LJJIIJ(200L);
        c2376211HtILJJI9.LJIIIZ(new LinearInterpolator());
        c2376211HtILJJI9.LJIILIIL(new InterfaceC662580Ps5() { // from class: X.0Prd
            @Override // X.InterfaceC662580Ps5
            public final void LIZ(C2376211HtI c2376211HtI) {
                Float f;
                Object objLJIJJLI = c2376211HtI.LJIJJLI();
                if ((objLJIJJLI instanceof Float) && (f = (Float) objLJIJJLI) != null) {
                    this.LIZ.LJJJI.LJII = f.floatValue();
                }
            }
        });
        C2376211HtI c2376211HtILJJI10 = C2376211HtI.LJJI(0.0f, 1.0f);
        c2376211HtILJJI10.LJJIIJ(200L);
        c2376211HtILJJI10.LJIIIZ(new LinearInterpolator());
        c2376211HtILJJI10.LJIILIIL(new InterfaceC662580Ps5() { // from class: X.0Prc
            @Override // X.InterfaceC662580Ps5
            public final void LIZ(C2376211HtI c2376211HtI) {
                Float f;
                Object objLJIJJLI = c2376211HtI.LJIJJLI();
                if ((objLJIJJLI instanceof Float) && (f = (Float) objLJIJJLI) != null) {
                    this.LIZ.LJJJI.LJIILIIL = f.floatValue();
                }
            }
        });
        C2376211HtI c2376211HtILJJI11 = C2376211HtI.LJJI(1.0f, 0.0f);
        c2376211HtILJJI11.LJJIIZ(2000L);
        c2376211HtILJJI11.LJJIIJ(200L);
        c2376211HtILJJI11.LJIIIZ(new LinearInterpolator());
        c2376211HtILJJI11.LJIILIIL(new InterfaceC662580Ps5() { // from class: X.0Prb
            @Override // X.InterfaceC662580Ps5
            public final void LIZ(C2376211HtI c2376211HtI) {
                Float f;
                Object objLJIJJLI = c2376211HtI.LJIJJLI();
                if ((objLJIJJLI instanceof Float) && (f = (Float) objLJIJJLI) != null) {
                    this.LIZ.LJJJI.LJIILIIL = f.floatValue();
                }
            }
        });
        C2376141HtB c2376141HtB3 = this.LJJLIL;
        if (c2376141HtB3 != null) {
            c2376141HtB3.LJIILL(c2376211HtILJJI, c2376211HtILJJI2, c2376211HtILJJI7, c2376211HtILJJI8, c2376211HtILJJI9, c2376211HtILJJI3, c2376211HtILJJI4, c2376211HtILJJI5, c2376211HtILJJI6, c2376211HtILJJI10, c2376211HtILJJI11);
        }
        C2376141HtB c2376141HtB4 = this.LJJLIL;
        if (c2376141HtB4 != null) {
            c2376141HtB4.LJIIJJI();
        }
    }

    public final PointF LIZIZ(float f, PointF pointF, PointF pointF2, PointF pointF3) {
        PointF pointF4 = new PointF();
        float f2 = 1 - f;
        float f3 = f2 * f2;
        float f4 = 2 * f * f2;
        float f5 = f * f;
        pointF4.x = (pointF.x * f3) + (pointF2.x * f4) + (pointF3.x * f5);
        pointF4.y = (f3 * pointF.y) + (f4 * pointF2.y) + (f5 * pointF3.y);
        return pointF4;
    }

    private final void LJIIIZ(C661070Ppe c661070Ppe, float f, int i, float f2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('x');
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        this.LJJJJL.setAlpha((int) (f * 255));
        this.LJJJJL.setTextAlign(Paint.Align.CENTER);
        this.LJJJJL.setTextSize(this.LJJJJJ * f2);
        float fMeasureText = this.LJJJJL.measureText(strRelease) + this.LJJJJJL;
        Paint.FontMetrics fontMetrics = this.LJJJJL.getFontMetrics();
        float f3 = (fontMetrics.bottom - fontMetrics.top) + fontMetrics.leading;
        int i2 = (int) fMeasureText;
        int i3 = (int) f3;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        float f4 = fontMetrics.bottom;
        canvas.drawText(strRelease, fMeasureText / 2.0f, (f3 / 2.0f) + (((f4 - fontMetrics.top) / 2) - f4), this.LJJJJL);
        Rect rect = this.LJJJJIZL;
        rect.left = (int) (rect.right - fMeasureText);
        rect.top = (int) (rect.bottom - f3);
        Rect rect2 = new Rect(0, 0, i2, i3);
        C1H1H c1h1h = c661070Ppe.LIZ;
        Rect rect3 = this.LJJJJIZL;
        c1h1h.getClass();
        c1h1h.LIZLLL(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, rect2, new RectF(rect3));
    }
}
