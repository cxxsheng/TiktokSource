package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;

/* renamed from: X.0nnE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1452530nnE extends SSettingKey<C1452450nn6> {
    public static final C1452530nnE LIZ = new C1452530nnE();

    public C1452530nnE() {
        super("live_gmcp_in_live_promote_config", "联运游戏播中挂载配置", new C1452450nn6(5000L, 1000L, 1, PageSessionHandleDelay.DEFAULT, "查看实时下载数据及更多推广工具"), new C1452450nn6(5000L, 1000L, 1, PageSessionHandleDelay.DEFAULT, "查看实时下载数据及更多推广工具"));
    }
}
