package X;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bWf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C980980bWf {
    public static final String LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
            return "feed_insert_card";
        }
        if (Intrinsics.areEqual(str, "2")) {
            return "bottom_dialog";
        }
        return null;
    }
}
