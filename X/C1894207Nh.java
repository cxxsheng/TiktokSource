package X;

import com.bytedance.android.livesdk.chatroom.replay_api.service.VSApplicationScope;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.07Nh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1894207Nh implements C07NV, C07VH {
    public final VSApplicationScope a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public C1894207Nh(VSApplicationScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
    }

    @Override // X.C07NV
    public final boolean isNeedSendShow(String str, String str2) {
        List<String> list = C2300311EuA.LIZ;
        if (str == null || str2 == null) {
            return false;
        }
        for (String str3 : C2300311EuA.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('_');
            sb.append(str2);
            if (Intrinsics.areEqual(str3, StringBuilderCache.release(sb)) || ((StringsKt__StringsJVMKt.endsWith$default(str3, "*", false, 2, null) && StringsKt__StringsJVMKt.startsWith$default(str3, str, false, 2, null)) || (StringsKt__StringsJVMKt.startsWith$default(str3, "*", false, 2, null) && StringsKt__StringsJVMKt.endsWith$default(str3, str2, false, 2, null)))) {
                return true;
            }
        }
        return false;
    }
}
