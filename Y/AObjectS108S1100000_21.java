package Y;

import X.C0CZP;
import X.C0Z14;
import X.C0Z16;
import X.C0ZHL;
import X.C0ZJ2;
import X.C1214220har;
import X.C888150Ym2;
import X.C897030Z0w;
import X.C897960Z4l;
import X.C898510Z6o;
import X.InterfaceC891850Ys0;
import X.InterfaceC896970Z0q;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.INetworkModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.LoadState;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.webview.experiment.SearchWebViewPrerenderOpt;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.dynamic.SearchAiWebViewPrerenderModule;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.op.tasks.SearchBulletResourceLoaderTask;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import java.util.Map;

/* loaded from: classes15.dex */
public class AObjectS108S1100000_21 implements Observer {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    public static final void onChanged$1(AObjectS108S1100000_21 aObjectS108S1100000_21, Object obj) {
        INetworkModule.LoadState loadState;
        FeedModel feedModel;
        C0ZJ2 c0zj2 = (C0ZJ2) obj;
        SearchResultParam searchResultParam = null;
        if (c0zj2 != null) {
            loadState = c0zj2.LIZIZ;
        } else {
            loadState = null;
        }
        if (loadState == INetworkModule.LoadState.NETWORK_THEN) {
            Object obj2 = ((C897960Z4l) aObjectS108S1100000_21.l1).LJIILLIIL().LJIIL;
            if ((obj2 instanceof C898510Z6o) && (feedModel = (FeedModel) obj2) != null) {
                C897960Z4l c897960Z4l = (C897960Z4l) aObjectS108S1100000_21.l1;
                String str = aObjectS108S1100000_21.s0;
                C0Z14 c0z14 = c897960Z4l.f;
                if (c0z14 != null) {
                    searchResultParam = c0z14.a;
                }
                if (str == null) {
                    str = "";
                }
                SearchBulletResourceLoaderTask.Companion.LIZ(feedModel, searchResultParam, str);
            }
        }
    }

    public static final void onChanged$0(AObjectS108S1100000_21 aObjectS108S1100000_21, Object obj) {
        SearchAiWebViewPrerenderModule searchAiWebViewPrerenderModule;
        C0ZHL c0zhlB0;
        Context context;
        C0ZHL c0zhlB02;
        Fragment fragment;
        InterfaceC896970Z0q interfaceC896970Z0qA0;
        C0Z16 c0z16 = (C0Z16) obj;
        if (c0z16.LIZIZ == LoadState.START && c0z16.LIZ == RequestType.REFRESH) {
            Map<String, C0CZP> map = SearchWebViewPrerenderOpt.LIZ;
            String strLIZIZ = SearchWebViewPrerenderOpt.LIZIZ(aObjectS108S1100000_21.s0);
            if (strLIZIZ != null) {
                SearchAiWebViewPrerenderModule searchAiWebViewPrerenderModule2 = (SearchAiWebViewPrerenderModule) aObjectS108S1100000_21.l1;
                InterfaceC891850Ys0<?> interfaceC891850Ys0 = searchAiWebViewPrerenderModule2.d;
                Integer numLJII = null;
                if (interfaceC891850Ys0 != null && (interfaceC896970Z0qA0 = interfaceC891850Ys0.a0()) != null) {
                    RenderInfoItem renderInfoItem = new RenderInfoItem();
                    renderInfoItem.LJI("2");
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("schema", strLIZIZ);
                    renderInfoItem.LJ(jsonObject);
                    numLJII = interfaceC896970Z0qA0.LJII(renderInfoItem);
                }
                if ((searchAiWebViewPrerenderModule2.e || (numLJII != null && numLJII.intValue() == 0)) && SearchWebViewPrerenderOpt.LIZ(aObjectS108S1100000_21.s0) && (c0zhlB0 = (searchAiWebViewPrerenderModule = (SearchAiWebViewPrerenderModule) aObjectS108S1100000_21.l1).B0()) != null && (context = c0zhlB0.LIZ) != null && (c0zhlB02 = searchAiWebViewPrerenderModule.B0()) != null && (fragment = c0zhlB02.LIZIZ) != null && C888150Ym2.LIZIZ(fragment)) {
                    searchAiWebViewPrerenderModule.e = false;
                    C897030Z0w c897030Z0w = C897030Z0w.LIZ;
                    int i = C1214220har.f;
                    C897030Z0w.LIZIZ(c897030Z0w, context, strLIZIZ, "SearchWebViewContainerWrapper", 8);
                }
            }
        }
    }

    public AObjectS108S1100000_21(String str, Object obj, int i) {
        this.$t = i;
        this.s0 = str;
        this.l1 = obj;
    }
}
