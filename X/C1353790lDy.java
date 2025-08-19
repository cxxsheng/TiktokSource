package X;

import Y.AObjectS166S0100000_29;
import android.view.View;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0lDy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1353790lDy {
    public final View LIZ;
    public C1673740tY1 LIZIZ;
    public C1572910qvO LIZJ;
    public final AObjectS166S0100000_29 LIZLLL;
    public final AObjectS166S0100000_29 LJ;

    public C1353790lDy(View rifleContainer) {
        Intrinsics.checkNotNullParameter(rifleContainer, "rifleContainer");
        this.LIZ = rifleContainer;
        this.LIZLLL = new AObjectS166S0100000_29(this, 35);
        this.LJ = new AObjectS166S0100000_29(this, 36);
    }

    public final void LIZ(boolean z) {
        QArchLiveData<Pair<String, Object>> qArchLiveData;
        C1572910qvO c1572910qvO = this.LIZJ;
        if (c1572910qvO != null && (qArchLiveData = c1572910qvO.h) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("transition", z);
            qArchLiveData.setValue(new Pair<>("lynxCardViewStartAnimation", jSONObject));
        }
    }
}
