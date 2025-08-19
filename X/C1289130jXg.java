package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.internal.Intrinsics;

@ABKey("do_frame_video_play")
/* renamed from: X.0jXg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1289130jXg {

    @Group(isDefault = true, value = "default")
    public static final C1289210jXo LIZ = new C1289210jXo();
    public static C1289210jXo LIZIZ;

    public static C1289210jXo LIZ() {
        C1289210jXo c1289210jXo = LIZIZ;
        if (c1289210jXo != null) {
            Intrinsics.checkNotNull(c1289210jXo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.opt.doframe.VideoPlayConfig");
            return c1289210jXo;
        }
        return LIZ;
    }
}
