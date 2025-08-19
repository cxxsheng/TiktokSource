package X;

import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zgO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1909570zgO {
    public final BaseDitoView<?> LIZ;
    public final BaseDitoModel<?> LIZIZ;
    public final Map<String, Object> LIZJ;

    public C1909570zgO(BaseDitoView<?> ditoView, BaseDitoModel<?> baseDitoModel, Map<String, ? extends Object> dataMap) {
        Intrinsics.checkNotNullParameter(ditoView, "ditoView");
        Intrinsics.checkNotNullParameter(dataMap, "dataMap");
        this.LIZ = ditoView;
        this.LIZIZ = baseDitoModel;
        this.LIZJ = dataMap;
    }
}
