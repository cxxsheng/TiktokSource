package com.bytedance.android.ad.sdk.impl.video;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AdVideoSRUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(17));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(15));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(16));

    public static String LIZ(String str) {
        Context applicationContext;
        IAppContextDepend iAppContextDepend = (IAppContextDepend) BDASdkServiceManager.Companion.getService(IAppContextDepend.class, null);
        if (iAppContextDepend != null && (applicationContext = iAppContextDepend.getApplicationContext()) != null) {
            File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(applicationContext), str);
            if (!file.exists() && !file.mkdirs()) {
                return "";
            }
            String string = file.toString();
            Intrinsics.checkNotNullExpressionValue(string, "{\n            srDir.toString()\n        }");
            return string;
        }
        return "";
    }
}
