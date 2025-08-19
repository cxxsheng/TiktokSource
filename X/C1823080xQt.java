package X;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xQt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1823080xQt {
    public final String LIZ;
    public final String LIZIZ;
    public final Effect LIZJ;
    public final String LIZLLL;
    public final int LJ;

    public /* synthetic */ C1823080xQt(String str, String str2, Effect effect) {
        this(0, effect, str, str2, "");
    }

    public C1823080xQt(int i, Effect effect, String effectId, String resourceId, String categoryKey) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        this.LIZ = effectId;
        this.LIZIZ = resourceId;
        this.LIZJ = effect;
        this.LIZLLL = categoryKey;
        this.LJ = i;
    }
}
