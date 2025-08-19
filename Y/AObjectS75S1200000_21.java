package Y;

import X.C0CZP;
import X.C0Z16;
import X.C0ZHL;
import X.C0ZJ2;
import X.C1214220har;
import X.C318880CVf;
import X.C880130YXw;
import X.C897030Z0w;
import X.C901280ZHf;
import X.C901330ZHk;
import android.content.Context;
import android.os.Handler;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.INetworkModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.LoadState;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.webview.experiment.SearchWebViewPrerenderOpt;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;

/* loaded from: classes15.dex */
public class AObjectS75S1200000_21 implements Observer {
    public final int $t;
    public Object l1;
    public Object l2;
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

    public static final void onChanged$0(AObjectS75S1200000_21 aObjectS75S1200000_21, Object obj) {
        C0ZJ2 c0zj2 = (C0ZJ2) obj;
        if (c0zj2.LIZIZ == INetworkModule.LoadState.START && c0zj2.LIZ.LIZ == INetworkModule.RequestType.REFRESH) {
            C897030Z0w c897030Z0w = C897030Z0w.LIZ;
            String str = aObjectS75S1200000_21.s0;
            Integer numValueOf = Integer.valueOf(((C901330ZHk) aObjectS75S1200000_21.l1).LIZ.hashCode());
            c897030Z0w.getClass();
            EventBusWrapper.post(new C318880CVf(str, numValueOf));
            if (((C901280ZHf) aObjectS75S1200000_21.l2).e) {
                Map<String, C0CZP> map = SearchWebViewPrerenderOpt.LIZ;
                if (SearchWebViewPrerenderOpt.LIZ(aObjectS75S1200000_21.s0)) {
                    Handler handlerLJII = SearchTool.LJII();
                    final C901330ZHk c901330ZHk = (C901330ZHk) aObjectS75S1200000_21.l1;
                    final String str2 = aObjectS75S1200000_21.s0;
                    handlerLJII.post(new Runnable() { // from class: X.0Z0o
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C897030Z0w c897030Z0w2 = C897030Z0w.LIZ;
                            Context context = c901330ZHk.LIZ;
                            Map<String, C0CZP> map2 = SearchWebViewPrerenderOpt.LIZ;
                            C897030Z0w.LIZIZ(c897030Z0w2, context, SearchWebViewPrerenderOpt.LIZIZ(str2), null, 12);
                        }
                    });
                }
                ((C901280ZHf) aObjectS75S1200000_21.l2).e = false;
            }
        }
    }

    public static final void onChanged$1(AObjectS75S1200000_21 aObjectS75S1200000_21, Object obj) {
        C0Z16 c0z16 = (C0Z16) obj;
        if (c0z16.LIZIZ == LoadState.START && c0z16.LIZ == RequestType.REFRESH) {
            C897030Z0w c897030Z0w = C897030Z0w.LIZ;
            String str = aObjectS75S1200000_21.s0;
            Integer numValueOf = Integer.valueOf(((C0ZHL) aObjectS75S1200000_21.l1).LIZ.hashCode());
            c897030Z0w.getClass();
            EventBusWrapper.post(new C318880CVf(str, numValueOf));
            if (((C880130YXw) aObjectS75S1200000_21.l2).d) {
                Map<String, C0CZP> map = SearchWebViewPrerenderOpt.LIZ;
                if (SearchWebViewPrerenderOpt.LIZ(aObjectS75S1200000_21.s0)) {
                    Context context = ((C0ZHL) aObjectS75S1200000_21.l1).LIZ;
                    String strLIZIZ = SearchWebViewPrerenderOpt.LIZIZ(aObjectS75S1200000_21.s0);
                    int i = C1214220har.f;
                    C897030Z0w.LIZIZ(c897030Z0w, context, strLIZIZ, "SearchWebViewContainerWrapper", 8);
                }
                ((C880130YXw) aObjectS75S1200000_21.l2).d = false;
            }
        }
    }

    public AObjectS75S1200000_21(String str, Object obj, Object obj2, int i) {
        this.$t = i;
        this.s0 = str;
        this.l1 = obj;
        this.l2 = obj2;
    }
}
