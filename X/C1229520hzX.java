package X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0hzX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1229520hzX implements ViewModelProvider.Factory {
    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
        T tNewInstance;
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        try {
            if (modelClass.isAssignableFrom(C1229530hzY.class)) {
                tNewInstance = new C1229530hzY();
            } else if (modelClass.isAssignableFrom(C1230400i0x.class)) {
                tNewInstance = new C1230400i0x();
            } else {
                tNewInstance = modelClass.newInstance();
            }
            Intrinsics.checkNotNull(tNewInstance);
            return tNewInstance;
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.vie1.fee127", "c", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            throw new RuntimeException("Cannot create an instance of " + modelClass, e);
        } catch (InstantiationException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.q.vie1.fee127", "c", "java/lang/InstantiationException", ProfileManager.VERSION);
            throw new RuntimeException("Cannot create an instance of " + modelClass, e2);
        }
    }
}
