package X;

import com.ss.android.ugc.aweme.sticker.slideslip.refactor.SlideDataProcessSession;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rht, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public class C707220Rht implements InterfaceC707270Rhy<SlipEffect> {
    public final InterfaceC700130RRo LIZ;
    public final Function0<Effect> LIZIZ;
    public final C708980Rkj LIZJ;

    public Effect LIZJ(SlideDataProcessSession<SlipEffect> slideDataProcessSession) {
        throw null;
    }

    @Override // X.InterfaceC707270Rhy
    public final int getPriority() {
        return C707490RiK.LIZ();
    }

    public boolean LIZIZ(SlipEffect.SlipHotEffect hotEffect, Effect currentEffect) {
        String parentId;
        Intrinsics.checkNotNullParameter(hotEffect, "hotEffect");
        Intrinsics.checkNotNullParameter(currentEffect, "currentEffect");
        if (Intrinsics.areEqual(C2306291F9c.LIZ(hotEffect), currentEffect) || ((parentId = currentEffect.getParentId()) != null && parentId.length() != 0 && Intrinsics.areEqual(currentEffect.getParentId(), hotEffect.LIZ.getEffectId()))) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect$SlipHotEffect] */
    @Override // X.InterfaceC707270Rhy
    public final C707430RiE LIZ(SlideDataProcessSession session, C707230Rhu chain) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(chain, "chain");
        Effect effectLIZJ = LIZJ(session);
        T t2 = 0;
        Object obj = null;
        if (effectLIZJ != null) {
            for (Object obj2 : session.LJFF) {
                if ((obj2 instanceof SlipEffect.SlipHotEffect) && LIZIZ((SlipEffect.SlipHotEffect) obj2, effectLIZJ)) {
                    obj = obj2;
                }
            }
            if (obj == null) {
                String second = session.LIZ.LIZ.LJIIIIZZ.invoke().getSecond();
                this.LIZJ.LJIIIZ = new SlipEffect.SlipHotEffect(effectLIZJ, second);
                obj = this.LIZJ.LJIIIZ;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect.SlipHotEffect");
            }
            session.LJIIIZ = new SlipEffect.SlipHotEffect(effectLIZJ, session.LIZ.LIZ.LJIIIIZZ.invoke().getSecond());
            t2 = obj;
        }
        session.LJIIIIZZ = t2;
        return chain.LIZ(session);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C707220Rht(InterfaceC700130RRo interfaceC700130RRo, Function0<? extends Effect> getCurrentEffect, C708980Rkj baseSlideDataManager) {
        Intrinsics.checkNotNullParameter(getCurrentEffect, "getCurrentEffect");
        Intrinsics.checkNotNullParameter(baseSlideDataManager, "baseSlideDataManager");
        this.LIZ = interfaceC700130RRo;
        this.LIZIZ = getCurrentEffect;
        this.LIZJ = baseSlideDataManager;
    }
}
