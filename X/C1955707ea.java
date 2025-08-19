package X;

import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.07ea, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1955707ea extends SSettingKey<String> {
    public static final C1955707ea LIZ = new C1955707ea();

    /* JADX WARN: Illegal instructions before constructor call */
    public C1955707ea() {
        String str = "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/h5/security_live_report_h5_douyin/template/pages/AudioCommentReport.html";
        String str2 = "";
        if (LiveFlavorUtils.isDouyin) {
            str2 = "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/h5/security_live_report_h5_douyin/template/pages/AudioCommentReport.html";
        } else {
            str = "";
        }
        super("live_channel_link_report_url", "频道房语音用户举报页的url", str, str2, false);
    }
}
