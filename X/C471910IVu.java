package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IVu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471910IVu {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(BdpAppContext appContext, int i) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_interact_pay_check_result", appContext, null, null);
        builder.kv("errorCode", Integer.valueOf(i));
        builder.kv("errorMsg", "");
        builder.flush();
    }
}
