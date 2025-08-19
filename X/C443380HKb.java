package X;

import android.content.Context;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HKb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443380HKb {
    @JvmStatic
    public static C443390HKc LIZ(Context context) {
        if (C443390HKc.LIZIZ == null) {
            synchronized (C443390HKc.class) {
                if (C443390HKc.LIZIZ == null) {
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkExpressionValueIsNotNull(applicationContext, "context.applicationContext");
                    C443390HKc.LIZIZ = new C443390HKc(applicationContext);
                }
            }
        }
        C443390HKc c443390HKc = C443390HKc.LIZIZ;
        if (c443390HKc == null) {
            Intrinsics.throwNpe();
        }
        return c443390HKc;
    }
}
