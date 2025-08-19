package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oIU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1471910oIU {
    public static final /* synthetic */ int LIZLLL = 0;
    public final LinkedList<AbstractC1471930oIW> LIZ = new LinkedList<>();
    public boolean LIZIZ;
    public long LIZJ;

    public final synchronized void LIZIZ() {
        boolean z;
        String str;
        this.LIZJ = SystemClock.uptimeMillis();
        AbstractC1471930oIW abstractC1471930oIWPoll = this.LIZ.poll();
        if (abstractC1471930oIWPoll != null) {
            z = true;
        } else {
            z = false;
        }
        this.LIZIZ = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("执行队列任务 ");
        if (abstractC1471930oIWPoll == null) {
            str = null;
        } else {
            str = abstractC1471930oIWPoll.LIZ;
        }
        sb.append(str);
        StringBuilderCache.release(sb);
        if (abstractC1471930oIWPoll != null) {
            abstractC1471930oIWPoll.LIZ();
        }
    }

    public final synchronized void LIZ(final String taskName, final Function1 block) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(block, "block");
        AbstractC1471930oIW abstractC1471930oIW = new AbstractC1471930oIW(taskName) { // from class: X.0oIV
            @Override // X.AbstractC1471930oIW
            public final void LIZ() {
                block.invoke(this);
            }
        };
        this.LIZ.offer(abstractC1471930oIW);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("添加队列任务 ");
        sb.append(abstractC1471930oIW.LIZ);
        sb.append(' ');
        StringBuilderCache.release(sb);
        this.LIZ.size();
        LinkedList<AbstractC1471930oIW> linkedList = this.LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(linkedList, 10));
        Iterator<AbstractC1471930oIW> it = linkedList.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().LIZ);
        }
        arrayList.toString();
        if (!this.LIZIZ) {
            LIZIZ();
        }
    }
}
