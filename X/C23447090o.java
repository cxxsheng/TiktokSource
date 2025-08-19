package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.oscar.threads.CoroutinesExtKt$delay$1;
import com.bytedance.oscar.threads.OscarDispatcher;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.090o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23447090o {
    public static void LIZ(Runnable runnable) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, OscarDispatcher.LIZJ, null, new CoroutinesExtKt$delay$1(ImSdkSlowDbOpCostLimitSettings.DEFAULT, runnable, null), 2, null);
    }
}
