package X;

import android.os.Bundle;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0VGB, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VGB {
    @JvmStatic
    public static C0VG3 LIZ(int i, String str, String str2, String str3) {
        Bundle bundle = new Bundle();
        bundle.putString("uid", str);
        bundle.putInt("type", i);
        bundle.putString("mobile", str2);
        bundle.putString("ticket", str3);
        C0VG3 c0vg3 = new C0VG3();
        c0vg3.setArguments(bundle);
        return c0vg3;
    }
}
