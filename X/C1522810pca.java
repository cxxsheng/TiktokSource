package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.openplatform_ofg_api.jsbridge.entity.InvokeStatus;
import com.ss.android.ugc.aweme.openplatform_ofg_impl.jsbridge.service.OpenForGoodJsbServiceImpl;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pca, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522810pca {
    public final C1522820pcb LIZ;

    public C1522810pca(C1522820pcb processor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        this.LIZ = processor;
    }

    public final boolean LIZIZ(String url, String methodName) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        boolean zIsEnable = OpenForGoodJsbServiceImpl.LJII().isEnable();
        C785080UkB c785080UkB = C785090UkC.LIZ;
        SettingsManager settingsManager = SettingsManager.getInstance();
        C785080UkB c785080UkB2 = C785090UkC.LIZ;
        C785080UkB c785080UkB3 = (C785080UkB) settingsManager.getValueSafely("open_for_good_jsb_interceptor_config", C785080UkB.class, c785080UkB2);
        if (c785080UkB3 != null) {
            c785080UkB2 = c785080UkB3;
        }
        if (c785080UkB2.LIZ() && zIsEnable) {
            C703402i5.LIZJ("CommonJsbAuthenticator", "ofg jsb intercept is enable");
            if (Intrinsics.areEqual(methodName, "openConfig")) {
                C703402i5.LIZJ("CommonJsbAuthenticator", "is open config method");
                return true;
            }
            if (this.LIZ.shouldIntercept(url)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final C1522860pcf LIZ(String url, String methodName, JSONObject params) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(params, "params");
        if (Intrinsics.areEqual(methodName, "openConfig")) {
            C703402i5.LIZJ("CommonJsbAuthenticator", "can invoke: white jsb");
            return new C1522860pcf(InvokeStatus.CAN_INVOKE, 0);
        }
        C785080UkB c785080UkB = C785090UkC.LIZ;
        SettingsManager settingsManager = SettingsManager.getInstance();
        C785080UkB c785080UkB2 = C785090UkC.LIZ;
        C785080UkB c785080UkB3 = (C785080UkB) settingsManager.getValueSafely("open_for_good_jsb_interceptor_config", C785080UkB.class, c785080UkB2);
        if (c785080UkB3 != null) {
            c785080UkB2 = c785080UkB3;
        }
        List<String> listLIZIZ = c785080UkB2.LIZIZ();
        if (listLIZIZ != null && listLIZIZ.contains(methodName)) {
            return new C1522860pcf(InvokeStatus.CAN_INVOKE, 0);
        }
        return this.LIZ.LIZIZ(url, methodName, params);
    }
}
