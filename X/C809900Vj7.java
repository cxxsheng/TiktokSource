package X;

import Y.ACallableS219S0000000_19;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.login.ILoginIntentHandleService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.SwitchAccountTransitionActivity;
import com.ss.android.ugc.aweme.profile.ui.inflate.ProfileMyViewPreloadExp;
import com.ss.android.ugc.aweme.profile.util.EasySwitchAccountHelper;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Vj7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C809900Vj7 implements C0VVC {
    public static final C809900Vj7 LIZ = new C809900Vj7();

    @Override // X.C0VVC
    public final void LIZ(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    @Override // X.C0VVC
    public final void LIZLLL(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    @Override // X.C0VVC
    public final void LJFF() {
        C809890Vj6.LJFF = null;
    }

    @Override // X.C0VVC
    public final boolean LJ() {
        return C809890Vj6.LIZIZ;
    }

    @Override // X.C0VVC
    public final Drawable LJIIJJI() {
        return C809890Vj6.LJFF;
    }

    @Override // X.C0VVC
    public final void LJIIIZ() {
        if (C809890Vj6.LIZIZ) {
            C809890Vj6.LIZ();
        }
    }

    @Override // X.C0VVC
    public final void LJIIL() {
        C809890Vj6.LJI = System.currentTimeMillis();
    }

    @Override // X.C0VVC
    public final void LIZJ() {
        C809890Vj6.LIZIZ(null, "MA onRestoreInstanceState", null, null);
        C809890Vj6.LIZIZ = false;
    }

    @Override // X.C0VVC
    public final String LJIILL() {
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f1170af);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        return strLJFF;
    }

    @Override // X.C0VVC
    public final void LIZIZ(Drawable drawable) {
        C809890Vj6.LJFF = drawable;
    }

    @Override // X.C0VVC
    public final void setBundle(Bundle bundle) {
        C809890Vj6.LIZ = bundle;
    }

    @Override // X.C0VVC
    public final C806850VeC LJII(String str) {
        return EasySwitchAccountHelper.Cache.LIZ(str);
    }

    @Override // X.C0VVC
    public final void LJIIJ(Context activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, new Intent(activity, (Class<?>) SwitchAccountTransitionActivity.class));
    }

    @Override // X.C0VVC
    public final void LJIILIIL(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Task.callInBackground(new ACallableS219S0000000_19(6));
    }

    @Override // X.C0VVC
    public final void LJIIIIZZ(JSONObject res) throws JSONException, NumberFormatException {
        long j;
        String uniqueId;
        String bindPhone;
        Intrinsics.checkNotNullParameter(res, "res");
        User curUser = AccountProxyService.userService().getCurUser();
        boolean z = false;
        if (curUser != null && AccountProxyService.userService().isLogin()) {
            j = Long.parseLong(AccountProxyService.userService().getCurUserId());
            if (TextUtils.isEmpty(curUser.getUniqueId())) {
                uniqueId = curUser.getShortId();
            } else {
                uniqueId = curUser.getUniqueId();
            }
            bindPhone = curUser.getBindPhone();
            UrlModel avatarMedium = curUser.getAvatarMedium();
            if (avatarMedium != null && avatarMedium.getUrlList() != null && !avatarMedium.getUrlList().isEmpty()) {
                res.put("avatar_url", avatarMedium.getUrlList().get(0));
            }
            z = true;
        } else {
            j = -1;
            uniqueId = "";
            bindPhone = "";
        }
        res.put("is_login", z);
        res.put("success", z);
        res.put("user_id", String.valueOf(j));
        res.put("nickname", "");
        res.put("unique_id", uniqueId);
        res.put("bind_phone", bindPhone);
        res.put("code", 1);
    }

    @Override // X.C0VVC
    public final boolean LJIILJJIL(ComponentActivity act) {
        ComponentActivity componentActivity;
        Intrinsics.checkNotNullParameter(act, "act");
        Intent intent = act.getIntent();
        Bundle bundle = C809890Vj6.LIZ;
        if (bundle != null) {
            if (ProfileMyViewPreloadExp.LIZ()) {
                if (act instanceof FragmentActivity) {
                    componentActivity = act;
                } else {
                    componentActivity = null;
                }
                C19406710pS.LIZIZ(componentActivity);
                C19406710pS.LIZJ(componentActivity);
            }
            String string = bundle.getString("enter_from");
            if (string == null) {
                string = "";
            }
            C809890Vj6.LIZIZ(string, "MA onCreate", bundle.getString("previous_uid"), null);
            intent.putExtras(bundle);
            act.getViewModelStore().clear();
            if (bundle.containsKey("need_keep_login_page")) {
                C809890Vj6.LIZJ = Boolean.valueOf(bundle.getBoolean("need_keep_login_page"));
            }
            if (bundle.containsKey("need_keep_top_page")) {
                C809890Vj6.LIZLLL = Boolean.valueOf(bundle.getBoolean("need_keep_top_page"));
            }
            if (bundle.containsKey("need_keep_class_name")) {
                C809890Vj6.LJ = bundle.getStringArrayList("need_keep_class_name");
            }
            C809890Vj6.LIZ = null;
            C809890Vj6.LIZIZ = true;
            Set services = ServiceManager.get().getServices(ILoginIntentHandleService.class);
            if (services == null) {
                return true;
            }
            Iterator it = services.iterator();
            while (it.hasNext()) {
                ((ILoginIntentHandleService) it.next()).LIZ(intent);
            }
            return true;
        }
        return false;
    }

    @Override // X.C0VVC
    public final void LJI(String str, String str2, String str3, String str4) {
        C809890Vj6.LIZIZ(str, str2, str3, str4);
    }
}
