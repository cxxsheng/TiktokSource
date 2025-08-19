package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.sticker.channel.download.DownloadCallback;
import com.ss.android.ugc.aweme.sticker.channel.download.FileUrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Kot, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C533200Kot extends AbstractC533090Koi {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C533200Kot(InterfaceC690560Qw7 cameraApiComponent) {
        super(cameraApiComponent);
        Intrinsics.checkNotNullParameter(cameraApiComponent, "cameraApiComponent");
    }

    public final void LIZLLL(int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", 1);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        LIZJ(i, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    @Override // X.InterfaceC8174031d
    public final void LIZ(String interfaceName, final int i, JSONObject requestJsonObject, Effect effect) throws JSONException {
        List<String> urlList;
        Intrinsics.checkNotNullParameter(interfaceName, "interfaceName");
        Intrinsics.checkNotNullParameter(requestJsonObject, "requestJsonObject");
        if (TextUtils.equals("NICK", interfaceName)) {
            final C0TIK currentUser = C2268221DjV.LIZ().getAccountService().getCurrentUser();
            if (currentUser != null) {
                UrlModel avatarThumb = currentUser.getAvatarThumb();
                if (avatarThumb != null && (urlList = avatarThumb.getUrlList()) != null && !urlList.isEmpty()) {
                    C539780KzV c539780KzV = C533280Kp1.LIZ;
                    Intrinsics.checkNotNullParameter(urlList, "<this>");
                    FileUrlModel fileUrlModel = new FileUrlModel(0, urlList);
                    Bundle bundle = new Bundle();
                    bundle.putInt("parse_query", 1);
                    C533280Kp1.LIZ(fileUrlModel, bundle, new DownloadCallback() { // from class: X.0Kou
                        @Override // com.ss.android.ugc.aweme.sticker.channel.download.DownloadCallback
                        public final void onProgress(int i2) {
                        }

                        @Override // com.ss.android.ugc.aweme.sticker.channel.download.DownloadCallback
                        public final void onFailed(Throwable throwable, Bundle bundle2) throws JSONException {
                            Intrinsics.checkNotNullParameter(throwable, "throwable");
                            C418520GMl c418520GMl = C418520GMl.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("download UserAvatar onFailed, cause = ");
                            sb.append(throwable);
                            C1G59.LIZLLL(c418520GMl, "EffectUserInfoResolver", StringBuilderCache.release(sb));
                            this.LIZ.LIZLLL(i);
                        }

                        @Override // com.ss.android.ugc.aweme.sticker.channel.download.DownloadCallback
                        public final void onSuccess(String filePath, Bundle bundle2) throws JSONException {
                            Intrinsics.checkNotNullParameter(filePath, "filePath");
                            C1G59.LIZLLL(C418520GMl.LIZIZ, "EffectUserInfoResolver", "download UserAvatar onSuccess");
                            C533200Kot c533200Kot = this.LIZ;
                            C0TIK c0tik = currentUser;
                            int i2 = i;
                            c533200Kot.getClass();
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("interface", "NICK");
                            jSONObject.put("status", 0);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("nickname", c0tik.getNickname());
                            jSONObject2.put("avatar_path", filePath);
                            jSONObject2.put("uid", c0tik.getUid());
                            jSONObject2.put("secUid", c0tik.getSecUid());
                            jSONObject2.put("did", DeviceidManager.INSTANCE.tryGetDeviceId());
                            jSONObject.put("body", jSONObject2);
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                            c533200Kot.LIZJ(i2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        }
                    });
                    return;
                }
                C1G59.LIZLLL(C418520GMl.LIZIZ, "EffectUserInfoResolver", "tryDownloadUserAvatar::avatarUrl isNullOrEmpty");
                LIZLLL(i);
                return;
            }
            C1G59.LIZLLL(C418520GMl.LIZIZ, "EffectUserInfoResolver", "handleEffectMessage::currentUser is null");
            LIZLLL(i);
        }
    }
}
