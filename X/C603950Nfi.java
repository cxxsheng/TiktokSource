package X;

import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nfi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C603950Nfi {
    public static final void LIZ(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (ECAppInfoService.INSTANCE.isLocalTest()) {
            block.invoke();
        }
    }
}
