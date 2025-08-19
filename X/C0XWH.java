package X;

import O.O;
import android.app.Activity;
import android.net.Uri;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.regex.Matcher;

/* renamed from: X.0XWH, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XWH extends C0XWI {
    public final String LIZIZ;
    public final String LIZJ;
    public boolean LIZLLL;

    @Override // X.C0XWI
    public final SpannableString LIZ(SpannableString spannableString) {
        String string = spannableString.toString();
        try {
            Matcher matcher = C2376111Ht8.LIZ.matcher(string);
            while (matcher.find()) {
                int iStart = matcher.start();
                int iEnd = matcher.end();
                final String string2 = string.subSequence(iStart, iEnd).toString();
                if (NetworkUtils.LIZJ(string2)) {
                    this.LIZLLL = true;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(0), iStart, iEnd, 17);
                    final int iLIZIZ = C817760Vvn.LIZIZ(R.color.__res_0x7f06000d);
                    final int iLIZIZ2 = C817760Vvn.LIZIZ(R.color.__res_0x7f061b51);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbstractC815470Vs6(iLIZIZ, iLIZIZ2) { // from class: X.0XWG
                        @Override // android.text.style.ClickableSpan
                        public final void onClick(View view) {
                            C0XWH c0xwh = this.e;
                            String str = string2;
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("tag_id", c0xwh.LIZIZ);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_tag_link", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.challenge.ChallengeDescUrlLinkHandler", "com.ss.android.ugc.aweme.challenge.ChallengeDescUrlLinkHandler", "goUrlLinkPage", "(Ljava/lang/String;)V", "0");
                            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                            if (currentActivity != null) {
                                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(currentActivity, "aweme://ame/webview/");
                                smartRouteBuildRoute.withParam(Uri.parse(str));
                                smartRouteBuildRoute.withParam("show_load_dialog", false);
                                smartRouteBuildRoute.withParam("hide_nav_bar", false);
                                smartRouteBuildRoute.withParam(MiPushMessage.KEY_TITLE, O.C("#", c0xwh.LIZJ));
                                smartRouteBuildRoute.open();
                            }
                        }
                    }, iStart, iEnd, 17);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.cha77", "hcha4des1", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
        return this.LIZ.LIZ(spannableString);
    }

    public C0XWH(String str, String str2) {
        this.LIZJ = str2;
        this.LIZIZ = str;
    }
}
