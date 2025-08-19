package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tgV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1679000tgV {
    public static final /* synthetic */ int LIZ = 0;

    public static Class LIZ(Class cls) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(cls.getCanonicalName());
        sb.append("Proxy");
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "Class.forName(\"${clazz.canonicalName}Proxy\")");
        return clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
    }
}
