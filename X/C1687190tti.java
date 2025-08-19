package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tti, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1687190tti implements InterfaceC934060aIz<C1701930uHU, C099L> {
    @Override // X.InterfaceC934060aIz
    public final Class<C099L> LIZ() {
        return C099L.class;
    }

    @Override // X.InterfaceC934060aIz
    public final C1701930uHU LIZIZ(C0M4N dispatcher, C1701930uHU data, C099L c099l) {
        C099L action = c099l;
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(action, "action");
        List<Aweme> list = action.LIZ;
        if (list != null && list.size() >= 4) {
            dispatcher.Ej0(new C1687180tth(true, action.LIZ), false);
            return data;
        }
        dispatcher.Ej0(new C1687180tth(false, null), false);
        return data;
    }
}
