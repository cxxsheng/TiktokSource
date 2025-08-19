package X;

import android.content.Context;
import com.ss.android.ugc.aweme.effectplatforn.EffectPlatformFactory;
import com.ss.android.ugc.aweme.services.effectplatform.EffectPlatformBuilder;
import com.ss.android.ugc.aweme.services.effectplatform.IEffectPlatformFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0leH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1370100leH {
    public static C0GU1 LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IEffectPlatformFactory iEffectPlatformFactoryLIZ = EffectPlatformFactory.LIZ();
        EffectPlatformBuilder effectPlatformBuilder = new EffectPlatformBuilder();
        effectPlatformBuilder.setContext(context);
        return iEffectPlatformFactoryLIZ.create(effectPlatformBuilder, true);
    }
}
