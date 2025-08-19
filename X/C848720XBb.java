package X;

import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.skity.graphics.Canvas;
import com.bytedance.skity.graphics.Paint;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XBb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C848720XBb {
    public C848900XBt LIZ;
    public volatile int LIZIZ;
    public volatile int LIZJ;
    public int LIZLLL;
    public volatile C848590XAo<Paint> LJ;
    public int LJFF;
    public int LJI;

    public void LIZ() {
    }

    public void LJII() {
    }

    public void LJIIIIZZ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
    }

    public final C848900XBt LIZLLL() {
        C848900XBt c848900XBt = this.LIZ;
        if (c848900XBt != null) {
            return c848900XBt;
        }
        Intrinsics.throwUninitializedPropertyAccessException("layoutParams");
        return null;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getSimpleName());
        sb.append("(id=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public void LJIIIZ(C848590XAo<Paint> theme) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        this.LJ = theme;
    }

    public static C848740XBd LJI(Function0 keyProvider) {
        Intrinsics.checkNotNullParameter(keyProvider, "keyProvider");
        return new C848740XBd(keyProvider);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T extends C848720XBb> T LIZJ(int i) {
        if (i == this.LIZLLL) {
            return this;
        }
        if (this instanceof AbstractC848710XBa) {
            Iterator it = ((ArrayList) ((AbstractC848710XBa) this).LJII).iterator();
            while (it.hasNext()) {
                T t2 = (T) ((C848720XBb) it.next()).LIZJ(i);
                if (t2 != null) {
                    return t2;
                }
            }
            return null;
        }
        return null;
    }

    public void LJ(int i, int i2) {
        this.LJFF = i;
        this.LJI = i2;
    }

    public boolean LIZIZ(int i, RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        if (i == this.LIZLLL) {
            rectF.set(0.0f, 0.0f, this.LIZIZ, this.LIZJ);
            return true;
        }
        return false;
    }

    public void LJFF(int i, int i2) {
        int i3 = LIZLLL().LIZ;
        if (i3 != -2) {
            if (i3 != -1) {
                i = LIZLLL().LIZ;
            }
        } else {
            i = 0;
        }
        this.LIZIZ = i;
        int i4 = LIZLLL().LIZIZ;
        if (i4 != -2) {
            if (i4 != -1) {
                i2 = LIZLLL().LIZIZ;
            }
        } else {
            i2 = 0;
        }
        this.LIZJ = i2;
    }
}
