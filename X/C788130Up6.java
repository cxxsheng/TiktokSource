package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.experiment.MainTetrisStartupOpt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0Up6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C788130Up6 implements InterfaceC788160Up9 {
    public static final C788130Up6 LIZ = new C788130Up6();
    public static final ConcurrentHashMap<Class<? extends IAbility>, Map<String, C788150Up8<? extends IAbility>>> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Class<? extends IAbility>, Map<String, MutableLiveData<C787780UoX<? extends IAbility>>>> LIZJ = new ConcurrentHashMap<>();

    public static void LJIIJJI(LifecycleOwner lifecycleOwner) {
        LifecycleOwner lifecycleOwner2;
        Integer numValueOf;
        if (lifecycleOwner == null) {
            return;
        }
        Lazy lazy = MainTetrisStartupOpt.LIZ;
        if (((Number) lazy.getValue()).intValue() != 2 && ((Number) lazy.getValue()).intValue() != 3) {
            return;
        }
        for (Map.Entry<Class<? extends IAbility>, Map<String, C788150Up8<? extends IAbility>>> entry : LIZIZ.entrySet()) {
            Class<? extends IAbility> key = entry.getKey();
            Iterator<Map.Entry<String, C788150Up8<? extends IAbility>>> it = entry.getValue().entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, C788150Up8<? extends IAbility>> next = it.next();
                String key2 = next.getKey();
                C788150Up8<? extends IAbility> value = next.getValue();
                C788140Up7<T> c788140Up7 = value.LIZIZ;
                if (c788140Up7 != 0) {
                    lifecycleOwner2 = c788140Up7.d;
                } else {
                    lifecycleOwner2 = null;
                }
                if (Intrinsics.areEqual(lifecycleOwner2, lifecycleOwner)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("release lifecycle(");
                    sb.append(lifecycleOwner);
                    sb.append(") ability: key=");
                    sb.append(key2);
                    sb.append(", clazz= ");
                    sb.append(key);
                    sb.append(", size: ");
                    Map<String, C788150Up8<? extends IAbility>> map = LIZIZ.get(key);
                    if (map != null) {
                        numValueOf = Integer.valueOf(map.size());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    StringBuilderCache.release(sb);
                    C788140Up7<T> c788140Up72 = value.LIZIZ;
                    if (c788140Up72 != 0) {
                        c788140Up72.d.getLifecycle().removeObserver(c788140Up72);
                    }
                    it.remove();
                    LIZ.getClass();
                    LiveData liveDataLJII = LJII(key, key2);
                    Intrinsics.checkNotNull(liveDataLJII, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<kotlin.Any>");
                    liveDataLJII.setValue(new C787780UoX(new WeakReference(value.LIZ), new WeakReference(null), 1));
                }
            }
        }
    }

    public static IAbility LJFF(Class clazz, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        return LJI(clazz, String.valueOf(lifecycleOwner.hashCode()));
    }

    public static IAbility LJI(Class clazz, String key) {
        IAbility iAbility;
        C788150Up8<? extends IAbility> c788150Up8;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, C788150Up8<? extends IAbility>> map = LIZIZ.get(clazz);
        if (map != null && (c788150Up8 = map.get(key)) != null) {
            iAbility = c788150Up8.LIZ;
        } else {
            iAbility = null;
        }
        if (!(iAbility instanceof IAbility)) {
            return null;
        }
        return iAbility;
    }

    public static LiveData LJII(Class clazz, String key) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(key, "key");
        ConcurrentHashMap<Class<? extends IAbility>, Map<String, MutableLiveData<C787780UoX<? extends IAbility>>>> concurrentHashMap = LIZJ;
        if (concurrentHashMap.get(clazz) == null) {
            concurrentHashMap.put(clazz, new LinkedHashMap());
        }
        Map<String, MutableLiveData<C787780UoX<? extends IAbility>>> map = concurrentHashMap.get(clazz);
        Intrinsics.checkNotNull(map);
        if (map.get(key) == null) {
            Map<String, MutableLiveData<C787780UoX<? extends IAbility>>> map2 = concurrentHashMap.get(clazz);
            Intrinsics.checkNotNull(map2);
            map2.put(key, new MutableLiveData<>());
        }
        Map<String, MutableLiveData<C787780UoX<? extends IAbility>>> map3 = concurrentHashMap.get(clazz);
        Intrinsics.checkNotNull(map3);
        MutableLiveData<C787780UoX<? extends IAbility>> mutableLiveData = map3.get(key);
        Intrinsics.checkNotNull(mutableLiveData, "null cannot be cast to non-null type androidx.lifecycle.LiveData<com.ss.android.ugc.aweme.ability.interf.AbilityChangeEvent<T of com.ss.android.ugc.aweme.ability.AbilityManager.getLiveData>>");
        return mutableLiveData;
    }

    public static void LJIIIIZZ(Class clazz, IAbility ability) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(ability, "ability");
        Map<String, C788150Up8<? extends IAbility>> map = LIZIZ.get(clazz);
        if (map != null) {
            Set<Map.Entry<String, C788150Up8<? extends IAbility>>> setEntrySet = map.entrySet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : setEntrySet) {
                if (Intrinsics.areEqual(((C788150Up8) ((Map.Entry) obj).getValue()).LIZ, ability)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                C788130Up6 c788130Up6 = LIZ;
                String str = (String) entry.getKey();
                c788130Up6.getClass();
                LJIIJ(clazz, str);
            }
        }
    }

    public static void LJIIJ(Class clazz, String key) {
        C788150Up8<? extends IAbility> c788150Up8;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(key, "key");
        ConcurrentHashMap<Class<? extends IAbility>, Map<String, C788150Up8<? extends IAbility>>> concurrentHashMap = LIZIZ;
        Map<String, C788150Up8<? extends IAbility>> map = concurrentHashMap.get(clazz);
        if (map != null && (c788150Up8 = map.get(key)) != null) {
            C788140Up7<T> c788140Up7 = c788150Up8.LIZIZ;
            if (c788140Up7 != 0) {
                c788140Up7.d.getLifecycle().removeObserver(c788140Up7);
            }
            Map<String, C788150Up8<? extends IAbility>> map2 = concurrentHashMap.get(clazz);
            if (map2 != null) {
                map2.remove(key);
            }
            LIZ.getClass();
            LiveData liveDataLJII = LJII(clazz, key);
            Intrinsics.checkNotNull(liveDataLJII, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.ability.interf.AbilityChangeEvent<T of com.ss.android.ugc.aweme.ability.AbilityManager.unbind>>");
            liveDataLJII.setValue(new C787780UoX(new WeakReference(c788150Up8.LIZ), new WeakReference(null), 1));
        }
    }

    public static void LIZ(Class clazz, IAbility ability, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        LIZJ(clazz, ability, C775550UNq.LIZ(lifecycleOwner), lifecycleOwner);
    }

    public static void LIZIZ(Class clazz, IAbility ability, String key) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(key, "key");
        LIZJ(clazz, ability, key, null);
    }

    public static void LJ(Class clazz, IAbility ability, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Lazy lazy = MainTetrisStartupOpt.LIZ;
        if (((Number) lazy.getValue()).intValue() != 2 && ((Number) lazy.getValue()).intValue() != 3) {
            LIZJ(clazz, ability, C775550UNq.LIZ(lifecycleOwner), lifecycleOwner);
        } else {
            LIZLLL(clazz, ability, C775550UNq.LIZ(lifecycleOwner), lifecycleOwner, Boolean.FALSE);
        }
    }

    public static void LJIIIZ(Class clazz, IAbility ability, LifecycleOwner owner) {
        LifecycleOwner lifecycleOwner;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Map<String, C788150Up8<? extends IAbility>> map = LIZIZ.get(clazz);
        if (map != null) {
            Set<Map.Entry<String, C788150Up8<? extends IAbility>>> setEntrySet = map.entrySet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : setEntrySet) {
                Map.Entry entry = (Map.Entry) obj;
                if (Intrinsics.areEqual(((C788150Up8) entry.getValue()).LIZ, ability)) {
                    C788140Up7<T> c788140Up7 = ((C788150Up8) entry.getValue()).LIZIZ;
                    if (c788140Up7 != 0) {
                        lifecycleOwner = c788140Up7.d;
                    } else {
                        lifecycleOwner = null;
                    }
                    if (Intrinsics.areEqual(lifecycleOwner, owner)) {
                        arrayList.add(obj);
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it.next();
                C788130Up6 c788130Up6 = LIZ;
                String str = (String) entry2.getKey();
                c788130Up6.getClass();
                LJIIJ(clazz, str);
            }
        }
    }

    public static void LIZJ(Class clazz, IAbility ability, String key, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(key, "key");
        LIZLLL(clazz, ability, key, lifecycleOwner, Boolean.TRUE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [T, X.0Up7, androidx.lifecycle.LifecycleObserver] */
    public static void LIZLLL(Class cls, IAbility iAbility, String str, LifecycleOwner lifecycleOwner, Boolean bool) {
        Lifecycle.State currentState;
        Lifecycle lifecycle;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            currentState = lifecycle.getCurrentState();
        } else {
            currentState = null;
        }
        if (currentState == Lifecycle.State.DESTROYED) {
            return;
        }
        ConcurrentHashMap<Class<? extends IAbility>, Map<String, C788150Up8<? extends IAbility>>> concurrentHashMap = LIZIZ;
        if (concurrentHashMap.get(cls) == null) {
            concurrentHashMap.put(cls, new LinkedHashMap());
        }
        Map<String, C788150Up8<? extends IAbility>> map = concurrentHashMap.get(cls);
        Intrinsics.checkNotNull(map);
        C788150Up8<? extends IAbility> c788150Up8 = map.get(str);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (lifecycleOwner != null) {
            ?? c788140Up7 = new C788140Up7(cls, iAbility, str, lifecycleOwner);
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                lifecycleOwner.getLifecycle().addObserver(c788140Up7);
            }
            objectRef.element = c788140Up7;
        }
        Map<String, C788150Up8<? extends IAbility>> map2 = concurrentHashMap.get(cls);
        Intrinsics.checkNotNull(map2);
        map2.put(str, new C788150Up8<>(iAbility, (C788140Up7) objectRef.element));
        if (c788150Up8 != null) {
            C788140Up7<T> c788140Up72 = c788150Up8.LIZIZ;
            if (c788140Up72 != 0) {
                c788140Up72.d.getLifecycle().removeObserver(c788140Up72);
            }
            LiveData liveDataLJII = LJII(cls, str);
            Intrinsics.checkNotNull(liveDataLJII, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.ability.interf.AbilityChangeEvent<T of com.ss.android.ugc.aweme.ability.AbilityManager.bindInner>>");
            liveDataLJII.setValue(new C787780UoX(new WeakReference(iAbility), new WeakReference(c788150Up8.LIZ), 2));
            return;
        }
        LiveData liveDataLJII2 = LJII(cls, str);
        Intrinsics.checkNotNull(liveDataLJII2, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.ability.interf.AbilityChangeEvent<T of com.ss.android.ugc.aweme.ability.AbilityManager.bindInner>>");
        liveDataLJII2.setValue(new C787780UoX(new WeakReference(iAbility), new WeakReference(null), 0));
    }
}
