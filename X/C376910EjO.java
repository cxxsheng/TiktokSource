package X;

import com.ss.android.ugc.aweme.localize.core.access.TableConfigHelper;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EjO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C376910EjO {
    public static final String LIZ(Class<? extends InterfaceC377530EkO> cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Lazy lazy = TableConfigHelper.LIZ;
        for (Map.Entry entry : ((Map) TableConfigHelper.LIZIZ.getValue()).entrySet()) {
            if (Intrinsics.areEqual(((C376760Ej9) entry.getValue()).LIZIZ, cls)) {
                return ((C376760Ej9) entry.getValue()).LIZ;
            }
        }
        return "";
    }
}
