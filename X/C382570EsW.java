package X;

import com.ss.android.ugc.aweme.socialrelation.model.SRException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EsW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C382570EsW {
    public static C382600EsZ LIZJ(Object obj, AbstractC382840Esx source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return new C382600EsZ(obj, source);
    }

    public static C382600EsZ LIZ(SRException exception, AbstractC382840Esx source) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        Intrinsics.checkNotNullParameter(source, "source");
        return new C382600EsZ(new C382590EsY(exception), source);
    }

    public static C382600EsZ LIZIZ(Throwable th, AbstractC382840Esx source) {
        Intrinsics.checkNotNullParameter(source, "source");
        SRException.Companion.getClass();
        return new C382600EsZ(new C382590EsY(C382550EsU.LIZ(th)), source);
    }
}
