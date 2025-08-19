package X;

import com.ss.android.ugc.aweme.localize.service.storage.LocalizeRunnable;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eke, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C377690Eke implements InterfaceC377920El1 {
    public final String LIZ;

    public C377690Eke(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZ = uid;
    }

    @Override // X.InterfaceC377920El1
    public final LocalizeRunnable LIZ(C377860Ekv readParam, C380870Epm sqlBuilder) {
        Intrinsics.checkNotNullParameter(readParam, "readParam");
        Intrinsics.checkNotNullParameter(sqlBuilder, "sqlBuilder");
        return new LocalizeRunnable(new ALambdaS282S0300000_8(readParam, this, sqlBuilder, 43));
    }
}
