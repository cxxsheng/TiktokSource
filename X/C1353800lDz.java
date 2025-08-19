package X;

import Y.AObjectS166S0100000_29;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.Pair;
import org.json.JSONObject;

/* renamed from: X.0lDz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1353800lDz {
    public C1572910qvO LIZ;
    public C1673740tY1 LIZIZ;
    public final AObjectS166S0100000_29 LIZJ = new AObjectS166S0100000_29(this, 283);
    public final AObjectS166S0100000_29 LIZLLL = new AObjectS166S0100000_29(this, 284);
    public final C1572970qvU LJ = C1572970qvU.a;
    public C1567820qnB LJFF;

    public final void LIZ(boolean z) {
        QArchLiveData<Pair<String, Object>> qArchLiveData;
        SplashAdLogger.SHOW.i("EcGoodsCardsPresenter", "showEcGoodsCards");
        C1572910qvO c1572910qvO = this.LIZ;
        if (c1572910qvO != null && (qArchLiveData = c1572910qvO.h) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("transition", z);
            qArchLiveData.setValue(new Pair<>("lynxCardViewStartAnimation", jSONObject));
        }
    }
}
