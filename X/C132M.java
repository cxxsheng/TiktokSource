package X;

import com.ss.android.ugc.aweme.ml.impl.hot_time.SmartPowerDowngradeConfig;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.132M, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C132M extends SmartService implements InterfaceC19936012sd {
    public static final /* synthetic */ int s = 0;
    public boolean e;
    public SmartPowerDowngradeConfig f;
    public SmartService g;
    public int h;
    public long i;
    public int j;
    public boolean k;
    public List<Integer> l;

    /* renamed from: m, reason: collision with root package name */
    public List<Integer> f4041m;
    public int n;
    public float o;
    public boolean p;
    public boolean q;
    public float r;

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        SmartService smartService = this.g;
        if (smartService != null) {
            return smartService.LJII();
        }
        return null;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final boolean enable() {
        SmartService smartService = this.g;
        if (smartService != null) {
            return smartService.enable();
        }
        return false;
    }

    public C132M() {
        super("smart_power_downgrade_service");
        this.j = -1;
        this.l = CollectionsKt__CollectionsKt.emptyList();
        this.f4041m = CollectionsKt__CollectionsKt.emptyList();
        this.n = 30;
        this.o = -1.0f;
        this.r = 0.5f;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LIZIZ(InterfaceC19956812vz interfaceC19956812vz) {
        super.LIZIZ(interfaceC19956812vz);
        SmartOutputData smartOutputData = new SmartOutputData(0);
        smartOutputData.LIZJ = Float.valueOf(this.o);
        LJIIIIZZ(smartOutputData);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ac  */
    @Override // X.InterfaceC19936012sd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onSmartCommonEvent(java.lang.String r15, X.C19948512ue r16) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C132M.onSmartCommonEvent(java.lang.String, X.12ue):void");
    }
}
