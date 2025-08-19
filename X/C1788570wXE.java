package X;

import androidx.room.InvalidationTracker;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.0wXE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1788570wXE {
    public final int[] LIZ;
    public final String[] LIZIZ;
    public final InvalidationTracker.Observer LIZJ;
    public final Set<String> LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(String[] strArr) {
        Set set;
        if (this.LIZIZ.length == 1) {
            for (String str : strArr) {
                if (str.equalsIgnoreCase(this.LIZIZ[0])) {
                    Set set2 = this.LIZLLL;
                    set = set2;
                    if (set2 == null) {
                        return;
                    }
                }
            }
            return;
        }
        HashSet hashSet = new HashSet();
        for (String str2 : strArr) {
            String[] strArr2 = this.LIZIZ;
            int length = strArr2.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    String str3 = strArr2[i];
                    if (str3.equalsIgnoreCase(str2)) {
                        hashSet.add(str3);
                        break;
                    }
                    i++;
                }
            }
        }
        int size = hashSet.size();
        set = hashSet;
        if (size <= 0) {
            return;
        }
        this.LIZJ.onInvalidated(set);
    }

    public C1788570wXE(InvalidationTracker.Observer observer, int[] iArr, String[] strArr) {
        this.LIZJ = observer;
        this.LIZ = iArr;
        this.LIZIZ = strArr;
        if (iArr.length == 1) {
            HashSet hashSet = new HashSet();
            hashSet.add(strArr[0]);
            this.LIZLLL = Collections.unmodifiableSet(hashSet);
            return;
        }
        this.LIZLLL = null;
    }
}
