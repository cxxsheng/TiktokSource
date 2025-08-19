package com.bytedance.android.ec.sdk;

import X.C1033470ctK;
import X.C618410O7g;
import X.InterfaceC618450O7k;
import android.app.Activity;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.sdk.initalizer.ECSdkInitializer;
import com.bytedance.android.ec.sdk.plugin.IClassPreloadService;
import com.bytedance.android.ec.sdk.plugin.PluginHelper;
import com.bytedance.android.ec.sdk.plugin.PluginInitializer;
import com.bytedance.android.ec.sdk.plugin.PluginLoader;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes7.dex */
public final class ECSdk {
    public static final ECSdk INSTANCE = new ECSdk();

    public final void LIZJ() {
        getService(IClassPreloadService.class, AFLambdaS368S0000000_14.get$arr$(14));
    }

    public final void LIZLLL() {
        getService(IClassPreloadService.class, AFLambdaS368S0000000_14.get$arr$(15));
    }

    public final boolean isInitialized() {
        if (PluginHelper.isPluginEnv()) {
            if (ECSdkInitializer.LIZ && PluginInitializer.INSTANCE.isInitialized()) {
                return true;
            }
            return false;
        }
        return ECSdkInitializer.LIZ;
    }

    /* renamed from: com.bytedance.android.ec.sdk.ECSdk$getService$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass1 extends Lambda implements Function1<Boolean, Unit> {
        public final /* synthetic */ Class<T> $clazz;
        public final /* synthetic */ Function1<T, Unit> $res;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function1<? super T, Unit> function1, Class<T> cls) {
            super(1);
            this.$res = function1;
            this.$clazz = cls;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            if (bool.booleanValue()) {
                this.$res.invoke(ECServiceManager.INSTANCE.getService(this.$clazz));
            } else {
                this.$res.invoke(null);
            }
            return Unit.INSTANCE;
        }
    }

    public final <T> T getService(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (isInitialized()) {
            return (T) ECServiceManager.INSTANCE.getService(clazz);
        }
        ECServiceManager eCServiceManager = ECServiceManager.INSTANCE;
        if (eCServiceManager.hasService(clazz)) {
            return (T) eCServiceManager.getService(clazz);
        }
        ECSdkInitializer.LIZIZ(null, null, 3);
        if (!isInitialized()) {
            return null;
        }
        return (T) eCServiceManager.getService(clazz);
    }

    public static void LJ(Class clazz, Object obj) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        ECServiceManager.INSTANCE.registerService(clazz, obj);
    }

    public static void LIZIZ(ECSdk eCSdk, final Function1 function1) {
        eCSdk.getClass();
        ECSdkInitializer.LIZ(null, 2);
        if (PluginHelper.isPluginEnv() && !PluginInitializer.INSTANCE.isInitialized()) {
            Lazy<PluginLoader> lazy = PluginLoader.LJ;
            PluginLoader pluginLoaderLIZ = C618410O7g.LIZ();
            InterfaceC618450O7k interfaceC618450O7k = new InterfaceC618450O7k() { // from class: X.0O7f
                @Override // X.InterfaceC618450O7k
                public final void LIZ(boolean z) {
                    function1.invoke(Boolean.valueOf(z));
                }
            };
            pluginLoaderLIZ.getClass();
            pluginLoaderLIZ.LIZJ.add(interfaceC618450O7k);
            return;
        }
        function1.invoke(Boolean.valueOf(ECSdkInitializer.LIZ));
    }

    public final <T> void getService(Class<T> clazz, Function1<? super T, Unit> res) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(res, "res");
        if (isInitialized()) {
            res.invoke((Object) ECServiceManager.INSTANCE.getService(clazz));
            return;
        }
        ECServiceManager eCServiceManager = ECServiceManager.INSTANCE;
        if (eCServiceManager.hasService(clazz)) {
            res.invoke((Object) eCServiceManager.getService(clazz));
        } else {
            ECSdkInitializer.LIZIZ(null, new AnonymousClass1(res, clazz), 1);
        }
    }

    public static void LIZ(Activity activity, C1033470ctK snapshot, Function0 res) {
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        Intrinsics.checkNotNullParameter(res, "res");
        ECSdkInitializer.LIZJ(activity, snapshot, res);
    }
}
