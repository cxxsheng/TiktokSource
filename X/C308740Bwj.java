package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bwj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C308740Bwj implements InterfaceC2359281HGx {
    public static final C308740Bwj a = new C308740Bwj();

    @Override // X.InterfaceC2359281HGx
    public final void A1() {
    }

    @Override // X.InterfaceC2359281HGx
    public final void LJJJLIIL() {
    }

    @Override // X.InterfaceC2359281HGx
    public final void f9(String eventName, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        switch (eventName.hashCode()) {
            case -1772881225:
                if (!eventName.equals("livesdk_live_duration_new")) {
                    return;
                }
                break;
            case -1115849514:
                if (!eventName.equals("livesdk_live_duration")) {
                    return;
                }
                break;
            case 479193863:
                if (!eventName.equals("livesdk_rec_live_play")) {
                    return;
                }
                break;
            case 1499179894:
                if (!eventName.equals("livesdk_live_play")) {
                    return;
                }
                break;
            case 1499265855:
                if (!eventName.equals("livesdk_live_show")) {
                    return;
                }
                break;
            default:
                return;
        }
        try {
            IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
            if (iHostBusiness == null || !iHostBusiness.hasPadContinus()) {
                return;
            }
            params.put("url_source", "app_continued");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.ut.pad46", "osenl", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
