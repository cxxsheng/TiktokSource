package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XC3, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0XC3 {
    public C0XCJ LIZ;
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

    public final C0XCJ LIZLLL() {
        C0XCJ c0xcj = this.LIZ;
        if (c0xcj != null) {
            return c0xcj;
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

    /* JADX WARN: Multi-variable type inference failed */
    public final <T extends C0XC3> T LIZJ(int i) {
        if (i == this.LIZLLL) {
            return this;
        }
        if (this instanceof C0XC2) {
            Iterator it = ((ArrayList) ((C0XC2) this).LJII).iterator();
            while (it.hasNext()) {
                T t2 = (T) ((C0XC3) it.next()).LIZJ(i);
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

    public static C0XC4 LJI(C0XC3 c0xc3, Function0 keyProvider) {
        AFLambdaS318S0000000_20 forceThemeProvider = AFLambdaS318S0000000_20.get$arr$(331);
        c0xc3.getClass();
        Intrinsics.checkNotNullParameter(forceThemeProvider, "forceThemeProvider");
        Intrinsics.checkNotNullParameter(keyProvider, "keyProvider");
        return new C0XC4(forceThemeProvider, keyProvider);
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
