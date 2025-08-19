package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdk.chatroom.replay.paid.PaidReplayManager;
import com.bytedance.android.livesdk.chatroom.replay.paid.PaidReplayPresenter;
import com.bytedance.android.livesdk.chatroom.replay.paid.privilegeClarity.ReplayPrivilegeClarityManager;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06wF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1810406wF implements InterfaceC1819506xi, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1819506xi
    public final PaidReplayPresenter LIZJ() {
        return new PaidReplayPresenter();
    }

    @Override // X.InterfaceC1819506xi
    public final InterfaceC1732506jg LIZ(C071I session, Context context, FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(session, "session");
        if (AnonymousClass0701.LIZLLL().isSaas()) {
            return new InterfaceC1732506jg() { // from class: X.06qz
                @Override // X.InterfaceC1732506jg
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC1732506jg
                public final boolean LIZJ(Boolean bool, Boolean bool2, boolean z) {
                    return false;
                }

                @Override // X.InterfaceC1732506jg
                public final C1819406xh LIZLLL() {
                    return null;
                }

                @Override // X.InterfaceC1732506jg
                public final void LJ(Episode episode, Map map) {
                }

                @Override // X.InterfaceC1732506jg
                public final Map<String, String> LJFF(Episode episode) {
                    return new LinkedHashMap();
                }
            };
        }
        return new PaidReplayManager(session, context, fragmentActivity);
    }

    @Override // X.InterfaceC1819506xi
    public final ReplayPrivilegeClarityManager LIZIZ(C071I session, Context context, FragmentActivity fragmentActivity, C1810506wG playerWidgetSupplier) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(playerWidgetSupplier, "playerWidgetSupplier");
        return new ReplayPrivilegeClarityManager(session, context, playerWidgetSupplier);
    }
}
