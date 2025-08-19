package X;

import Y.AConsumerS129S0100000_42;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.backflow.command.inviteenterpriseuser.InviteEnterpriseUserTextTokenShareDialog;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* renamed from: X.15pT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20680815pT extends AbstractC20680715pS {
    public final C20681715pc LJIIIIZZ;

    @Override // X.AbstractC20680715pS
    public final String LIZ() {
        String nickname;
        String str = this.LJIIIIZZ.LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("##");
        sb.append(this.LIZLLL);
        sb.append("##");
        String strRelease = StringBuilderCache.release(sb);
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser.getNickname() != null) {
            nickname = curUser.getNickname();
        } else {
            nickname = "";
        }
        if (!TextUtils.isEmpty(str) && str.contains("$token$")) {
            return str.replace("$token$", strRelease).replace("$user$", nickname);
        }
        return strRelease;
    }

    public final void LIZLLL() {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme://webview/?url=");
            sb.append(URLEncoder.encode(this.LJIIIIZZ.LIZIZ, "UTF-8"));
            this.LJ.getCommand(StringBuilderCache.release(sb), 11, AccountProxyService.userService().getCurUserId(), "", "", null).doOnSuccess(new AConsumerS129S0100000_42(this, 34)).doOnError(new AConsumerS129S0100000_42(this, 35)).LJIIIZ().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).LJIIL();
            LIZJ();
            this.LIZ.setGeneratingState();
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.inv1.inv8", "retetok", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public C20680815pT(InviteEnterpriseUserTextTokenShareDialog inviteEnterpriseUserTextTokenShareDialog, C20681715pc c20681715pc) {
        super(inviteEnterpriseUserTextTokenShareDialog);
        this.LJIIIIZZ = c20681715pc;
    }
}
