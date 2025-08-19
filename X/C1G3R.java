package X;

import com.bytedance.android.ec.window.base.common.taskgraph.collector.stub.TimePointProcessorNode;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1G3R, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G3R {
    public static final String LIZIZ(C1G3D<?, ?>... c1g3dArr) {
        StringBuilder sb = new StringBuilder("collect");
        ArrayList arrayList = new ArrayList(c1g3dArr.length);
        for (C1G3D<?, ?> c1g3d : c1g3dArr) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('-');
            sb2.append(c1g3d.LIZ);
            arrayList.add(StringBuilderCache.release(sb2));
        }
        sb.append(arrayList);
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final C1G3Q LIZ(TimePointProcessorNode processorNodeA, TimePointProcessorNode processorNodeB, Function2 transformer) {
        Intrinsics.checkNotNullParameter(processorNodeA, "processorNodeA");
        Intrinsics.checkNotNullParameter(processorNodeB, "processorNodeB");
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        C1G3Q c1g3q = new C1G3Q(new C1G3K(LIZIZ(processorNodeA, processorNodeB)), transformer);
        processorNodeA.LIZLLL((C1G3F) c1g3q.LJIIJ.LIZ);
        processorNodeB.LIZLLL((C1G3F) c1g3q.LJIIJ.LIZIZ);
        return c1g3q;
    }
}
