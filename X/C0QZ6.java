package X;

import com.bytedance.ilasdk.jni.StringIntMap;
import com.bytedance.ilasdk.jni.StringVector;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QZ6, reason: invalid class name */
/* loaded from: classes9.dex */
public class C0QZ6 extends AbstractC1867800yb1 {
    @Override // X.AbstractC1867800yb1
    public void LIZ(int i, StringVector result, StringIntMap failed) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(failed, "failed");
        C1776240wDL c1776240wDL = C1776240wDL.LIZJ;
        StringBuilder sb = new StringBuilder("[onFinish] code:");
        sb.append(i);
        sb.append(" result:");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(result, 10));
        Iterator<String> it = result.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        sb.append(arrayList);
        sb.append(" failed:");
        ArrayList arrayList2 = new ArrayList(failed.size());
        for (Map.Entry<String, Integer> entry : failed.entrySet()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("key:");
            sb2.append(entry.getKey());
            sb2.append(" value:");
            sb2.append(entry.getValue());
            arrayList2.add(StringBuilderCache.release(sb2));
        }
        sb.append(arrayList2);
        c1776240wDL.LIZ(sb.toString());
    }
}
