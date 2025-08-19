package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("applog_network_api_opt")
/* renamed from: X.01Bj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C334401Bj extends AbstractC392601Xt {
    public static final C334401Bj LIZ = new C334401Bj();

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final String kevaKey() {
        return "applog_network_api_opt";
    }

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final Integer abValue() {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "applog_network_api_opt", 31744, 0));
    }
}
