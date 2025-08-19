package X;

import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Neb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C603260Neb {
    public final C603250Nea LIZ;

    public C603260Neb(C603250Nea viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = viewModel;
    }

    public final void LIZIZ(C603390Neo tab) throws JSONException {
        Intrinsics.checkNotNullParameter(tab, "tab");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("tab_id", tab.LJIILIIL());
        jSONObject.put("tab_item", tab.LJIJI);
        LIZ("ecTabKit.tabItemDidShow", jSONObject);
    }

    public final void LIZ(String str, JSONObject jSONObject) {
        Iterator<IECLiveHybridComponent> it = this.LIZ.p.iterator();
        while (it.hasNext()) {
            it.next().sendJsEvent(str, jSONObject);
        }
        Iterator<ECLynxCard> it2 = this.LIZ.o.iterator();
        while (it2.hasNext()) {
            it2.next().sendEventByJSON(str, jSONObject);
        }
    }
}
