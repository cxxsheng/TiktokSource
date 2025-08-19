package X;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.bpea.cert.token.TokenCert;

/* renamed from: X.0WW3, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WW3 {
    public static final SettingKey<Boolean> LIZ;
    public static final TokenCert LIZIZ;

    static {
        Boolean bool = Boolean.TRUE;
        LIZ = new SettingKey<>("change_hotsoon_permission_request_never_ask_dialog_message", "火山neverAskDialog权限弹窗文案修复", bool, bool);
        LIZIZ = TokenCert.with("bpea-permissionfragment_request_permission");
    }
}
