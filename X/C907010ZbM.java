package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.setting.SettingKeyUtils;
import com.bytedance.android.livesdkapi.model.PlayerConfig;
import com.bytedance.android.livesdkapi.model.PlayerSpmLoggerConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZbM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C907010ZbM<T> extends MutableLiveData<T> {
    public final InterfaceC905600ZXv a;
    public final String b;
    public final AbstractMap<Observer<? super T>, C907020ZbN<T>> c;

    @Override // androidx.lifecycle.LiveData
    public final void observeForever(Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        super.observeForever(LIZIZ(this.a, observer));
    }

    @Override // androidx.lifecycle.LiveData
    public final void removeObserver(Observer<? super T> observer) {
        C907020ZbN c907020ZbN;
        Observer<? super T> observer2;
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (this.a != null && ((PlayerSpmLoggerConfig) LivePlayerService.INSTANCE.getConfig(PlayerSpmLoggerConfig.class)).getEnableEventLog()) {
            if (SettingKeyUtils.LIZ()) {
                if ((observer instanceof C907020ZbN) && (c907020ZbN = (C907020ZbN) observer) != null && (observer2 = c907020ZbN.d) != null && this.c.containsKey(observer2)) {
                    C907020ZbN<T> c907020ZbN2 = this.c.get(observer2);
                    this.c.remove(observer2);
                    if ((c907020ZbN2 instanceof Observer) && c907020ZbN2 != null) {
                        super.removeObserver(c907020ZbN2);
                        if (Unit.INSTANCE != null) {
                            return;
                        }
                    }
                }
                super.removeObserver(observer);
                return;
            }
            C907020ZbN<T> c907020ZbN3 = this.c.get(observer);
            if (c907020ZbN3 != null) {
                this.c.remove(c907020ZbN3);
                super.removeObserver(c907020ZbN3);
                return;
            } else {
                super.removeObserver(observer);
                return;
            }
        }
        super.removeObserver(observer);
    }

    public final Observer<? super T> LIZIZ(InterfaceC905600ZXv interfaceC905600ZXv, Observer<? super T> observer) {
        if (interfaceC905600ZXv != null && ((PlayerSpmLoggerConfig) LivePlayerService.INSTANCE.getConfig(PlayerSpmLoggerConfig.class)).getEnableEventLog()) {
            C907020ZbN<T> c907020ZbN = new C907020ZbN<>(interfaceC905600ZXv, this, this.b, observer);
            this.c.put(observer, c907020ZbN);
            return c907020ZbN;
        }
        return observer;
    }

    @Override // androidx.lifecycle.LiveData
    public final void observe(LifecycleOwner owner, Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        super.observe(owner, LIZIZ(this.a, observer));
    }

    public C907010ZbM(InterfaceC905600ZXv interfaceC905600ZXv, String eventName) {
        AbstractMap<Observer<? super T>, C907020ZbN<T>> map;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.a = interfaceC905600ZXv;
        this.b = eventName;
        if (((PlayerConfig) LivePlayerService.INSTANCE.getConfig(PlayerConfig.class)).getFixObserverMemLeak()) {
            map = new WeakHashMap<>();
        } else {
            map = new HashMap<>();
        }
        this.c = map;
    }

    public final void LIZ(T t2, String contextInfo) {
        Intrinsics.checkNotNullParameter(contextInfo, "contextInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(contextInfo);
        sb.append(" set ");
        sb.append(this.b);
        sb.append(" with ");
        sb.append(t2);
        String strRelease = StringBuilderCache.release(sb);
        InterfaceC905600ZXv interfaceC905600ZXv = this.a;
        if (interfaceC905600ZXv != null) {
            interfaceC905600ZXv.logPlayerClientEventHub(strRelease, null);
        }
        setValue(t2);
    }
}
