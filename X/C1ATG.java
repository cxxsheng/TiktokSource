package X;

import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.bytedance.jedi.arch.JediViewModel;

/* renamed from: X.1ATG, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1ATG {
    public final ViewModelProvider LIZ;

    public final <T extends JediViewModel> T LIZ(Class<T> cls) {
        if (cls.getCanonicalName() != null) {
            return (T) LIZIZ(cls, cls.getName());
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    public C1ATG(ViewModelStore viewModelStore, ViewModelProvider.Factory factory) {
        this.LIZ = new ViewModelProvider(viewModelStore, factory);
    }

    public final JediViewModel LIZIZ(Class cls, String str) {
        return (JediViewModel) this.LIZ.get(str, cls);
    }
}
