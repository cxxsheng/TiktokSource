package X;

import com.alibaba.android.vlayout.VLayoutALog;
import com.alibaba.android.vlayout.VLayoutALogger;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.ugc.android.cachalot.common.container.core.CachalotLayoutManager;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

@ABKey("search_mix_video_gradually_render")
/* renamed from: X.0hkA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1219990hkA {
    public static final boolean LIZ;

    static {
        boolean z = false;
        if (ABManager.getInstance().getIntValue(true, "search_mix_video_gradually_render", 31744, 0) == 1) {
            z = true;
        }
        LIZ = z;
        if (z) {
            boolean z2 = CachalotLayoutManager.k;
            CachalotLayoutManager.k = true;
            VLayoutALogger.logger = new VLayoutALog() { // from class: X.0hk9
                @Override // com.alibaba.android.vlayout.VLayoutALog
                public final void d(String tag, String desc) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(desc, "desc");
                    CachalotALog.LIZIZ(tag, desc);
                }

                @Override // com.alibaba.android.vlayout.VLayoutALog
                public final void i(String tag, String desc) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(desc, "desc");
                    CachalotALog.LJ(tag, desc);
                }

                @Override // com.alibaba.android.vlayout.VLayoutALog
                public final void v(String tag, String desc) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(desc, "desc");
                    Lazy lazy = CachalotALog.LIZ;
                    CachalotALog.LJFF(2, tag, desc);
                }
            };
        }
    }
}
