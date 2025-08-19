package X;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0As6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C280390As6 {
    public static C280380As5 LIZ(long j, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        C280380As5 c280380As5 = new C280380As5();
        Bundle bundle2 = new Bundle();
        bundle2.putLong("LiveLiteFragment_room_id", j);
        bundle2.putBundle("LiveLiteFragment_origin_bundle", bundle);
        if (str != null && str.length() != 0) {
            bundle2.putString("LiveLiteFragment_origin_url", str);
        }
        c280380As5.setArguments(bundle2);
        return c280380As5;
    }
}
