package androidx.lifecycle;

import X.C0F7N;
import X.C0XDA;
import X.C0XDB;
import X.C0XDC;
import X.C0XDG;
import X.C0XDH;
import X.C0XE0;
import X.C389440F8p;
import X.C8272034x;
import X.C845850X0a;
import X.C851700XMn;
import X.C851710XMo;
import X.C851720XMp;
import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes14.dex */
public class ViewModelProvider {
    public static final C851710XMo Companion = new C851710XMo();
    public static final C0F7N<String> VIEW_MODEL_KEY = C0XDH.LIZ;
    public final C851700XMn impl;

    public static class OnRequeryFactory {
        public void onRequery(ViewModel viewModel) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        }
    }

    @JvmStatic
    public static final ViewModelProvider create(ViewModelStore viewModelStore, Factory factory, CreationExtras creationExtras) {
        Companion.getClass();
        return C851710XMo.LIZ(viewModelStore, factory, creationExtras);
    }

    public static class AndroidViewModelFactory extends NewInstanceFactory {
        public static AndroidViewModelFactory b;
        public static final C0XDB c = new C0F7N<Application>() { // from class: X.0XDB
        };
        public final Application a;

        @JvmStatic
        public static final AndroidViewModelFactory getInstance(Application application) {
            return C0XDA.LIZ(application);
        }

        public AndroidViewModelFactory() {
            this(null, 0);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AndroidViewModelFactory(Application application) {
            this(application, 0);
            Intrinsics.checkNotNullParameter(application, "application");
        }

        @Override // androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
        public <T extends ViewModel> T create(Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Application application = this.a;
            if (application != null) {
                return (T) LIZ(modelClass, application);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }

        public AndroidViewModelFactory(Application application, int i) {
            this.a = application;
        }

        @Override // androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
        public <T extends ViewModel> T create(Class<T> modelClass, CreationExtras extras) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(extras, "extras");
            if (this.a != null) {
                return (T) create(modelClass);
            }
            Application application = (Application) extras.LIZ(c);
            if (application != null) {
                return (T) LIZ(modelClass, application);
            }
            if (!AndroidViewModel.class.isAssignableFrom(modelClass)) {
                return (T) super.create(modelClass);
            }
            throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
        }

        public final <T extends ViewModel> T LIZ(Class<T> cls, Application application) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
            if (AndroidViewModel.class.isAssignableFrom(cls)) {
                try {
                    T tNewInstance = cls.getConstructor(Application.class).newInstance(application);
                    Intrinsics.checkNotNullExpressionValue(tNewInstance, "{\n                try {\n…          }\n            }");
                    return tNewInstance;
                } catch (IllegalAccessException e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Cannot create an instance of ");
                    sb.append(cls);
                    throw new RuntimeException(StringBuilderCache.release(sb), e);
                } catch (InstantiationException e2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Cannot create an instance of ");
                    sb2.append(cls);
                    throw new RuntimeException(StringBuilderCache.release(sb2), e2);
                } catch (NoSuchMethodException e3) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Cannot create an instance of ");
                    sb3.append(cls);
                    throw new RuntimeException(StringBuilderCache.release(sb3), e3);
                } catch (InvocationTargetException e4) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("Cannot create an instance of ");
                    sb4.append(cls);
                    throw new RuntimeException(StringBuilderCache.release(sb4), e4);
                }
            }
            return (T) super.create(cls);
        }
    }

    public static class NewInstanceFactory implements Factory {
        public static final C0XDG Companion = new Object() { // from class: X.0XDG
        };
        public static final C0F7N<String> VIEW_MODEL_KEY = C0XDH.LIZ;
        public static NewInstanceFactory _instance;

        public static final NewInstanceFactory getInstance() {
            Companion.getClass();
            if (_instance == null) {
                _instance = new NewInstanceFactory();
            }
            NewInstanceFactory newInstanceFactory = _instance;
            Intrinsics.checkNotNull(newInstanceFactory);
            return newInstanceFactory;
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public <T extends ViewModel> T create(Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            return (T) C845850X0a.LIZ(modelClass);
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public <T extends ViewModel> T create(Class<T> modelClass, CreationExtras extras) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(extras, "extras");
            return (T) create(modelClass);
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public <T extends ViewModel> T create(KClass<T> modelClass, CreationExtras extras) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(extras, "extras");
            return (T) create(JvmClassMappingKt.getJavaClass((KClass) modelClass), extras);
        }
    }

    public ViewModelProvider(C851700XMn c851700XMn) {
        this.impl = c851700XMn;
    }

    public <T extends ViewModel> T get(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return (T) get(JvmClassMappingKt.getKotlinClass(modelClass));
    }

    public interface Factory {
        public static final C0XE0 Companion = C0XE0.LIZ;

        <T extends ViewModel> T create(Class<T> cls);

        <T extends ViewModel> T create(Class<T> cls, CreationExtras creationExtras);

        <T extends ViewModel> T create(KClass<T> kClass, CreationExtras creationExtras);

        /* renamed from: androidx.lifecycle.ViewModelProvider$Factory$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            @JvmStatic
            public static Factory from(C8272034x<?>... initializers) {
                Factory.Companion.getClass();
                Intrinsics.checkNotNullParameter(initializers, "initializers");
                C8272034x[] initializers2 = (C8272034x[]) Arrays.copyOf(initializers, initializers.length);
                Intrinsics.checkNotNullParameter(initializers2, "initializers");
                final C8272034x[] c8272034xArr = (C8272034x[]) Arrays.copyOf(initializers2, initializers2.length);
                return new Factory(c8272034xArr) { // from class: X.0XDz
                    public final C8272034x<?>[] a;

                    @Override // androidx.lifecycle.ViewModelProvider.Factory
                    public final /* synthetic */ ViewModel create(Class cls) {
                        return ViewModelProvider.Factory.CC.$default$create(this, cls);
                    }

                    @Override // androidx.lifecycle.ViewModelProvider.Factory
                    public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                        return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
                    }

                    {
                        Intrinsics.checkNotNullParameter(c8272034xArr, "initializers");
                        this.a = c8272034xArr;
                    }

                    @Override // androidx.lifecycle.ViewModelProvider.Factory
                    public final <VM extends ViewModel> VM create(Class<VM> modelClass, CreationExtras extras) {
                        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                        Intrinsics.checkNotNullParameter(extras, "extras");
                        KClass modelClass2 = JvmClassMappingKt.getKotlinClass(modelClass);
                        C8272034x<?>[] c8272034xArr2 = this.a;
                        C8272034x[] initializers3 = (C8272034x[]) Arrays.copyOf(c8272034xArr2, c8272034xArr2.length);
                        Intrinsics.checkNotNullParameter(modelClass2, "modelClass");
                        Intrinsics.checkNotNullParameter(initializers3, "initializers");
                        for (C8272034x c8272034x : initializers3) {
                            c8272034x.getClass();
                            if (Intrinsics.areEqual((Object) null, modelClass2)) {
                                break;
                            }
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("No initializer set for given class ");
                        sb.append(modelClass2.getQualifiedName());
                        String strRelease = StringBuilderCache.release(sb);
                        strRelease.toString();
                        throw new IllegalArgumentException(strRelease);
                    }
                };
            }

            public static ViewModel $default$create(Factory factory, Class modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
            }

            public static ViewModel $default$create(Factory factory, KClass modelClass, CreationExtras extras) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                Intrinsics.checkNotNullParameter(extras, "extras");
                return factory.create(JvmClassMappingKt.getJavaClass(modelClass), extras);
            }

            public static ViewModel $default$create(Factory factory, Class modelClass, CreationExtras extras) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                Intrinsics.checkNotNullParameter(extras, "extras");
                return factory.create(modelClass);
            }
        }
    }

    public final <T extends ViewModel> T get(KClass<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        C851700XMn c851700XMn = this.impl;
        String qualifiedName = modelClass.getQualifiedName();
        if (qualifiedName != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("androidx.lifecycle.ViewModelProvider.DefaultKey:");
            sb.append(qualifiedName);
            return (T) c851700XMn.LIZ(StringBuilderCache.release(sb), modelClass);
        }
        "Local and anonymous classes can not be ViewModels".toString();
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ViewModelProvider(ViewModelStoreOwner owner) {
        Factory defaultViewModelProviderFactory;
        Intrinsics.checkNotNullParameter(owner, "owner");
        ViewModelStore viewModelStore = owner.getViewModelStore();
        if (owner instanceof HasDefaultViewModelProviderFactory) {
            defaultViewModelProviderFactory = ((HasDefaultViewModelProviderFactory) owner).getDefaultViewModelProviderFactory();
        } else {
            defaultViewModelProviderFactory = C0XDC.a;
        }
        this(viewModelStore, defaultViewModelProviderFactory, C851720XMp.LIZ(owner));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewModelProvider(ViewModelStore store, Factory factory) {
        this(store, factory, C389440F8p.LIZIZ);
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(factory, "factory");
    }

    public final <T extends ViewModel> T get(String key, KClass<T> modelClass) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return (T) this.impl.LIZ(key, modelClass);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewModelProvider(ViewModelStoreOwner owner, Factory factory) {
        this(owner.getViewModelStore(), factory, C851720XMp.LIZ(owner));
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(factory, "factory");
    }

    public <T extends ViewModel> T get(String key, Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return (T) this.impl.LIZ(key, JvmClassMappingKt.getKotlinClass(modelClass));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewModelProvider(ViewModelStore store, Factory factory, CreationExtras defaultCreationExtras) {
        this(new C851700XMn(store, factory, defaultCreationExtras));
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(defaultCreationExtras, "defaultCreationExtras");
    }

    @JvmStatic
    public static final ViewModelProvider create(ViewModelStoreOwner owner, Factory factory, CreationExtras extras) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(extras, "extras");
        return new ViewModelProvider(owner.getViewModelStore(), factory, extras);
    }
}
