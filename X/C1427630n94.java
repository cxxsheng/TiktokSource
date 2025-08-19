package X;

import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import java.util.List;

/* renamed from: X.0n94, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1427630n94 {
    public static final C965490b7g LIZ = (C965490b7g) C21146617iP.LJJ.getValue(null, C21146617iP.LIZ[21]);

    public static boolean LIZ() {
        List<String> listLIZ;
        String channel = ((InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class)).getChannel();
        if (channel == null) {
            channel = "";
        }
        if (!IsNotNullOrEmptyKt.isNotNullOrEmpty(channel) || (listLIZ = LIZ.LIZ()) == null || !listLIZ.contains(channel)) {
            return false;
        }
        return true;
    }
}
