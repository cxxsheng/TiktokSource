package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.shopping.api.mall.multitab.ability.IECMultiTabAbilityManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0Ax9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C283520Ax9 implements IECMultiTabAbilityManager {
    public static final C283520Ax9 LIZ = new C283520Ax9();
    public static final ConcurrentHashMap<Class<? extends InterfaceC283550AxC>, Map<String, C283540AxB<? extends InterfaceC283550AxC>>> LIZIZ = new ConcurrentHashMap<>();

    @Override // com.bytedance.android.shopping.api.mall.multitab.ability.IECMultiTabAbilityManager
    public final <T extends InterfaceC283550AxC> void unbindAll(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
    }

    @Override // com.bytedance.android.shopping.api.mall.multitab.ability.IECMultiTabAbilityManager
    public final <T extends InterfaceC283550AxC> T get(Class<T> clazz, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        return (T) get(clazz, String.valueOf(String.valueOf(lifecycleOwner.hashCode())));
    }

    @Override // com.bytedance.android.shopping.api.mall.multitab.ability.IECMultiTabAbilityManager
    public final <T extends InterfaceC283550AxC> T get(Class<T> clazz, String key) {
        T t2;
        C283540AxB<? extends InterfaceC283550AxC> c283540AxB;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, C283540AxB<? extends InterfaceC283550AxC>> map = LIZIZ.get(clazz);
        if (map != null && (c283540AxB = map.get(key)) != null) {
            t2 = c283540AxB.LIZ;
        } else {
            t2 = null;
        }
        if (!(t2 instanceof InterfaceC283550AxC)) {
            return null;
        }
        return t2;
    }

    @Override // com.bytedance.android.shopping.api.mall.multitab.ability.IECMultiTabAbilityManager
    public final <T extends InterfaceC283550AxC> void unbind(Class<T> clazz, String key) {
        C283540AxB<? extends InterfaceC283550AxC> c283540AxB;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(key, "key");
        ConcurrentHashMap<Class<? extends InterfaceC283550AxC>, Map<String, C283540AxB<? extends InterfaceC283550AxC>>> concurrentHashMap = LIZIZ;
        Map<String, C283540AxB<? extends InterfaceC283550AxC>> map = concurrentHashMap.get(clazz);
        if (map != null && (c283540AxB = map.get(key)) != null) {
            C283530AxA<T> c283530AxA = c283540AxB.LIZIZ;
            if (c283530AxA != null) {
                c283530AxA.d.getLifecycle().removeObserver(c283530AxA);
            }
            Map<String, C283540AxB<? extends InterfaceC283550AxC>> map2 = concurrentHashMap.get(clazz);
            if (map2 != null) {
                map2.remove(key);
            }
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.multitab.ability.IECMultiTabAbilityManager
    public final <T extends InterfaceC283550AxC> void unbind(Class<T> clazz, T ability) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(ability, "ability");
        Map<String, C283540AxB<? extends InterfaceC283550AxC>> map = LIZIZ.get(clazz);
        if (map != null) {
            Set<Map.Entry<String, C283540AxB<? extends InterfaceC283550AxC>>> setEntrySet = map.entrySet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : setEntrySet) {
                if (Intrinsics.areEqual(((C283540AxB) ((Map.Entry) obj).getValue()).LIZ, ability)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                LIZ.unbind(clazz, (String) ((Map.Entry) it.next()).getKey());
            }
        }
    }

    @Override // com.bytedance.android.shopping.api.mall.multitab.ability.IECMultiTabAbilityManager
    public final <T extends InterfaceC283550AxC> void bind(Class<T> clazz, T ability, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        bind(clazz, ability, String.valueOf(lifecycleOwner.hashCode()), lifecycleOwner);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, X.0AxA, androidx.lifecycle.LifecycleObserver] */
    @Override // com.bytedance.android.shopping.api.mall.multitab.ability.IECMultiTabAbilityManager
    public final <T extends InterfaceC283550AxC> void bind(Class<T> clazz, T ability, String key, LifecycleOwner lifecycleOwner) {
        Lifecycle.State currentState;
        C283530AxA<T> c283530AxA;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(key, "key");
        Boolean bool = Boolean.TRUE;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            currentState = lifecycle.getCurrentState();
        } else {
            currentState = null;
        }
        if (currentState != Lifecycle.State.DESTROYED) {
            ConcurrentHashMap<Class<? extends InterfaceC283550AxC>, Map<String, C283540AxB<? extends InterfaceC283550AxC>>> concurrentHashMap = LIZIZ;
            if (concurrentHashMap.get(clazz) == null) {
                concurrentHashMap.put(clazz, new LinkedHashMap());
            }
            Map<String, C283540AxB<? extends InterfaceC283550AxC>> map = concurrentHashMap.get(clazz);
            Intrinsics.checkNotNull(map);
            C283540AxB<? extends InterfaceC283550AxC> c283540AxB = map.get(key);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (lifecycleOwner != null) {
                ?? c283530AxA2 = new C283530AxA(clazz, ability, key, lifecycleOwner);
                if (Intrinsics.areEqual(bool, bool)) {
                    lifecycleOwner.getLifecycle().addObserver(c283530AxA2);
                }
                objectRef.element = c283530AxA2;
            }
            Map<String, C283540AxB<? extends InterfaceC283550AxC>> map2 = concurrentHashMap.get(clazz);
            Intrinsics.checkNotNull(map2);
            map2.put(key, new C283540AxB<>(ability, (C283530AxA) objectRef.element));
            if (c283540AxB != null && (c283530AxA = c283540AxB.LIZIZ) != null) {
                c283530AxA.d.getLifecycle().removeObserver(c283530AxA);
            }
        }
    }
}
