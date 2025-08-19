package X;

import android.net.Uri;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wfc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C833210Wfc implements TimonSystem {
    public final boolean LIZ;
    public final List<Integer> LIZIZ;

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final String name() {
        return "ReadCalendar";
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean postInvoke(TimonEntity timonEntity) {
        return true;
    }

    public C833210Wfc(int i) {
        List<Integer> listListOf = CollectionsKt__CollectionsJVMKt.listOf(240004);
        this.LIZ = true;
        this.LIZIZ = listListOf;
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean preInvoke(TimonEntity timonEntity) {
        int iLIZ;
        Object objFirstOrNull;
        Object[] objArr;
        Object objFirstOrNull2;
        if (!this.LIZ) {
            return true;
        }
        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C1246130iQK.class);
        if (c0itfLIZLLL != null) {
            C1246130iQK c1246130iQK = (C1246130iQK) c0itfLIZLLL;
            C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C833280Wfj.class);
            Object objFirstOrNull3 = null;
            if (!(c0itfLIZIZ instanceof C833280Wfj)) {
                c0itfLIZIZ = null;
            }
            C833280Wfj c833280Wfj = (C833280Wfj) c0itfLIZIZ;
            if (c833280Wfj != null) {
                iLIZ = c833280Wfj.a;
            } else {
                iLIZ = c1246130iQK.LIZ();
            }
            int i = 0;
            if (iLIZ != 102600 && iLIZ != 102601) {
                if (iLIZ != 102607 && iLIZ != 102608) {
                    if (!this.LIZIZ.contains(Integer.valueOf(iLIZ)) || (objArr = c1246130iQK.f) == null || (objFirstOrNull2 = ArraysKt___ArraysKt.firstOrNull(objArr)) == null || !(objFirstOrNull2 instanceof Uri) || !Intrinsics.areEqual("com.android.calendar", ((Uri) objFirstOrNull2).getAuthority())) {
                        return true;
                    }
                    timonEntity.LIZ(C1245210iOq.class, new C1245210iOq(null, true, true));
                    timonEntity.LIZ(C833220Wfd.class, new C833220Wfd("ReadCalendar"));
                    return false;
                }
                Object[] objArr2 = c1246130iQK.f;
                if (objArr2 != null) {
                    objFirstOrNull3 = ArraysKt___ArraysKt.firstOrNull(objArr2);
                }
                if (!(objFirstOrNull3 instanceof String) || objFirstOrNull3 == null || !Intrinsics.areEqual(objFirstOrNull3, "android.permission.READ_CALENDAR")) {
                    return true;
                }
                timonEntity.LIZ(C1245210iOq.class, new C1245210iOq(0, true, true));
                timonEntity.LIZ(C833220Wfd.class, new C833220Wfd("ReadCalendar"));
                return false;
            }
            Object[] objArr3 = c1246130iQK.f;
            if (objArr3 != null) {
                objFirstOrNull = ArraysKt___ArraysKt.firstOrNull(objArr3);
            } else {
                objFirstOrNull = null;
            }
            if (objFirstOrNull instanceof String[]) {
                objFirstOrNull3 = objFirstOrNull;
            }
            String[] strArr = (String[]) objFirstOrNull3;
            if (strArr != null) {
                int length = strArr.length;
                int i2 = 0;
                while (i < length) {
                    int i3 = i2 + 1;
                    if (Intrinsics.areEqual(strArr[i], "android.permission.READ_CALENDAR")) {
                        strArr[i2] = "";
                        timonEntity.LIZ(C833220Wfd.class, new C833220Wfd("ReadCalendar"));
                    }
                    i++;
                    i2 = i3;
                }
            }
            return true;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiCallInfo");
    }
}
