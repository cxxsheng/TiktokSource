package X;

import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Evi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301271Evi extends SlipEffect implements C0QNC, InterfaceC2301261Evh {
    public final Effect LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2301271Evi) {
            return CheckNpe.checkEqual(((C2301271Evi) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SlipEffect$SlipRecentUsedEffect:%s,%s", LIZ());
    }

    @Override // X.C0QNC
    public final Effect getEffect() {
        return this.LIZ;
    }

    @Override // X.C0QNC
    public final String getTabName() {
        return this.LIZIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2301271Evi(Effect effect) {
        super(0);
        Intrinsics.checkNotNullParameter(effect, "effect");
        this.LIZ = effect;
        this.LIZIZ = "用过";
    }
}
