package X;

import com.ss.android.ugc.aweme.im.format.base.network.Extra;
import com.ss.android.ugc.aweme.im.format.base.network.RequestError;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12MM, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12MM extends C12MK<Object, Extra> implements C12MS {
    public final int LIZJ;
    public final RequestError LIZLLL;
    public final Extra LJ;

    @Override // X.C12MS
    public final Extra LIZ() {
        return this.LJ;
    }

    @Override // X.C12MS
    public final RequestError getError() {
        return this.LIZLLL;
    }

    @Override // X.C12MS
    public final int getStatusCode() {
        return this.LIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12MM(int i, RequestError error, Extra errorExtra) {
        super(Unit.INSTANCE, errorExtra);
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(errorExtra, "errorExtra");
        this.LIZJ = i;
        this.LIZLLL = error;
        this.LJ = errorExtra;
    }
}
