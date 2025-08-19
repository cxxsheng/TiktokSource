package X;

import android.app.Activity;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.minigame.merge.miniapphost.ad.ipc.AdIpcActivity;
import com.ss.android.excitingvideo.model.VideoAd;
import org.json.JSONObject;

/* renamed from: X.0JH1, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JH1 implements C0JH4 {
    @Override // X.C0JH4
    public final void openVideoDetail(Activity activity, VideoAd videoAd) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        JSONObject json;
        if (videoAd.isValid()) {
            Activity activityLIZJ = C21556219Hp.LIZJ(activity);
            if (activityLIZJ != null) {
                activity = activityLIZJ;
            }
            Intent intent = new Intent(activity, (Class<?>) AdIpcActivity.class);
            if (!(activity instanceof Activity)) {
                intent.addFlags(268435456);
            }
            intent.putExtra("key.action", 3);
            intent.putExtra("key.ad.class.name", videoAd.getClass().getName());
            JSONObject adJsonObject = videoAd.getAdJsonObject();
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = null;
            if (adJsonObject == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(adJsonObject);
            }
            intent.putExtra("key.ad.model", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            if (videoAd.getDownloadEvent() != null && (json = videoAd.getDownloadEvent().toJson()) != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json);
            }
            intent.putExtra("key.ad.event.model", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        }
    }
}
