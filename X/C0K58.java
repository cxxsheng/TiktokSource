package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.services.effectplatform.EffectPlatformBuilder;
import com.ss.android.ugc.aweme.services.effectplatform.IEffectPlatformFactory;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0K58, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0K58 {
    public static C0GCY LIZ(FragmentActivity lifecycleOwner, final Context ctc) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(ctc, "ctc");
        return (C0GCY) new ViewModelProvider(lifecycleOwner, new ViewModelProvider.Factory() { // from class: X.0L1r
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                C0GU1 c0gu1Create;
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                ServiceManager serviceManager = ServiceManager.get();
                Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
                IEffectPlatformFactory iEffectPlatformFactory = (IEffectPlatformFactory) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IEffectPlatformFactory.class));
                if (iEffectPlatformFactory != null) {
                    EffectPlatformBuilder effectPlatformBuilder = new EffectPlatformBuilder();
                    effectPlatformBuilder.setContext(ctc);
                    c0gu1Create = iEffectPlatformFactory.create(effectPlatformBuilder);
                } else {
                    c0gu1Create = null;
                }
                return new C0GCY(c0gu1Create);
            }
        }).get(C0GCY.class);
    }
}
