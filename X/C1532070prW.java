package X;

import com.bytedance.ies.bullet.core.BulletEnv;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0prW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1532070prW {
    public static final void LIZ(Function0<String> getMessage) {
        Intrinsics.checkNotNullParameter(getMessage, "getMessage");
        if (BulletEnv.Companion.getInstance().LIZ) {
            C1530300pof.LIZ(getMessage.invoke());
        }
    }

    public static final void LIZIZ(Function0<Unit> execute) {
        Intrinsics.checkNotNullParameter(execute, "execute");
        if (BulletEnv.Companion.getInstance().LIZ) {
            execute.invoke();
        }
    }
}
