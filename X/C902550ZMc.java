package X;

import com.bytedance.android.live.core.setting.SettingKey;

/* renamed from: X.0ZMc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C902550ZMc extends SettingKey<Integer> {
    public static final C902550ZMc LIZ = new C902550ZMc();

    public C902550ZMc() {
        super("live_enable_match_image_retry_times", "赛事直播间中对抗托盘的图片资源下载的try次数，为1表示没有retry，走老逻辑", 3, 3);
    }
}
