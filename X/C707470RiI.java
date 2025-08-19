package X;

import com.ss.android.ugc.aweme.sticker.slideslip.refactor.SlideDataProcessSession;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.SlideDataProcessorPriority;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RiI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C707470RiI implements InterfaceC707270Rhy<SlipEffect> {
    public final int LIZ = SlideDataProcessorPriority.FORCE_INSERT_PRIORITY.getPriority();

    @Override // X.InterfaceC707270Rhy
    public final int getPriority() {
        return this.LIZ;
    }

    @Override // X.InterfaceC707270Rhy
    public final C707430RiE LIZ(SlideDataProcessSession session, C707230Rhu chain) {
        Collection collection;
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(chain, "chain");
        Collection collection2 = session.LJIIJ;
        if (collection2 != null && !collection2.isEmpty() && (collection = session.LJIIJ) != null) {
            for (Object obj : collection) {
                if (!(obj instanceof SlipEffect.SlipUnusableEffect)) {
                    session.LJII.add(obj);
                }
            }
        }
        T t2 = session.LJIIJJI;
        if (t2 != 0 && !(t2 instanceof SlipEffect.SlipUnusableEffect)) {
            session.LJII.add(t2);
        }
        return chain.LIZ(session);
    }
}
