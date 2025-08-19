package X;

import android.os.Bundle;
import com.bytedance.android.gamecp.common.utils.GameCPSafeConvertUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11j8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19622311j8 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        return GameCPSafeConvertUtils.LJ(bundle.get(key));
    }

    public static Integer LIZ(Integer num, String key, Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Integer numLIZLLL = GameCPSafeConvertUtils.LIZLLL(bundle.get(key));
        if (numLIZLLL != null) {
            return numLIZLLL;
        }
        return num;
    }
}
