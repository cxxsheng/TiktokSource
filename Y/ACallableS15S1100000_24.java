package Y;

import X.C1080250e6m;
import X.C20678315p4;
import android.graphics.Bitmap;
import com.bytedance.android.ug.UGPermissionsCert;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.backflow.service.CommandServiceImpl;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.presenter.FeedActivityButtonResourcePresenter;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.share.utils.UrlShorter;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes18.dex */
public class ACallableS15S1100000_24 implements Callable {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            default:
                return null;
        }
    }

    public static final Object call$5(ACallableS15S1100000_24 aCallableS15S1100000_24) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_detail_page_show", C1080250e6m.LIZIZ((Aweme) aCallableS15S1100000_24.l1, aCallableS15S1100000_24.s0).LIZ, "com.ss.android.ugc.aweme.feed.anchor.framework.util.AnchorFrameworkMobUtil", "com.ss.android.ugc.aweme.feed.anchor.framework.util.AnchorFrameworkMobUtil$reportAnchorDetailPageShow$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS15S1100000_24 aCallableS15S1100000_24) {
        String strValueOf = aCallableS15S1100000_24.s0;
        if (strValueOf == null) {
            strValueOf = String.valueOf(System.currentTimeMillis());
        }
        String strLJJIJ = ShareUtilImpl.LJJJLIIL().LJJIJ((Bitmap) aCallableS15S1100000_24.l1, strValueOf, UGPermissionsCert.LIZ.getProviderQrcodeCert());
        if (strLJJIJ == null) {
            return "";
        }
        return strLJJIJ;
    }

    public static final Object call$2(ACallableS15S1100000_24 aCallableS15S1100000_24) {
        String strValueOf = aCallableS15S1100000_24.s0;
        if (strValueOf == null) {
            strValueOf = String.valueOf(System.currentTimeMillis());
        }
        String strLJJIJ = ShareUtilImpl.LJJJLIIL().LJJIJ((Bitmap) aCallableS15S1100000_24.l1, strValueOf, UGPermissionsCert.LIZ.getProviderQrcodeCert());
        if (strLJJIJ == null) {
            return "";
        }
        return strLJJIJ;
    }

    public static final Object call$4(ACallableS15S1100000_24 aCallableS15S1100000_24) {
        ShareInfo shareInfo = ((Aweme) aCallableS15S1100000_24.l1).getShareInfo();
        String str = aCallableS15S1100000_24.s0;
        int iLIZIZ = CommandServiceImpl.LIZJ().LIZIZ((Aweme) aCallableS15S1100000_24.l1);
        if (shareInfo == null) {
            return "";
        }
        C20678315p4.LIZ(shareInfo, str, shareInfo.getShareUrl(), iLIZIZ);
        return UrlShorter.LIZ(shareInfo.getShareUrl(), null);
    }

    public static final Object call$0(ACallableS15S1100000_24 aCallableS15S1100000_24) {
        String authorUid;
        Integer numValueOf;
        String aid;
        FeedActivityButtonResourcePresenter feedActivityButtonResourcePresenter = (FeedActivityButtonResourcePresenter) aCallableS15S1100000_24.l1;
        String str = aCallableS15S1100000_24.s0;
        feedActivityButtonResourcePresenter.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", feedActivityButtonResourcePresenter.LJJIZ().getEventType());
        Aweme awemeLJJIJLIJ = feedActivityButtonResourcePresenter.LJJIJLIJ();
        String str2 = "";
        if (awemeLJJIJLIJ == null || (authorUid = awemeLJJIJLIJ.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        Aweme awemeLJJIJLIJ2 = feedActivityButtonResourcePresenter.LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null && (aid = awemeLJJIJLIJ2.getAid()) != null) {
            str2 = aid;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        Aweme awemeLJJIJLIJ3 = feedActivityButtonResourcePresenter.LJJIJLIJ();
        if (awemeLJJIJLIJ3 != null) {
            numValueOf = Integer.valueOf(awemeLJJIJLIJ3.getFollowStatus());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("follow_status", numValueOf);
        eventMapBuilderNewBuilder.appendParam("activity_id", feedActivityButtonResourcePresenter.r);
        eventMapBuilderNewBuilder.appendParam("activity_name", feedActivityButtonResourcePresenter.s);
        eventMapBuilderNewBuilder.appendParam("btn_content", str);
        eventMapBuilderNewBuilder.appendParam("is_change_color", feedActivityButtonResourcePresenter.M);
        eventMapBuilderNewBuilder.appendParam("button_pattern", feedActivityButtonResourcePresenter.H.getMobName());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_redpacket_entrance_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.presenter.FeedActivityButtonResourcePresenter", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.presenter.FeedActivityButtonResourcePresenter", "mobClickRealImpl", "(Ljava/lang/String;)V", "0");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0149  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$3(Y.ACallableS15S1100000_24 r10) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS15S1100000_24.call$3(Y.ACallableS15S1100000_24):java.lang.Object");
    }

    public ACallableS15S1100000_24(Bitmap bitmap, int i) {
        this.$t = i;
        this.s0 = null;
        this.l1 = bitmap;
    }

    public ACallableS15S1100000_24(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
