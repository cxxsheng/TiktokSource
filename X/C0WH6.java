package X;

import com.bytedance.common.utility.StringUtils;
import com.ss.android.ugc.aweme.backflow.command.CommandObserver;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0WH6, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WH6 {
    public static CommandObserver LIZIZ() {
        if (CommandObserver.j == null) {
            synchronized (CommandObserver.class) {
                if (CommandObserver.j == null) {
                    CommandObserver.j = new CommandObserver();
                }
            }
        }
        return CommandObserver.j;
    }

    public static boolean LIZ(String str) {
        if (StringUtils.isEmpty(str)) {
            return false;
        }
        Intrinsics.checkNotNull(str);
        return StringsKt__StringsJVMKt.startsWith$default(str, "tt090_", false, 2, null);
    }
}
