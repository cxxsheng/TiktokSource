package com.bytedance.android.ec.sdk.initalizer;

import X.C0O7L;
import X.C1033470ctK;
import X.C359030Dve;
import android.app.Activity;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.host.impl.ECHostService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.plugin.PluginHelper;
import com.bytedance.android.ec.sdk.plugin.PluginInitializer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECSdkInitializer {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;

    public static void LIZ(IECHostService iECHostService, int i) {
        if (LIZ) {
            return;
        }
        synchronized (ECSdkInitializer.class) {
            if (LIZ) {
                return;
            }
            try {
                if (LIZIZ) {
                    return;
                }
                LIZIZ = true;
                ECInitLogger eCInitLogger = new ECInitLogger(i);
                System.currentTimeMillis();
                C0O7L.LIZ(iECHostService);
                C359030Dve.LIZ(eCInitLogger);
                LIZ = true;
            } finally {
                LIZIZ = false;
            }
        }
    }

    public static void LIZIZ(ECHostService eCHostService, final ECSdk.AnonymousClass1 anonymousClass1, int i) {
        if ((i & 1) != 0) {
            eCHostService = null;
        }
        if ((i & 2) != 0) {
            anonymousClass1 = null;
        }
        if (eCHostService != null) {
            LIZ(eCHostService, 1);
        } else {
            LIZ(null, 2);
        }
        if (PluginHelper.isPluginEnv()) {
            PluginInitializer.INSTANCE.init(null, new Function1<Boolean, Unit>() { // from class: com.bytedance.android.ec.sdk.initalizer.ECSdkInitializer$init$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    boolean zBooleanValue = bool.booleanValue();
                    Function1<Boolean, Unit> function1 = anonymousClass1;
                    if (function1 != null) {
                        function1.invoke(Boolean.valueOf(zBooleanValue));
                    }
                    return Unit.INSTANCE;
                }
            });
        } else {
            if (anonymousClass1 == null) {
                return;
            }
            anonymousClass1.invoke(Boolean.valueOf(LIZ));
        }
    }

    public static void LIZJ(Activity activity, C1033470ctK snapshot, Function0 res) {
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        Intrinsics.checkNotNullParameter(res, "res");
        LIZ(null, 2);
        if (PluginHelper.isPluginEnv()) {
            PluginHelper.onUserTrackStart(snapshot);
            PluginInitializer.INSTANCE.initWithProgress(activity, snapshot, new ALambdaS487S0200000_14(snapshot, (C1033470ctK) res, (Function0<Unit>) 4));
        } else {
            res.invoke();
        }
    }
}
