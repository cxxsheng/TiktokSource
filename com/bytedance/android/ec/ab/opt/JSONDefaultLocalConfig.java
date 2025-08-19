package com.bytedance.android.ec.ab.opt;

import X.C0GCM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public abstract class JSONDefaultLocalConfig<Config> extends C0GCM<Config> {
    public static final Lazy<Gson> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(6));
    public final Class<Config> LIZJ;

    @Override // X.C0GCM
    public final Config LIZIZ() {
        try {
            return (Config) LIZLLL.getValue().fromJson("{\n    \"rules\": [\n        {\n            \"replace_domain\": \"p3-aio.ecombdimg.com\",\n            \"match\": [\n                {\n                    \"contains\": \"/ecom-shop-material/\"\n                }\n            ]\n        }\n    ]\n}", (Class) this.LIZJ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.ab.op.JSONDefaultLocalConfig", "onConfigInit", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public JSONDefaultLocalConfig(Class<Config> classOfT) {
        Intrinsics.checkNotNullParameter(classOfT, "classOfT");
        this.LIZJ = classOfT;
    }
}
