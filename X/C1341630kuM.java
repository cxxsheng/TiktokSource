package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.collect.core.BaseCollectPresenter;
import com.ss.android.ugc.aweme.o.collect.core.CollectAction;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kuM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1341630kuM extends BaseCollectPresenter {
    public final C1341610kuK j = new InterfaceC1341570kuG() { // from class: X.0kuK
        @Override // X.InterfaceC1341570kuG
        public final void LIZ(CollectAction action) {
            Intrinsics.checkNotNullParameter(action, "action");
        }

        @Override // X.InterfaceC1341570kuG
        public final void LIZJ(CollectAction action) {
            Intrinsics.checkNotNullParameter(action, "action");
        }

        @Override // X.InterfaceC1341570kuG
        public final void LIZLLL(CollectAction action) {
            Intrinsics.checkNotNullParameter(action, "action");
        }

        @Override // X.InterfaceC1341570kuG
        public final void LJ(Map<String, String> mobExtra) {
            Intrinsics.checkNotNullParameter(mobExtra, "mobExtra");
        }

        @Override // X.InterfaceC1341570kuG
        public final void LJFF(CollectAction action) {
            Intrinsics.checkNotNullParameter(action, "action");
        }

        @Override // X.InterfaceC1341570kuG
        public final void LIZIZ(Aweme aweme, CollectAction collectAction) {
            C1341590kuI.LIZ(aweme, collectAction);
        }

        @Override // X.InterfaceC1341570kuG
        public final void LJI(CollectAction action, Aweme aweme, InterfaceC1319840kLD params, EventMapBuilder builder) {
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(builder, "builder");
            builder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(aweme.getRequestId()));
        }
    };

    @Override // com.ss.android.ugc.aweme.o.collect.core.BaseCollectPresenter
    public final InterfaceC1341570kuG LJJIJ() {
        return this.j;
    }
}
