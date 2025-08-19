package X;

import Y.AObjectS162S0100000_24;
import android.view.View;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0lE0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1353810lE0 {
    public final View LIZ;
    public C1572910qvO LIZIZ;
    public C1673740tY1 LIZJ;
    public final AObjectS162S0100000_24 LIZLLL;
    public final AObjectS162S0100000_24 LJ;

    public C1353810lE0(View rifleContainer) {
        Intrinsics.checkNotNullParameter(rifleContainer, "rifleContainer");
        this.LIZ = rifleContainer;
        this.LIZLLL = new AObjectS162S0100000_24(this, 12);
        this.LJ = new AObjectS162S0100000_24(this, 13);
    }

    public final void LIZ(boolean z) {
        QArchLiveData<Pair<String, Object>> qArchLiveData;
        SplashAdLogger.SHOW.i("EcGoodsCardsPresenter", "showEcGoodsCards");
        C1572910qvO c1572910qvO = this.LIZIZ;
        if (c1572910qvO != null && (qArchLiveData = c1572910qvO.h) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("transition", z);
            qArchLiveData.setValue(new Pair<>("lynxCardViewStartAnimation", jSONObject));
        }
    }
}
