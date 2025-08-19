package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14vS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20463114vS {
    @JvmStatic
    public static C20463014vR LIZ(Aweme aweme, C2255091D8e partSeeRequest, Function1 function1) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(partSeeRequest, "partSeeRequest");
        C20462914vQ c20462914vQ = new C20462914vQ(aweme, partSeeRequest);
        function1.invoke(c20462914vQ);
        return new C20463014vR(c20462914vQ);
    }
}
