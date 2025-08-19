package X;

import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.NLEPlayerState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S4L, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S4L {
    public static final boolean LIZIZ(NLEPlayerState nLEPlayerState) {
        Intrinsics.checkNotNullParameter(nLEPlayerState, "<this>");
        if (nLEPlayerState != NLEPlayerState.STARTED && nLEPlayerState != NLEPlayerState.PAUSED && nLEPlayerState != NLEPlayerState.SEEKING) {
            return false;
        }
        return true;
    }

    public static final float[] LIZ(InterfaceC741680SwN interfaceC741680SwN, String stickerUuid) {
        NLEPlayerState nLEPlayerStateState;
        Intrinsics.checkNotNullParameter(interfaceC741680SwN, "<this>");
        Intrinsics.checkNotNullParameter(stickerUuid, "stickerUuid");
        INLEPlayer iNLEPlayerLJIIIIZZ = interfaceC741680SwN.getEditor().LJIJJ.invoke().LJIIIIZZ();
        Boolean boolValueOf = null;
        if (iNLEPlayerLJIIIIZZ != null && (nLEPlayerStateState = iNLEPlayerLJIIIIZZ.state()) != null) {
            boolValueOf = Boolean.valueOf(LIZIZ(nLEPlayerStateState));
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            if (interfaceC741680SwN.getEditor().LJFF().LJLI(stickerUuid) != null) {
                return interfaceC741680SwN.getEditor().LJFF().LJJIJL(stickerUuid);
            }
            if (interfaceC741680SwN.getEditor().LJIIJ().LJJLIIJ(stickerUuid) != null) {
                InterfaceC732090Sgu interfaceC732090SguLJJLIIJ = interfaceC741680SwN.getEditor().LJIIJ().LJJLIIJ(stickerUuid);
                Intrinsics.checkNotNull(interfaceC732090SguLJJLIIJ);
                return interfaceC732090SguLJJLIIJ.LJJIFFI();
            }
            if (interfaceC741680SwN.getEditor().LJIILIIL().LLILZLL(stickerUuid) != null) {
                return interfaceC741680SwN.getEditor().LJIILIIL().LJJJZ(stickerUuid);
            }
            if (interfaceC741680SwN.getEditor().LJIILJJIL().LJIJI(stickerUuid) != null) {
                return interfaceC741680SwN.getEditor().LJIILJJIL().LIZ().LJIIJ(stickerUuid);
            }
            return new float[]{0.5f, 0.5f, 0.5f, 0.5f};
        }
        return new float[]{0.5f, 0.5f, 0.5f, 0.5f};
    }
}
