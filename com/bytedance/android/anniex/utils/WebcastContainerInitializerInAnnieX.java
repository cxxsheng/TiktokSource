package com.bytedance.android.anniex.utils;

import X.C1521940pbB;
import android.view.View;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.sdk.xbridge.cn.platform.lynx.LynxBDXBridge;
import kotlin.jvm.internal.ALambdaS968S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class WebcastContainerInitializerInAnnieX {
    public static void LIZ(AnnieXLynxModel annieXLynxModel, View view, LynxBDXBridge lynxBDXBridge, ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(annieXLynxModel, "annieXLynxModel");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        C1521940pbB.LIZ(view, lynxBDXBridge, providerFactory, annieXLynxModel.getSessionId(), annieXLynxModel.getOriginalUri(), new ALambdaS968S0100000_31(view, 1));
    }
}
