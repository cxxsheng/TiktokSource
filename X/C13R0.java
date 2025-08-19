package X;

import X.C13UC;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* renamed from: X.13R0, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13R0 {
    public static boolean LIZ;
    public static boolean LIZIZ;

    public static final Lazy LIZ(final Object obj, final String str) {
        final boolean z = false;
        if (LIZIZ) {
            return new C13UC(str, obj, false);
        }
        Lazy lazy = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<Object>() { // from class: com.ss.android.ugc.playerkit.exp.PlayerSettingCenterKt$lazySettingVal$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return new C13UC(str, obj, z).LIZ();
            }
        });
        PlayerSettingCenter.getNewMap().put(str, "");
        return lazy;
    }
}
