package X;

import android.graphics.Paint;
import com.bytedance.android.livesdk.widget.rollingTextView.Direction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0mEV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1392560mEV {
    public final Paint LIZ;
    public final Map<Character, Float> LIZIZ;
    public final List<C1392570mEW> LIZJ;
    public float LIZLLL;
    public float LJ;

    public final char[] LIZ() {
        int size = ((ArrayList) this.LIZJ).size();
        char[] cArr = new char[size];
        for (int i = 0; i < size; i++) {
            cArr[i] = ((C1392570mEW) ((ArrayList) this.LIZJ).get(i)).LJ;
        }
        return cArr;
    }

    public final void LIZJ() {
        for (C1392570mEW c1392570mEW : this.LIZJ) {
            c1392570mEW.LJ = c1392570mEW.LJFF;
            c1392570mEW.LJIIIIZZ = 0.0d;
            c1392570mEW.LJII = 0.0d;
        }
    }

    public final float LIZIZ() {
        List<C1392570mEW> list = this.LIZJ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<C1392570mEW> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Float.valueOf(it.next().LIZLLL));
        }
        Iterator it2 = arrayList.iterator();
        float fFloatValue = 0.0f;
        while (it2.hasNext()) {
            fFloatValue += ((Number) it2.next()).floatValue();
        }
        return fFloatValue;
    }

    public final void LJ() {
        this.LIZIZ.clear();
        Paint.FontMetrics fontMetrics = this.LIZ.getFontMetrics();
        float f = fontMetrics.bottom;
        float f2 = fontMetrics.top;
        this.LIZLLL = f - f2;
        this.LJ = -f2;
        Iterator<T> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            ((C1392570mEW) it.next()).LIZ();
        }
    }

    public C1392560mEV(Paint textPaint) {
        Intrinsics.checkNotNullParameter(textPaint, "textPaint");
        this.LIZ = textPaint;
        this.LIZIZ = new LinkedHashMap();
        this.LIZJ = new ArrayList();
        LJ();
    }

    public final void LIZLLL(CharSequence targetText) {
        char cCharAt;
        Intrinsics.checkNotNullParameter(targetText, "targetText");
        String str = new String(LIZ());
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(str.length(), targetText.length());
        for (int i = 0; i < iCoerceAtLeast; i++) {
            if (i < targetText.length()) {
                cCharAt = targetText.charAt(i);
            } else {
                cCharAt = 0;
            }
            Direction dir = Direction.SCROLL_UP;
            if (i < str.length()) {
                C1392570mEW c1392570mEW = (C1392570mEW) ((ArrayList) this.LIZJ).get(i);
                c1392570mEW.getClass();
                Intrinsics.checkNotNullParameter(dir, "dir");
                c1392570mEW.LJFF = cCharAt;
                c1392570mEW.LIZJ = dir;
                c1392570mEW.LIZ();
                c1392570mEW.LJII = c1392570mEW.LJIIIIZZ;
                c1392570mEW.LJIIIIZZ = 0.0d;
            } else {
                ((ArrayList) this.LIZJ).add(i, new C1392570mEW(this, this.LIZ, dir));
                C1392570mEW c1392570mEW2 = (C1392570mEW) ((ArrayList) this.LIZJ).get(i);
                c1392570mEW2.getClass();
                Intrinsics.checkNotNullParameter(dir, "dir");
                c1392570mEW2.LJFF = cCharAt;
                c1392570mEW2.LIZJ = dir;
                c1392570mEW2.LIZ();
                c1392570mEW2.LJII = c1392570mEW2.LJIIIIZZ;
                c1392570mEW2.LJIIIIZZ = 0.0d;
            }
        }
    }
}
