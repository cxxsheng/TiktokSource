package X;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.ui.NoticeView;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserRateRemindInfo;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.11BJ, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C11BJ implements InterfaceC1451305fQ {
    public UserRateRemindInfo LIZ;
    public final NoticeView LIZIZ;
    public Context LIZJ;

    public static List<C11BM> LIZIZ() {
        String strLJI = C0IJF.LJIIL().LJI(AppContextManager.INSTANCE.getApplicationContext(), "user_rate_remind_key", "");
        if (TextUtils.isEmpty(strLJI)) {
            return new ArrayList();
        }
        try {
            return GsonUtil.toList(strLJI, C11BM[].class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.rat3", "gliar", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return new ArrayList();
        }
    }

    public final void LIZ() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.LIZ.getRemindText());
        if (LIZJ(this.LIZ) == 1 && this.LIZJ != null) {
            SpannableString spannableString = new SpannableString(C817760Vvn.LJFF(R.string.__res_0x7f11b622));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZJ.getResources(), R.color.__res_0x7f0601c3)), 0, spannableString.length(), 34);
            spannableStringBuilder.append((CharSequence) spannableString);
            this.LIZIZ.setCloseImage(R.drawable.__res_0x7f084205);
        }
        this.LIZIZ.setTitleText(spannableStringBuilder);
    }

    @Override // X.InterfaceC1451305fQ
    public final void onCloseClick() {
        if (LIZJ(this.LIZ) == 1 && this.LIZJ != null) {
            onItemClick();
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("have_view_more", LIZJ(this.LIZ));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("account_user_rate_toast_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.RateRemindViewController", "com.ss.android.ugc.aweme.profile.ui.RateRemindViewController", "onCloseClick", "()V", "0");
        this.LIZIZ.setVisibility(4);
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null && !TextUtils.isEmpty(curUser.getUid())) {
            String uid = curUser.getUid();
            List<C11BM> listLIZIZ = LIZIZ();
            Iterator<C11BM> it = listLIZIZ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C11BM next = it.next();
                if (next != null && TextUtils.equals(next.LIZIZ, uid)) {
                    next.LIZJ = System.currentTimeMillis();
                    next.LIZLLL++;
                    break;
                }
            }
            LIZLLL(listLIZIZ);
        }
    }

    @Override // X.InterfaceC1451305fQ
    public final void onItemClick() {
        if (LIZJ(this.LIZ) == 1 && this.LIZJ != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("have_view_more", LIZJ(this.LIZ));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("account_user_rate_toast_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.RateRemindViewController", "com.ss.android.ugc.aweme.profile.ui.RateRemindViewController", "onItemClick", "()V", "0");
            this.LIZIZ.setVisibility(4);
            User curUser = AccountProxyService.userService().getCurUser();
            if (curUser != null && !TextUtils.isEmpty(curUser.getUid())) {
                String uid = curUser.getUid();
                List<C11BM> listLIZIZ = LIZIZ();
                Iterator<C11BM> it = listLIZIZ.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C11BM next = it.next();
                    if (next != null && TextUtils.equals(next.LIZIZ, uid)) {
                        next.LIZJ = System.currentTimeMillis();
                        next.LIZLLL++;
                        break;
                    }
                }
                LIZLLL(listLIZIZ);
            }
            SmartRouter.buildRoute(this.LIZJ, this.LIZ.getDetailLink()).open();
        }
    }

    public C11BJ(NoticeView noticeView) {
        this.LIZIZ = noticeView;
    }

    public static int LIZJ(UserRateRemindInfo userRateRemindInfo) {
        if (!TextUtils.isEmpty(userRateRemindInfo.getDetailLink())) {
            return 1;
        }
        return 0;
    }

    public final void LIZLLL(List<C11BM> list) {
        if (this.LIZJ != null) {
            try {
                C0IJF.LJIIL().LJIIJJI(this.LIZJ, "user_rate_remind_key", GsonUtil.toJson(list));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.rat3", "seliar", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
