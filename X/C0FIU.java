package X;

import Y.AComparatorS55S0000000_1;
import android.text.Layout;
import android.text.TextPaint;
import java.text.BreakIterator;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import kotlin.Pair;

/* renamed from: X.0FIU, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FIU implements InterfaceC391670FHe {
    public final String LIZ;
    public final C0FI8 LIZIZ;
    public final List<C391860FHx<C0FI9>> LIZJ;
    public final List<C391860FHx<C0FIF>> LIZLLL;
    public final InterfaceC376370EiW LJ;
    public final InterfaceC371120Ea3 LJFF;
    public final C0FEE LJI;
    public final CharSequence LJII;
    public final C0FJL LJIIIIZZ;
    public C391680FHf LJIIIZ;
    public final boolean LJIIJ;
    public final int LJIIJJI;

    @Override // X.InterfaceC391670FHe
    public final float LIZJ() {
        return this.LJIIIIZZ.LIZIZ();
    }

    @Override // X.InterfaceC391670FHe
    public final boolean LIZ() {
        C391680FHf c391680FHf = this.LJIIIZ;
        if ((c391680FHf == null || !c391680FHf.LIZ()) && (this.LJIIJ || !C391950FIg.LIZ(this.LIZIZ) || !C1A2S.LIZ.LIZ().getValue().booleanValue())) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC391670FHe
    public final float LIZIZ() {
        C0FJL c0fjl = this.LJIIIIZZ;
        if (!Float.isNaN(c0fjl.LJ)) {
            return c0fjl.LJ;
        }
        CharSequence charSequence = c0fjl.LIZ;
        TextPaint textPaint = c0fjl.LIZIZ;
        BreakIterator lineInstance = BreakIterator.getLineInstance(textPaint.getTextLocale());
        lineInstance.setText(new C393330FNo(charSequence.length(), charSequence));
        PriorityQueue priorityQueue = new PriorityQueue(10, new AComparatorS55S0000000_1(0));
        int i = 0;
        for (int next = lineInstance.next(); next != -1; next = lineInstance.next()) {
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new Pair(Integer.valueOf(i), Integer.valueOf(next)));
            } else {
                Pair pair = (Pair) priorityQueue.peek();
                if (pair != null && ((Number) pair.getSecond()).intValue() - ((Number) pair.getFirst()).intValue() < next - i) {
                    priorityQueue.poll();
                    priorityQueue.add(new Pair(Integer.valueOf(i), Integer.valueOf(next)));
                }
            }
            i = next;
        }
        Iterator it = priorityQueue.iterator();
        float fMax = 0.0f;
        while (it.hasNext()) {
            Pair pair2 = (Pair) it.next();
            fMax = Math.max(fMax, Layout.getDesiredWidth(charSequence, ((Number) pair2.getFirst()).intValue(), ((Number) pair2.getSecond()).intValue(), textPaint));
        }
        c0fjl.LJ = fMax;
        return fMax;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0431 A[Catch: all -> 0x05d3, PHI: r3 r9 r13
      0x0431: PHI (r3v22 int) = (r3v0 int), (r3v0 int), (r3v0 int), (r3v23 int) binds: [B:210:0x0430, B:198:0x0400, B:200:0x0403, B:209:0x042f] A[DONT_GENERATE, DONT_INLINE]
      0x0431: PHI (r9v14 X.0FPB) = (r9v12 X.0FPB), (r9v15 X.0FPB), (r9v15 X.0FPB), (r9v15 X.0FPB) binds: [B:210:0x0430, B:198:0x0400, B:200:0x0403, B:209:0x042f] A[DONT_GENERATE, DONT_INLINE]
      0x0431: PHI (r13v3 int) = (r13v2 int), (r13v2 int), (r13v2 int), (r13v4 int) binds: [B:210:0x0430, B:198:0x0400, B:200:0x0403, B:209:0x042f] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x05d3, blocks: (B:202:0x0408, B:197:0x03f8, B:199:0x0402, B:201:0x0405, B:204:0x0413, B:206:0x041f, B:207:0x0422, B:211:0x0431, B:213:0x0437, B:215:0x0453, B:190:0x03dd, B:192:0x03e1, B:194:0x03e5, B:196:0x03f3), top: B:286:0x03dd }] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0437 A[Catch: all -> 0x05d3, TryCatch #0 {all -> 0x05d3, blocks: (B:202:0x0408, B:197:0x03f8, B:199:0x0402, B:201:0x0405, B:204:0x0413, B:206:0x041f, B:207:0x0422, B:211:0x0431, B:213:0x0437, B:215:0x0453, B:190:0x03dd, B:192:0x03e1, B:194:0x03e5, B:196:0x03f3), top: B:286:0x03dd }] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0464 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0596  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0599  */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v2, types: [X.1EpG, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r16v0, types: [java.util.Collection, java.util.List, java.util.List<X.0FHx<X.0FI9>>] */
    /* JADX WARN: Type inference failed for: r16v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r16v2, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0FIU(X.C0FI8 r39, X.InterfaceC376370EiW r40, X.InterfaceC371120Ea3 r41, java.lang.String r42, java.util.List r43, java.util.List r44) {
        /*
            Method dump skipped, instructions count: 1516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0FIU.<init>(X.0FI8, X.0EiW, X.0Ea3, java.lang.String, java.util.List, java.util.List):void");
    }
}
