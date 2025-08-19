package X;

import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.antiaddiction.AntiAddictionBannerInfo;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.antiaddiction.AntiAddictionPushBanner;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.antiaddiction.AntiAddictionPushNormativeExp;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CpT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2246441CpT extends LocalBaseInnerPushHandler {
    public static final C2246441CpT a = new C2246441CpT();
    public static final IInnerPushService b = InnerPushService.createIInnerPushServicebyMonsterPlugin(false);

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final String businessType() {
        return "ANTI_ADDICTION_NOTICE_PUSH";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final String imcGroup() {
        return "local_trigger";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final String imcType() {
        return "anti_addict";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final long templateID() {
        return 17609L;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
    public final String templateTag() {
        return "general";
    }

    @JvmStatic
    public static final void LJIIIIZZ(C815610VsK push, String enterFrom, String toastType, RemindEvent remindEvent) {
        C2246451CpU c2246451CpU;
        String strAddInnerPushRequest;
        Intrinsics.checkNotNullParameter(push, "push");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(toastType, "toastType");
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ == null || activityLJ.isFinishing()) {
            return;
        }
        AntiAddictionPushBanner antiAddictionPushBanner = new AntiAddictionPushBanner();
        int i = C815620VsL.LIZ[push.LIZLLL.ordinal()];
        String str = "";
        if (i != 1) {
            if (i == 2) {
                C2246471CpW c2246471CpW = push.LIZ;
                List<Integer> buttonConfigs = push.LIZIZ;
                String remindTitle = push.LIZJ;
                String strLJIIJ = c2246471CpW.LJIIJ();
                if (strLJIIJ != null) {
                    str = strLJIIJ;
                }
                Intrinsics.checkNotNullParameter(buttonConfigs, "buttonConfigs");
                Intrinsics.checkNotNullParameter(remindTitle, "remindTitle");
                if (buttonConfigs.size() < 3) {
                    buttonConfigs = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{2300, 0, 100});
                }
                c2246451CpU = new C2246451CpU(c2246471CpW, new C2246531Cpc(new C2165908Tu(remindTitle, str, buttonConfigs)), push.LIZLLL);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            C2246471CpW c2246471CpW2 = push.LIZ;
            List<Integer> buttonConfigs2 = push.LIZIZ;
            String remindTitle2 = push.LIZJ;
            String strLJIIJ2 = c2246471CpW2.LJIIJ();
            if (strLJIIJ2 != null) {
                str = strLJIIJ2;
            }
            Intrinsics.checkNotNullParameter(buttonConfigs2, "buttonConfigs");
            Intrinsics.checkNotNullParameter(remindTitle2, "remindTitle");
            if (buttonConfigs2.size() < 3) {
                buttonConfigs2 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{60, 120, 180});
            }
            c2246451CpU = new C2246451CpU(c2246471CpW2, new C2246521Cpb(new C2165908Tu(remindTitle2, str, buttonConfigs2)), push.LIZLLL);
        }
        BannerWindowConfig bannerWindowConfig = new BannerWindowConfig(antiAddictionPushBanner, new AntiAddictionBannerInfo(c2246451CpU, enterFrom, true, toastType, remindEvent), "ANTI_ADDICTION_NOTICE_PUSH");
        bannerWindowConfig.setShowDuration((int) TimeUnit.SECONDS.toMillis(5L));
        InnerPushRequest innerPushRequest = new InnerPushRequest("ANTI_ADDICTION_NOTICE_PUSH", InnerPushPriority.Priority70, bannerWindowConfig, KickInnerPushPolicy.ReplaceOwn, null, AFLambdaS346S0000000_48.get$arr$(325));
        innerPushRequest.setIgnoreCheckNotLogin(true);
        if (((Boolean) AntiAddictionPushNormativeExp.LIZ.getValue()).booleanValue()) {
            strAddInnerPushRequest = a.addInnerPushRequest(innerPushRequest);
        } else {
            strAddInnerPushRequest = b.addInnerPushRequest(innerPushRequest, a);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showInAppNoticePush, id=");
        sb.append(strAddInnerPushRequest);
        ALog.i("AntiPush", StringBuilderCache.release(sb));
    }
}
