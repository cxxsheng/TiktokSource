package X;

import com.bytedance.android.ec.hybrid.card.util.AsyncKt;
import com.bytedance.android.ec.hybrid.card.util.ECLynxCardPerfSession;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.lynx.service.model.LynxServiceError;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;

/* renamed from: X.0NBZ, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NBZ extends C593950NBe {
    public final C593910NBa LIZ;
    public final String LIZIZ;
    public final C593900NAz LIZJ;
    public final ECLynxCardPerfSession LIZLLL;

    @Override // X.C593950NBe, com.bytedance.lynx.service.model.ILynxViewClient
    public final void onDestroy() {
        C593910NBa c593910NBa = this.LIZ;
        if (c593910NBa != null) {
            c593910NBa.onDestroy();
        }
    }

    @Override // X.C593950NBe, com.bytedance.lynx.service.model.ILynxViewClient
    public final void onFirstLoadPerfReady() {
        Lazy lazy = ECMallLogUtil.LIZ;
        C591980N3p c591980N3p = C591980N3p.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on first load perf ready schema ");
        sb.append(this.LIZIZ);
        ECMallLogUtil.LIZLLL(c591980N3p, StringBuilderCache.release(sb));
    }

    @Override // X.C593950NBe, com.bytedance.lynx.service.model.ILynxViewClient
    public final void onFirstScreen() {
        C593910NBa c593910NBa = this.LIZ;
        if (c593910NBa != null) {
            c593910NBa.onFirstScreen();
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C591980N3p c591980N3p = C591980N3p.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on first screen schema ");
        sb.append(this.LIZIZ);
        ECMallLogUtil.LIZLLL(c591980N3p, StringBuilderCache.release(sb));
    }

    @Override // X.C593950NBe, com.bytedance.lynx.service.model.ILynxViewClient
    public final void onLoadSuccess() {
        C593910NBa c593910NBa = this.LIZ;
        if (c593910NBa != null) {
            c593910NBa.onLoadSuccess();
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C591980N3p c591980N3p = C591980N3p.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynx load success, schema: ");
        sb.append(this.LIZIZ);
        ECMallLogUtil.LIZLLL(c591980N3p, StringBuilderCache.release(sb));
    }

    @Override // X.C593950NBe, com.bytedance.lynx.service.model.ILynxViewClient
    public final void onRuntimeReady() {
        C593910NBa c593910NBa = this.LIZ;
        if (c593910NBa != null) {
            c593910NBa.onRuntimeReady();
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C591980N3p c591980N3p = C591980N3p.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on run time ready schema ");
        sb.append(this.LIZIZ);
        ECMallLogUtil.LIZLLL(c591980N3p, StringBuilderCache.release(sb));
    }

    @Override // X.C593950NBe, com.bytedance.lynx.service.model.ILynxViewClient
    public final void onReceivedError(LynxServiceError lynxServiceError) {
        Integer numValueOf;
        Lazy lazy = ECMallLogUtil.LIZ;
        C591980N3p c591980N3p = C591980N3p.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynx received error, schema: ");
        sb.append(this.LIZIZ);
        sb.append(" code: ");
        String errorMessage = null;
        if (lynxServiceError != null) {
            numValueOf = Integer.valueOf(lynxServiceError.getErrorCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", message: ");
        if (lynxServiceError != null) {
            errorMessage = lynxServiceError.getErrorMessage();
        }
        sb.append(errorMessage);
        ECMallLogUtil.LIZIZ(c591980N3p, StringBuilderCache.release(sb));
        C593910NBa c593910NBa = this.LIZ;
        if (c593910NBa != null) {
            c593910NBa.onReceivedError(lynxServiceError);
        }
    }

    @Override // X.C593950NBe, com.bytedance.lynx.service.model.ILynxViewClient
    public final void onTimingSetup(Map<String, ? extends Object> map) {
        if (map != null) {
            C590410Myy c590410Myy = C590410Myy.LIZ;
            C593900NAz c593900NAz = this.LIZJ;
            String str = this.LIZIZ;
            c590410Myy.getClass();
            if (c593900NAz != null) {
                AsyncKt.safeAsync(new C0NB0(c593900NAz, str, System.currentTimeMillis()));
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(map);
            C593900NAz c593900NAz2 = this.LIZJ;
            if (c593900NAz2 != null) {
                linkedHashMap.put("ec_session", c593900NAz2);
            }
            ECLynxCardPerfSession eCLynxCardPerfSession = this.LIZLLL;
            if (eCLynxCardPerfSession != null) {
                eCLynxCardPerfSession.LIZIZ(linkedHashMap);
            }
            C593910NBa c593910NBa = this.LIZ;
            if (c593910NBa != null) {
                c593910NBa.onTimingSetup(linkedHashMap);
            }
            C593910NBa c593910NBa2 = this.LIZ;
            if (c593910NBa2 != null) {
                c593910NBa2.onTimingSetupPref(this.LIZLLL);
            }
            ECLynxCardPerfSession eCLynxCardPerfSession2 = this.LIZLLL;
            if (eCLynxCardPerfSession2 != null) {
                AsyncKt.safeAsync(new C0NBU(eCLynxCardPerfSession2, "ec_perf_duration_lynx_card_setup"));
            }
        }
    }

    @Override // X.C593950NBe, com.bytedance.lynx.service.model.ILynxViewClient
    public final void onTimingUpdate(Map<String, ? extends Object> map, Map<String, Long> map2, String str) {
        ECLynxCardPerfSession eCLynxCardPerfSession = this.LIZLLL;
        if (eCLynxCardPerfSession != null) {
            eCLynxCardPerfSession.LIZJ(str, map, map2);
        }
        C593910NBa c593910NBa = this.LIZ;
        if (c593910NBa != null) {
            c593910NBa.onTimingUpdatePref(this.LIZLLL);
        }
        C590410Myy c590410Myy = C590410Myy.LIZ;
        ECLynxCardPerfSession eCLynxCardPerfSession2 = this.LIZLLL;
        c590410Myy.getClass();
        if (eCLynxCardPerfSession2 != null) {
            AsyncKt.safeAsync(new C0NBU(eCLynxCardPerfSession2, "ec_perf_duration_lynx_card_update"));
        }
    }

    public C0NBZ(C593910NBa c593910NBa, String str, C593900NAz c593900NAz, ECLynxCardPerfSession eCLynxCardPerfSession) {
        this.LIZ = c593910NBa;
        this.LIZIZ = str;
        this.LIZJ = c593900NAz;
        this.LIZLLL = eCLynxCardPerfSession;
    }
}
