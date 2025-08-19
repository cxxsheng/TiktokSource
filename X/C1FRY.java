package X;

import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.ss.android.ugc.aweme.live.alphaplayer.model.Rect;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FRY, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FRY {
    public final Map<String, DataSource.Layer> LIZ;
    public final HashSet<String> LIZIZ;
    public Rect LIZJ;
    public float LIZLLL;
    public float LJ;
    public C2354751Gzm LJFF;

    public C1FRY(List<DataSource.Layer> list, C2354751Gzm c2354751Gzm) {
        String str;
        this.LJFF = c2354751Gzm;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (DataSource.Layer layer : list) {
            String str2 = layer.name;
            Intrinsics.checkExpressionValueIsNotNull(str2, "it.name");
            linkedHashMap.put(str2, layer);
        }
        this.LIZ = linkedHashMap;
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            DataSource.MaskContainer maskContainer = ((DataSource.Layer) ((Map.Entry) it.next()).getValue()).maskContainer;
            if (maskContainer != null) {
                str = maskContainer.fallbackLayer;
            } else {
                str = null;
            }
            arrayList.add(str);
        }
        this.LIZIZ = CollectionsKt___CollectionsKt.toHashSet(CollectionsKt___CollectionsKt.filterNotNull(arrayList));
        this.LIZJ = Rect.Companion.getZero();
    }
}
