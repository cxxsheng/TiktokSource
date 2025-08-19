package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.03PT, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03PT extends C03P2 {
    public final String c;

    @Override // X.InterfaceC886503Rs
    public final String LJII() {
        return this.c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C03PT(C03QH selector) {
        super(selector);
        Intrinsics.checkNotNullParameter(selector, "selector");
        this.c = "is_current_feed";
    }

    @Override // X.C03P2
    public final void LJIIIZ(Aweme aweme, Object value, String tab) throws JSONException {
        Integer num;
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(value, "value");
        super.LJIIIZ(aweme, value, tab);
        if (Intrinsics.areEqual(value, (Object) 1)) {
            C03PX c03px = C03PX.LIZ;
            if (Intrinsics.areEqual(tab, "homepage_hot")) {
                C03PX.LIZLLL = null;
                for (Map.Entry entry : ((LinkedHashMap) C03PX.LJ).entrySet()) {
                    String str = C03PZ.LIZIZ.get(entry.getKey());
                    if (str == null) {
                        str = (String) entry.getKey();
                    }
                    C03PY c03py = (C03PY) entry.getValue();
                    String last = c03py.LIZJ.getLast();
                    int iMax = 0;
                    if (last != null && (num = c03py.LIZIZ.get(last)) != null) {
                        iMax = Math.max(0, c03py.LIZ - num.intValue());
                    }
                    JSONObject jSONObject = C03PX.LIZJ;
                    if (jSONObject.optInt(str, -1) != iMax) {
                        if (iMax == 0) {
                            jSONObject.remove(str);
                            C03PX.LIZIZ.erase(str);
                        } else {
                            jSONObject.put(str, iMax);
                            C03PX.LIZIZ.storeInt(str, iMax);
                        }
                    }
                }
            }
        }
    }
}
