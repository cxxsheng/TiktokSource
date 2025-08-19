package X;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Single;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yFd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1854540yFd implements C15EJ {
    public final InterfaceC414170G5s LIZ;
    public final /* synthetic */ InterfaceC414170G5s LIZIZ;

    @Override // X.C15EJ
    public final Object LIZ() {
        return this.LIZ;
    }

    public C1854540yFd(InterfaceC414170G5s interfaceC414170G5s) {
        this.LIZIZ = interfaceC414170G5s;
        this.LIZ = interfaceC414170G5s;
    }

    public final Single LJIILIIL(int i, String field) {
        Intrinsics.checkNotNullParameter(field, "field");
        return this.LIZIZ.LIZIZ(i, field);
    }

    public final Single<BaseResponse> LJIILLIIL(String field, String value) {
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(value, "value");
        return this.LIZIZ.LIZ(field, value);
    }
}
