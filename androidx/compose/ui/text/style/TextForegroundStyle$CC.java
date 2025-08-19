package androidx.compose.ui.text.style;

import X.C0F4T;
import X.C0FID;
import X.C0FII;
import kotlin.jvm.internal.ALambdaS839S0100000_8;

/* renamed from: androidx.compose.ui.text.style.TextForegroundStyle$-CC, reason: invalid class name */
/* loaded from: classes54.dex */
public final /* synthetic */ class TextForegroundStyle$CC {
    public static C0FID LIZ(C0FID c0fid, C0FID c0fid2) {
        if (c0fid2 instanceof C0FII) {
            if (c0fid instanceof C0FII) {
                C0F4T c0f4t = ((C0FII) c0fid2).LIZIZ;
                float alpha = c0fid2.getAlpha();
                ALambdaS839S0100000_8 aLambdaS839S0100000_8 = new ALambdaS839S0100000_8(c0fid, 62);
                if (Float.isNaN(alpha)) {
                    alpha = ((Number) aLambdaS839S0100000_8.invoke()).floatValue();
                }
                return new C0FII(c0f4t, alpha);
            }
            if (!(c0fid instanceof C0FII)) {
                return c0fid2;
            }
        } else if (c0fid instanceof C0FII) {
            return c0fid;
        }
        return c0fid2.LIZJ(new ALambdaS839S0100000_8(c0fid, 63));
    }
}
