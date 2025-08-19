package X;

import com.bytedance.ies.ugc.aweme.evil.Card;
import com.bytedance.ies.ugc.aweme.script.core.FunctionToken;
import com.bytedance.ies.ugc.aweme.tempo.impl.bridge.Bridge$invokeInActive$1;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VnN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC812540VnN {
    public C1868210ybg LIZ;

    public abstract Object LIZ(List<?> list);

    public final Object LIZJ(C1868210ybg c1868210ybg, List<?> list) {
        this.LIZ = c1868210ybg;
        return LIZ(list);
    }

    public final void LIZIZ(FunctionToken functionToken, Object... args) {
        Object obj;
        Card card;
        Intrinsics.checkNotNullParameter(args, "args");
        if (functionToken == null) {
            return;
        }
        C1868210ybg c1868210ybg = this.LIZ;
        if (c1868210ybg != null) {
            obj = c1868210ybg.LJFF;
        } else {
            obj = null;
        }
        if ((obj instanceof Card) && (card = (Card) obj) != null) {
            card.LJIIIZ(new Bridge$invokeInActive$1(this, functionToken, args, null));
        }
    }
}
