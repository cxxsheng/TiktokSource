package X;

import com.ss.android.ugc.pendant.ability.IGoldPendantAbility;
import com.ss.android.ugc.pendant.new_pendant_frame.factory.INewPendantFactory;
import com.ss.android.ugc.pendant_base.new_pendant_frame.base.NewPendantFactoryImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fMP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1128380fMP {
    public static final /* synthetic */ int LIZ = 0;

    public static IGoldPendantAbility LIZ(Class clazz) {
        InterfaceC1128400fMR interfaceC1128400fMRLIZLLL;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        INewPendantFactory iNewPendantFactoryLJ = NewPendantFactoryImpl.LJ();
        if (iNewPendantFactoryLJ != null && (interfaceC1128400fMRLIZLLL = iNewPendantFactoryLJ.LIZLLL()) != null) {
            return interfaceC1128400fMRLIZLLL.query(clazz);
        }
        return null;
    }
}
