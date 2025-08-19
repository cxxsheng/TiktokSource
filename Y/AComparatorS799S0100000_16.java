package Y;

import X.C676990QaE;
import X.C687430Qr4;
import com.bytedance.ilasdk.jni.Asset;
import com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.SortKey;
import com.ss.android.ugc.gamora.recorder.bottom.BottomTabManager;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class AComparatorS799S0100000_16 implements Comparator {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ int compare$0(AComparatorS799S0100000_16 aComparatorS799S0100000_16, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS799S0100000_16.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$1(AComparatorS799S0100000_16 aComparatorS799S0100000_16, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS799S0100000_16.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$2(AComparatorS799S0100000_16 aComparatorS799S0100000_16, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS799S0100000_16.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$4(AComparatorS799S0100000_16 aComparatorS799S0100000_16, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS799S0100000_16.l0).invoke(obj, obj2)).intValue();
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return compare$0(this, obj, obj2);
            case 1:
                return compare$1(this, obj, obj2);
            case 2:
                return compare$2(this, obj, obj2);
            case 3:
                return compare$3(this, obj, obj2);
            case 4:
                return compare$4(this, obj, obj2);
            case 5:
                return compare$5(this, obj, obj2);
            default:
                return 0;
        }
    }

    public AComparatorS799S0100000_16(Function2 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public AComparatorS799S0100000_16(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final int compare$3(AComparatorS799S0100000_16 aComparatorS799S0100000_16, Object obj, Object obj2) {
        Object[] objArr = (Object[]) ((BottomTabManager) aComparatorS799S0100000_16.l0).j.getValue();
        Intrinsics.checkNotNullExpressionValue(objArr, "access$getNeedComplexShowTabList(...)");
        int iIndexOf = ArraysKt___ArraysKt.indexOf((String[]) objArr, ((C687430Qr4) obj).LIZ.LIZIZ);
        Object[] objArr2 = (Object[]) ((BottomTabManager) aComparatorS799S0100000_16.l0).j.getValue();
        Intrinsics.checkNotNullExpressionValue(objArr2, "access$getNeedComplexShowTabList(...)");
        if (iIndexOf > ArraysKt___ArraysKt.indexOf((String[]) objArr2, ((C687430Qr4) obj2).LIZ.LIZIZ)) {
            return 1;
        }
        return -1;
    }

    public static final int compare$5(AComparatorS799S0100000_16 aComparatorS799S0100000_16, Object obj, Object obj2) {
        long create_time_ms_;
        long create_time_ms_2;
        Asset asset = (Asset) obj;
        List list = (List) aComparatorS799S0100000_16.l0;
        if ((list instanceof Collection) && list.isEmpty()) {
            create_time_ms_ = -asset.getCreate_time_ms_();
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((C676990QaE) it.next()).LJII.get(SortKey.AssetCreateTime), Boolean.TRUE)) {
                    create_time_ms_ = asset.getCreate_time_ms_();
                    break;
                }
            }
            create_time_ms_ = -asset.getCreate_time_ms_();
        }
        Long lValueOf = Long.valueOf(create_time_ms_);
        Asset asset2 = (Asset) obj2;
        List list2 = (List) aComparatorS799S0100000_16.l0;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            create_time_ms_2 = -asset2.getCreate_time_ms_();
        } else {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                if (Intrinsics.areEqual(((C676990QaE) it2.next()).LJII.get(SortKey.AssetCreateTime), Boolean.TRUE)) {
                    create_time_ms_2 = asset2.getCreate_time_ms_();
                    break;
                }
            }
            create_time_ms_2 = -asset2.getCreate_time_ms_();
        }
        return ComparisonsKt__ComparisonsKt.compareValues(lValueOf, Long.valueOf(create_time_ms_2));
    }
}
