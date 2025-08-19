package X;

import com.bytedance.bdp.appbase.base.abtest.BdpAbTestService;
import com.bytedance.bdp.appbase.settings.BdpInnerSettingsHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11Fp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19512611Fp implements BdpAbTestService {
    @Override // com.bytedance.bdp.appbase.base.abtest.BdpAbTestService
    public final JSONObject getBdpSettings(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return BdpInnerSettingsHelper.getMiniAppSettings(key);
    }
}
