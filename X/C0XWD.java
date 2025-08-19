package X;

import O.O;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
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

/* renamed from: X.0XWD, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XWD extends ClickableSpan {
    public final String a;
    public final String b;
    public final String c;
    public final Context d;

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.d, R.color.__res_0x7f0600fd));
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("tag_id", this.b);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_tag_link", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.topic.utils.header.ChallengeDescUrlSpan", "com.ss.android.ugc.aweme.topic.utils.header.ChallengeDescUrlSpan", "goUrlLinkPage", "()V", "0");
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(currentActivity, "aweme://ame/webview/");
            smartRouteBuildRoute.withParam(Uri.parse(this.a));
            smartRouteBuildRoute.withParam("show_load_dialog", false);
            smartRouteBuildRoute.withParam("hide_nav_bar", false);
            smartRouteBuildRoute.withParam(MiPushMessage.KEY_TITLE, O.C("#", this.c));
            smartRouteBuildRoute.open();
        }
    }

    public C0XWD(Context context, String str, String str2, String str3) {
        this.d = context;
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public static SpannableString LIZ(Context context, String str, String str2, String str3) {
        SpannableString spannableString = new SpannableString(str);
        if (C0XWP.LIZ()) {
            try {
                LIZIZ(context, str, str2, str3, spannableString);
                return spannableString;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.top6.ut.he.cha38", "gurte", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "matcher error.");
                return spannableString;
            }
        }
        LIZIZ(context, str, str2, str3, spannableString);
        return spannableString;
    }

    public static void LIZIZ(Context context, String str, String str2, String str3, SpannableString spannableString) {
        Matcher matcher = C2376111Ht8.LIZ.matcher(str);
        while (matcher.find()) {
            int iStart = matcher.start();
            int iEnd = matcher.end();
            String string = str.subSequence(iStart, iEnd).toString();
            if (NetworkUtils.LIZJ(string)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new C0XWD(context, string, str2, str3), iStart, iEnd, 17);
            }
        }
    }
}
