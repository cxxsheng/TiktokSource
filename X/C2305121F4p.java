package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F4p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2305121F4p {
    public final ArrayList<C2305131F4q> LIZ = new ArrayList<>();
    public int LIZIZ = 50;

    public static String LIZ(Object obj, String str) {
        if (obj == null) {
            if (str == null) {
                return "";
            }
            return str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("0x");
        sb.append(Integer.toHexString(System.identityHashCode(obj)));
        return StringBuilderCache.release(sb);
    }

    public final void LIZIZ(Object obj, String str) {
        String str2;
        String strLIZ = LIZ(obj, str);
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        while ((!this.LIZ.isEmpty()) && !z) {
            C2305131F4q c2305131F4q = (C2305131F4q) CollectionsKt___CollectionsKt.lastOrNull((List) this.LIZ);
            if (c2305131F4q != null) {
                WeakReference<Object> weakReference = c2305131F4q.LIZ;
                if (weakReference != null) {
                    weakReference.get();
                }
                str2 = c2305131F4q.LJ;
            } else {
                str2 = null;
            }
            if (Intrinsics.areEqual(str2, strLIZ)) {
                z = true;
            } else {
                ArrayList<C2305131F4q> arrayList2 = this.LIZ;
                C2305131F4q c2305131F4qRemove = arrayList2.remove(CollectionsKt__CollectionsKt.getLastIndex(arrayList2));
                Intrinsics.checkNotNullExpressionValue(c2305131F4qRemove, "removeAt(...)");
                arrayList.add(c2305131F4qRemove);
            }
        }
    }
}
