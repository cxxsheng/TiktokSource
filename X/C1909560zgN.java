package X;

import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zgN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1909560zgN {
    public final BaseDitoView<?> LIZ;
    public final BaseDitoModel<?> LIZIZ;
    public final Map<String, Object> LIZJ;

    public C1909560zgN(BaseDitoView<?> ditoView, BaseDitoModel<?> baseDitoModel, Map<String, ? extends Object> dataMap) {
        Intrinsics.checkNotNullParameter(ditoView, "ditoView");
        Intrinsics.checkNotNullParameter(dataMap, "dataMap");
        this.LIZ = ditoView;
        this.LIZIZ = baseDitoModel;
        this.LIZJ = dataMap;
    }
}
