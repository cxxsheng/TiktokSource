package X;

import android.os.FileObserver;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HQK, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HQK extends FileObserver {
    public final ArrayList<Function2<Integer, String, Unit>> LIZ;
    public final LinkedList<Long> LIZIZ;
    public final int LIZJ;
    public final long LIZLLL;

    public C0HQK(File file) {
        super(file.getPath(), 256);
        this.LIZJ = 10;
        this.LIZLLL = 1000L;
        this.LIZ = new ArrayList<>();
        this.LIZIZ = new LinkedList<>();
    }

    @Override // android.os.FileObserver
    public void onEvent(int i, String str) {
        LinkedList<Long> linkedList = this.LIZIZ;
        linkedList.add(Long.valueOf(System.currentTimeMillis()));
        if (linkedList.size() == this.LIZJ) {
            long jLongValue = linkedList.getLast().longValue();
            Long first = linkedList.getFirst();
            Intrinsics.checkExpressionValueIsNotNull(first, "first");
            long jLongValue2 = jLongValue - first.longValue();
            if (jLongValue2 < this.LIZLLL) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[checkEventFrequently] ");
                sb.append(jLongValue2);
                StringBuilderCache.release(sb);
            }
            linkedList.removeFirst();
        }
        synchronized (this.LIZ) {
            Iterator<Function2<Integer, String, Unit>> it = this.LIZ.iterator();
            while (it.hasNext()) {
                it.next().invoke(Integer.valueOf(i), str);
            }
        }
    }
}
