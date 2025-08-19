package X;

import Y.AConsumerS129S0100000_42;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15pR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20680615pR extends AbstractC20680715pS {
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;

    public final void LJFF() throws JSONException {
        LJ("");
    }

    @Override // X.AbstractC20680715pS
    public final String LIZ() {
        if (TextUtils.equals(this.LJIIIIZZ, "coin_task") && !TextUtils.isEmpty(this.LJIIIZ)) {
            return this.LJIIIZ;
        }
        if (C00CV.LIZ) {
            return this.LIZ.getContext().getString(R.string.__res_0x7f114f53, this.LIZLLL, AccountProxyService.userService().getCurUser().getNickname());
        }
        String nickname = AccountProxyService.userService().getCurUser().getNickname();
        if (nickname != null) {
            return this.LJIIJ.replace("{0}", nickname);
        }
        return this.LJIIJ.replace("{0}", "");
    }

    public C20680615pR(InterfaceC20681015pV interfaceC20681015pV) {
        super(interfaceC20681015pV);
        this.LJIIIIZZ = "";
        this.LJIIIZ = "";
        this.LJIIJ = "";
    }

    public final void LJ(String str) throws JSONException {
        this.LJIIIIZZ = str;
        if (TextUtils.equals(str, "coin_task")) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("object_id", AccountProxyService.userService().getCurUserId());
            this.LJ.getTaskCommand(1, new JSONObject(linkedHashMap), 1, "social_coin_task_invite_friend").doOnSuccess(new AConsumerS129S0100000_42(this, 36)).doOnError(new AConsumerS129S0100000_42(this, 37)).LJIIIZ().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).LJIIL();
            if (this.LJI) {
                LIZJ();
            }
            this.LIZ.setGeneratingState();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://user/detail/");
        sb.append(AccountProxyService.userService().getCurUserId());
        LIZLLL(16, StringBuilderCache.release(sb));
    }

    public final void LIZLLL(int i, String str) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String str2;
        if (!this.LJII.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry<String, String> entry : this.LJII.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.tex15.inv11", "re", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        if (i == 16) {
            str2 = "share_add_friend";
        } else {
            str2 = "";
        }
        this.LJ.getCommand(str, i, AccountProxyService.userService().getCurUserId(), "", str2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnSuccess(new AConsumerS129S0100000_42(this, 38)).doOnError(new AConsumerS129S0100000_42(this, 39)).LJIIIZ().LJIIL();
        if (this.LJI) {
            LIZJ();
        }
        this.LIZ.setGeneratingState();
    }
}
