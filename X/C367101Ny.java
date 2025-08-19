package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("gone_view_on_demand_white_list")
/* renamed from: X.01Ny, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C367101Ny {

    @Group(isDefault = true, value = "默认配置")
    public static final String[] LIZ = new String[0];

    @JvmStatic
    public static final void LIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).storeStringArray("gone_view_on_demand_white_list_config", (String[]) ABManager.getInstance().getValueSafely(true, "gone_view_on_demand_white_list", 31744, LIZ));
    }
}
