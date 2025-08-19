package X;

import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.07em, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1956907em extends SSettingKey<String> {
    public static final C1956907em LIZ = new C1956907em();

    /* JADX WARN: Illegal instructions before constructor call */
    public C1956907em() {
        String str = "https://webcast.amemv.com/falcon/webcast_douyin/page/report_live/main/index.html";
        String str2 = "";
        if (LiveFlavorUtils.isDouyin) {
            str2 = "https://webcast.amemv.com/falcon/webcast_douyin/page/report_live/main/index.html";
        } else {
            str = "";
        }
        super("live_anchor_report_url", "中台主播举报页的url", str, str2, false);
    }
}
