package com.bytedance.android.live.utility.plugin_adapter;

import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ExternalPluginAdapter {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(26));

    public static Class LIZ(Class cls, String clazz) {
        Object next;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (Intrinsics.areEqual(cls, IPluginClassFinder.class)) {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(clazz);
            Intrinsics.checkNotNullExpressionValue(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "forName(...)");
            return clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        }
        Iterator it = ((ArrayList) LIZ.getValue()).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((IPluginClassFinder) next).enable()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        IPluginClassFinder iPluginClassFinder = (IPluginClassFinder) next;
        if (iPluginClassFinder == null) {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(clazz);
            Intrinsics.checkNotNullExpressionValue(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2, "forName(...)");
            return clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2;
        }
        return iPluginClassFinder.findClass(clazz);
    }
}
