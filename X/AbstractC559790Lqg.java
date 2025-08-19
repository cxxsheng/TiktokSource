package X;

import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;

/* renamed from: X.0Lqg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC559790Lqg implements C0LU9<IMContact> {
    public Object LIZ;

    public abstract boolean LJ(IMContact iMContact);

    @Override // X.C0LU9
    public final Object LIZIZ(C0LUJ c0luj, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    @Override // X.C0LU9
    public final Object LIZLLL(C0LUJ c0luj, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    @Override // X.C0LU9
    public final Object LIZJ(C0LUJ c0luj, List<? extends IMContact> list, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    @Override // X.C0LU9
    public final Object LIZ(C0LUJ c0luj, IMContact iMContact, Continuation continuation) {
        return Boxing.boxBoolean(LJ(iMContact));
    }
}
