package X;

import android.text.TextUtils;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.IAdInterceptor;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.model.GameAdModel;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1CDC, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CDC {
    public final C1CDD LIZ = new C1CDD(this);
    public final List<IAdInterceptor> LIZIZ = new ArrayList();

    public final void LIZIZ(GameAdModel gameAdModel, String str) {
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            IAdInterceptor iAdInterceptor = (IAdInterceptor) it.next();
            if (iAdInterceptor.getAdType().equals(str)) {
                iAdInterceptor.onAdCreate(new GameAdModel(gameAdModel));
                return;
            }
        }
    }

    public final boolean LIZ(GameAdModel gameAdModel, AdCallback adCallback) {
        if (TextUtils.equals(gameAdModel.type, "destroy")) {
            C1CDD c1cdd = this.LIZ;
            Iterator it = ((ConcurrentHashMap) c1cdd.LIZ).entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                IAdInterceptor iAdInterceptor = (IAdInterceptor) ((Map.Entry) it.next()).getValue();
                if (iAdInterceptor.getAdType().equals("ad_banner_type")) {
                    iAdInterceptor.onAdDestroy(new GameAdModel(gameAdModel));
                    break;
                }
            }
            c1cdd.cleanInterceptor("ad_banner_type");
        }
        if (TextUtils.equals(gameAdModel.type, "create")) {
            LIZIZ(gameAdModel, "ad_banner_type");
        }
        if (!TextUtils.equals(gameAdModel.type, TrackLoadSettingsAtom.TYPE) && !TextUtils.equals(gameAdModel.type, "create") && !TextUtils.equals(gameAdModel.type, "destroy")) {
            return this.LIZ.operate(gameAdModel, adCallback, "ad_banner_type");
        }
        return false;
    }
}
