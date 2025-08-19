package com.bytedance.android.live.broadcast;

import X.C183P;
import X.C183Q;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public abstract class BaseLiveGameDiscoverDialogFragment extends DialogFragment implements SceneInterface {
    public final CompositeDisposable compositeDisposable = new CompositeDisposable();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/broadcast/BaseLiveGameDiscoverDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseLiveGameDiscoverDialogFragment";
    }

    public final CompositeDisposable getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.compositeDisposable.dispose();
    }

    public final <T extends BaseLiveGameDiscoverViewModel> Lazy<T> getDataContext(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return LazyKt__LazyJVMKt.lazy(new ALambdaS555S0200000_30(this, (BaseLiveGameDiscoverDialogFragment) clazz, 1));
    }

    public static final <T extends BaseLiveGameDiscoverViewModel> T getDataContextInternal$defaultContext(Class<T> cls) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get default context for ");
        sb.append(cls.getName());
        ALogger.e("BaseLiveGameDiscoverViewModel", StringBuilderCache.release(sb));
        T t2 = (T) C183P.LIZ(new ALambdaS861S0100000_30((Class) cls, 6)).getFirst();
        Intrinsics.checkNotNull(t2);
        return t2;
    }

    public final <T extends BaseLiveGameDiscoverViewModel> T getDataContextInternal(Class<T> clazz) {
        if (!BaseLiveGameDiscoverViewModel.class.isAssignableFrom(clazz)) {
            ALogger.e("BaseLiveGameDiscoverViewModel", "try to getDataContext which is not BaseLiveGameViewModel");
            return (T) getDataContextInternal$defaultContext(clazz);
        }
        BaseLiveGameDiscoverViewModel.c.getClass();
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("com.bytedance.android.live.broadcast");
        sb.append(clazz.getName());
        T t2 = (T) C183P.LJ(clazz, StringBuilderCache.release(sb));
        if (t2 == null && (t2 = (T) C183P.LJ(clazz, clazz)) == null) {
            T t3 = (T) C183P.LIZIZ(this, null).LIZ(clazz);
            C183Q.LIZ(t3.getClass(), t3);
            Class<?> clazz2 = t3.getClass();
            Intrinsics.checkNotNullParameter(clazz2, "clazz");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("com.bytedance.android.live.broadcast");
            sb2.append(clazz2.getName());
            C183Q.LIZ(StringBuilderCache.release(sb2), t3);
            return t3;
        }
        return t2;
    }
}
