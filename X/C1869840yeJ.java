package X;

import android.content.Context;
import android.graphics.Typeface;
import androidx.collection.RenamedLruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.tempo2.TempoTemplateCard;
import com.bytedance.locallife.tempo2.tree.ProtoTree;
import com.bytedance.locallife.tempo2.view.holder.NodeHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yeJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1869840yeJ {
    public static final RenamedLruCache<String, ProtoTree> LJFF = new RenamedLruCache<>(20);
    public static final RenamedLruCache<Integer, Typeface> LJI = new RenamedLruCache<>(10);
    public final ConcurrentHashMap<String, TempoTemplateCard> LIZ = new ConcurrentHashMap<>();
    public final Map<String, List<ConcurrentHashMap<String, NodeHolder>>> LIZIZ = new LinkedHashMap();
    public final Map<String, ConcurrentHashMap<String, NodeHolder>> LIZJ = new LinkedHashMap();
    public final Map<String, ConcurrentLinkedQueue<NodeHolder>> LIZLLL = new LinkedHashMap();
    public final Map<String, ProtoTree> LJ = new LinkedHashMap();

    public final int LIZIZ(String templateUUID) {
        int size;
        Intrinsics.checkNotNullParameter(templateUUID, "templateUUID");
        synchronized (this.LIZIZ) {
            List list = (List) ((LinkedHashMap) this.LIZIZ).get(templateUUID);
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
        }
        return size;
    }

    public final ConcurrentHashMap<String, NodeHolder> LIZ(String templateUUID) {
        ConcurrentHashMap<String, NodeHolder> concurrentHashMap;
        Intrinsics.checkNotNullParameter(templateUUID, "templateUUID");
        synchronized (this.LIZIZ) {
            List list = (List) ((LinkedHashMap) this.LIZIZ).get(templateUUID);
            concurrentHashMap = null;
            if (list != null && list.size() > 0) {
                concurrentHashMap = (ConcurrentHashMap) list.remove(0);
            }
        }
        return concurrentHashMap;
    }

    public final void LIZJ(int i, AbstractC1870310yf4 abstractC1870310yf4, Context context, boolean z) {
        if (i <= 0) {
            return;
        }
        int i2 = 0;
        do {
            try {
                NodeHolder nodeHolderLIZ = abstractC1870310yf4.LIZ(context);
                if (z && nodeHolderLIZ != null) {
                    nodeHolderLIZ.LJIILIIL();
                }
                ConcurrentLinkedQueue<NodeHolder> concurrentLinkedQueue = (ConcurrentLinkedQueue) ((LinkedHashMap) this.LIZLLL).get(abstractC1870310yf4.LIZ);
                if (concurrentLinkedQueue == null) {
                    concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
                    this.LIZLLL.put(abstractC1870310yf4.LIZ, concurrentLinkedQueue);
                }
                Result.m1866constructorimpl(Boolean.valueOf(concurrentLinkedQueue.offer(nodeHolderLIZ)));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.ca.CacheController", "preloadWidget", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            i2++;
        } while (i2 < i);
    }
}
