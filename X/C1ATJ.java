package X;

import Y.AObjectS137S0000000_46;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.MiddlewareBinding;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.reflect.KClass;

/* renamed from: X.1ATJ, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1ATJ implements ViewModelProvider.Factory {
    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final <T extends ViewModel> T create(Class<T> cls) throws IllegalAccessException, InstantiationException {
        try {
            T tNewInstance = cls.newInstance();
            if (tNewInstance instanceof JediViewModel) {
                JediViewModel jediViewModel = (JediViewModel) tNewInstance;
                MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(cls);
                if (middlewareBindingCreate != null) {
                    middlewareBindingCreate.binding(jediViewModel);
                }
                jediViewModel.initialize(new AObjectS137S0000000_46(1));
            }
            return tNewInstance;
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.jed.arc.jed1", "c", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            throw new RuntimeException("Cannot create an instance of " + cls, e);
        } catch (InstantiationException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.jed.arc.jed1", "c", "java/lang/InstantiationException", ProfileManager.VERSION);
            throw new RuntimeException("Cannot create an instance of " + cls, e2);
        }
    }
}
