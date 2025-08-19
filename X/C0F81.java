package X;

import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.util.CommonSubscribeLogger$invoke$1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.ThreadPoolDispatcherKt;

/* renamed from: X.0F81, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F81 {
    public static final CoroutineScope LIZ = CoroutineScopeKt.CoroutineScope(ThreadPoolDispatcherKt.newSingleThreadContext("CommonSubscribeLogger"));

    public static void LIZIZ(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "str");
        LIZ("CommonSubscribeLogger", str, z);
    }

    public static void LIZ(String tag, String str, boolean z) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(str, "str");
        if (z) {
            C384910EwI.LIZIZ.LJ(tag, str, false);
        } else {
            BuildersKt__Builders_commonKt.async$default(LIZ, null, null, new CommonSubscribeLogger$invoke$1(tag, str, null), 3, null);
        }
    }
}
