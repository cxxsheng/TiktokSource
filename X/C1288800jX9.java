package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.internal.Intrinsics;

@ABKey("do_frame_homepage_hot")
/* renamed from: X.0jX9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1288800jX9 {

    @Group(isDefault = true, value = "default")
    public static final C1288790jX8 LIZ = new C1288790jX8();
    public static C1288790jX8 LIZIZ;

    public static C1288790jX8 LIZ() {
        C1288790jX8 c1288790jX8 = LIZIZ;
        if (c1288790jX8 != null) {
            Intrinsics.checkNotNull(c1288790jX8, "null cannot be cast to non-null type com.ss.android.ugc.aweme.opt.doframe.HomepageConfig");
            return c1288790jX8;
        }
        return LIZ;
    }
}
