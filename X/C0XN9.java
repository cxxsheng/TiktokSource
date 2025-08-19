package X;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XN9, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0XN9 {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ;
    public final int LJIIJJI;
    public final int LJIIL;
    public final int LJIILIIL;
    public final String LJIILJJIL;
    public final String LJIILL;
    public static final C0XNA LJIIZILJ = new Object() { // from class: X.0XNA
    };
    public static final ConcurrentHashMap<String, Integer> LJIILLIIL = new ConcurrentHashMap<>();

    public String LIZ() {
        return this.LJIILJJIL;
    }

    public final String toString() {
        String strRelease;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('{');
        sb.append(this.LJIILL);
        sb.append('|');
        sb.append(this.LIZ);
        sb.append('|');
        sb.append(this.LIZIZ);
        sb.append('|');
        sb.append(this.LIZJ);
        sb.append('|');
        sb.append(this.LIZLLL);
        sb.append('|');
        sb.append(this.LJ);
        sb.append('|');
        sb.append(this.LJFF);
        sb.append('|');
        sb.append(this.LJI);
        sb.append('|');
        sb.append(this.LJII);
        sb.append('|');
        sb.append(this.LJIIIIZZ);
        sb.append('|');
        sb.append(this.LJIIIZ);
        sb.append('|');
        sb.append(this.LJIIJ);
        sb.append('|');
        sb.append(this.LJIIJJI);
        sb.append('|');
        sb.append(this.LJIIL);
        sb.append('|');
        sb.append(this.LJIILIIL);
        if (LIZ().length() > 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('|');
            sb2.append(LIZ());
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = "";
        }
        sb.append(strRelease);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0XN9(Drawable drawable, String str, int i) {
        this(drawable, (i & 2) != 0 ? "d" : str, (String) null);
    }

    public C0XN9(Drawable d, String tag, String str) {
        Intrinsics.checkNotNullParameter(d, "d");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LJIILL = tag;
        C0XNA c0xna = LJIIZILJ;
        c0xna.getClass();
        ConcurrentHashMap<String, Integer> concurrentHashMap = LJIILLIIL;
        String name = d.getClass().getName();
        Integer numValueOf = concurrentHashMap.get(name);
        if (numValueOf == null) {
            c0xna.getClass();
            numValueOf = Integer.valueOf(concurrentHashMap.size());
            Integer numPutIfAbsent = concurrentHashMap.putIfAbsent(name, numValueOf);
            if (numPutIfAbsent != null) {
                numValueOf = numPutIfAbsent;
            }
        }
        Intrinsics.checkNotNullExpressionValue(numValueOf, "typeMap.getOrPut(d.javaC…ss.name) { typeMap.size }");
        this.LIZ = numValueOf.intValue();
        this.LIZIZ = d.getAlpha();
        this.LIZJ = d.getOpacity();
        this.LIZLLL = d.getLevel();
        this.LJ = d.getIntrinsicWidth();
        this.LJFF = d.getIntrinsicHeight();
        this.LJI = d.getBounds().left;
        this.LJII = d.getBounds().top;
        this.LJIIIIZZ = d.getBounds().right;
        this.LJIIIZ = d.getBounds().bottom;
        Rect rect = new Rect();
        d.getPadding(rect);
        this.LJIIJ = rect.left;
        this.LJIIJJI = rect.top;
        this.LJIIL = rect.right;
        this.LJIILIIL = rect.bottom;
        this.LJIILJJIL = str == null ? "" : str;
    }
}
