package X;

import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.info.ECHostDeviceInfoService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O4A, reason: invalid class name */
/* loaded from: classes7.dex */
public abstract class C0O4A {
    public static final String LIZLLL = C0NFX.LIZ();
    public final String LIZ;
    public final HashMap<String, String> LIZIZ;
    public final HashMap<String, String> LIZJ;

    public abstract void LJ();

    public final void LJI() {
        InterfaceC344160DUl.LIZ.getClass();
        C0DPF c0dpf = C344140DUj.LIZIZ;
        LIZJ("data_type", "commerce_data", c0dpf);
        LIZJ("EVENT_ORIGIN_FEATURE", "TEMAI", c0dpf);
        ECHostDeviceInfoService eCHostDeviceInfoService = ECHostDeviceInfoService.INSTANCE;
        LIZJ("ecom_fold_type", String.valueOf(eCHostDeviceInfoService.getFoldType()), c0dpf);
        LIZJ("ecom_fold_status", String.valueOf(eCHostDeviceInfoService.getFoldStatus()), c0dpf);
        LJ();
        this.LIZIZ.putAll(this.LIZJ);
        Task.callInBackground(new Callable() { // from class: X.0H61
            @Override // java.util.concurrent.Callable
            public final Object call() {
                try {
                    C0O4A c0o4a = this.a;
                    TrackerAttributionWrapper.LIZJ(c0o4a.LIZ, "com.ss.android.ugc.aweme.commerce.sdk.events.BaseMetricsEvent", "com.ss.android.ugc.aweme.commerce.sdk.events.BaseMetricsEvent$post$1", "call", "()Ljava/lang/Object;", "0", c0o4a.LIZIZ);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.eve1.BaseMetricsEvent$post$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                    return 0;
                }
            }
        });
    }

    public final void LIZ(Map extraParams) {
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        this.LIZJ.putAll(extraParams);
    }

    public C0O4A(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ = event;
        this.LIZIZ = new HashMap<>();
        this.LIZJ = new HashMap<>();
    }

    public static String LJII(Integer num) {
        if (num != null) {
            if (num.intValue() == 3) {
                return "recommend";
            }
            if (num.intValue() != 1 && num.intValue() == 2) {
                return "new";
            }
            return LiveAudienceAvatarConfig.DEFAULT;
        }
        return LiveAudienceAvatarConfig.DEFAULT;
    }

    public final void LIZLLL(Map<String, String> values) {
        Intrinsics.checkNotNullParameter(values, "values");
        for (Map.Entry<String, String> entry : values.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            InterfaceC344160DUl.LIZ.getClass();
            LIZJ(key, value, C344140DUj.LIZIZ);
        }
    }

    public final void LIZIZ(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        InterfaceC344160DUl.LIZ.getClass();
        LIZJ(key, str, C344140DUj.LIZIZ);
    }

    public static String LJFF(Integer num, String str) {
        if (num != null && num.intValue() != -1) {
            String curUserId = AccountProxyService.userService().getCurUserId();
            if (str == null || !Intrinsics.areEqual(curUserId, str)) {
                if (num.intValue() != 1 && num.intValue() != 2) {
                    return "0";
                }
                return ProfileManager.VERSION;
            }
            return null;
        }
        return null;
    }

    public final void LIZJ(String key, String str, InterfaceC344160DUl rule) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(rule, "rule");
        if (str != null) {
            this.LIZIZ.put(key, rule.LIZ(str));
        }
    }
}
