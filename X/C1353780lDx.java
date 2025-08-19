package X;

import Y.AObjectS166S0100000_29;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.Pair;
import org.json.JSONObject;

/* renamed from: X.0lDx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1353780lDx {
    public C1673740tY1 LIZ;
    public C1572910qvO LIZIZ;
    public final AObjectS166S0100000_29 LIZJ = new AObjectS166S0100000_29(this, 285);
    public final AObjectS166S0100000_29 LIZLLL = new AObjectS166S0100000_29(this, 286);

    public final void LIZ(boolean z) {
        QArchLiveData<Pair<String, Object>> qArchLiveData;
        C1572910qvO c1572910qvO = this.LIZIZ;
        if (c1572910qvO != null && (qArchLiveData = c1572910qvO.h) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("transition", z);
            qArchLiveData.setValue(new Pair<>("lynxCardViewStartAnimation", jSONObject));
        }
    }
}
