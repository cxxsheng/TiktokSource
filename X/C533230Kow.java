package X;

import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.sticker.channel.download.DownloadCallback;
import com.ss.android.ugc.aweme.sticker.channel.download.FileUrlModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Kow, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C533230Kow extends AbstractC533250Koy {
    public final String LIZIZ;

    @Override // X.InterfaceC714720Rtz
    public final String LIZ() {
        return this.LIZIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C533230Kow(InterfaceC533260Koz genericEffectMessageSender) {
        super(genericEffectMessageSender);
        Intrinsics.checkNotNullParameter(genericEffectMessageSender, "genericEffectMessageSender");
        this.LIZIZ = "current_user_info";
    }

    @Override // X.InterfaceC714720Rtz
    public final boolean LIZJ(C533270Kp0 message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return Intrinsics.areEqual(AbstractC533250Koy.LIZLLL(message), "NICK");
    }

    @Override // X.InterfaceC714720Rtz
    public final void LIZIZ(C533270Kp0 message) throws JSONException {
        List<String> urlList;
        Intrinsics.checkNotNullParameter(message, "message");
        final C0TIK currentUser = C2268221DjV.LIZ().getAccountService().getCurrentUser();
        if (currentUser != null) {
            final int i = message.LIZJ;
            final boolean z = message.LJ;
            UrlModel avatarThumb = currentUser.getAvatarThumb();
            if (avatarThumb != null && (urlList = avatarThumb.getUrlList()) != null && !urlList.isEmpty()) {
                C539780KzV c539780KzV = C533280Kp1.LIZ;
                Intrinsics.checkNotNullParameter(urlList, "<this>");
                FileUrlModel fileUrlModel = new FileUrlModel(0, urlList);
                Bundle bundle = new Bundle();
                bundle.putInt("parse_query", 1);
                bundle.putString("download_scene", "user_info");
                C533280Kp1.LIZ.downloadAsync(fileUrlModel, bundle, new DownloadCallback() { // from class: X.0Kov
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
                        C1G59.LIZLLL(c418520GMl, "GenericEffectUserInfoHandler", StringBuilderCache.release(sb));
                        this.LIZ.LJI(i, z);
                    }

                    @Override // com.ss.android.ugc.aweme.sticker.channel.download.DownloadCallback
                    public final void onSuccess(String filePath, Bundle bundle2) throws JSONException {
                        Intrinsics.checkNotNullParameter(filePath, "filePath");
                        C1G59.LIZLLL(C418520GMl.LIZIZ, "GenericEffectUserInfoHandler", "download UserAvatar onSuccess");
                        C533230Kow c533230Kow = this.LIZ;
                        C0TIK c0tik = currentUser;
                        int i2 = i;
                        boolean z2 = z;
                        c533230Kow.getClass();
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
                        AbstractC533250Koy.LJFF(c533230Kow, i2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, z2, 1);
                    }
                });
                return;
            }
            C1G59.LIZLLL(C418520GMl.LIZIZ, "GenericEffectUserInfoHandler", "tryDownloadUserAvatar::avatarUrl isNullOrEmpty");
            LJI(i, z);
            return;
        }
        C1G59.LIZLLL(C418520GMl.LIZIZ, "GenericEffectUserInfoHandler", "handleEffectMessage::currentUser is null");
        LJI(message.LIZJ, message.LJ);
    }

    public final void LJI(int i, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", 1);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        AbstractC533250Koy.LJFF(this, i, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, z, 1);
    }
}
