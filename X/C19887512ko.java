package X;

import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.livesdk.livecommerce.model.FilterNullArrayList;
import com.bytedance.retrofit2.SsResponse;
import java.util.Map;

/* renamed from: X.12ko, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final /* synthetic */ class C19887512ko implements InterfaceC19884712kM {
    public final /* synthetic */ FilterNullArrayList LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ InterfaceC621870OKo LIZJ;
    public final /* synthetic */ Class LIZLLL;

    public /* synthetic */ C19887512ko(FilterNullArrayList filterNullArrayList, InterfaceC621870OKo interfaceC621870OKo, Class cls, String str) {
        this.LIZ = filterNullArrayList;
        this.LIZIZ = str;
        this.LIZJ = interfaceC621870OKo;
        this.LIZLLL = cls;
    }

    @Override // X.InterfaceC19884712kM
    public final C21386718g2 execute() {
        FilterNullArrayList filterNullArrayList = this.LIZ;
        String str = this.LIZIZ;
        InterfaceC621870OKo interfaceC621870OKo = this.LIZJ;
        Class cls = this.LIZLLL;
        Map<String, String> mapLIZ = C19884412kJ.LIZ(filterNullArrayList);
        SsResponse<String> ssResponseLJI = C0OY9.LJI(str, filterNullArrayList);
        if (interfaceC621870OKo != null) {
            interfaceC621870OKo.LIZ(ssResponseLJI);
        }
        return C0OY9.LIZJ((ECApiData) C0OY9.LJII(ssResponseLJI, cls), mapLIZ, ssResponseLJI);
    }
}
