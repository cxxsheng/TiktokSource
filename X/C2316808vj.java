package X;

import com.ss.android.ugc.aweme.shortvideo.util.MobEventExtKt$mobEventAsync$1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.08vj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2316808vj {
    public static void LIZ(boolean z, Function0 callback) {
        GlobalScope scope = GlobalScope.INSTANCE;
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!z) {
            callback.invoke();
        } else {
            BuildersKt__Builders_commonKt.launch$default(scope, null, null, new MobEventExtKt$mobEventAsync$1(callback, null), 3, null);
        }
    }
}
