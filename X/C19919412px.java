package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.imc.resource.utils.DynamicUtils;
import com.bytedance.imc.resource.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12px, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19919412px {
    public static SharedPreferences LIZ;

    public static void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZ = KevaSpAopHook.getSharedPreferences(context, "imc_resource_local_shared_preferences", 0);
        AtomicBoolean atomicBoolean = DynamicUtils.LIZ;
        ThreadUtilsKt.LIZ(AFLambdaS338S0000000_40.get$arr$(86));
    }
}
