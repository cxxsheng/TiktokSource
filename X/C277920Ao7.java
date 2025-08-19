package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;

/* renamed from: X.0Ao7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C277920Ao7 extends SSettingKey<C277930Ao8> {
    public static final C277920Ao7 LIZ;

    static {
        C277920Ao7 c277920Ao7 = new C277920Ao7();
        LIZ = c277920Ao7;
        c277920Ao7.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
    }

    public C277920Ao7() {
        super("live_tag_request_method", "直播TAG请求方式", new C277930Ao8(), new C277930Ao8());
    }
}
