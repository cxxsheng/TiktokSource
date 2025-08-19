package X;

import android.content.Context;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;

/* renamed from: X.10pA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19404910pA {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZ(Context context) {
        if (context == 0) {
            return false;
        }
        if (context instanceof InterfaceC19404810p9) {
            InterfaceC19404810p9 interfaceC19404810p9 = (InterfaceC19404810p9) context;
            boolean zI3 = interfaceC19404810p9.I3();
            boolean zF0 = interfaceC19404810p9.F0();
            if (!zI3) {
                return zF0;
            }
        }
        return TiktokSkinHelper.isNightMode();
    }
}
