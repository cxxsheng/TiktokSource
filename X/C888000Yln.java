package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.detail.arch.EzSingletonManager;
import com.ss.android.ugc.aweme.discover.utils.SafeEventBusWrapper;
import com.ss.android.ugc.aweme.mix.model.MixVideoParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yln, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C888000Yln extends SafeEventBusWrapper {
    public static final C888000Yln LIZJ = new C888000Yln();

    public final void LJ() {
        LIZJ.LIZ(new InterfaceC888300YmH<C871930Y2i>() { // from class: X.0Y4f
            @Override // X.InterfaceC888300YmH
            public final Class<C871930Y2i> LIZ() {
                return C871930Y2i.class;
            }

            @Override // X.InterfaceC888300YmH
            public void onReceiveVideoEvent(C871930Y2i event) {
                boolean zIsWatchedMonitor;
                String string;
                MixVideoParam mixVideoParam;
                Intrinsics.checkNotNullParameter(event, "event");
                if (!C860370XiK.LIZ) {
                    return;
                }
                Bundle bundle = event.LJII;
                if (bundle != null) {
                    zIsWatchedMonitor = bundle.getBoolean("videodetail_watched_monitor");
                } else {
                    zIsWatchedMonitor = false;
                }
                Bundle bundle2 = event.LJII;
                if (bundle2 != null) {
                    bundle2.getInt("adater_hash_code");
                }
                Bundle bundle3 = event.LJII;
                Object obj = null;
                if (bundle3 != null) {
                    string = bundle3.getString("EZ_SINGLETON_PAGE_KEY");
                } else {
                    string = null;
                }
                Map<String, Object> map = EzSingletonManager.INSTANCE.getSingletonMapForKey().get(string);
                if (map != null) {
                    obj = map.get("mix_video_list_params");
                }
                if ((obj instanceof MixVideoParam) && (mixVideoParam = (MixVideoParam) obj) != null) {
                    zIsWatchedMonitor = mixVideoParam.isWatchedMonitor();
                    mixVideoParam.getAdapterHashCode();
                }
                if (!zIsWatchedMonitor) {
                    return;
                }
                int i = event.LIZJ;
                if (i != 4) {
                    if (i == 7) {
                        EventBusWrapper.post(new C872010Y2q());
                    }
                } else {
                    if (event.LIZIZ <= C871990Y2o.LIZ.getWatchedMonitorDuration()) {
                        return;
                    }
                    EventBusWrapper.post(new C872010Y2q());
                }
            }
        });
    }
}
