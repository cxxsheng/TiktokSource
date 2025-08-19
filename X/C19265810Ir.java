package X;

import com.ss.android.ugc.aweme.profile.OrderType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Ir, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19265810Ir implements InterfaceC19266010It {
    public static final C19265810Ir LIZ = new C19265810Ir();
    public static final List<InterfaceC19265710Iq> LIZIZ = new ArrayList();

    @Override // X.InterfaceC19266010It
    public final void LIZ(OrderType type, Map<String, String> extraParams) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Iterator<InterfaceC19265710Iq> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(type, extraParams);
        }
    }
}
