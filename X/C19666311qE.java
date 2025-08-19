package X;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11qE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19666311qE {
    public static final int LIZ(C19619511ig c19619511ig) {
        String str;
        if (c19619511ig != null) {
            str = c19619511ig.LJJ;
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, ProfileManager.VERSION) ? 1 : 0;
    }
}
