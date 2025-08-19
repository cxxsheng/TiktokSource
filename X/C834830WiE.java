package X;

import android.content.Context;
import android.view.LayoutInflater;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WiE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C834830WiE extends LayoutInflater {
    public final LayoutInflater LIZ;

    @Override // android.view.LayoutInflater
    public final LayoutInflater cloneInContext(Context newContext) {
        Intrinsics.checkNotNullParameter(newContext, "newContext");
        LayoutInflater layoutInflaterCloneInContext = LayoutInflater.from(getContext()).cloneInContext(newContext);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterCloneInContext, "cloneInContext(...)");
        return layoutInflaterCloneInContext;
    }

    public C834830WiE(Context context, LayoutInflater layoutInflater) {
        super(context);
        this.LIZ = layoutInflater;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    @Override // android.view.LayoutInflater
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View inflate(int r16, android.view.ViewGroup r17, boolean r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C834830WiE.inflate(int, android.view.ViewGroup, boolean):android.view.View");
    }
}
