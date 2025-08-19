package X;

import com.ss.android.ugc.aweme.net.model.ScopeEnum;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1I5C, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I5C {
    @JvmStatic
    public static boolean LIZ(String channel, int i) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        if (StringsKt__StringsJVMKt.equals("local_test", channel, true)) {
            if (i != ScopeEnum.ALL.getScope() && i != ScopeEnum.LOCAL_TEST.getScope() && i != ScopeEnum.OFFLINE.getScope()) {
                return false;
            }
        } else {
            if (StringsKt__StringsJVMKt.equals("lark_inhouse", channel, true)) {
                if (i == ScopeEnum.ALL.getScope() || i == ScopeEnum.IN_HOUSE.getScope() || i == ScopeEnum.OFFLINE.getScope()) {
                    return true;
                }
                return false;
            }
            if (i == ScopeEnum.ALL.getScope() || i == ScopeEnum.ONLINE.getScope()) {
                return true;
            }
            return false;
        }
        return true;
    }
}
