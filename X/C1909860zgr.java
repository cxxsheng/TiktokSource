package X;

import com.bytedance.locallife.dito.data.DitoPage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zgr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1909860zgr {
    public final String LIZ;
    public final Function1<DitoPage, Unit> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1909860zgr(String cacheKey, Function1<? super DitoPage, Unit> callback) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = cacheKey;
        this.LIZIZ = callback;
    }
}
