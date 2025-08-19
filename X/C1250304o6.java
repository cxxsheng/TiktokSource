package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04o6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1250304o6 {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function1<String, Unit> LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1250304o6(Function0<Unit> goSearchPage, Function0<Unit> goSearchPageWithQuery, Function1<? super String, Unit> goSearchPageWithTag) {
        Intrinsics.checkNotNullParameter(goSearchPage, "goSearchPage");
        Intrinsics.checkNotNullParameter(goSearchPageWithQuery, "goSearchPageWithQuery");
        Intrinsics.checkNotNullParameter(goSearchPageWithTag, "goSearchPageWithTag");
        this.LIZ = goSearchPage;
        this.LIZIZ = goSearchPageWithQuery;
        this.LIZJ = goSearchPageWithTag;
    }
}
