package X;

import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AhT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2190521AhT {
    public static C2193131Alg LIZ(IPlayable playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
        String playableId = playable.getPlayableId();
        String serverValue = C2194531Anw.LJII(playable).getServerValue();
        String groupPaymentLevel = playable.getGroupPaymentLevel();
        if (groupPaymentLevel == null) {
            groupPaymentLevel = "";
        }
        return new C2193131Alg(playableId, serverValue, groupPaymentLevel, C2193501AmH.LIZIZ(playable));
    }
}
