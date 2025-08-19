package X;

import com.bytedance.android.live.recharge.platform.business.model.diamond.IPanelExtraInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17n8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21175917n8 {
    public static final int LIZ(AbstractC21156117jw abstractC21156117jw) {
        C21176517nE c21176517nE;
        Intrinsics.checkNotNullParameter(abstractC21156117jw, "<this>");
        if ((abstractC21156117jw instanceof C21176517nE) && (c21176517nE = (C21176517nE) abstractC21156117jw) != null) {
            return c21176517nE.LIZJ;
        }
        return 0;
    }

    public static final int LIZIZ(AbstractC21156117jw abstractC21156117jw) {
        C21176517nE c21176517nE;
        Intrinsics.checkNotNullParameter(abstractC21156117jw, "<this>");
        if ((abstractC21156117jw instanceof C21176517nE) && (c21176517nE = (C21176517nE) abstractC21156117jw) != null) {
            return c21176517nE.LIZLLL;
        }
        return 0;
    }

    public static final IPanelExtraInfo LIZJ(AbstractC21156117jw abstractC21156117jw) {
        Intrinsics.checkNotNullParameter(abstractC21156117jw, "<this>");
        return abstractC21156117jw.LIZJ().getPanelExtraInfo().get(Long.valueOf(abstractC21156117jw.LJI()));
    }
}
