package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commerce.sdk.service.live.ECLiveDeviceInfoImpl;
import com.ss.android.ugc.aweme.commerce.service.live.IECLiveDeviceInfoService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OKp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC621880OKp<T> {
    public final String LIZ;
    public final HashMap<String, String> LIZIZ;

    public final void LIZLLL() {
        Worker.postWorker(new Runnable(this) { // from class: X.0OKq
            public CallbackRunnable _d_p;
            public final /* synthetic */ AbstractC621880OKp<T> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                IECLiveDeviceInfoService iECLiveDeviceInfoServiceLIZ;
                try {
                    AbstractC621880OKp<T> abstractC621880OKp = this.a;
                    abstractC621880OKp.LIZJ("is_saas", ProfileManager.VERSION);
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IECLiveDeviceInfoService.class, false);
                    if (serviceFromMap != null) {
                        iECLiveDeviceInfoServiceLIZ = (IECLiveDeviceInfoService) serviceFromMap;
                    } else {
                        iECLiveDeviceInfoServiceLIZ = ECLiveDeviceInfoImpl.LIZ();
                    }
                    abstractC621880OKp.LIZJ("ecom_fold_type", String.valueOf(iECLiveDeviceInfoServiceLIZ.getFoldType()));
                    abstractC621880OKp.LIZJ("ecom_fold_status", String.valueOf(iECLiveDeviceInfoServiceLIZ.getFoldStatus()));
                    AbstractC621880OKp<T> abstractC621880OKp2 = this.a;
                    TrackerAttributionWrapper.LIZJ(abstractC621880OKp2.LIZ, "com.ss.android.ugc.aweme.search.common.base.BaseMetricsEvent", "com.ss.android.ugc.aweme.search.common.base.BaseMetricsEvent$post$mobJob$1", "run", "()V", "0", abstractC621880OKp2.LIZIZ);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.ba.BaseMetricsEvent$post$mobJob$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        });
    }

    public AbstractC621880OKp(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ = event;
        this.LIZIZ = new HashMap<>();
    }

    public final void LIZ(String str) {
        try {
            Map map = (Map) GsonUtil.getGson().fromJson(str, new TypeToken<Map<String, ? extends Object>>() { // from class: X.01Tq
            }.getType());
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    LIZJ((String) entry.getKey(), entry.getValue().toString());
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.ba.BaseMetricsEvent", "addJsonMap", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LIZIZ(Map map) {
        if (map == null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            if (entry.getKey() instanceof String) {
                if (value instanceof String) {
                    LIZJ(String.valueOf(entry.getKey()), (String) value);
                } else {
                    LIZJ(String.valueOf(entry.getKey()), GsonProtectorUtils.toJson(GsonUtil.getGson(), value));
                }
            }
        }
    }

    public final void LIZJ(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null && str.length() != 0) {
            this.LIZIZ.put(key, str);
        }
    }
}
