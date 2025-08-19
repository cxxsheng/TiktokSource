package X;

import android.content.Context;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TVX, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TVX {
    @JvmStatic
    public static C0TVV LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C0TVV.a == null) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            C0TVV.a = new C0TVV(applicationContext);
        }
        C0TVV c0tvv = C0TVV.a;
        Intrinsics.checkNotNull(c0tvv, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.policysecurity.OriginalSoundSQLiteHelper");
        return c0tvv;
    }
}
