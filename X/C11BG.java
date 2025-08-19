package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.ui.NoticeView;
import com.ss.android.ugc.aweme.profile.model.InfringementReportRemindInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.11BG, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C11BG implements InterfaceC1451305fQ {
    public InfringementReportRemindInfo LIZ;
    public final NoticeView LIZIZ;
    public Context LIZJ;

    public static List<C11BH> LIZ() {
        String strLJI = C0IJF.LJIIL().LJI(AppContextManager.INSTANCE.getApplicationContext(), "infringement_remind_key", "");
        if (TextUtils.isEmpty(strLJI)) {
            return new ArrayList();
        }
        try {
            return GsonUtil.toList(strLJI, C11BH[].class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.inf31", "gliar", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return new ArrayList();
        }
    }

    @Override // X.InterfaceC1451305fQ
    public final void onCloseClick() {
        String uid;
        if ((!TextUtils.isEmpty(this.LIZ.getDetailLink())) && this.LIZJ != null) {
            onItemClick();
            return;
        }
        this.LIZIZ.setVisibility(4);
        User curUser = AccountProxyService.userService().getCurUser();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
        if (curUser == null) {
            uid = "";
        } else {
            uid = curUser.getUid();
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        eventMapBuilderNewBuilder.appendParam("link_type", "piracy");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_link", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.InfringementRemindViewController", "com.ss.android.ugc.aweme.profile.ui.InfringementRemindViewController", "onCloseClick", "()V", "0");
        if (curUser != null && !TextUtils.isEmpty(curUser.getUid())) {
            String uid2 = curUser.getUid();
            List<C11BH> listLIZ = LIZ();
            Iterator<C11BH> it = listLIZ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C11BH next = it.next();
                if (next != null && TextUtils.equals(next.LIZIZ, uid2)) {
                    next.LIZJ = System.currentTimeMillis();
                    next.LIZLLL++;
                    break;
                }
            }
            LIZIZ(listLIZ);
        }
    }

    @Override // X.InterfaceC1451305fQ
    public final void onItemClick() {
        String uid;
        if ((!TextUtils.isEmpty(this.LIZ.getDetailLink())) && this.LIZJ != null) {
            this.LIZIZ.setVisibility(4);
            User curUser = AccountProxyService.userService().getCurUser();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
            if (curUser == null) {
                uid = "";
            } else {
                uid = curUser.getUid();
            }
            eventMapBuilderNewBuilder.appendParam("author_id", uid);
            eventMapBuilderNewBuilder.appendParam("link_type", "piracy");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_link", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.InfringementRemindViewController", "com.ss.android.ugc.aweme.profile.ui.InfringementRemindViewController", "onItemClick", "()V", "0");
            if (curUser != null && !TextUtils.isEmpty(curUser.getUid())) {
                String uid2 = curUser.getUid();
                List<C11BH> listLIZ = LIZ();
                Iterator<C11BH> it = listLIZ.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C11BH next = it.next();
                    if (next != null && TextUtils.equals(next.LIZIZ, uid2)) {
                        next.LIZJ = System.currentTimeMillis();
                        next.LIZLLL++;
                        break;
                    }
                }
                LIZIZ(listLIZ);
            }
            SmartRouter.buildRoute(this.LIZJ, this.LIZ.getDetailLink()).open();
        }
    }

    public C11BG(NoticeView noticeView) {
        this.LIZIZ = noticeView;
    }

    public final void LIZIZ(List<C11BH> list) {
        if (this.LIZJ != null) {
            try {
                C0IJF.LJIIL().LJIIJJI(this.LIZJ, "infringement_remind_key", GsonUtil.toJson(list));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.inf31", "seliar", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
