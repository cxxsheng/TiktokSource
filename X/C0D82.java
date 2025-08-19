package X;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D82, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D82 {
    public static final /* synthetic */ int LIZ = 0;

    public static C0D80 LIZ(int i, Context context, String text) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        C0D80 c0d80 = new C0D80(context, null, 0);
        c0d80.setIcon(i);
        c0d80.setText(text);
        return c0d80;
    }
}
