package X;

import com.ss.android.ugc.aweme.base.SearchCardParams;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XrK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C865950XrK {
    public final C0ZHL LIZ;
    public final Function0<Integer> LIZIZ;
    public final SearchCardParams LIZJ;

    public final int LIZ() {
        return this.LIZIZ.invoke().intValue();
    }

    public C865950XrK(C0ZHL c0zhl, Function0<Integer> positionProvider, SearchCardParams params) {
        Intrinsics.checkNotNullParameter(positionProvider, "positionProvider");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = c0zhl;
        this.LIZIZ = positionProvider;
        this.LIZJ = params;
    }
}
