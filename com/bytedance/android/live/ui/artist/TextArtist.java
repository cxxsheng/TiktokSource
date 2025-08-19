package com.bytedance.android.live.ui.artist;

import X.C1883110yzi;
import X.C2295801Emt;
import X.C2295821Emv;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt___StringsKt;

/* loaded from: classes46.dex */
public final class TextArtist {
    public static final HashSet<Character> LJJJI;
    public static final HashSet<Character> LJJJIL;
    public static final HashSet<Character> LJJJJ;
    public static final String LJJJJI;
    public static final int LJJJJIZL;
    public static final int LJJJJJ;
    public final CharSequence LIZ;
    public final C2295821Emv LIZIZ;
    public final TextPaint LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final ArrayList<? extends Object> LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final List<CharacterStyle> LJIIIZ;
    public final ArrayList<IntRange> LJIIJ;
    public final int LJIIJJI;
    public float LJIIL;
    public int LJIILIIL;
    public float LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public final float[] LJIJ;
    public float LJIJI;
    public final boolean LJIJJ;
    public final float[] LJIJJLI;
    public final float[] LJIL;
    public final float[] LJJ;
    public final ArrayList<IntRange> LJJI;
    public final String LJJIFFI;
    public final float[] LJJII;
    public final float[] LJJIII;
    public final Rect LJJIIJ;
    public HashMap<Character, Float> LJJIIJZLJL;
    public int LJJIIZ;
    public final C1883110yzi LJJIIZI;
    public int LJJIJ;
    public CharSequence LJJIJIIJI;
    public TextArtist LJJIJIIJIL;
    public final RectF LJJIJIL;
    public final Paint.FontMetrics LJJIJL;
    public final Paint.FontMetricsInt LJJIJLIJ;
    public final Paint.FontMetricsInt LJJIL;
    public float LJJIZ;
    public final Lazy LJJJ;

    public final int LJI() {
        return this.LJJI.size();
    }

    public final float LJIIIIZZ() {
        int iMin = Math.min(this.LJJIJ, LJI());
        float f = -1.0f;
        for (int i = 0; i < iMin; i++) {
            float fLJII = LJII(i);
            if (fLJII > f) {
                f = fLJII;
            }
        }
        return f;
    }

    static {
        HashSet<Character> hashSet = new HashSet<>();
        LJJJI = hashSet;
        HashSet<Character> hashSet2 = new HashSet<>();
        LJJJIL = hashSet2;
        LJJJJ = new HashSet<>();
        LJJJJIZL = 19968;
        LJJJJJ = 40869;
        hashSet.add((char) 65292);
        hashSet.add((char) 12290);
        hashSet.add((char) 65311);
        hashSet.add((char) 65281);
        hashSet.add((char) 12289);
        hashSet.add((char) 65306);
        hashSet.add((char) 65289);
        hashSet.add((char) 12303);
        hashSet.add((char) 12309);
        hashSet.add((char) 65373);
        hashSet.add((char) 12305);
        hashSet.add((char) 12311);
        hashSet.add((char) 12299);
        hashSet.add((char) 12301);
        hashSet.add((char) 8221);
        hashSet.add((char) 8217);
        hashSet2.add((char) 65288);
        hashSet2.add((char) 12302);
        hashSet2.add((char) 12308);
        hashSet2.add((char) 65371);
        hashSet2.add((char) 12304);
        hashSet2.add((char) 12310);
        hashSet2.add((char) 12298);
        hashSet2.add((char) 12300);
        hashSet2.add((char) 8220);
        hashSet2.add((char) 8216);
        for (int i = 0; i < "，。、；：,.;”’!?！？".length(); i++) {
            LJJJJ.add(Character.valueOf("，。、；：,.;”’!?！？".charAt(i)));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(new String(CollectionsKt___CollectionsKt.toCharArray(LJJJI)));
        sb.append(new String(CollectionsKt___CollectionsKt.toCharArray(LJJJIL)));
        LJJJJI = StringBuilderCache.release(sb);
    }

    public static boolean LJIIJJI(char c) {
        if (c >= LJJJJIZL && c <= LJJJJJ) {
            return true;
        }
        return false;
    }

    public static boolean LJIIL(char c) {
        if (Intrinsics.compare((int) c, 48) >= 0 && Intrinsics.compare((int) c, 57) <= 0) {
            return true;
        }
        return false;
    }

    public static boolean LJIILJJIL(Object obj) {
        if ((obj instanceof Character) && ((Character) obj).charValue() == '\n') {
            return true;
        }
        return false;
    }

    public final void LJIILL(CharSequence value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJJIJIIJI = value;
        TextArtist textArtist = new TextArtist(value, this.LIZIZ, this.LIZJ, false);
        textArtist.LJIILIIL = this.LJIILIIL;
        textArtist.LJIILJJIL = this.LJIILJJIL;
        textArtist.LJIIL = this.LJIIL;
        this.LJJIJIIJIL = textArtist;
    }

    public static boolean LJIILIIL(char c) {
        if (Intrinsics.compare((int) c, 65) < 0 || Intrinsics.compare((int) c, 90) > 0) {
            if (Intrinsics.compare((int) c, 97) >= 0 && Intrinsics.compare((int) c, 122) <= 0) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final float LJII(int i) {
        int last;
        if (i >= 0 && i < LJI() && (last = this.LJJI.get(i).getLast()) >= 0) {
            float f = this.LJIL[last];
            float f2 = this.LJIJJLI[last];
            Object obj = this.LJI.get(last);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            return f + LJIIIZ(f2, obj);
        }
        return -1.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x02ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(int r21) {
        /*
            Method dump skipped, instructions count: 1122
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.ui.artist.TextArtist.LJIIJ(int):void");
    }

    public final float LJIIIZ(float f, Object obj) {
        float fFloatValue;
        float fMax = 0.0f;
        if (obj instanceof String) {
            obj = Character.valueOf(StringsKt___StringsKt.last((CharSequence) obj));
        } else {
            if (!(obj instanceof C2295801Emt)) {
            }
            return f - fMax;
        }
        Float f2 = this.LJJIIJZLJL.get(obj);
        if (f2 != null) {
            fFloatValue = f2.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        fMax = Math.max(0.0f, fFloatValue - 0);
        return f - fMax;
    }

    public final void LIZ(int i, RectF result) {
        Intrinsics.checkNotNullParameter(result, "result");
        LJIIJ(i);
        int iMin = Math.min(this.LJJIJ, LJI());
        if (iMin == 0) {
            result.set(0.0f, 0.0f, 0.0f, 0.0f);
            return;
        }
        if (iMin <= 1) {
            int last = ((IntProgression) CollectionsKt___CollectionsKt.last((List) this.LJJI)).getLast();
            float f = this.LJIL[last];
            float f2 = this.LJIJJLI[last];
            result.left = 0.0f;
            result.top = 0.0f;
            result.right = f + f2;
            Paint.FontMetrics fontMetrics = this.LJJIJL;
            result.bottom = (fontMetrics.bottom + 0.0f) - fontMetrics.top;
            return;
        }
        result.left = 0.0f;
        result.top = -this.LJJIJL.top;
        float fLJIIIIZZ = LJIIIIZZ();
        float f3 = i;
        if (f3 - fLJIIIIZZ > this.LJJII[1]) {
            result.right = fLJIIIIZZ;
        } else {
            result.right = f3;
        }
        float f4 = result.top + ((this.LJJIZ + this.LJIIL) * (iMin - 1));
        Paint.FontMetrics fontMetrics2 = this.LJJIJL;
        float f5 = fontMetrics2.bottom;
        float f6 = fontMetrics2.top;
        result.bottom = f4 + (f5 - f6) + (fontMetrics2.ascent - f6);
    }

    /* JADX WARN: Type inference failed for: r0v40, types: [T, java.lang.Object] */
    public final void LJFF(int i, Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        LJIIJ(i);
        this.LIZIZ.setColor(this.LJIILIIL);
        this.LIZIZ.setTextSize(this.LJIILJJIL);
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (!this.LJIIJ.isEmpty()) {
            objectRef.element = this.LJIIJ.get(0);
        }
        Ref.IntRef intRef2 = new Ref.IntRef();
        Paint.FontMetrics fontMetrics = this.LJJIJL;
        float f = fontMetrics.descent;
        float f2 = 2;
        float f3 = (this.LJIIL / f2) + ((this.LJJIZ / f2) - (((f - fontMetrics.ascent) / f2) - f));
        int iLJI = LJI();
        for (int i2 = 0; i2 < iLJI; i2++) {
            int i3 = this.LJJIJ;
            if (i2 < i3) {
                if (i2 == i3 - 1 && LJI() > this.LJJIJ && this.LJJIJIIJI.length() > 0) {
                    IntRange intRange = this.LJJI.get(i2);
                    Intrinsics.checkNotNullExpressionValue(intRange, "get(...)");
                    IntRange intRange2 = intRange;
                    float fWidth = this.LJJIJIL.width();
                    float f4 = i;
                    float f5 = this.LJIL[intRange2.getLast()] + this.LJIJJLI[intRange2.getLast()];
                    if (fWidth < f4 - f5) {
                        LIZLLL(this, f3, canvas, intRef2, objectRef, intRef, i2);
                        LIZJ(canvas, this, f5, this.LJJ[intRange2.getLast()] - (-this.LJJIJL.top));
                    } else {
                        int first = intRange2.getFirst();
                        int last = intRange2.getLast();
                        if (first <= last) {
                            while (true) {
                                float f6 = this.LJIL[first];
                                if (this.LJIJJLI[first] + f6 + fWidth >= f4) {
                                    LIZJ(canvas, this, f6, this.LJJ[first] - (-this.LJJIJL.top));
                                    break;
                                } else {
                                    LJ(this, f3, canvas, intRef2, objectRef, intRef, first);
                                    if (first != last) {
                                        first++;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    LIZLLL(this, f3, canvas, intRef2, objectRef, intRef, i2);
                }
            } else {
                return;
            }
        }
    }

    public static final void LIZJ(Canvas canvas, TextArtist textArtist, float f, float f2) {
        canvas.save();
        canvas.translate(f, f2);
        TextArtist textArtist2 = textArtist.LJJIJIIJIL;
        if (textArtist2 != null) {
            int iWidth = (int) textArtist.LJJIJIL.width();
            textArtist.LJJIJIL.height();
            textArtist2.LJFF(iWidth, canvas);
        }
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0206  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public TextArtist(java.lang.CharSequence r19, X.C2295821Emv r20, android.text.TextPaint r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 971
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.ui.artist.TextArtist.<init>(java.lang.CharSequence, X.1Emv, android.text.TextPaint, boolean):void");
    }

    public static final void LIZIZ(Ref.FloatRef floatRef, Ref.FloatRef floatRef2, TextArtist textArtist, Ref.IntRef intRef, int i) {
        floatRef.element = 0.0f;
        floatRef2.element += textArtist.LJJIZ + textArtist.LJIIL;
        int i2 = intRef.element;
        textArtist.LJJI.add(new IntRange(i2, Math.max(i2, i - 1)));
        intRef.element = i;
    }

    public static final void LIZLLL(TextArtist textArtist, float f, Canvas canvas, Ref.IntRef intRef, Ref.ObjectRef<IntRange> objectRef, Ref.IntRef intRef2, int i) {
        IntRange intRange = textArtist.LJJI.get(i);
        Intrinsics.checkNotNullExpressionValue(intRange, "get(...)");
        IntRange intRange2 = intRange;
        int first = intRange2.getFirst();
        int last = intRange2.getLast();
        if (first > last) {
            return;
        }
        while (true) {
            LJ(textArtist, f, canvas, intRef, objectRef, intRef2, first);
            if (first != last) {
                first++;
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LJ(TextArtist textArtist, float f, Canvas canvas, Ref.IntRef intRef, Ref.ObjectRef<IntRange> objectRef, Ref.IntRef intRef2, int i) {
        CharacterStyle characterStyle;
        int iIntValue;
        T t2;
        Object obj = textArtist.LJI.get(i);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        float f2 = textArtist.LJIL[i];
        float f3 = textArtist.LJJ[i];
        if (obj instanceof C2295801Emt) {
            float f4 = f3 + f;
            C2295801Emt c2295801Emt = (C2295801Emt) obj;
            c2295801Emt.LIZJ.draw(canvas, c2295801Emt.LIZ, c2295801Emt.LIZIZ.getFirst(), c2295801Emt.LIZIZ.getFirst() + c2295801Emt.LIZ.length(), f2, (int) Math.max(0.0f, f3 - f4), (int) f3, (int) f4, textArtist.LIZIZ);
            textArtist.LIZIZ.getFontMetricsInt(textArtist.LJJIJLIJ);
            textArtist.LIZIZ.LIZ = textArtist.LJJIJLIJ;
            intRef.element += c2295801Emt.LIZ.length();
        } else {
            String string = obj.toString();
            IntRange intRange = objectRef.element;
            if (intRange != null && intRange.contains(intRef.element)) {
                textArtist.LIZJ.set((TextPaint) textArtist.LIZIZ);
                List<CharacterStyle> list = textArtist.LJIIIZ;
                if (list != null && (characterStyle = list.get(intRef2.element)) != null) {
                    characterStyle.updateDrawState(textArtist.LIZJ);
                }
                canvas.drawText(string, f2, f3, textArtist.LIZJ);
            } else {
                canvas.drawText(string, f2, f3, textArtist.LIZIZ);
            }
            intRef.element += string.length();
        }
        int i2 = intRef.element;
        IntRange intRange2 = objectRef.element;
        if (intRange2 != null) {
            iIntValue = intRange2.getEndInclusive().intValue();
        } else {
            iIntValue = UserPublishActiveness.INVALID_VALUE;
        }
        if (i2 > iIntValue) {
            intRef2.element++;
            int size = textArtist.LJIIJ.size();
            int i3 = intRef2.element;
            if (size > i3) {
                t2 = textArtist.LJIIJ.get(i3);
            } else {
                t2 = 0;
            }
            objectRef.element = t2;
        }
    }
}
