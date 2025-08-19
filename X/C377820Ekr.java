package X;

import com.ss.android.ugc.aweme.localize.service.integrate.database.LocalizeDbException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ekr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C377820Ekr {
    public static C377670Ekc LIZIZ(Object obj) {
        return new C377670Ekc(obj, null);
    }

    public static C377670Ekc LIZ(LocalizeDbException exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        return new C377670Ekc(null, exception);
    }
}
