package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Up7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C788140Up7<T extends IAbility> implements ByteXGenericLifecycleObserver {
    public final Class<T> a;
    public final T b;
    public final String c;
    public final LifecycleOwner d;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        Class<T> cls = this.a;
        String str = this.c;
        c788130Up6.getClass();
        C788130Up6.LJIIJ(cls, str);
    }

    public C788140Up7(Class<T> clazz, T ability, String key, LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.a = clazz;
        this.b = ability;
        this.c = key;
        this.d = owner;
    }
}
