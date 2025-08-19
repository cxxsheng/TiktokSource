package X;

import com.bytedance.forest.model.GeckoModel;
import com.bytedance.forest.utils.LogUtils;
import com.bytedance.forest.utils.MemoryManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Closeable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ppi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1530950ppi implements InterfaceC1557390qWM, Closeable {
    public static final /* synthetic */ int c = 0;
    public final WeakReference<C1530940pph> a;
    public final String b;

    @Override // X.InterfaceC1557390qWM
    public final void LIZ() {
    }

    @Override // X.InterfaceC1557390qWM
    public final void LIZJ() {
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        CopyOnWriteArrayList<C1530950ppi> copyOnWriteArrayList;
        HashMap<String, CopyOnWriteArrayList<C1530950ppi>> map = MemoryManager.LIZLLL;
        HashMap<String, CopyOnWriteArrayList<C1530950ppi>> map2 = MemoryManager.LIZLLL;
        synchronized (map2) {
            copyOnWriteArrayList = map2.get(this.b);
        }
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.remove(this);
        }
    }

    public C1530950ppi(C1530940pph c1530940pph) {
        this.a = new WeakReference<>(c1530940pph);
        GeckoModel geckoModel = c1530940pph.d.LJIILLIIL.getGeckoModel();
        String accessKey = geckoModel.getAccessKey();
        String channel = geckoModel.getChannel();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(accessKey);
        sb.append('/');
        sb.append(channel);
        this.b = StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1557390qWM
    public final void LIZIZ(C1530980ppl c1530980ppl) {
        C1530940pph c1530940pph = this.a.get();
        if (c1530940pph == null) {
            close();
            return;
        }
        GeckoModel geckoModel = c1530940pph.d.LJIILLIIL.getGeckoModel();
        if (!(!Intrinsics.areEqual(c1530980ppl.LIZ, geckoModel.getAccessKey())) && !(!Intrinsics.areEqual(c1530980ppl.LIZIZ, geckoModel.getChannel()))) {
            C1530940pph c1530940pphLIZLLL = c1530940pph.d.LJIILLIIL.getForest().getMemoryManager$forest_release().LIZLLL(c1530940pph.d.LJIILLIIL.getCacheKey$forest_release());
            LogUtils logUtils = LogUtils.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("remove [");
            sb.append(c1530940pphLIZLLL);
            sb.append("] cause by gecko clean ");
            sb.append(c1530980ppl.LIZ);
            sb.append('/');
            sb.append(c1530980ppl.LIZIZ);
            String strRelease = StringBuilderCache.release(sb);
            logUtils.getClass();
            LogUtils.LJFF("MemoryManager", strRelease, false, null, "", null);
            close();
        }
    }
}
