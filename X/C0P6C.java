package X;

import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.revenue.service.livecore.IMixStreamTypeEnumParam;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P6C, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P6C {
    public static C0P6B LIZ(Config.MixStreamType real) {
        Intrinsics.checkNotNullParameter(real, "real");
        if (real == Config.MixStreamType.CLIENT_MIX) {
            return LIZIZ(IMixStreamTypeEnumParam.CLIENT_MIX);
        }
        if (real == Config.MixStreamType.SERVER_MIX) {
            return LIZIZ(IMixStreamTypeEnumParam.SERVER_MIX);
        }
        if (real == Config.MixStreamType.RTC_CLIENT_MIX) {
            return LIZIZ(IMixStreamTypeEnumParam.RTC_CLIENT_MIX);
        }
        return null;
    }

    public static C0P6B LIZIZ(IMixStreamTypeEnumParam type) {
        Intrinsics.checkNotNullParameter(type, "type");
        int i = C0P6D.LIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return C0P6B.d;
                }
                throw new NoWhenBranchMatchedException();
            }
            return C0P6B.c;
        }
        return C0P6B.b;
    }
}
