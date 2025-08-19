package X;

import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.network.CustomApiServerException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.06rU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1780906rU {
    public static final String LIZ(Throwable th) {
        ApiServerException apiServerException;
        String prompt;
        Intrinsics.checkNotNullParameter(th, "<this>");
        if (!(th instanceof CustomApiServerException) || (prompt = (apiServerException = (ApiServerException) th).getPrompt()) == null || !(!StringsKt__StringsKt.isBlank(prompt))) {
            return null;
        }
        return apiServerException.getPrompt();
    }
}
