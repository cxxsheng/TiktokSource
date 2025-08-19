package X;

import android.view.View;
import android.view.ViewStub;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xnm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C863750Xnm {
    public static final View LIZ(ViewStub viewStub) {
        Intrinsics.checkNotNullParameter(viewStub, "<this>");
        viewStub.setLayoutInflater(new C1167820gO1(viewStub.getContext()));
        View viewInflate = viewStub.inflate();
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }
}
