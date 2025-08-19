package X;

import O.O;
import Y.ACListenerS48S1000000_13;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.FeedSelfseeNoticeModel;
import com.ss.android.ugc.aweme.feed.model.NoticeResponse;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;

/* renamed from: X.0cSV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1016840cSV extends C2244551CmQ<FeedSelfseeNoticeModel, InterfaceC2239708jI> {
    public final Context a;
    public final String b;
    public boolean c = true;

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        NoticeResponse noticeResponse;
        super.onSuccess();
        T t2 = this.mModel;
        if (t2 != 0 && (noticeResponse = (NoticeResponse) t2.getData()) != null && this.c) {
            try {
                CrashlyticsWrapper.log(4, "FeedSelfseeNoticePresenter", O.C("triggerNotice statusCode=", Integer.valueOf(noticeResponse.LIZJ()), ", statusMsg=", noticeResponse.LIZLLL(), ", noticeText=", noticeResponse.LIZIZ()));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pre.fee314", "osu", "java/lang/Exception", ProfileManager.VERSION);
            }
            Context context = this.a;
            String str = this.b;
            String strLIZIZ = noticeResponse.LIZIZ();
            String strLIZ = noticeResponse.LIZ();
            if (TextUtils.isEmpty(strLIZIZ)) {
                if (context != null) {
                    strLIZIZ = context.getString(R.string.__res_0x7f117aa9);
                } else {
                    strLIZIZ = null;
                }
            }
            if (context != null) {
                DmtDialog.Builder builder = new DmtDialog.Builder(context);
                if (strLIZIZ != null) {
                    builder.setMessage(strLIZIZ);
                    builder.setPositiveButton(R.string.__res_0x7f117aac, (DialogInterface.OnClickListener) null);
                    if (!TextUtils.isEmpty(strLIZ)) {
                        builder.setNegativeButton(R.string.__res_0x7f117aad, new ACListenerS48S1000000_13(strLIZ, 0));
                    }
                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                    eventMapBuilder.appendParam("enter_from", "personal_homepage");
                    eventMapBuilder.appendParam("enter_method", "share_dialog");
                    eventMapBuilder.appendParam("group_id", str);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("appeal_dialog_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.share.utils.FeedSelfSeeNoticeUtils", "com.ss.android.ugc.aweme.share.utils.FeedSelfSeeNoticeUtils", "showFeedSelfSeeDialog", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/feed/model/NoticeResponse;Ljava/lang/String;)V", "0");
                    builder.create().showDmtDialog().setCanceledOnTouchOutside(false);
                }
            }
        }
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        super.onFailed(exc);
    }

    public C1016840cSV(Context context, String str) {
        this.a = context;
        this.b = str;
    }
}
