package X;

import android.content.Context;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D3i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C337110D3i {
    public static final boolean LIZ = ECSettingKeys.getECOM_PDP_FREQUENCY_CONTROL();

    public static String LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Boolean boolValueOf = Boolean.valueOf(LIZ);
        if (!boolValueOf.booleanValue()) {
            return null;
        }
        boolValueOf.booleanValue();
        return KevaSpAopHook.getSharedPreferences(context, "js_kv_methods_20191113", 0).getString("pdp_frequency_control", null);
    }
}
