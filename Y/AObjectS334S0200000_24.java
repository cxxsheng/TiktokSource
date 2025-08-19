package Y;

import X.C03B7;
import X.C1053000dOp;
import X.C1054670dRW;
import X.C1067060dlV;
import X.C1067070dlW;
import X.C1067080dlX;
import X.C1077430e2E;
import X.C21628019dr;
import X.InterfaceC1056080dTn;
import X.InterfaceC21628119ds;
import X.ViewOnClickListenerC1072750dug;
import android.view.View;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.feed.quick.helper.uisize.FeedRightMenu;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.search.ISearchService;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public class AObjectS334S0200000_24 implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            default:
                return null;
        }
    }

    public static final Object invoke$3(AObjectS334S0200000_24 aObjectS334S0200000_24) {
        ((ViewOnClickListenerC1072750dug) aObjectS334S0200000_24.l0).onClick((View) aObjectS334S0200000_24.l1);
        return null;
    }

    public static final Object invoke$2(AObjectS334S0200000_24 aObjectS334S0200000_24) {
        C1077430e2E c1077430e2E = (C1077430e2E) aObjectS334S0200000_24.l0;
        View view = (View) aObjectS334S0200000_24.l1;
        if (!c1077430e2E.K) {
            Map<FeedRightMenu, InterfaceC21628119ds> map = C21628019dr.LIZ;
            C21628019dr.LIZ(FeedRightMenu.COMMENT, view, c1077430e2E.h);
            c1077430e2E.K = true;
            return null;
        }
        return null;
    }

    public static final Object invoke$1(AObjectS334S0200000_24 aObjectS334S0200000_24) {
        C1067070dlW c1067070dlW = (C1067070dlW) aObjectS334S0200000_24.l0;
        C03B7 c03b7 = (C03B7) aObjectS334S0200000_24.l1;
        InterfaceC1056080dTn interfaceC1056080dTn = c1067070dlW.b.a.L;
        if (interfaceC1056080dTn != null) {
            for (Map.Entry<String, Object> entry : BtmSDK.INSTANCE.createReportParams("c03161.d129676", PageFinder.via(interfaceC1056080dTn)).entrySet()) {
                c03b7.LIZIZ(entry.getValue(), entry.getKey());
            }
            return null;
        }
        return null;
    }

    public static final Object invoke$4(AObjectS334S0200000_24 aObjectS334S0200000_24) {
        ((ViewOnClickListenerC1072750dug) aObjectS334S0200000_24.l0).onClick((View) aObjectS334S0200000_24.l1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onClick delay end:");
        sb.append(System.currentTimeMillis());
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        return null;
    }

    public static final Object invoke$5(AObjectS334S0200000_24 aObjectS334S0200000_24) {
        C1067060dlV c1067060dlV = (C1067060dlV) aObjectS334S0200000_24.l0;
        C03B7 c03b7 = (C03B7) aObjectS334S0200000_24.l1;
        c03b7.LIZIZ(c1067060dlV.a, "meta_song_id");
        c03b7.LIZJ(c1067060dlV.b, "music_id", true, "default");
        c03b7.LIZIZ(c1067060dlV.c, "aweme_type");
        return null;
    }

    public static final Object invoke$6(AObjectS334S0200000_24 aObjectS334S0200000_24) {
        JSONObject searchParamsFromPipeline;
        C1054670dRW c1054670dRW = (C1054670dRW) aObjectS334S0200000_24.l0;
        C03B7 c03b7 = (C03B7) aObjectS334S0200000_24.l1;
        c1054670dRW.getClass();
        c03b7.LIZIZ("video_detail", "from_page");
        C1077430e2E c1077430e2E = c1054670dRW.a.a;
        Aweme aweme = c1077430e2E.h;
        if (aweme != null && (searchParamsFromPipeline = EventTrackingUtils.getSearchParamsFromPipeline(aweme, c1077430e2E.a.activity())) != null) {
            c03b7.LIZIZ(searchParamsFromPipeline, "search_params");
            return null;
        }
        return null;
    }

    public static final Object invoke$0(AObjectS334S0200000_24 aObjectS334S0200000_24) {
        C1067080dlX c1067080dlX = (C1067080dlX) aObjectS334S0200000_24.l0;
        C03B7 c03b7 = (C03B7) aObjectS334S0200000_24.l1;
        c1067080dlX.getClass();
        try {
            if (((ISearchService) AsyncService.from(ISearchService.class).ensureReady()).LJLLLLLL(c1067080dlX.a.a.h)) {
                c03b7.LIZIZ("ai_chat_original_feed_page", "page_name");
                return null;
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.FeedCommentPresenter$OnCommentClick$3", "lambda$fillTrackParams$0", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(e.getMessage());
            return null;
        }
    }

    public AObjectS334S0200000_24(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
