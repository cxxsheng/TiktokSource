package X;

import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0HrB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC458180HrB<F extends IntentFilter, R> {
    public final HashSet<F> LIZ = new HashSet<>();
    public final HashMap<String, F[]> LIZIZ = new HashMap<>();
    public final HashMap<String, F[]> LIZJ = new HashMap<>();
    public final HashMap<String, F[]> LIZLLL = new HashMap<>();
    public final HashMap<String, F[]> LJ = new HashMap<>();
    public final HashMap<String, F[]> LJFF = new HashMap<>();
    public final HashMap<String, F[]> LJI = new HashMap<>();

    public abstract boolean LIZIZ(F f, List<R> list);

    public abstract boolean LIZLLL(String str, F f);

    public abstract F[] LJ(int i);

    public abstract Object LJFF(IntentFilter intentFilter, int i);

    public final int LJI(F f, Iterator<String> it, HashMap<String, F[]> map) {
        int i = 0;
        if (it == null) {
            return 0;
        }
        while (it.hasNext()) {
            i++;
            LIZ(map, it.next(), f);
        }
        return i;
    }

    public final int LJIIIIZZ(F f, Iterator<String> it, HashMap<String, F[]> map) {
        int i = 0;
        if (it == null) {
            return 0;
        }
        while (it.hasNext()) {
            i++;
            LJII(map, it.next(), f);
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(HashMap<String, F[]> map, String str, F f) {
        IntentFilter[] intentFilterArr = (IntentFilter[]) map.get(str);
        if (intentFilterArr == null) {
            IntentFilter[] intentFilterArrLJ = LJ(2);
            map.put(str, intentFilterArrLJ);
            intentFilterArrLJ[0] = f;
            return;
        }
        int length = intentFilterArr.length;
        int i = length;
        while (i > 0) {
            int i2 = i - 1;
            if (intentFilterArr[i2] != null) {
                break;
            } else {
                i = i2;
            }
        }
        if (i < length) {
            intentFilterArr[i] = f;
            return;
        }
        IntentFilter[] intentFilterArrLJ2 = LJ((length * 3) / 2);
        System.arraycopy(intentFilterArr, 0, intentFilterArrLJ2, 0, length);
        intentFilterArrLJ2[length] = f;
        map.put(str, intentFilterArrLJ2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJII(HashMap<String, F[]> map, String str, Object obj) {
        IntentFilter[] intentFilterArr = (IntentFilter[]) map.get(str);
        if (intentFilterArr != null) {
            int length = intentFilterArr.length;
            while (true) {
                length--;
                if (length < 0) {
                    break;
                }
                if (intentFilterArr[length] != null) {
                    int i = length;
                    while (length >= 0) {
                        if (intentFilterArr[length] == obj) {
                            int i2 = i - length;
                            if (i2 > 0) {
                                System.arraycopy(intentFilterArr, length + 1, intentFilterArr, length, i2);
                            }
                            intentFilterArr[i] = null;
                            i--;
                        }
                        length--;
                    }
                    if (i >= 0) {
                        if (i < intentFilterArr.length / 2) {
                            IntentFilter[] intentFilterArrLJ = LJ(i + 2);
                            System.arraycopy(intentFilterArr, 0, intentFilterArrLJ, 0, i + 1);
                            map.put(str, intentFilterArrLJ);
                            return;
                        }
                        return;
                    }
                }
            }
            map.remove(str);
        }
    }

    public final void LIZJ(Intent intent, HashSet hashSet, boolean z, String str, String str2, IntentFilter[] intentFilterArr, List list) {
        int iMatch;
        Object objLJFF;
        String action = intent.getAction();
        Uri data = intent.getData();
        String str3 = intent.getPackage();
        if (intentFilterArr != null) {
            for (IntentFilter intentFilter : intentFilterArr) {
                if (intentFilter != null) {
                    if ((str3 == null || LIZLLL(str3, intentFilter)) && LIZIZ(intentFilter, list) && (iMatch = intentFilter.match(action, str, str2, data, hashSet, "IntentFilterResolver")) >= 0 && ((!z || intentFilter.hasCategory("android.intent.category.DEFAULT")) && (objLJFF = LJFF(intentFilter, iMatch)) != null)) {
                        ((ArrayList) list).add(objLJFF);
                    }
                } else {
                    return;
                }
            }
        }
    }
}
