package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.internal.Intrinsics;

@ABKey("slide_monitor")
/* renamed from: X.0isC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1263410isC {

    @Group(isDefault = true, value = "default")
    public static final C1263400isB LIZ = new C1263400isB();
    public static C1263400isB LIZIZ;

    public static C1263400isB LIZ() {
        C1263400isB c1263400isB = LIZIZ;
        if (c1263400isB != null) {
            Intrinsics.checkNotNull(c1263400isB, "null cannot be cast to non-null type com.ss.android.ugc.aweme.fps.SlideMonitorConfig");
            return c1263400isB;
        }
        return LIZ;
    }
}
