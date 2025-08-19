package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oQc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1476950oQc {
    public static final /* synthetic */ int LIZLLL = 0;
    public final LinkedList<AbstractC1476990oQg> LIZ = new LinkedList<>();
    public volatile boolean LIZIZ;
    public long LIZJ;

    public final synchronized void LIZIZ() {
        boolean z;
        String str;
        this.LIZJ = SystemClock.uptimeMillis();
        AbstractC1476990oQg abstractC1476990oQgPoll = this.LIZ.poll();
        if (abstractC1476990oQgPoll != null) {
            z = true;
        } else {
            z = false;
        }
        this.LIZIZ = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("执行队列任务 ");
        if (abstractC1476990oQgPoll == null) {
            str = null;
        } else {
            str = abstractC1476990oQgPoll.LIZ;
        }
        sb.append(str);
        StringBuilderCache.release(sb);
        if (abstractC1476990oQgPoll != null) {
            abstractC1476990oQgPoll.LIZ();
        }
    }

    public final synchronized void LIZ(final String taskName, final Function1 block) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(block, "block");
        AbstractC1476990oQg abstractC1476990oQg = new AbstractC1476990oQg(taskName) { // from class: X.0oQe
            @Override // X.AbstractC1476990oQg
            public final void LIZ() {
                block.invoke(this);
            }
        };
        this.LIZ.offer(abstractC1476990oQg);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("添加队列任务 ");
        sb.append(abstractC1476990oQg.LIZ);
        sb.append(' ');
        StringBuilderCache.release(sb);
        this.LIZ.size();
        LinkedList<AbstractC1476990oQg> linkedList = this.LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(linkedList, 10));
        Iterator<AbstractC1476990oQg> it = linkedList.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().LIZ);
        }
        arrayList.toString();
        if (!this.LIZIZ) {
            LIZIZ();
        }
    }
}
