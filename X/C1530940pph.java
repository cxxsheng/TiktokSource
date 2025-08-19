package X;

import com.bytedance.forest.model.Response;
import com.bytedance.forest.utils.MemoryManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Closeable;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0pph, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1530940pph implements Closeable {
    public final AbstractC1530570pp6 a;
    public final int b;
    public final C1530950ppi c;
    public final Response d;
    public InterfaceC1530650ppE e;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        C1530950ppi c1530950ppi = this.c;
        if (c1530950ppi != null) {
            c1530950ppi.close();
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append("(response=");
        sb.append(this.d.LJIIZILJ());
        sb.append(", cacheSize=");
        sb.append(this.b);
        sb.append(", buffer=");
        sb.append(this.a);
        sb.append(", file=");
        sb.append(this.d.getFilePath());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1530940pph(Response response, InterfaceC1530650ppE interfaceC1530650ppE) {
        int length;
        C1530950ppi c1530950ppi;
        CopyOnWriteArrayList<C1530950ppi> copyOnWriteArrayList;
        this.d = response;
        this.e = interfaceC1530650ppE;
        AbstractC1530570pp6 abstractC1530570pp6LJFF = response.LJFF();
        this.a = abstractC1530570pp6LJFF;
        if (abstractC1530570pp6LJFF != null && abstractC1530570pp6LJFF.isCacheProvided$forest_release()) {
            length = RangesKt___RangesKt.coerceAtLeast(abstractC1530570pp6LJFF.size(), 1);
        } else {
            String filePath = response.getFilePath();
            if (filePath != null) {
                length = filePath.length();
            } else {
                length = 1;
            }
        }
        this.b = length;
        HashMap<String, CopyOnWriteArrayList<C1530950ppi>> map = MemoryManager.LIZLLL;
        if (response.LJIILLIIL.getGeckoModel().getAccessKey().length() != 0 && response.LJIILLIIL.getGeckoModel().getChannel().length() != 0) {
            c1530950ppi = new C1530950ppi(this);
            HashMap<String, CopyOnWriteArrayList<C1530950ppi>> map2 = MemoryManager.LIZLLL;
            synchronized (map2) {
                copyOnWriteArrayList = map2.get(c1530950ppi.b);
                if (copyOnWriteArrayList == null) {
                    copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                    map2.put(c1530950ppi.b, copyOnWriteArrayList);
                }
            }
            copyOnWriteArrayList.add(c1530950ppi);
        } else {
            c1530950ppi = null;
        }
        this.c = c1530950ppi;
    }
}
