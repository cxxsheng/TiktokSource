package X;

import android.graphics.Paint;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt___StringsKt;

/* renamed from: X.0mES, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1392530mES {
    public final Paint LIZ;
    public final Map<Character, Float> LIZIZ;
    public final List<C1392540mET> LIZJ;
    public float LIZLLL;
    public float LJ;

    public final float LIZ() {
        List<C1392540mET> list = this.LIZJ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<C1392540mET> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Float.valueOf(it.next().LIZJ));
        }
        Iterator it2 = arrayList.iterator();
        float fFloatValue = 0.0f;
        while (it2.hasNext()) {
            fFloatValue += ((Number) it2.next()).floatValue();
        }
        return fFloatValue;
    }

    public final void LIZJ() {
        this.LIZIZ.clear();
        Paint.FontMetrics fontMetrics = this.LIZ.getFontMetrics();
        float f = fontMetrics.bottom;
        float f2 = fontMetrics.top;
        this.LIZLLL = f - f2;
        this.LJ = -f2;
        Iterator<T> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            ((C1392540mET) it.next()).LIZIZ();
        }
    }

    public C1392530mES(Paint textPaint) {
        Intrinsics.checkNotNullParameter(textPaint, "textPaint");
        this.LIZ = textPaint;
        this.LIZIZ = new LinkedHashMap();
        this.LIZJ = new ArrayList();
        LIZJ();
    }

    public final void LIZIZ(CharSequence targetText) {
        char cCharValue;
        Intrinsics.checkNotNullParameter(targetText, "targetText");
        int size = ((ArrayList) this.LIZJ).size();
        char[] cArr = new char[size];
        for (int i = 0; i < size; i++) {
            cArr[i] = ((C1392540mET) ((ArrayList) this.LIZJ).get(i)).LIZLLL;
        }
        String str = new String(cArr);
        if (targetText.length() < str.length()) {
            String strRepeat = StringsKt__StringsJVMKt.repeat("\u0000", ((str.length() - targetText.length()) + 1) / 2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRepeat);
            sb.append((Object) targetText);
            sb.append(strRepeat);
            targetText = StringBuilderCache.release(sb);
        }
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(str.length(), targetText.length());
        for (int i2 = 0; i2 < iCoerceAtLeast; i2++) {
            Character orNull = StringsKt___StringsKt.getOrNull(targetText, i2);
            if (orNull != null) {
                cCharValue = orNull.charValue();
            } else {
                cCharValue = 0;
            }
            if (i2 < str.length()) {
                ((C1392540mET) ((ArrayList) this.LIZJ).get(i2)).LIZJ(cCharValue);
            } else {
                ((ArrayList) this.LIZJ).add(i2, new C1392540mET(this, this.LIZ));
                ((C1392540mET) ((ArrayList) this.LIZJ).get(i2)).LIZJ(cCharValue);
            }
        }
    }
}
