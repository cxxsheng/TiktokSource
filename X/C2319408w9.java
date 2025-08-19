package X;

import com.ss.android.ugc.aweme.enterprise.rifle.EnterpriseFlowExtKt$collectOnMainScope$1;
import com.ss.android.ugc.aweme.enterprise.rifle.EnterpriseFlowExtKt$sendValue$1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* renamed from: X.08w9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2319408w9 {
    public static final void LIZ(MutableStateFlow mutableStateFlow, CoroutineScope coroutineScope, Function2 action) {
        Intrinsics.checkNotNullParameter(mutableStateFlow, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        if (coroutineScope == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new EnterpriseFlowExtKt$collectOnMainScope$1(mutableStateFlow, action, null), 3, null);
    }

    public static final void LIZIZ(MutableStateFlow mutableStateFlow, CoroutineScope coroutineScope, AbstractC1554700qS1 newValue) {
        Intrinsics.checkNotNullParameter(mutableStateFlow, "<this>");
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        if (coroutineScope == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new EnterpriseFlowExtKt$sendValue$1(mutableStateFlow, newValue, null), 3, null);
    }
}
