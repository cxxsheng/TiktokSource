package X;

import O.O;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.specact.utils.ServerTimeUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.text.SimpleDateFormat;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fvE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1149970fvE {
    public static final Keva LIZ;

    static {
        Keva repo = Keva.getRepo("pendant_bubble");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZ = repo;
    }

    public static final void LJ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(8);
    }

    public static final void LJIIIIZZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(0);
    }

    public static final Activity LIZJ(Context contextt) {
        Intrinsics.checkNotNullParameter(contextt, "contextt");
        while (contextt instanceof ContextWrapper) {
            if (contextt instanceof Activity) {
                return (Activity) contextt;
            }
            contextt = ((ContextWrapper) contextt).getBaseContext();
            Intrinsics.checkNotNullExpressionValue(contextt, "getBaseContext(...)");
        }
        return null;
    }

    public static final String LIZLLL(long j) {
        String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Long.valueOf(j * 1000));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final boolean LJFF(String... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        for (String str : params) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
        }
        return true;
    }

    public static final void LJI(Runnable action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            action.run();
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SpecUtilKt_postOrDirectOnUiThread");
        transmitHandler.post(action);
    }

    public static final boolean LIZ(String str) {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.spe.ut.spe12", "chtakval", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (str != null) {
            ServerTimeUtil serverTimeUtil = ServerTimeUtil.LIZ;
            return Intrinsics.areEqual(str, new SimpleDateFormat("yyyyMMdd").format(Long.valueOf(ServerTimeUtil.LIZ() * 1000)));
        }
        Result.m1866constructorimpl(null);
        CampaignLogger.INSTANCE.i("reportManager", O.C("校验任务Key不通过，key=", str));
        return false;
    }

    public static final String LIZIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(AccountProxyService.userService().getCurSecUserId());
        sb.append('_');
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public static final void LJII(int i, int i2, View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }
}
