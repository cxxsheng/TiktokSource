package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.avframework.livestreamv2.core.LiveCore;
import kotlin.Pair;

/* renamed from: X.16xi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20986716xi {
    public static final IRoom LIZ() {
        C20880916ge c20880916geLLLLZLL;
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
        if (interfaceC20901816k1LJIIJ == null || (c20880916geLLLLZLL = interfaceC20901816k1LJIIJ.LLLLZLL()) == null) {
            return null;
        }
        return c20880916geLLLLZLL.LIZ();
    }

    public static final long LIZIZ() {
        C20880916ge c20880916geLLLLZLL;
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
        if (interfaceC20901816k1LJIIJ != null && (c20880916geLLLLZLL = interfaceC20901816k1LJIIJ.LLLLZLL()) != null) {
            return c20880916geLLLLZLL.LIZLLL();
        }
        return 0L;
    }

    public static final String LIZJ() {
        C20880916ge c20880916geLLLLZLL;
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
        if (interfaceC20901816k1LJIIJ == null || (c20880916geLLLLZLL = interfaceC20901816k1LJIIJ.LLLLZLL()) == null) {
            return null;
        }
        return c20880916geLLLLZLL.LJ();
    }

    public static final Pair<Integer, Integer> LIZLLL() {
        C20991216yR c20991216yRLJLJLJ;
        Object obj;
        int videoWidth;
        LiveCore.Builder builder;
        LiveCore.Builder builder2;
        InterfaceC20862716di interfaceC20862716diLIZLLL = C20901916k2.LIZLLL();
        LiveCore liveCore = null;
        if (interfaceC20862716diLIZLLL == null || (c20991216yRLJLJLJ = interfaceC20862716diLIZLLL.LJLJLJ()) == null) {
            return null;
        }
        C20993716yq liveCore2 = c20991216yRLJLJLJ.getLiveCore();
        if (liveCore2 != null) {
            obj = liveCore2.LIZIZ;
        } else {
            obj = null;
        }
        if (obj instanceof LiveCore) {
            liveCore = (LiveCore) obj;
        }
        int videoHeight = 0;
        if (liveCore != null && (builder2 = liveCore.getBuilder()) != null) {
            videoWidth = builder2.getVideoWidth();
        } else {
            videoWidth = 0;
        }
        Integer numValueOf = Integer.valueOf(videoWidth);
        if (liveCore != null && (builder = liveCore.getBuilder()) != null) {
            videoHeight = builder.getVideoHeight();
        }
        return new Pair<>(numValueOf, Integer.valueOf(videoHeight));
    }
}
