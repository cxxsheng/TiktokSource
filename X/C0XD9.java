package X;

import android.app.Application;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.android.editor.core.vm.BaseViewModel;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XD9, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XD9 extends ViewModelProvider.AndroidViewModelFactory {
    public static ViewModelStoreOwner e;
    public final FragmentActivity d;

    /* JADX WARN: Illegal instructions before constructor call */
    public C0XD9(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Application application = activity.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        super(application);
        this.d = activity;
    }

    @Override // androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory, androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (BaseViewModel.class.isAssignableFrom(modelClass)) {
            try {
                T tNewInstance = modelClass.getConstructor(FragmentActivity.class).newInstance(this.d);
                Intrinsics.checkNotNull(tNewInstance);
                return tNewInstance;
            } catch (IllegalAccessException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.u.a.ed.co.vm.edi7", "c", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                throw new RuntimeException("Cannot create an instance of " + modelClass, e2);
            } catch (InstantiationException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.u.a.ed.co.vm.edi7", "c", "java/lang/InstantiationException", ProfileManager.VERSION);
                throw new RuntimeException("Cannot create an instance of " + modelClass, e3);
            } catch (NoSuchMethodException e4) {
                CatcherTrace.reportThrowable(e4, "c.s.u.a.ed.co.vm.edi7", "c", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                throw new RuntimeException("Cannot create an instance of " + modelClass, e4);
            } catch (InvocationTargetException e5) {
                CatcherTrace.reportThrowable(e5, "c.s.u.a.ed.co.vm.edi7", "c", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                throw new RuntimeException("Cannot create an instance of " + modelClass, e5);
            }
        }
        return (T) super.create(modelClass);
    }

    @Override // androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory, androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    public final <T extends ViewModel> T create(Class<T> modelClass, CreationExtras extras) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        if (BaseViewModel.class.isAssignableFrom(modelClass)) {
            try {
                T tNewInstance = modelClass.getConstructor(FragmentActivity.class).newInstance(this.d);
                Intrinsics.checkNotNull(tNewInstance);
                return tNewInstance;
            } catch (IllegalAccessException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.u.a.ed.co.vm.edi7", "c", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                throw new RuntimeException("Cannot create an instance of " + modelClass, e2);
            } catch (InstantiationException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.u.a.ed.co.vm.edi7", "c", "java/lang/InstantiationException", ProfileManager.VERSION);
                throw new RuntimeException("Cannot create an instance of " + modelClass, e3);
            } catch (NoSuchMethodException e4) {
                CatcherTrace.reportThrowable(e4, "c.s.u.a.ed.co.vm.edi7", "c", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                throw new RuntimeException("Cannot create an instance of " + modelClass, e4);
            } catch (InvocationTargetException e5) {
                CatcherTrace.reportThrowable(e5, "c.s.u.a.ed.co.vm.edi7", "c", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                throw new RuntimeException("Cannot create an instance of " + modelClass, e5);
            }
        }
        return (T) super.create(modelClass, extras);
    }
}
