package X;

import cn.ever.cloud.sdk.exception.EcException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kg5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527740Kg5 {
    public static final Integer LIZ(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        if (th instanceof EcException) {
            return Integer.valueOf(((EcException) th).getCode());
        }
        return null;
    }
}
