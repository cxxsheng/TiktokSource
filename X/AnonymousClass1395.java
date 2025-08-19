package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ml.ab.SmartHHRConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;

/* renamed from: X.1395, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1395 extends SmartService {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f4083t = 0;
    public boolean e;
    public SmartHHRConfig f;
    public SmartService g;
    public int h;
    public long i;
    public final int j;
    public final int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f4084m;
    public boolean n;
    public int o;
    public int p;
    public float[] q;
    public long r;
    public SmartOutputData s;

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        return this.s;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final boolean enable() {
        SmartService smartService = this.g;
        if (smartService != null) {
            return smartService.enable();
        }
        return false;
    }

    public AnonymousClass1395() {
        super("smart_hhr_service");
        this.j = 900;
        this.k = 54;
        this.l = 50;
        this.f4084m = 3;
        this.n = true;
        this.q = new float[0];
    }

    public final void LJIILJJIL(float[] fArr) {
        final long jUptimeMillis = SystemClock.uptimeMillis();
        SmartInputData smartInputData = new SmartInputData(0, 1, null);
        smartInputData.LIZLLL().put("hhr-inputs", fArr);
        SmartService smartService = this.g;
        if (smartService != null) {
            smartService.runAsync(smartInputData, new SmartService.Callback() { // from class: X.134H
                @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                public final void onSmartResult(SmartOutputData smartOutputData) {
                    int errorCode;
                    boolean zSuccess;
                    String label;
                    long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                    if (smartOutputData != null) {
                        errorCode = smartOutputData.getErrorCode();
                        zSuccess = smartOutputData.success();
                    } else {
                        errorCode = -4;
                        zSuccess = false;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("success:");
                    sb.append(zSuccess);
                    sb.append(", errorCode:");
                    sb.append(errorCode);
                    sb.append(", duration:");
                    sb.append(jUptimeMillis2);
                    sb.append(", label:");
                    Integer numValueOf = null;
                    if (smartOutputData != null) {
                        label = smartOutputData.getLabel();
                    } else {
                        label = null;
                    }
                    sb.append(label);
                    sb.append(", value:");
                    if (smartOutputData != null) {
                        numValueOf = Integer.valueOf(smartOutputData.getErrorCode());
                    }
                    sb.append(numValueOf);
                    StringBuilderCache.release(sb);
                    AnonymousClass1395 anonymousClass1395 = this;
                    anonymousClass1395.s = smartOutputData;
                    anonymousClass1395.LJIIIIZZ(smartOutputData);
                }
            });
        }
    }
}
