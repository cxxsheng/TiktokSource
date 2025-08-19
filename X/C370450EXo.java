package X;

import com.bytedance.kmp.play_feedback.util.KLogKt$kLogi$1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* renamed from: X.0EXo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C370450EXo {
    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), Dispatchers.getMain().getImmediate(), null, new KLogKt$kLogi$1("", msg, null), 2, null);
    }
}
