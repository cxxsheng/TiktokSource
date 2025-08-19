package X;

import com.ss.android.ugc.aweme.discover.ui.search.ItemListChangeViewRefHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.flowfeed.utils.q;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Yto, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C892970Yto implements InterfaceC892990Ytq {
    public WeakReference<C1546420qEf> a;
    public InterfaceC872300Y3t b;

    public final void LIZ() {
        ItemListChangeViewRefHolder.LIZ.LIZJ(this);
    }

    @Override // X.InterfaceC892990Ytq
    public final void LIZIZ(Aweme aweme, String enterFrom) throws JSONException {
        InterfaceC892980Ytp interfaceC892980Ytp;
        String strLJIJJLI;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        String cityId = aweme.getCityId();
        String tabId = aweme.getTabId();
        String collectionId = aweme.getCollectionId();
        if (cityId != null && tabId != null && collectionId != null) {
            WeakReference<C1546420qEf> weakReference = this.a;
            if (weakReference != null) {
                Intrinsics.checkNotNull(weakReference);
                C1546420qEf c1546420qEf = weakReference.get();
                if (c1546420qEf != null && (interfaceC892980Ytp = (InterfaceC892980Ytp) c1546420qEf.LIZ(InterfaceC892980Ytp.class)) != null) {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("city_id", cityId);
                    jSONObject2.put("tab_id", tabId);
                    jSONObject2.put("collection_id", collectionId);
                    jSONObject.put("city_info", jSONObject2);
                    AbstractC1551070qMA abstractC1551070qMA = (AbstractC1551070qMA) c1546420qEf.LIZ(C1555040qSZ.class);
                    if (abstractC1551070qMA != null) {
                        strLJIJJLI = abstractC1551070qMA.LJIJJLI();
                    } else {
                        strLJIJJLI = null;
                    }
                    interfaceC892980Ytp.LIZ(jSONObject, strLJIJJLI);
                }
            }
        } else {
            InterfaceC872300Y3t interfaceC872300Y3t = this.b;
            if (interfaceC872300Y3t != null) {
                p pVarLIZJ = q.a.LIZ.LIZJ(p.LIZ(interfaceC872300Y3t.getIdentifier(), aweme.getAid()));
                if (pVarLIZJ != null) {
                    pVarLIZJ.LIZLLL = -1L;
                }
            }
        }
        ItemListChangeViewRefHolder.LIZ.LIZLLL(this);
    }
}
