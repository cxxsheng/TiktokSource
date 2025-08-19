package X;

import Y.AObjectS29S0000000_20;
import android.content.Context;
import com.ss.android.ugc.aweme.ability.IAppContextAbility;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wrt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C840820Wrt {
    public static IAppContextAbility LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new AObjectS29S0000000_20(4));

    public static IAppContextAbility LIZ() {
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IAppContextAbility) value;
    }

    public static int LIZIZ() {
        return LIZ().getAppId();
    }

    public static Context LIZJ() {
        return LIZ().getApplicationContext();
    }
}
