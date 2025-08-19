package X;

import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.skity.graphics.Canvas;
import com.bytedance.skity.graphics.Paint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XBa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC848710XBa extends C848720XBb {
    public final List<C848720XBb> LJII = new ArrayList();
    public volatile boolean LJIIIIZZ = true;

    @Override // X.C848720XBb
    public final void LIZ() {
        Iterator<C848720XBb> it = this.LJII.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
    }

    @Override // X.C848720XBb
    public final void LJII() {
        Iterator<C848720XBb> it = this.LJII.iterator();
        while (it.hasNext()) {
            it.next().LJII();
        }
    }

    @Override // X.C848720XBb
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append('\n');
        List<C848720XBb> list = this.LJII;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (C848720XBb c848720XBb : list) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("    ");
            sb2.append(c848720XBb);
            arrayList.add(StringBuilderCache.release(sb2));
        }
        sb.append(arrayList);
        return sb.toString();
    }

    @Override // X.C848720XBb
    public final void LJIIIZ(C848590XAo<Paint> theme) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        super.LJIIIZ(theme);
        Iterator<C848720XBb> it = this.LJII.iterator();
        while (it.hasNext()) {
            it.next().LJIIIZ(theme);
        }
    }

    @Override // X.C848720XBb
    public void LJIIIIZZ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        for (C848720XBb c848720XBb : this.LJII) {
            float f = c848720XBb.LJFF;
            float f2 = c848720XBb.LJI;
            int iSave = canvas.save();
            canvas.translate(f, f2);
            c848720XBb.LJIIIIZZ(canvas);
            canvas.restoreToCount(iSave);
        }
    }

    @Override // X.C848720XBb
    public void LJFF(int i, int i2) {
        super.LJFF(i, i2);
        this.LJIIIIZZ = false;
    }

    @Override // X.C848720XBb
    public final boolean LIZIZ(int i, RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        Iterator it = ((ArrayList) this.LJII).iterator();
        while (it.hasNext()) {
            if (((C848720XBb) it.next()).LIZIZ(i, rectF)) {
                rectF.offset(r2.LJFF, r2.LJI);
                return true;
            }
        }
        return super.LIZIZ(i, rectF);
    }
}
