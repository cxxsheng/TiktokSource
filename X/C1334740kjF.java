package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("trend_detail_performance_config")
/* renamed from: X.0kjF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1334740kjF {
    public static final C1334750kjG LIZ;

    static {
        C1334750kjG c1334750kjG = new C1334750kjG(15.0f, 15.0f, 12, false, false);
        C1334750kjG c1334750kjG2 = (C1334750kjG) ABManager.getInstance().getValueSafely(true, "trend_detail_performance_config", 31744, C1334750kjG.class, c1334750kjG);
        if (c1334750kjG2 != null) {
            c1334750kjG = c1334750kjG2;
        }
        LIZ = c1334750kjG;
    }
}
