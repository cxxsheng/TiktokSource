package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;

/* renamed from: X.10Ak, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19244310Ak {
    public static final C109C LIZ = new C109C(R.color.__res_0x7f0607c8, R.color.__res_0x7f0607c5, R.color.__res_0x7f0607c3, R.color.__res_0x7f0607c6, R.color.__res_0x7f0607c4, R.color.__res_0x7f06004e, R.drawable.__res_0x7f084b31, 32);
    public static final C109C LIZIZ = new C109C(0, 0, 0, 0, 0, 0, 0, 255);

    public static C109C LIZ(int i, boolean z) {
        C109C c109c = LIZIZ;
        C109C c109c2 = LIZ;
        if (i == 0 ? !z || TiktokSkinHelper.isNightMode() : i != 1) {
            return c109c;
        }
        return c109c2;
    }
}
