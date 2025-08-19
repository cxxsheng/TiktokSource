package X;

import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mJC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1395470mJC extends SlipEffect {
    public final Effect LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SlipEffect$NativeTextTemplateEffect:%s", this.LIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1395470mJC(GenericTemplate effect) {
        super(0);
        Intrinsics.checkNotNullParameter(effect, "effect");
        this.LIZ = effect;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1395470mJC)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1395470mJC) obj).LIZ}, new Object[]{this.LIZ});
    }
}
