package X;

import Y.AComparatorS80S0000000_27;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Parcel;
import android.util.Pair;
import androidx.fragment.app.FragmentManagerState;
import androidx.fragment.app.FragmentState;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0jGE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1278310jGE {
    public static volatile int LIZ = Integer.MAX_VALUE;
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static final ArrayDeque<Pair<WeakReference<Bundle>, String>> LIZJ = new ArrayDeque<>(3);

    public static Map<String, String> LIZIZ() {
        HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder();
        Iterator<Pair<WeakReference<Bundle>, String>> it = LIZJ.iterator();
        while (it.hasNext()) {
            Pair<WeakReference<Bundle>, String> next = it.next();
            Bundle bundle = (Bundle) ((Reference) next.first).get();
            if (bundle != null) {
                int iLIZLLL = LIZLLL(bundle);
                sb.append("Activity: ");
                sb.append((String) next.second);
                sb.append(", Bundle size: ");
                sb.append(LIZJ(iLIZLLL));
                sb.append('\n');
                LIZ(bundle, sb, 4, map);
                sb.append('\n');
            }
        }
        HashMap map2 = new HashMap();
        map2.put("BundleTooLarge", sb.toString());
        for (Map.Entry entry : map.entrySet()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Bundle_");
            sb2.append((String) entry.getKey());
            map2.put(StringBuilderCache.release(sb2), entry.getValue());
        }
        return map2;
    }

    public static String LIZJ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i / 1024.0f);
        sb.append("K");
        return StringBuilderCache.release(sb);
    }

    public static int LIZLLL(Object obj) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeValue(obj);
            return parcelObtain.dataSize();
        } finally {
            parcelObtain.recycle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(Bundle bundle, StringBuilder sb, int i, Map<String, String> map) {
        try {
            Field declaredField = BaseBundle.class.getDeclaredField("mMap");
            declaredField.setAccessible(true);
            Map map2 = (Map) declaredField.get(bundle);
            if (map2 != null) {
                ArrayList arrayList = new ArrayList(map2.size());
                for (Map.Entry entry : map2.entrySet()) {
                    arrayList.add(new C1278320jGF(LIZLLL(entry.getValue()), Pair.create(entry.getKey(), entry.getValue())));
                }
                Collections.sort(arrayList, new AComparatorS80S0000000_27(1));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C1278320jGF c1278320jGF = (C1278320jGF) it.next();
                    Pair pair = (Pair) c1278320jGF.LIZIZ;
                    String str = (String) pair.first;
                    Object obj = pair.second;
                    for (int i2 = 0; i2 < i; i2++) {
                        sb.append(' ');
                    }
                    sb.append("key: ");
                    sb.append(str);
                    sb.append(", size: ");
                    sb.append(LIZJ(c1278320jGF.LIZ));
                    sb.append('\n');
                    if ((obj instanceof String) && c1278320jGF.LIZ >= LIZ) {
                        String str2 = (String) obj;
                        HashMap map3 = (HashMap) map;
                        String str3 = (String) map3.get(str);
                        if (str3 == null || str2.length() > str3.length()) {
                            map3.put(str, str2);
                        }
                    }
                    if (obj instanceof Bundle) {
                        LIZ((Bundle) obj, sb, i + 4, map);
                    } else if (obj instanceof FragmentManagerState) {
                        try {
                            Field declaredField2 = FragmentManagerState.class.getDeclaredField("a");
                            declaredField2.setAccessible(true);
                            Object obj2 = declaredField2.get(obj);
                            if (obj2 != null) {
                                ArrayList arrayList2 = new ArrayList();
                                if (obj2 instanceof FragmentState[]) {
                                    for (FragmentState fragmentState : (FragmentState[]) obj2) {
                                        if (fragmentState != null) {
                                            arrayList2.add(new C1278320jGF(LIZLLL(fragmentState), fragmentState));
                                        }
                                    }
                                } else if (obj2 instanceof List) {
                                    for (Object obj3 : (List) obj2) {
                                        if (obj3 instanceof FragmentState) {
                                            arrayList2.add(new C1278320jGF(LIZLLL(obj3), obj3));
                                        }
                                    }
                                }
                                if (!arrayList2.isEmpty()) {
                                    Collections.sort(arrayList2, new AComparatorS80S0000000_27(2));
                                    Iterator it2 = arrayList2.iterator();
                                    while (it2.hasNext()) {
                                        C1278320jGF c1278320jGF2 = (C1278320jGF) it2.next();
                                        int i3 = i + 4;
                                        for (int i4 = 0; i4 < i3; i4++) {
                                            sb.append(' ');
                                        }
                                        sb.append("FragmentState: ");
                                        sb.append(((FragmentState) c1278320jGF2.LIZIZ).mClassName);
                                        sb.append(", size: ");
                                        sb.append(LIZJ(c1278320jGF2.LIZ));
                                        sb.append('\n');
                                        Bundle bundle2 = new Bundle();
                                        Bundle bundle3 = ((FragmentState) c1278320jGF2.LIZIZ).mArguments;
                                        if (bundle3 != null) {
                                            bundle2.putAll(bundle3);
                                        }
                                        Bundle bundle4 = ((FragmentState) c1278320jGF2.LIZIZ).mSavedFragmentState;
                                        if (bundle4 != null) {
                                            bundle2.putAll(bundle4);
                                        }
                                        LIZ(bundle2, sb, i + 8, map);
                                    }
                                }
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }
            }
        } catch (Throwable unused2) {
        }
    }
}
