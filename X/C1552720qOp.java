package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.common.utility.Logger;
import com.ss.android.ugc.aweme.playable.BasePlayableRifle;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qOp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1552720qOp {
    @JvmStatic
    public static BasePlayableRifle LIZ(C1552700qOn config) {
        Intrinsics.checkNotNullParameter(config, "config");
        int i = C1541910q7O.LIZ[config.LIZIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return new BasePlayableRifle(config);
            }
            Context context = config.LIZ;
            if (context instanceof Activity) {
                return new C1552780qOv(config, (Activity) context);
            }
            Logger.throwException(new IllegalArgumentException("context is not an activity"));
            return new BasePlayableRifle(config);
        }
        return new C1552730qOq(config);
    }
}
