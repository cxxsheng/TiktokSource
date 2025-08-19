package X;

import Y.AObjectS137S0000000_46;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.MiddlewareBinding;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.reflect.KClass;

/* renamed from: X.1ATI, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1ATI {
    /* JADX WARN: Type inference failed for: r0v2, types: [X.1ATK] */
    public static C1ATH LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity.getApplication() != null) {
            return new C1ATH(fragmentActivity.getViewModelStore(), new ViewModelProvider.Factory() { // from class: X.1ATK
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
                        CatcherTrace.reportThrowable(e, "c.b.ie.ui_.jed.arc.jed1", "c", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                        throw new RuntimeException("Cannot create an instance of " + cls, e);
                    } catch (InstantiationException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.ie.ui_.jed.arc.jed1", "c", "java/lang/InstantiationException", ProfileManager.VERSION);
                        throw new RuntimeException("Cannot create an instance of " + cls, e2);
                    }
                }
            });
        }
        throw new IllegalStateException("Your activity/fragment is not yet attached to Application. You can't request ViewModel before onCreate call.");
    }
}
