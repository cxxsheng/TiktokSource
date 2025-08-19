package androidx.lifecycle;

import X.C1290680jaB;
import X.InterfaceC1303250juS;
import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import androidx.core.os.BundleKt;
import androidx.lifecycle.SavedStateHandle;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes21.dex */
public final class SavedStateHandle {
    public static final Class<? extends Object>[] LJFF = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};
    public final Map<String, Object> LIZ;
    public final Map<String, InterfaceC1303250juS> LIZIZ;
    public final Map<String, C1290680jaB<?>> LIZJ;
    public final Map<String, MutableStateFlow<Object>> LIZLLL;
    public final InterfaceC1303250juS LJ;

    public SavedStateHandle() {
        this.LIZ = new LinkedHashMap();
        this.LIZIZ = new LinkedHashMap();
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = new LinkedHashMap();
        this.LJ = new InterfaceC1303250juS() { // from class: X.0jaC
            @Override // X.InterfaceC1303250juS
            public final Bundle saveState() {
                return SavedStateHandle.LIZ(this.a);
            }
        };
    }

    public SavedStateHandle(Map<String, ? extends Object> initialState) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LIZ = linkedHashMap;
        this.LIZIZ = new LinkedHashMap();
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = new LinkedHashMap();
        this.LJ = new InterfaceC1303250juS() { // from class: X.0jaC
            @Override // X.InterfaceC1303250juS
            public final Bundle saveState() {
                return SavedStateHandle.LIZ(this.a);
            }
        };
        linkedHashMap.putAll(initialState);
    }

    public final <T> T get(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return (T) ((LinkedHashMap) this.LIZ).get(key);
        } catch (ClassCastException unused) {
            this.LIZ.remove(key);
            C1290680jaB<?> c1290680jaBRemove = this.LIZJ.remove(key);
            if (c1290680jaBRemove != null) {
                c1290680jaBRemove.b = null;
            }
            this.LIZLLL.remove(key);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> MutableLiveData<T> getLiveData(String key) {
        MutableLiveData<T> c1290680jaB;
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = ((LinkedHashMap) this.LIZJ).get(key);
        if (!(obj instanceof MutableLiveData) || (c1290680jaB = (MutableLiveData) obj) == null) {
            if (this.LIZ.containsKey(key)) {
                c1290680jaB = new C1290680jaB<>(this, key, ((LinkedHashMap) this.LIZ).get(key));
            } else {
                c1290680jaB = new C1290680jaB<>(this, key);
            }
            this.LIZJ.put(key, c1290680jaB);
        }
        Intrinsics.checkNotNull(c1290680jaB, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<T of androidx.lifecycle.SavedStateHandle.getLiveData>");
        return c1290680jaB;
    }

    public static Bundle LIZ(SavedStateHandle this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        for (Map.Entry entry : MapsKt__MapsKt.toMap(this$0.LIZIZ).entrySet()) {
            this$0.set((String) entry.getKey(), ((InterfaceC1303250juS) entry.getValue()).saveState());
        }
        Set setKeySet = ((LinkedHashMap) this$0.LIZ).keySet();
        ArrayList arrayList = new ArrayList(setKeySet.size());
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (Object obj : setKeySet) {
            arrayList.add(obj);
            arrayList2.add(((LinkedHashMap) this$0.LIZ).get(obj));
        }
        return BundleKt.bundleOf(TuplesKt.to("keys", arrayList), TuplesKt.to("values", arrayList2));
    }

    public final <T> void set(String key, T t2) {
        LiveData liveData;
        Intrinsics.checkNotNullParameter(key, "key");
        if (t2 != null) {
            Class<? extends Object>[] clsArr = LJFF;
            int i = 0;
            do {
                Class<? extends Object> cls = clsArr[i];
                Intrinsics.checkNotNull(cls);
                if (!cls.isInstance(t2)) {
                    i++;
                }
            } while (i < 29);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Can't put value with type ");
            Intrinsics.checkNotNull(t2);
            sb.append(t2.getClass());
            sb.append(" into saved state");
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        Object obj = ((LinkedHashMap) this.LIZJ).get(key);
        if ((obj instanceof MutableLiveData) && (liveData = (LiveData) obj) != null) {
            liveData.setValue(t2);
        } else {
            this.LIZ.put(key, t2);
        }
        MutableStateFlow mutableStateFlow = (MutableStateFlow) ((LinkedHashMap) this.LIZLLL).get(key);
        if (mutableStateFlow != null) {
            mutableStateFlow.setValue(t2);
        }
    }
}
