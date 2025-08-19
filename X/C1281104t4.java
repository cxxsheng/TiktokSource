package X;

import android.content.Context;
import java.util.ArrayList;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04t4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1281104t4 {
    public final Context LIZ;
    public final C1281204t5 LIZIZ;

    public C1281104t4(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = new C1281204t5(new ArrayList());
    }

    public final void LIZ(int i, Function2 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        String strLJJIII = C1621630sBy.LJJIII(i);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        this.LIZIZ.LIZIZ.add(new C1261704pw(strLJJIII, listener));
    }
}
