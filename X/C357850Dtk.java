package X;

import android.util.TypedValue;
import com.bytedance.commerce.base.context.ApplicationUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dtk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C357850Dtk {
    public static final int LIZ() {
        return LIZIZ(Float.valueOf(0.5f));
    }

    public static final int LIZIZ(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return (int) Math.ceil(TypedValue.applyDimension(1, number.floatValue(), ApplicationUtil.INSTANCE.getApplication().getResources().getDisplayMetrics()));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.graphics.drawable.Drawable LIZJ(float r12, java.lang.String r13, java.lang.String r14, float[] r15) {
        /*
            Method dump skipped, instructions count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C357850Dtk.LIZJ(float, java.lang.String, java.lang.String, float[]):android.graphics.drawable.Drawable");
    }
}
