package X;

import com.ss.alog.middleware.ALogService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rzw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1614170rzw {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new Object() { // from class: X.0rzz
        };
    }

    @JvmStatic
    public static final void LIZ(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (str == null) {
            str = "";
        }
        ALogService.LJI(tag, str);
    }
}
