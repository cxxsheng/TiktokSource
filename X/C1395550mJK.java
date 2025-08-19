package X;

import android.content.Context;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.services.effectplatform.EffectPlatformBuilder;
import com.ss.android.ugc.aweme.services.effectplatform.IEffectPlatformFactory;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0mJK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1395550mJK {
    public static C0GU1 LIZ(Context context, Function1 function1) {
        C0GU1 c0gu1Create;
        Intrinsics.checkNotNullParameter(context, "context");
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IEffectPlatformFactory iEffectPlatformFactory = (IEffectPlatformFactory) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IEffectPlatformFactory.class));
        if (iEffectPlatformFactory != null) {
            EffectPlatformBuilder effectPlatformBuilder = new EffectPlatformBuilder();
            effectPlatformBuilder.setContext(context);
            if (function1 != null) {
                function1.invoke(effectPlatformBuilder);
            }
            c0gu1Create = iEffectPlatformFactory.create(effectPlatformBuilder);
            if (c0gu1Create == null) {
            }
            return c0gu1Create;
        }
        c0gu1Create = null;
        Hive.INSTANCE.loadService(IEffectPlatformFactory.class).justPrepare("XQBaseBeautyPanel.Companion.effectplatform");
        return c0gu1Create;
    }
}
