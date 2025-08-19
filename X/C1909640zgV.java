package X;

import com.bytedance.ies.ugc.aweme.dito.core.manager.DitoUpdateData;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPage;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zgV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1909640zgV {
    public final DitoPage LIZ;
    public final boolean LIZIZ;
    public final List<DitoUpdateData> LIZJ;
    public List<BaseDitoModel<?>> LIZLLL;

    public C1909640zgV() {
        throw null;
    }

    public C1909640zgV(DitoPage ditoPage, boolean z, List updateDataList) {
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNullParameter(ditoPage, "ditoPage");
        Intrinsics.checkNotNullParameter(updateDataList, "updateDataList");
        this.LIZ = ditoPage;
        this.LIZIZ = z;
        this.LIZJ = updateDataList;
        this.LIZLLL = arrayList;
    }
}
