package X;

import X.C0D14;
import android.content.Context;
import com.bytedance.android.ec.model.entranceinfo.EntranceInfoScene;
import com.bytedance.android.shopping.model.abscontainer.PerformancePointType;
import com.bytedance.android.shopping.model.abscontainer.PrePerformancePointType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dga, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public abstract class AbstractC349690Dga<T extends C0D14> implements C0D12<T> {
    public final Map<String, Long> LIZ = new LinkedHashMap();
    public T LIZIZ;

    public abstract void LIZLLL(Context context);

    public abstract void LJFF(EntranceInfoScene entranceInfoScene, String str);

    public final T LJ() {
        T t2 = this.LIZIZ;
        if (t2 != null) {
            return t2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("schemaModel");
        return null;
    }

    public static void LJI(AbstractC349690Dga abstractC349690Dga, PerformancePointType type) {
        abstractC349690Dga.getClass();
        Intrinsics.checkNotNullParameter(type, "type");
        abstractC349690Dga.LIZ.put(type.getValue(), Long.valueOf(System.currentTimeMillis()));
    }

    @Override // X.C0D12
    public final void LIZ(Long l, String type) {
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(type, "type");
        for (PrePerformancePointType prePerformancePointType : PrePerformancePointType.values()) {
            if (Intrinsics.areEqual(prePerformancePointType.getValue(), type)) {
                Map<String, Long> map = this.LIZ;
                if (l != null) {
                    jCurrentTimeMillis = l.longValue();
                } else {
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                map.put(type, Long.valueOf(jCurrentTimeMillis));
                return;
            }
        }
    }

    @Override // X.C0D12
    public final void LIZIZ(Context context, String schema, EntranceInfoScene entranceInfoScene, Function1<? super T, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(entranceInfoScene, "entranceInfoScene");
        LJI(this, PerformancePointType.C_PAGE_START);
        LJI(this, PerformancePointType.PARSE_SCHEMA_START);
        LIZ(null, PrePerformancePointType.CREATE_SCHEMA_START.getValue());
        LJFF(entranceInfoScene, schema);
        function1.invoke(LJ());
        LIZ(null, PrePerformancePointType.CREATE_SCHEMA_END.getValue());
        LIZLLL(context);
    }
}
