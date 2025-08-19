package X;

import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import java.util.Map;

/* renamed from: X.0OKw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC621950OKw extends ECEventV3 {
    public AbstractC621950OKw(String str) {
        super(str);
        this.LIZJ.LIZJ("follow_status", C622130OLo.LJII());
    }

    public final void LJIIJ(String str) {
        C622160OLr c622160OLr;
        if (str != null && (c622160OLr = this.LIZJ) != null && c622160OLr.LIZ != null) {
            PageFinder pageFinderVia = PageFinder.via(str);
            Map<String, String> map = this.LIZJ.LIZ;
            EcomBcmTracker.appendEventParams(pageFinderVia, map);
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (entry.getKey() != null && !entry.getKey().isEmpty() && entry.getValue() != null) {
                        LIZLLL(entry.getKey(), entry.getValue().toString());
                    }
                }
            }
        }
    }

    public AbstractC621950OKw(C0OV6 c0ov6, String str) {
        super(c0ov6, str);
        this.LIZJ.LIZJ("follow_status", C622130OLo.LJII());
    }
}
