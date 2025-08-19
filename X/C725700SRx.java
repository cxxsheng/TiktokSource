package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.draft.SaveDraftAddUserActionParamsSwitch;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SRx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C725700SRx {
    public static final void LIZ(EventMapBuilder builder, InterfaceC744940T3x interfaceC744940T3x) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Lazy lazy = SaveDraftAddUserActionParamsSwitch.LIZ;
        if (((Boolean) SaveDraftAddUserActionParamsSwitch.LIZ.getValue()).booleanValue() && interfaceC744940T3x != null) {
            C2268221DjV.LIZ().LJIIJJI().LJIILLIIL(builder, interfaceC744940T3x);
            builder.appendParam(C0SLO.LIZ(interfaceC744940T3x.Vq()));
            C2268221DjV.LIZ().LJIIJJI().LJIJI(builder, interfaceC744940T3x);
        }
    }
}
