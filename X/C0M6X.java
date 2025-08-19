package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.jvm.JvmStatic;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0M6X, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M6X {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ(String str) {
        if (str == null) {
            return false;
        }
        return StringsKt__StringsJVMKt.startsWith$default(str, UGCMonitor.TYPE_VIDEO, false, 2, null);
    }
}
