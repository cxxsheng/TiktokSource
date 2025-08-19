package com.bytedance.android.ecom.arch.slice.render.util.text;

import X.C20555915Ow;
import android.graphics.Typeface;
import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.utils.SlcLogUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes32.dex */
public final class SlcTextLayoutBuilder {
    public static final C20555915Ow LJIILJJIL = new C20555915Ow();
    public CharSequence LIZ;
    public int LIZJ;
    public TextUtils.TruncateAt LIZLLL;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public Integer LJIIIZ;
    public Layout LJIIJ;
    public Integer LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public TextPaint LIZIZ = new TextPaint(1);
    public int LJ = 1;
    public Layout.Alignment LJFF = Layout.Alignment.ALIGN_NORMAL;

    public final void LIZLLL() {
        this.LJIIJ = null;
        this.LJIIIZ = null;
    }

    public final void LJ() {
        if (this.LJI) {
            TextPaint textPaint = new TextPaint(this.LIZIZ);
            textPaint.set(this.LIZIZ);
            this.LIZIZ = textPaint;
            this.LJI = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10, types: [android.text.Layout] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [android.text.BoringLayout] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [android.text.StaticLayout] */
    public final Layout LIZIZ() {
        boolean z;
        CharSequence charSequence;
        int length;
        TextPaint textPaint;
        Layout.Alignment alignment;
        TextUtils.TruncateAt truncateAt;
        Layout layout = this.LJIIJ;
        if (layout != null) {
            return layout;
        }
        int i = this.LIZJ;
        if (i < 0) {
            i = 0;
        }
        CharSequence charSequence2 = this.LIZ;
        if (charSequence2 != null && charSequence2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        BoringLayout.Metrics metricsIsBoring = null;
        if (z) {
            return null;
        }
        CharSequence charSequenceValueOf = this.LIZ;
        int i2 = this.LJ;
        if (i2 == 1 && !this.LJII && !this.LJIIIIZZ) {
            try {
                metricsIsBoring = BoringLayout.isBoring(charSequenceValueOf, this.LIZIZ);
            } catch (NullPointerException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.uti.tex.SlcTextLayoutBuilder", "isBoringLayout", "java/lang/NullPointerException", ProfileManager.VERSION);
                SlcDebug.ensureNotReachHere(e, "SlcTextLayoutBuilder#isBoringLayout happen an exception");
            }
        }
        ?? LIZ = "bu";
        if (metricsIsBoring == null) {
            while (true) {
                try {
                    C20555915Ow c20555915Ow = LJIILJJIL;
                    if (charSequenceValueOf == null) {
                        charSequence = "";
                    } else {
                        charSequence = charSequenceValueOf;
                    }
                    if (charSequenceValueOf == null) {
                        length = 0;
                    } else {
                        length = charSequenceValueOf.length();
                    }
                    textPaint = this.LIZIZ;
                    alignment = this.LJFF;
                    if (!this.LJIIIIZZ) {
                        truncateAt = this.LIZLLL;
                    } else {
                        truncateAt = null;
                    }
                    c20555915Ow.getClass();
                } catch (IndexOutOfBoundsException e2) {
                    e = e2;
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    LIZ = C20555915Ow.LIZ(charSequence, length, textPaint, i, alignment, truncateAt, i, i2);
                    break;
                } catch (IndexOutOfBoundsException e3) {
                    e = e3;
                    CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.uti.tex.SlcTextLayoutBuilder", LIZ, "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                    if (!(charSequenceValueOf instanceof String)) {
                        SlcLogUtil.INSTANCE.e(new ALambdaS891S0100000_7(e, 49));
                        try {
                            charSequenceValueOf = String.valueOf(charSequenceValueOf);
                        } catch (Exception e4) {
                            CatcherTrace.reportThrowable(e4, "c.b.a.eco.arc.sl.ren.uti.tex.SlcTextLayoutBuilder", LIZ, "java/lang/Exception", ProfileManager.VERSION);
                            LIZ = 0;
                            LIZ(this, e4, null, 4);
                        }
                    } else {
                        LIZ = 0;
                        LIZ(this, e, null, 6);
                        break;
                    }
                    this.LJI = true;
                    this.LJIIJ = LIZ;
                    return LIZ;
                } catch (Throwable th2) {
                    th = th2;
                    CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.uti.tex.SlcTextLayoutBuilder", LIZ, "java/lang/Throwable", ProfileManager.VERSION);
                    LIZ = 0;
                    LIZ(this, th, null, 6);
                    this.LJI = true;
                    this.LJIIJ = LIZ;
                    return LIZ;
                }
            }
        }
        try {
            try {
                LIZ = BoringLayout.make(charSequenceValueOf, this.LIZIZ, i, this.LJFF, 1.0f, 0.0f, metricsIsBoring, false, this.LIZLLL, i);
            } catch (Throwable th3) {
                th = th3;
                CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.uti.tex.SlcTextLayoutBuilder", LIZ, "java/lang/Throwable", ProfileManager.VERSION);
                LIZ(this, th, metricsIsBoring, 2);
                LIZ = 0;
                this.LJI = true;
                this.LJIIJ = LIZ;
                return LIZ;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        this.LJI = true;
        this.LJIIJ = LIZ;
        return LIZ;
    }

    public final int LIZJ(int i) {
        Integer num = this.LJIIIZ;
        Integer num2 = this.LJIIJJI;
        if (num2 != null && i == num2.intValue() && num != null) {
            int iIntValue = (num.intValue() - this.LJIIL) - this.LJIILIIL;
            if (this.LIZJ != iIntValue) {
                this.LIZJ = iIntValue;
                this.LJIIJ = null;
            }
            return num.intValue();
        }
        this.LJIIJJI = Integer.valueOf(i);
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int i2 = this.LJIIL;
        int i3 = this.LJIILIIL;
        CharSequence charSequence = this.LIZ;
        if (mode != 1073741824) {
            int iCeil = 0;
            if (charSequence != null && charSequence.length() != 0) {
                iCeil = (int) Math.ceil(Layout.getDesiredWidth(charSequence, this.LIZIZ));
            }
            int i4 = iCeil + i2 + i3;
            if (mode == Integer.MIN_VALUE) {
                size = RangesKt___RangesKt.coerceAtMost(i4, size);
            } else {
                size = i4;
            }
        }
        int i5 = (size - this.LJIIL) - this.LJIILIIL;
        if (this.LIZJ != i5) {
            this.LIZJ = i5;
            this.LJIIJ = null;
        }
        this.LJIIIZ = Integer.valueOf(size);
        return size;
    }

    public static void LIZ(final SlcTextLayoutBuilder slcTextLayoutBuilder, Throwable th, BoringLayout.Metrics metrics, int i) {
        final boolean z;
        final BoringLayout.Metrics metrics2 = metrics;
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        final Integer numValueOf = null;
        if ((i & 4) != 0) {
            metrics2 = null;
        }
        final Typeface typeface = slcTextLayoutBuilder.LIZIZ.getTypeface();
        if (Build.VERSION.SDK_INT >= 28 && typeface != null) {
            numValueOf = Integer.valueOf(typeface.getWeight());
        }
        SlcDebug.assertNotPossible(th, new Function0<String>() { // from class: com.bytedance.android.ecom.arch.slice.render.util.text.SlcTextLayoutBuilder$assertNotPossible$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                String strValueOf;
                Boolean boolValueOf;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" SlcTextLayoutBuilder#build() An exception occurs");
                sb.append(",wantWidth:");
                sb.append(this.this$0.LIZJ);
                sb.append(",lastWidthMeasureSpec:");
                sb.append(this.this$0.LJIIJJI);
                sb.append(",measureWidthCache:");
                sb.append(this.this$0.LJIIIZ);
                sb.append(",text:");
                if (z) {
                    strValueOf = String.valueOf(this.this$0.LIZ);
                } else {
                    strValueOf = "logText=false";
                }
                sb.append(strValueOf);
                sb.append(",alignment");
                sb.append(this.this$0.LJFF);
                sb.append(",ellipsize:");
                sb.append(this.this$0.LIZLLL);
                sb.append(",metrics:");
                sb.append(String.valueOf(metrics2));
                sb.append(",fontSize:");
                sb.append(this.this$0.LIZIZ.getTextSize());
                sb.append(",isBold:");
                Typeface typeface2 = typeface;
                Boolean boolValueOf2 = null;
                if (typeface2 != null) {
                    boolValueOf = Boolean.valueOf(typeface2.isBold());
                } else {
                    boolValueOf = null;
                }
                sb.append(boolValueOf);
                sb.append(",isItalic:");
                Typeface typeface3 = typeface;
                if (typeface3 != null) {
                    boolValueOf2 = Boolean.valueOf(typeface3.isItalic());
                }
                sb.append(boolValueOf2);
                sb.append(",fontWeight:");
                sb.append(numValueOf);
                return StringBuilderCache.release(sb);
            }
        });
    }
}
