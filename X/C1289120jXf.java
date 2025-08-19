package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.internal.Intrinsics;

@ABKey("do_frame_live_inner")
/* renamed from: X.0jXf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1289120jXf {

    @Group(isDefault = true, value = "default")
    public static final C1289200jXn LIZ = new C1289200jXn();
    public static C1289200jXn LIZIZ;

    public static C1289200jXn LIZ() {
        C1289200jXn c1289200jXn = LIZIZ;
        if (c1289200jXn != null) {
            Intrinsics.checkNotNull(c1289200jXn, "null cannot be cast to non-null type com.ss.android.ugc.aweme.opt.doframe.LiveInnerConfig");
            return c1289200jXn;
        }
        return LIZ;
    }
}
