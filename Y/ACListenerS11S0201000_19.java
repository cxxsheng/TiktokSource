package Y;

import X.C0XNL;
import X.C812640VnX;
import X.C812650VnY;
import X.C812660VnZ;
import X.InterfaceC1659530tB6;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import com.ss.android.ugc.aweme.search.videonotes.SearchVideoNoteEvent;
import com.ss.android.ugc.aweme.search.videonotes.customdatahandler.TimeStampWidget;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class ACListenerS11S0201000_19 implements View.OnClickListener {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS11S0201000_19 aCListenerS11S0201000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS11S0201000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS11S0201000_19.class.getName());
            LIZ$0(aCListenerS11S0201000_19, view);
        }
    }

    public static final void onClick$1(ACListenerS11S0201000_19 aCListenerS11S0201000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS11S0201000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS11S0201000_19.class.getName());
            LIZ$1(aCListenerS11S0201000_19, view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$0(Y.ACListenerS11S0201000_19 r6, android.view.View r7) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS11S0201000_19.LIZ$0(Y.ACListenerS11S0201000_19, android.view.View):void");
    }

    public static void LIZ$1(ACListenerS11S0201000_19 aCListenerS11S0201000_19, View view) {
        Aweme aweme;
        String searchParams;
        String authorUid;
        FeedParam feedParamLJJ;
        IDuxToastOperation iDuxToastOperation;
        FeedPlayerContext feedPlayerContext;
        VideoItemParams videoItemParams = (VideoItemParams) ((TimeStampWidget) aCListenerS11S0201000_19.l0).c.getValue();
        String simpleName = null;
        if (videoItemParams != null) {
            int i = aCListenerS11S0201000_19.i2;
            TimeStampWidget timeStampWidget = (TimeStampWidget) aCListenerS11S0201000_19.l0;
            TextView textView = (TextView) aCListenerS11S0201000_19.l1;
            if (videoItemParams.getAweme().getVideo() != null) {
                float duration = (i / r0.getDuration()) * 100.0f;
                InterfaceC1659530tB6 interfaceC1659530tB6 = videoItemParams.mFeedContext;
                if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                    feedPlayerContext.seek(videoItemParams.getAweme(), duration);
                }
                FragmentActivity fragmentActivityLIZ = C812660VnZ.LIZ(timeStampWidget.a);
                if (fragmentActivityLIZ != null) {
                    C812650VnY c812650VnY = (C812650VnY) timeStampWidget.b.getValue();
                    if (c812650VnY != null && (iDuxToastOperation = c812650VnY.b) != null) {
                        iDuxToastOperation.dismiss();
                    }
                    C812650VnY c812650VnY2 = (C812650VnY) timeStampWidget.b.getValue();
                    if (c812650VnY2 != null) {
                        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("已定位至 ");
                        sb.append((Object) textView.getText());
                        c812650VnY2.b = duxToastV2.LJFF(fragmentActivityLIZ, new DuxToastContent.DuxToastTextContent(StringBuilderCache.release(sb)), null, new DuxToastCenterLocation(0, 0), Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, false, false, false);
                    }
                }
                FragmentActivity fragmentActivityLIZ2 = C812660VnZ.LIZ(timeStampWidget.a);
                if (fragmentActivityLIZ2 != null) {
                    VideoItemParams videoItemParams2 = C812640VnX.LIZ(fragmentActivityLIZ2).a;
                    if (videoItemParams2 != null) {
                        aweme = videoItemParams2.getAweme();
                    } else {
                        aweme = null;
                    }
                    SearchJson searchJson = SearchJson.LIZ;
                    VideoItemParams videoItemParams3 = (VideoItemParams) timeStampWidget.c.getValue();
                    if (videoItemParams3 != null && (feedParamLJJ = videoItemParams3.LJJ()) != null) {
                        searchParams = feedParamLJJ.getSearchParams();
                    } else {
                        searchParams = null;
                    }
                    searchJson.getClass();
                    JSONObject jSONObjectLJ = SearchJson.LJ(searchParams);
                    SearchVideoNoteEvent searchVideoNoteEvent = new SearchVideoNoteEvent("video_note_page_click");
                    searchVideoNoteEvent.enterFrom("general_search");
                    SearchVideoNoteEvent searchVideoNoteEvent2 = searchVideoNoteEvent;
                    searchVideoNoteEvent2.appendCustomParams("button_type", "click_timestamp");
                    if (aweme != null) {
                        authorUid = aweme.getAuthorUid();
                    } else {
                        authorUid = null;
                    }
                    searchVideoNoteEvent2.appendCustomParams("author_id", authorUid);
                    searchVideoNoteEvent2.LJIL(jSONObjectLJ.optString("search_id"));
                    searchVideoNoteEvent2.searchKeyword(jSONObjectLJ.optString("search_keyword"));
                    searchVideoNoteEvent2.LJJ(jSONObjectLJ.optString("search_result_id"));
                    searchVideoNoteEvent2.rank(Integer.valueOf(jSONObjectLJ.optInt("rank")));
                    searchVideoNoteEvent2.post();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS11S0201000_19.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.videonotes.customdatahandler.TimeStampWidget$bindData$1$1", "com_ss_android_ugc_aweme_search_videonotes_customdatahandler_TimeStampWidget$bindData$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS11S0201000_19(Object obj, int i, Object obj2, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i2 = i;
        this.l1 = obj2;
    }
}
