package X;

import android.content.Context;
import com.bytedance.ug.sdk.luckycat.offline.ILuckyCatGeckoClientManager;

/* renamed from: X.0g5P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1156280g5P extends AbstractC1152860fzt<ILuckyCatGeckoClientManager> implements ILuckyCatGeckoClientManager {
    public static final C1156280g5P b = new C1156280g5P();

    @Override // X.AbstractC1152860fzt
    public final String LJ() {
        return "com.bytedance.ug.sdk.luckycat.offline.LuckyCatGeckoClientManager";
    }

    @Override // com.bytedance.ug.sdk.luckycat.offline.ILuckyCatGeckoClientManager
    public final C1156270g5O getDefaultGeckoConfigInfo() {
        ILuckyCatGeckoClientManager iLuckyCatGeckoClientManagerLIZ = LIZ();
        if (iLuckyCatGeckoClientManagerLIZ != null) {
            return iLuckyCatGeckoClientManagerLIZ.getDefaultGeckoConfigInfo();
        }
        return null;
    }

    @Override // com.bytedance.ug.sdk.luckycat.offline.ILuckyCatGeckoClientManager
    public final void initDefaultGeckoClient() {
        ILuckyCatGeckoClientManager iLuckyCatGeckoClientManagerLIZ = LIZ();
        if (iLuckyCatGeckoClientManagerLIZ != null) {
            iLuckyCatGeckoClientManagerLIZ.initDefaultGeckoClient();
        }
    }

    @Override // com.bytedance.ug.sdk.luckycat.offline.ILuckyCatGeckoClientManager
    public final String getDefaultGeckoKey() {
        String defaultGeckoKey;
        ILuckyCatGeckoClientManager iLuckyCatGeckoClientManagerLIZ = LIZ();
        if (iLuckyCatGeckoClientManagerLIZ != null && (defaultGeckoKey = iLuckyCatGeckoClientManagerLIZ.getDefaultGeckoKey()) != null) {
            return defaultGeckoKey;
        }
        return "";
    }

    @Override // com.bytedance.ug.sdk.luckycat.offline.ILuckyCatGeckoClientManager
    public final InterfaceC1156210g5I getGeckoClient(String str) {
        ILuckyCatGeckoClientManager iLuckyCatGeckoClientManagerLIZ = LIZ();
        if (iLuckyCatGeckoClientManagerLIZ != null) {
            return iLuckyCatGeckoClientManagerLIZ.getGeckoClient(str);
        }
        return null;
    }

    @Override // com.bytedance.ug.sdk.luckycat.offline.ILuckyCatGeckoClientManager
    public final String getGeckoBaseDir(Context context) {
        String geckoBaseDir;
        ILuckyCatGeckoClientManager iLuckyCatGeckoClientManagerLIZ = LIZ();
        if (iLuckyCatGeckoClientManagerLIZ != null && (geckoBaseDir = iLuckyCatGeckoClientManagerLIZ.getGeckoBaseDir(context)) != null) {
            return geckoBaseDir;
        }
        return "";
    }
}
