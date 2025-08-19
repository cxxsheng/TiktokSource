package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.hamlet.impl.cache.HamletCacheManager;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.12Du, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19762712Du implements InterfaceC1757820vjd {
    public final /* synthetic */ InterfaceC1757820vjd LIZ;

    @Override // X.InterfaceC1757820vjd
    public final void onCancel(String str) {
    }

    public C19762712Du(InterfaceC1757820vjd interfaceC1757820vjd) {
        this.LIZ = interfaceC1757820vjd;
    }

    @Override // X.InterfaceC1757820vjd
    public final void LIZ(int i, int i2, String str, boolean z) {
        InterfaceC1757820vjd interfaceC1757820vjd = this.LIZ;
        if (interfaceC1757820vjd != null) {
            interfaceC1757820vjd.LIZ(i, i2, str, z);
        }
        if (str != null) {
            Map<HamletCacheManager.ResType, AbstractC19801112So> map = HamletCacheManager.LIZ;
            HamletCacheManager.LJIIIZ("snapshot", str, HamletCacheManager.ResType.MEDIA);
        }
        String strLIZJ = C12R8.LIZJ();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", z);
        jSONObject.put("width", i);
        jSONObject.put("height", i2);
        jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
        WorldTechMonitor.containerFlow(0L, "snapshotResult", strLIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }
}
