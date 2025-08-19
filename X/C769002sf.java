package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.main.HomepageAppEventMonitorApiImpl;
import com.ss.android.ugc.aweme.main.IHomepageAppEventMonitorApi;
import org.json.JSONObject;

/* renamed from: X.02sf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C769002sf implements IHomepageAppEventMonitorApi {
    public static final C769002sf LIZIZ = new C769002sf();
    public final /* synthetic */ IHomepageAppEventMonitorApi LIZ;

    @Override // com.ss.android.ugc.aweme.main.IHomepageAppEventMonitorApi
    public void onAppLogEvent(String str, JSONObject jSONObject) {
        this.LIZ.onAppLogEvent(str, jSONObject);
    }

    public C769002sf() {
        IHomepageAppEventMonitorApi iHomepageAppEventMonitorApiLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomepageAppEventMonitorApi.class, false);
        if (serviceFromMap != null) {
            iHomepageAppEventMonitorApiLIZ = (IHomepageAppEventMonitorApi) serviceFromMap;
        } else {
            iHomepageAppEventMonitorApiLIZ = HomepageAppEventMonitorApiImpl.LIZ();
        }
        this.LIZ = iHomepageAppEventMonitorApiLIZ;
    }
}
