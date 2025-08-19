package X;

import android.content.Context;
import android.view.LayoutInflater;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0juL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1303180juL extends LayoutInflater {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1303180juL(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.LayoutInflater
    public final LayoutInflater cloneInContext(Context context) {
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        return new C1303180juL(context2);
    }
}
