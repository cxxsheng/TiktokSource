package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.poi.model.PoiPureAwemeFeedModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16CY, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16CY extends C0Z3R<PoiPureAwemeFeedModel, C20225513yE> implements InterfaceC1351280l9v {
    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final int getPageType(int i) {
        return 10;
    }

    @Override // X.InterfaceC1351280l9v
    public final void bindPreLoadView(C0Z31 c0z31) {
        ((C0Z3F) this.mPresenter).LJJJJZI(c0z31);
    }

    @Override // X.InterfaceC1351280l9v
    public final void setPreLoad(boolean z) {
        ((C0Z3F) this.mPresenter).LJJLIIIJILLIZJL(true);
    }

    public C16CY(AbstractC1023460cdB<?, ?> abstractC1023460cdB) {
        this.mModel = abstractC1023460cdB instanceof PoiPureAwemeFeedModel ? abstractC1023460cdB : new PoiPureAwemeFeedModel();
        this.mPresenter = new C0Z3F<PoiPureAwemeFeedModel, Aweme>() { // from class: X.13yE
            @Override // X.C0Z3F
            public final List<Aweme> getAwemeList() {
                List<Aweme> items;
                AbstractC1023460cdB abstractC1023460cdB2 = (AbstractC1023460cdB) this.mModel;
                if (abstractC1023460cdB2 == null || (items = abstractC1023460cdB2.getItems()) == null) {
                    return new ArrayList();
                }
                return items;
            }

            @Override // X.C0Z3F
            public final List<Aweme> getItems() {
                List<Aweme> items;
                AbstractC1023460cdB abstractC1023460cdB2 = (AbstractC1023460cdB) this.mModel;
                if (abstractC1023460cdB2 == null || (items = abstractC1023460cdB2.getItems()) == null) {
                    return new ArrayList();
                }
                return items;
            }

            @Override // X.C0Z3F
            public final String LJJJLZIJ(Aweme aweme) {
                String aid;
                Aweme aweme2 = aweme;
                if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                    return "";
                }
                return aid;
            }
        };
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final void request(int i, FeedParam feedParam, int i2, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        C16CI c16ci = new C16CI();
        c16ci.LIZ = feedParam.getPoiId();
        c16ci.LIZIZ = feedParam.getAid();
        c16ci.LIZLLL = feedParam.getPoiFeedParam().getTopAwemeId();
        c16ci.LIZJ = feedParam.getSceneType();
        String str = C163N.LIZ;
        JSONObject shrinkJson = C163M.LIZ();
        Intrinsics.checkNotNullParameter(shrinkJson, "shrinkJson");
        JSONObject src = c16ci.LJ;
        Intrinsics.checkNotNullParameter(src, "src");
        try {
            C396301Ze.LIZ.getClass();
            if (shrinkJson.length() > 0) {
                Iterator<String> itKeys = shrinkJson.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    src.put(next, shrinkJson.get(next));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ut.poi106", "mergeJsonObject$poi_service_release", "java/lang/Exception", ProfileManager.VERSION);
        }
        this.mPresenter.sendRequest(Integer.valueOf(i), c16ci.LIZ());
    }
}
