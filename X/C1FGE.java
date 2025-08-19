package X;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FGE, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FGE extends C744200T1b {
    public final C2237981Cbp LIZJ;

    public final int hashCode() {
        return this.LIZ.getEffectId().hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1FGE) {
            return Intrinsics.areEqual(((C744200T1b) obj).LIZ.getEffectId(), this.LIZ.getEffectId());
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1FGE(Effect mEffect, C2237981Cbp mSpeaker) {
        super(mEffect);
        Intrinsics.checkNotNullParameter(mEffect, "mEffect");
        Intrinsics.checkNotNullParameter(mSpeaker, "mSpeaker");
        this.LIZJ = mSpeaker;
    }
}
