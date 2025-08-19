package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.TypedValue;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1CMz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2233461CMz {
    public static final RectF LJIIJJI = new RectF();
    public static final ConcurrentHashMap<String, Method> LJIIL = new ConcurrentHashMap<>();
    public int LIZ;
    public boolean LIZIZ;
    public float LIZJ = -1.0f;
    public float LIZLLL = -1.0f;
    public float LJ = -1.0f;
    public int[] LJFF = new int[0];
    public boolean LJI;
    public TextPaint LJII;
    public final TextView LJIIIIZZ;
    public final Context LJIIIZ;
    public final C1CN1 LJIIJ;

    public final boolean LJII() {
        return !(this.LJIIIIZZ instanceof AppCompatEditText);
    }

    static {
        new ConcurrentHashMap();
    }

    public final boolean LJI() {
        boolean z;
        if (this.LJFF.length > 0) {
            z = true;
        } else {
            z = false;
        }
        this.LJI = z;
        if (z) {
            this.LIZ = 1;
            this.LIZLLL = r4[0];
            this.LJ = r4[r3 - 1];
            this.LIZJ = -1.0f;
        }
        return z;
    }

    public final boolean LJFF() {
        if (LJII() && this.LIZ == 1) {
            if (!this.LJI || this.LJFF.length == 0) {
                int iFloor = ((int) Math.floor((this.LJ - this.LIZLLL) / this.LIZJ)) + 1;
                int[] iArr = new int[iFloor];
                for (int i = 0; i < iFloor; i++) {
                    iArr[i] = Math.round(this.LIZLLL + (i * this.LIZJ));
                }
                this.LJFF = LIZIZ(iArr);
            }
            this.LIZIZ = true;
        } else {
            this.LIZIZ = false;
        }
        return this.LIZIZ;
    }

    public final void LIZ() {
        int measuredWidth;
        if (LJII() && this.LIZ != 0) {
            if (this.LIZIZ) {
                if (this.LJIIIIZZ.getMeasuredHeight() > 0 && this.LJIIIIZZ.getMeasuredWidth() > 0) {
                    if (this.LJIIJ.LIZ(this.LJIIIIZZ)) {
                        measuredWidth = 1048576;
                    } else {
                        measuredWidth = (this.LJIIIIZZ.getMeasuredWidth() - this.LJIIIIZZ.getTotalPaddingLeft()) - this.LJIIIIZZ.getTotalPaddingRight();
                    }
                    int height = (this.LJIIIIZZ.getHeight() - this.LJIIIIZZ.getCompoundPaddingBottom()) - this.LJIIIIZZ.getCompoundPaddingTop();
                    if (measuredWidth > 0 && height > 0) {
                        RectF rectF = LJIIJJI;
                        synchronized (rectF) {
                            rectF.setEmpty();
                            rectF.right = measuredWidth;
                            rectF.bottom = height;
                            float fLIZJ = LIZJ(rectF);
                            if (fLIZJ != this.LJIIIIZZ.getTextSize()) {
                                LJ(fLIZJ, 0);
                            }
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.LIZIZ = true;
        }
    }

    public static Method LIZLLL(String str) throws SecurityException {
        try {
            ConcurrentHashMap<String, Method> concurrentHashMap = LJIIL;
            Method declaredMethod = concurrentHashMap.get(str);
            if (declaredMethod == null && (declaredMethod = TextView.class.getDeclaredMethod(str, new Class[0])) != null) {
                declaredMethod.setAccessible(true);
                concurrentHashMap.put(str, declaredMethod);
            }
            return declaredMethod;
        } catch (Exception unused) {
            return null;
        }
    }

    public C2233461CMz(TextView textView) {
        this.LJIIIIZZ = textView;
        this.LJIIIZ = textView.getContext();
        if (Build.VERSION.SDK_INT >= 29) {
            this.LJIIJ = new C1CN1() { // from class: X.1CN2
                @Override // X.C1CN0
                public boolean LIZ(TextView textView2) {
                    return textView2.isHorizontallyScrollable();
                }

                @Override // X.C1CN1
                public void LIZIZ(StaticLayout.Builder builder, TextView textView2) {
                    builder.setTextDirection(textView2.getTextDirectionHeuristic());
                }
            };
        } else {
            this.LJIIJ = new C1CN1();
        }
    }

    public static int[] LIZIZ(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return iArr;
        }
        Arrays.sort(iArr);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            int i2 = iArr[i];
            if (i2 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i2)) < 0) {
                arrayList.add(Integer.valueOf(i2));
            }
            i++;
        } while (i < length);
        if (length == arrayList.size()) {
            return iArr;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        for (int i3 = 0; i3 < size; i3++) {
            iArr2[i3] = ((Integer) arrayList.get(i3)).intValue();
        }
        return iArr2;
    }

    public final int LIZJ(RectF rectF) {
        int i;
        CharSequence transformation;
        int length = this.LJFF.length;
        if (length != 0) {
            int i2 = length - 1;
            int i3 = 1;
            int i4 = 0;
            while (i3 <= i2) {
                int i5 = (i3 + i2) / 2;
                int i6 = this.LJFF[i5];
                CharSequence text = this.LJIIIIZZ.getText();
                TransformationMethod transformationMethod = this.LJIIIIZZ.getTransformationMethod();
                if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, this.LJIIIIZZ)) != null) {
                    text = transformation;
                }
                int maxLines = this.LJIIIIZZ.getMaxLines();
                TextPaint textPaint = this.LJII;
                if (textPaint == null) {
                    this.LJII = new TextPaint();
                } else {
                    textPaint.reset();
                }
                this.LJII.set(this.LJIIIIZZ.getPaint());
                this.LJII.setTextSize(i6);
                TextView textView = this.LJIIIIZZ;
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = Layout.Alignment.ALIGN_NORMAL;
                try {
                    objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZLLL("getLayoutAlignment"), textView, new Object[0]);
                } catch (Exception unused) {
                }
                StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(text, 0, text.length(), this.LJII, Math.round(rectF.right));
                StaticLayout.Builder hyphenationFrequency = builderObtain.setAlignment((Layout.Alignment) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).setLineSpacing(this.LJIIIIZZ.getLineSpacingExtra(), this.LJIIIIZZ.getLineSpacingMultiplier()).setIncludePad(this.LJIIIIZZ.getIncludeFontPadding()).setBreakStrategy(this.LJIIIIZZ.getBreakStrategy()).setHyphenationFrequency(this.LJIIIIZZ.getHyphenationFrequency());
                if (maxLines == -1) {
                    i = UserPublishActiveness.INVALID_VALUE;
                } else {
                    i = maxLines;
                }
                hyphenationFrequency.setMaxLines(i);
                try {
                    this.LJIIJ.LIZIZ(builderObtain, this.LJIIIIZZ);
                } catch (ClassCastException unused2) {
                }
                StaticLayout staticLayoutBuild = builderObtain.build();
                if ((maxLines != -1 && (staticLayoutBuild.getLineCount() > maxLines || staticLayoutBuild.getLineEnd(staticLayoutBuild.getLineCount() - 1) != text.length())) || staticLayoutBuild.getHeight() > rectF.bottom) {
                    i4 = i5 - 1;
                    i2 = i4;
                } else {
                    i4 = i3;
                    i3 = i5 + 1;
                }
            }
            return this.LJFF[i4];
        }
        throw new IllegalStateException("No available text sizes to choose from.");
    }

    public final void LJ(float f, int i) {
        Resources resources;
        Context context = this.LJIIIZ;
        if (context == null) {
            resources = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem();
        } else {
            resources = context.getResources();
        }
        float fApplyDimension = TypedValue.applyDimension(i, f, resources.getDisplayMetrics());
        if (fApplyDimension != this.LJIIIIZZ.getPaint().getTextSize()) {
            this.LJIIIIZZ.getPaint().setTextSize(fApplyDimension);
            boolean zIsInLayout = this.LJIIIIZZ.isInLayout();
            if (this.LJIIIIZZ.getLayout() != null) {
                this.LIZIZ = false;
                try {
                    Method methodLIZLLL = LIZLLL("nullLayouts");
                    if (methodLIZLLL != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodLIZLLL, this.LJIIIIZZ, new Object[0]);
                    }
                } catch (Exception unused) {
                }
                if (!zIsInLayout) {
                    this.LJIIIIZZ.requestLayout();
                } else {
                    this.LJIIIIZZ.forceLayout();
                }
                this.LJIIIIZZ.invalidate();
            }
        }
    }

    public final void LJIIIIZZ(float f, float f2, float f3) {
        if (f > 0.0f) {
            if (f2 > f) {
                if (f3 > 0.0f) {
                    this.LIZ = 1;
                    this.LIZLLL = f;
                    this.LJ = f2;
                    this.LIZJ = f3;
                    this.LJI = false;
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("The auto-size step granularity (");
                sb.append(f3);
                sb.append("px) is less or equal to (0px)");
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Maximum auto-size text size (");
            sb2.append(f2);
            sb2.append("px) is less or equal to minimum auto-size text size (");
            sb2.append(f);
            sb2.append("px)");
            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Minimum auto-size text size (");
        sb3.append(f);
        sb3.append("px) is less or equal to (0px)");
        throw new IllegalArgumentException(StringBuilderCache.release(sb3));
    }
}
