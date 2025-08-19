package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12sZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19935612sZ {
    public final ArrayList<String> LIZ;
    public final ArrayList<Integer> LIZIZ;
    public final Map<String, Integer> LIZJ;
    public final ReentrantReadWriteLock LIZLLL;

    public C19935612sZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = new ArrayList<>(16);
        this.LIZIZ = new ArrayList<>(16);
        this.LIZJ = new ConcurrentHashMap();
        this.LIZLLL = new ReentrantReadWriteLock();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ml#");
        sb.append(name);
        StringBuilderCache.release(sb);
    }

    public final void LIZ(String str) {
        this.LIZLLL.writeLock().lock();
        try {
            if (!this.LIZ.contains(str)) {
                this.LIZ.add(0, str);
            }
        } finally {
            this.LIZLLL.writeLock().unlock();
        }
    }

    public final void LIZIZ(String str) {
        if (str == null) {
            return;
        }
        this.LIZLLL.writeLock().lock();
        try {
            if (this.LIZ.contains(str)) {
                this.LIZ.remove(str);
            }
            this.LIZ.add(str);
        } finally {
            this.LIZLLL.writeLock().unlock();
        }
    }

    public final ArrayList<String> LIZJ(int i, String str, boolean z) {
        String str2;
        int iLastIndexOf;
        this.LIZLLL.readLock().lock();
        ArrayList<String> arrayList = new ArrayList<>(i);
        try {
            int size = this.LIZ.size() - 1;
            if (!TextUtils.isEmpty(str) && (iLastIndexOf = CollectionsKt___CollectionsKt.lastIndexOf((List<? extends String>) ((List<? extends Object>) this.LIZ), str)) >= 0) {
                if (z) {
                    iLastIndexOf--;
                }
                size = iLastIndexOf;
            }
            for (int i2 = i - 1; -1 < i2; i2--) {
                if (size < 0) {
                    str2 = null;
                } else {
                    str2 = this.LIZ.get(size);
                }
                arrayList.add(str2);
                size--;
            }
            return arrayList;
        } finally {
            this.LIZLLL.readLock().unlock();
        }
    }
}
