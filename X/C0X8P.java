package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X8P, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X8P {
    public static C0X9C LIZ(Aweme aweme, Function1 lambda) {
        Intrinsics.checkNotNullParameter(lambda, "lambda");
        C0X9C c0x9c = new C0X9C(aweme);
        lambda.invoke(c0x9c);
        return c0x9c;
    }
}
