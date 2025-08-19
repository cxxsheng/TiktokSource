package X;

import com.xiaomi.mipush.sdk.Constants;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LWP, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LWP {
    public static final String LIZ(ArrayDeque arrayDeque) {
        Intrinsics.checkNotNullParameter(arrayDeque, "<this>");
        if (arrayDeque.isEmpty()) {
            return "";
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayDeque, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }
}
