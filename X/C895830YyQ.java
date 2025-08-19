package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0YyQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C895830YyQ extends C0YEH {
    public final List<Aweme> LJ;
    public final C895820YyP LJFF;
    public final C895860YyT LJI;

    @Override // X.C0YEH
    public final void LIZ() {
        String strOptString;
        HashMap map = new HashMap();
        JSONObject jSONObject = this.LIZ;
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString2 = this.LIZ.optString(next);
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                map.put(next, strOptString2);
            }
        }
        C895820YyP c895820YyP = this.LJFF;
        C895910YyY c895910YyY = new C895910YyY();
        c895910YyY.LIZ = 4;
        JSONObject jSONObject2 = this.LIZ;
        if (jSONObject2 == null || (strOptString = jSONObject2.optString("keyword")) == null) {
            strOptString = "";
        }
        c895910YyY.LIZIZ = strOptString;
        if (!map.isEmpty()) {
            c895910YyY.LIZJ = map;
        }
        c895820YyP.getClass();
        Map<String, String> map2 = c895910YyY.LIZJ;
        if (map2 != null && !map2.isEmpty()) {
            c895820YyP.sendRequest(Integer.valueOf(c895910YyY.LIZ), c895910YyY.LIZIZ, c895910YyY.LIZJ);
        } else {
            c895820YyP.sendRequest(Integer.valueOf(c895910YyY.LIZ), c895910YyY.LIZIZ);
        }
        this.LJFF.addNotifyListener(this.LJI);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.0YyT] */
    public C895830YyQ(List<? extends Aweme> list, JSONObject jSONObject) {
        super(jSONObject);
        this.LJ = list;
        C895820YyP c895820YyP = new C895820YyP(list);
        this.LJFF = c895820YyP;
        this.LJI = new InterfaceC410620Fwf() { // from class: X.0YyT
            @Override // X.InterfaceC410620Fwf
            public final void onSuccess() {
                LIZ();
            }

            public final void LIZ() {
                C895830YyQ c895830YyQ = this.a;
                c895830YyQ.LJFF.clearNotifyListener(c895830YyQ.LJI);
                C895830YyQ c895830YyQ2 = this.a;
                c895830YyQ2.LIZJ = c895830YyQ2.LJFF.isHasMore();
                this.a.LIZIZ(this.a.LJFF.getAwemeList());
            }

            @Override // X.InterfaceC410620Fwf
            public final void onFailed(Exception exc) {
                LIZ();
            }
        };
        LIZIZ(c895820YyP.getAwemeList());
        this.LIZJ = true;
        c895820YyP.LJJLIIJ("live_loadmore");
        c895820YyP.j = "live_loadmore";
    }
}
