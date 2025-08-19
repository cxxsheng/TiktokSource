package X;

import com.bytedance.android.ec.core.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NJW, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NJW {
    public static C0NJY LIZ(C0NJX dto, int i) {
        Intrinsics.checkNotNullParameter(dto, "dto");
        if (!dto.LJ()) {
            return null;
        }
        C0NJY c0njy = new C0NJY(i);
        c0njy.j = dto.LIZIZ();
        C0NJV c0njvLIZLLL = dto.LIZLLL();
        if (c0njvLIZLLL != null) {
            c0njy.f1826m = new C0NJU(c0njvLIZLLL.LIZJ(), c0njvLIZLLL.LIZ(), c0njvLIZLLL.LIZIZ(), c0njvLIZLLL.LIZLLL());
        }
        String strLIZ = dto.LIZ();
        if (strLIZ != null) {
            c0njy.k = (C0NJS) GsonUtil.fromJson(strLIZ, C0NJS.class);
        }
        return c0njy;
    }
}
