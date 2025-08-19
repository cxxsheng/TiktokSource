package X;

import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.05ik, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1471905ik extends SSettingKey<String> {
    public static final C1471905ik LIZ = new C1471905ik();

    /* JADX WARN: Illegal instructions before constructor call */
    public C1471905ik() {
        String str;
        if (LiveFlavorUtils.isDouyin) {
            str = "https://webcast.amemv.com/falcon/webcast_douyin/page/obs_intro/index.html";
        } else {
            str = "https://webcast.huoshan.com/falcon/webcast_huoshan/page/obs_intro/index.html";
        }
        super("live_obs_helper_url", str, "火山obs直播帮助页");
    }
}
