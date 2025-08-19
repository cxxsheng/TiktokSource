package X;

import com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService;
import com.bytedance.android.live.broadcastgame.api.xplay.XplayScene;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.revenue.broadcast.xplay.RevXplayScene;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt__SequencesKt;

/* renamed from: X.0o0a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1460810o0a implements InterfaceC1455260nrd, C07VH {
    public C1460800o0Z a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0nrf, X.0o0Z] */
    @Override // X.InterfaceC1455260nrd
    public final InterfaceC1455280nrf getXplayGlobalService() {
        C1460800o0Z c1460800o0Z = this.a;
        if (c1460800o0Z == null) {
            final InterfaceC1465670o8Q xplayGlobalService = ((IMiddlewareInteractGameService) ServiceManager.LJIIJ(IMiddlewareInteractGameService.class)).getXplayGlobalService();
            ?? r1 = new InterfaceC1455280nrf(xplayGlobalService) { // from class: X.0o0Z
                public final InterfaceC1465670o8Q LIZ;

                {
                    this.LIZ = xplayGlobalService;
                    new ConcurrentHashMap();
                }

                @Override // X.InterfaceC1455280nrf
                public final boolean LIZ(RevXplayScene... scenes) {
                    XplayScene xplayScene;
                    Intrinsics.checkNotNullParameter(scenes, "scenes");
                    for (RevXplayScene revXplayScene : SequencesKt__SequencesKt.asSequence(ArrayIteratorKt.iterator(scenes))) {
                        InterfaceC1465670o8Q interfaceC1465670o8Q = this.LIZ;
                        if (interfaceC1465670o8Q != null) {
                            Intrinsics.checkNotNullParameter(revXplayScene, "<this>");
                            int i = C0UL0.LIZ[revXplayScene.ordinal()];
                            if (i != 1) {
                                if (i != 2) {
                                    if (i == 3) {
                                        xplayScene = XplayScene.TalkRoom;
                                    } else {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                } else {
                                    xplayScene = XplayScene.RevenueLink;
                                }
                            } else {
                                xplayScene = XplayScene.Video;
                            }
                            if (interfaceC1465670o8Q.LJIILIIL(xplayScene)) {
                                return true;
                            }
                        }
                    }
                    return false;
                }
            };
            this.a = r1;
            return r1;
        }
        return c1460800o0Z;
    }
}
