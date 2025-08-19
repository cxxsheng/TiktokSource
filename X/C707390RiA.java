package X;

import com.ss.android.ugc.aweme.sticker.slideslip.refactor.SlideDataProcessSession;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.SlideDataProcessorPriority;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RiA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C707390RiA implements InterfaceC707270Rhy<SlipEffect> {
    public final int LIZ = SlideDataProcessorPriority.CANCEL_PRIORITY.getPriority();

    @Override // X.InterfaceC707270Rhy
    public final int getPriority() {
        return this.LIZ;
    }

    @Override // X.InterfaceC707270Rhy
    public final C707430RiE LIZ(SlideDataProcessSession session, C707230Rhu chain) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(chain, "chain");
        if (session.LIZ.LIZIZ.LIZJ.invoke().booleanValue()) {
            session.LJI.add(C0UAZ.LIZ);
        }
        return chain.LIZ(session);
    }
}
