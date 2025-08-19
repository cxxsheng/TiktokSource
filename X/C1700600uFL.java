package X;

import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uFL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1700600uFL implements InterfaceC934060aIz<C1701930uHU, C1700610uFM> {
    @Override // X.InterfaceC934060aIz
    public final Class<C1700610uFM> LIZ() {
        return C1700610uFM.class;
    }

    @Override // X.InterfaceC934060aIz
    public final C1701930uHU LIZIZ(C0M4N dispatcher, C1701930uHU data, C1700610uFM c1700610uFM) {
        C1700610uFM action = c1700610uFM;
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(action, "action");
        List<User> list = action.LIZ;
        if (list != null && !list.isEmpty()) {
            dispatcher.Ej0(new C1700560uFH(true, action.LIZ, action.LIZIZ), false);
            return data;
        }
        dispatcher.Ej0(new C1700560uFH(false, null, action.LIZIZ), false);
        return data;
    }
}
