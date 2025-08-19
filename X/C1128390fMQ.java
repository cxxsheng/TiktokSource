package X;

import com.ss.android.ugc.pendant.ability.IGoldPendantAbility;
import com.ss.android.ugc.pendant.new_pendant_frame.factory.INewPendantFactory;
import com.ss.android.ugc.pendant_base.new_pendant_frame.base.NewPendantFactoryImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fMQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1128390fMQ {
    public static final /* synthetic */ int LIZ = 0;

    public static IGoldPendantAbility LIZ(Class clazz) {
        InterfaceC1128400fMR interfaceC1128400fMRLIZIZ;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        INewPendantFactory iNewPendantFactoryLJ = NewPendantFactoryImpl.LJ();
        if (iNewPendantFactoryLJ != null && (interfaceC1128400fMRLIZIZ = iNewPendantFactoryLJ.LIZIZ()) != null) {
            return interfaceC1128400fMRLIZIZ.query(clazz);
        }
        return null;
    }
}
