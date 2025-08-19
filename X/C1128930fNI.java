package X;

import com.ss.android.ugc.pendant.IPendantFactory;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fNI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1128930fNI {
    public static final /* synthetic */ int LIZ = 0;

    public static InterfaceC1127140fKP LIZ(Class clazz) {
        InterfaceC1129490fOC interfaceC1129490fOCLJ;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        IPendantFactory iPendantFactoryLJII = PendantFactoryImpl.LJII();
        if (iPendantFactoryLJII != null && (interfaceC1129490fOCLJ = iPendantFactoryLJII.LJ()) != null) {
            return interfaceC1129490fOCLJ.query(clazz);
        }
        return null;
    }
}
