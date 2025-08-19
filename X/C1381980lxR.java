package X;

import com.bytedance.creativex.litecam.effect.composer.LiteCamComposerInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.VERecorder;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS154S1100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0lxR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1381980lxR implements InterfaceC1374590llW {
    public final VERecorder LIZ;
    public final ConcurrentHashMap<Integer, CopyOnWriteArrayList<LiteCamComposerInfo>> LIZIZ;

    @Override // X.InterfaceC1374590llW
    public final void LIZ() {
        this.LIZ.LJIIIZ(1);
    }

    public C1381980lxR(VERecorder veRecorder) {
        Intrinsics.checkNotNullParameter(veRecorder, "veRecorder");
        this.LIZ = veRecorder;
        this.LIZIZ = new ConcurrentHashMap<>(8);
    }

    public static String LIZIZ(String str) {
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
        if (listSplit$default.size() < 2) {
            return str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append((String) listSplit$default.get(0));
        sb.append(':');
        sb.append((String) listSplit$default.get(1));
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1374590llW
    public final void removeNodes(List<LiteCamComposerInfo> nodes) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        if (nodes.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (LiteCamComposerInfo liteCamComposerInfo : nodes) {
            arrayList.add(liteCamComposerInfo.a);
            String str = liteCamComposerInfo.a;
            Set<Integer> setKeySet = this.LIZIZ.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                CopyOnWriteArrayList<LiteCamComposerInfo> copyOnWriteArrayList = this.LIZIZ.get(it.next());
                if (copyOnWriteArrayList != null) {
                    CollectionsKt__MutableCollectionsKt.removeAll((List) copyOnWriteArrayList, (Function1) new ALambdaS154S1100000_29(this, str, 1));
                }
            }
        }
        VERecorder vERecorder = this.LIZ;
        vERecorder.LIZIZ.removeComposerNodes((String[]) arrayList.toArray(new String[0]), arrayList.size());
    }

    @Override // X.InterfaceC1374590llW
    public final void LJJJI(List nodes) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        CopyOnWriteArrayList<LiteCamComposerInfo> copyOnWriteArrayList = this.LIZIZ.get(10000);
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.clear();
        } else {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.LIZIZ.put(10000, copyOnWriteArrayList);
        }
        copyOnWriteArrayList.addAll(nodes);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Collection<CopyOnWriteArrayList<LiteCamComposerInfo>> collectionValues = this.LIZIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            CopyOnWriteArrayList copyOnWriteArrayList2 = (CopyOnWriteArrayList) it.next();
            Intrinsics.checkNotNull(copyOnWriteArrayList2);
            Iterator it2 = copyOnWriteArrayList2.iterator();
            while (it2.hasNext()) {
                LiteCamComposerInfo liteCamComposerInfo = (LiteCamComposerInfo) it2.next();
                arrayList.add(liteCamComposerInfo.a);
                arrayList2.add(liteCamComposerInfo.b);
            }
        }
        this.LIZ.LJIIJ((String[]) arrayList.toArray(new String[0]), arrayList.size(), (String[]) arrayList2.toArray(new String[0]));
    }

    @Override // X.InterfaceC1374590llW
    public final int LJJJIL(String[] nodePaths, String[] nodeKeys, float[] values) {
        Intrinsics.checkNotNullParameter(nodePaths, "nodePaths");
        Intrinsics.checkNotNullParameter(nodeKeys, "nodeKeys");
        Intrinsics.checkNotNullParameter(values, "values");
        VERecorder vERecorder = this.LIZ;
        vERecorder.getClass();
        if (nodePaths.length == nodeKeys.length && nodeKeys.length == values.length) {
            return vERecorder.LIZIZ.updateMultiComposerNodes(2, nodePaths, nodeKeys, values);
        }
        return -100;
    }

    @Override // X.InterfaceC1374590llW
    public final void replaceNodes(List<LiteCamComposerInfo> oldNodes, List<LiteCamComposerInfo> newNodes, int i) {
        Intrinsics.checkNotNullParameter(oldNodes, "oldNodes");
        Intrinsics.checkNotNullParameter(newNodes, "newNodes");
        CopyOnWriteArrayList<LiteCamComposerInfo> copyOnWriteArrayList = this.LIZIZ.get(Integer.valueOf(i));
        if (copyOnWriteArrayList == null) {
            CopyOnWriteArrayList<LiteCamComposerInfo> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
            copyOnWriteArrayList2.removeAll(oldNodes);
            copyOnWriteArrayList2.addAll(newNodes);
            this.LIZIZ.put(Integer.valueOf(i), copyOnWriteArrayList2);
        } else {
            copyOnWriteArrayList.removeAll(oldNodes);
            copyOnWriteArrayList.addAll(newNodes);
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(oldNodes, 10));
        Iterator<T> it = oldNodes.iterator();
        while (it.hasNext()) {
            arrayList.add(LIZIZ(((LiteCamComposerInfo) it.next()).a));
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(newNodes, 10));
        Iterator<T> it2 = newNodes.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((LiteCamComposerInfo) it2.next()).a);
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(newNodes, 10));
        Iterator<T> it3 = newNodes.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((LiteCamComposerInfo) it3.next()).b);
        }
        this.LIZ.LJIIIIZZ((String[]) arrayList.toArray(new String[0]), arrayList.size(), (String[]) arrayList2.toArray(new String[0]), arrayList2.size(), (String[]) arrayList3.toArray(new String[0]));
    }
}
