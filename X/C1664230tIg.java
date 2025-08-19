package X;

import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tIg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1664230tIg {
    public final StringBuilder LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public C1664230tIg(StringBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZ = builder;
        this.LIZIZ = Constants.ACCEPT_TIME_SEPARATOR_SP;
        this.LIZJ = Constants.COLON_SEPARATOR;
    }

    public final void LIZ(Object obj, String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        AnonymousClass0272.LIZ(this.LIZ, str);
        AnonymousClass0272.LIZ(this.LIZ, this.LIZJ);
        AnonymousClass0272.LIZ(this.LIZ, obj);
        AnonymousClass0272.LIZ(this.LIZ, this.LIZIZ);
    }
}
