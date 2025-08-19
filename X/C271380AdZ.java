package X;

import com.bytedance.android.livesdk.utils.MultiLinkSettingHelper;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0AdZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C271380AdZ {
    public static void LIZIZ(InterfaceC271390Ada interfaceC271390Ada, long j, boolean z, int i, int i2, C270860Acj c270860Acj, long j2, long j3, String str, Function1 function1, int i3) {
        String str2 = str;
        long j4 = j3;
        long j5 = j2;
        int iLJII = i;
        if ((i3 & 4) != 0) {
            iLJII = ((C0BZ7) MultiLinkSettingHelper.LIZ.getValue()).LJII();
        }
        if ((i3 & 32) != 0) {
            j5 = 0;
        }
        if ((i3 & 64) != 0) {
            j4 = 0;
        }
        Function1 function12 = null;
        if ((i3 & 128) != 0) {
            str2 = null;
        }
        if ((i3 & 256) == 0) {
            function12 = function1;
        }
        interfaceC271390Ada.uy0(j, z, iLJII, i2, c270860Acj, j5, j4, str2, function12);
    }
}
