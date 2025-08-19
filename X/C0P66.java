package X;

import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.revenue.service.livecore.ICharacterEnumParam;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P66, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P66 {
    public static C0P65 LIZ(Config.Character real) {
        Intrinsics.checkNotNullParameter(real, "real");
        if (real == Config.Character.ANCHOR) {
            return LIZIZ(ICharacterEnumParam.ANCHOR);
        }
        if (real == Config.Character.GUEST) {
            return LIZIZ(ICharacterEnumParam.GUEST);
        }
        return null;
    }

    public static C0P65 LIZIZ(ICharacterEnumParam type) {
        Intrinsics.checkNotNullParameter(type, "type");
        int i = C0P67.LIZ[type.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return C0P65.c;
            }
            throw new NoWhenBranchMatchedException();
        }
        return C0P65.b;
    }
}
