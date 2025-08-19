package X;

import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;

/* renamed from: X.0zzQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1921370zzQ extends SettingKey<C1921390zzS> {
    public static final C1921370zzQ LIZ = new C1921370zzQ();

    public C1921370zzQ() {
        super("live_gamecp_patch_update_config", "增量更新配置", new C1921390zzS(Boolean.TRUE, new ArrayList(), Boolean.TRUE, true, Float.valueOf(0.9f), Boolean.TRUE, 60000L, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, 30, 3, Long.valueOf(Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL), Boolean.TRUE), new C1921390zzS(Boolean.TRUE, new ArrayList(), Boolean.TRUE, true, Float.valueOf(0.9f), Boolean.TRUE, 60000L, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, 30, 3, Long.valueOf(Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL), Boolean.TRUE));
    }
}
