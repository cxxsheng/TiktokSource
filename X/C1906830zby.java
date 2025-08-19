package X;

import android.graphics.Rect;
import com.bytedance.ies.ugc.aweme.fmp.core.diff.DiffResult;
import com.bytedance.ies.ugc.aweme.fmp.core.diff.DiffType;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zby, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1906830zby {
    public final Map<String, Pair<Rect, C1906820zbx>> LIZ = new LinkedHashMap();
    public int LIZIZ = -1;

    public final DiffResult LIZ(C1906830zby another, int i, int i2, long j) {
        Map mutableMap;
        Map mutableMap2;
        Intrinsics.checkNotNullParameter(another, "another");
        if ((another instanceof C1906830zby) && another != null) {
            if (another.LIZIZ > this.LIZIZ) {
                mutableMap = MapsKt__MapsKt.toMutableMap(this.LIZ);
            } else {
                mutableMap = MapsKt__MapsKt.toMutableMap(another.LIZ);
            }
            if (another.LIZIZ > this.LIZIZ) {
                mutableMap2 = MapsKt__MapsKt.toMutableMap(another.LIZ);
            } else {
                mutableMap2 = MapsKt__MapsKt.toMutableMap(this.LIZ);
            }
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : mutableMap2.entrySet()) {
                String str = (String) entry.getKey();
                Pair pair = (Pair) entry.getValue();
                Pair pair2 = (Pair) mutableMap.remove(str);
                if (pair2 == null) {
                    arrayList.add(new C1906810zbw(str, DiffType.ADD, null, (Rect) pair.getFirst(), (C1906820zbx) pair.getSecond()));
                } else {
                    Rect rect = (Rect) pair2.getFirst();
                    Rect rect2 = (Rect) pair.getFirst();
                    if (rect.left != rect2.left || rect.right != rect2.right || rect.bottom != rect2.bottom || rect.top != rect2.top) {
                        Rect rect3 = (Rect) pair2.getFirst();
                        Rect rect4 = (Rect) pair.getFirst();
                        if (rect3.width() == rect4.width() && rect3.height() == rect4.height()) {
                            arrayList.add(new C1906810zbw(str, DiffType.LOCATION_CHANGE, (Rect) pair2.getFirst(), (Rect) pair.getFirst(), (C1906820zbx) pair.getSecond()));
                        } else {
                            Rect rect5 = (Rect) pair2.getFirst();
                            Rect rect6 = (Rect) pair.getFirst();
                            if (rect5.left == rect6.left && rect5.top == rect6.top) {
                                arrayList.add(new C1906810zbw(str, DiffType.SIZE_CHANGE, (Rect) pair2.getFirst(), (Rect) pair.getFirst(), (C1906820zbx) pair.getSecond()));
                            } else {
                                arrayList.add(new C1906810zbw(str, DiffType.LOCATION_SIZE_CHANGE, (Rect) pair2.getFirst(), (Rect) pair.getFirst(), (C1906820zbx) pair.getSecond()));
                            }
                        }
                    }
                }
            }
            for (Map.Entry entry2 : mutableMap.entrySet()) {
                arrayList.add(new C1906810zbw((String) entry2.getKey(), DiffType.REMOVE, (Rect) ((Pair) entry2.getValue()).getFirst(), null, (C1906820zbx) ((Pair) entry2.getValue()).getSecond()));
            }
            return new DiffResult(i, i2, arrayList, j);
        }
        return new DiffResult(i, i2, CollectionsKt__CollectionsKt.emptyList(), j);
    }
}
