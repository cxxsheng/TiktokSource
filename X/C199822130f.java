package X;

import com.ss.ugc.clientai.core.api.SmartServiceManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.130f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199822130f {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, long j, int i2, String locateItemId, boolean z) {
        Intrinsics.checkNotNullParameter(locateItemId, "locateItemId");
        C19948512ue c19948512ue = new C19948512ue();
        c19948512ue.LJIIJJI(locateItemId, "locate_aid");
        c19948512ue.LJIIJJI(Long.valueOf(j), "req_duration");
        c19948512ue.LJIIJJI(Integer.valueOf(i2), "strategy");
        c19948512ue.LJIIJJI(Boolean.valueOf(z), "is_req_success");
        c19948512ue.LJIIJJI(Integer.valueOf(i), "total_aweme_count");
        SmartServiceManager.Companion.instance().onNotifyCommonEvent("post_locate_magic_number_real_report", c19948512ue);
    }
}
