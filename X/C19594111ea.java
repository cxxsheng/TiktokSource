package X;

import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.ArrayList;

/* renamed from: X.11ea, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19594111ea extends SettingKey<C19593611eV> {
    public static final C19594111ea LIZ = new C19594111ea();

    public C19594111ea() {
        super("live_gamecp_install_custom_install_config", "安装页面定制配置", new C19593611eV(new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), ImSdkSlowDbOpCostLimitSettings.DEFAULT, 1000L, 1000L, 500L, true, 1000L, PageSessionHandleDelay.DEFAULT, true, 5000L, PageSessionHandleDelay.DEFAULT, 30, true, true, true, true, true), new C19593611eV(new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), ImSdkSlowDbOpCostLimitSettings.DEFAULT, 1000L, 1000L, 500L, true, 1000L, PageSessionHandleDelay.DEFAULT, true, 5000L, PageSessionHandleDelay.DEFAULT, 30, true, true, true, true, true));
    }
}
