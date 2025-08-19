package X;

import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hqt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1224160hqt {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Bundle bundle) {
        String string;
        if (bundle != null) {
            string = bundle.getString("enable_goods_scan");
        } else {
            string = null;
        }
        return Intrinsics.areEqual(string, ProfileManager.VERSION);
    }
}
