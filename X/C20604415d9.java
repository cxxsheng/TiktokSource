package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15d9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20604415d9 {
    public static final boolean LIZIZ(C20605015dF c20605015dF) {
        Bundle bundle;
        if (c20605015dF == null || (bundle = c20605015dF.LIZIZ) == null || !bundle.getBoolean("isOnline", false)) {
            return false;
        }
        return true;
    }

    public static final View LIZ(int i, Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        View viewInflate = LayoutInflater.from(ctx).inflate(i, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }
}
