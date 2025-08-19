package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.framework.services.ServiceProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NDu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C594630NDu<T> implements ServiceProvider {
    public static final C594630NDu<T> LIZ = new C594630NDu<>();

    @Override // com.ss.android.ugc.aweme.framework.services.ServiceProvider
    public final Object get() throws IllegalAccessException, InstantiationException {
        Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.lynx.service.impl.HybridKitServiceImpl").newInstance();
        Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.bytedance.lynx.service.api.ILynxKitService");
        return objNewInstance;
    }
}
