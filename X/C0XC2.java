package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XC2, reason: invalid class name */
/* loaded from: classes14.dex */
public abstract class C0XC2 extends C0XC3 {
    public final List<C0XC3> LJII = new ArrayList();
    public volatile boolean LJIIIIZZ = true;

    @Override // X.C0XC3
    public final void LIZ() {
        Iterator<C0XC3> it = this.LJII.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
    }

    @Override // X.C0XC3
    public final void LJII() {
        Iterator<C0XC3> it = this.LJII.iterator();
        while (it.hasNext()) {
            it.next().LJII();
        }
    }

    @Override // X.C0XC3
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append('\n');
        List<C0XC3> list = this.LJII;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (C0XC3 c0xc3 : list) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("    ");
            sb2.append(c0xc3);
            arrayList.add(StringBuilderCache.release(sb2));
        }
        sb.append(arrayList);
        return sb.toString();
    }

    @Override // X.C0XC3
    public final void LJIIIZ(C848590XAo<Paint> theme) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        super.LJIIIZ(theme);
        Iterator<C0XC3> it = this.LJII.iterator();
        while (it.hasNext()) {
            it.next().LJIIIZ(theme);
        }
    }

    @Override // X.C0XC3
    public final void LJIIIIZZ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        for (C0XC3 c0xc3 : this.LJII) {
            float f = c0xc3.LJFF;
            float f2 = c0xc3.LJI;
            int iSave = canvas.save();
            canvas.translate(f, f2);
            try {
                c0xc3.LJIIIIZZ(canvas);
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
    }

    @Override // X.C0XC3
    public void LJFF(int i, int i2) {
        super.LJFF(i, i2);
        this.LJIIIIZZ = false;
    }

    @Override // X.C0XC3
    public final boolean LIZIZ(int i, RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        Iterator it = ((ArrayList) this.LJII).iterator();
        while (it.hasNext()) {
            if (((C0XC3) it.next()).LIZIZ(i, rectF)) {
                rectF.offset(r2.LJFF, r2.LJI);
                return true;
            }
        }
        return super.LIZIZ(i, rectF);
    }
}
