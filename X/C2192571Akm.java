package X;

import com.ss.android.ugc.aweme.dsp.common.utils.DiversionFromAction;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaType;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import kotlin.jvm.JvmStatic;

/* renamed from: X.1Akm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2192571Akm {
    @JvmStatic
    public static C2193121Alf LIZ(TrackPlayable trackPlayable, DirectToLunaClickArea directToLunaClickArea) {
        C2193131Alg c2193131AlgLIZ;
        DiversionFromAction diversionFromAction = DiversionFromAction.MINI_PLAY_BOTTOM_BAR;
        DirectToLunaType directToLunaType = DirectToLunaType.BUTTON;
        if (trackPlayable != null) {
            c2193131AlgLIZ = C2190521AhT.LIZ(trackPlayable);
        } else {
            c2193131AlgLIZ = null;
        }
        return new C2193121Alf(diversionFromAction, directToLunaType, directToLunaClickArea, c2193131AlgLIZ, 8);
    }
}
