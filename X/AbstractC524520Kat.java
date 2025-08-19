package X;

import com.ss.android.ugc.aweme.external.ability.InternalCheckErrResult;
import com.ss.android.ugc.aweme.services.external.ability.IPageToFinish;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kat, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC524520Kat {
    public final IPageToFinish LIZ;
    public final Function1<InternalCheckErrResult, Integer> LIZIZ;

    public abstract void LIZIZ();

    public final void LIZ(InternalCheckErrResult type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ.onFinish(this.LIZIZ.invoke(type).intValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC524520Kat(IPageToFinish externalListener, Function1<? super InternalCheckErrResult, Integer> converter) {
        Intrinsics.checkNotNullParameter(externalListener, "externalListener");
        Intrinsics.checkNotNullParameter(converter, "converter");
        this.LIZ = externalListener;
        this.LIZIZ = converter;
    }
}
