package X;

import Y.AConsumerS109S0100000_22;
import androidx.core.app.NotificationManagerCompat;
import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.notification.notificationsetting.api.NotificationSettingStatusApi;
import io.reactivex.Observable;
import java.lang.ref.SoftReference;
import java.util.LinkedList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS6S2100100_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aZJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C944180aZJ {
    public static final LinkedList<SoftReference<Runnable>> LIZ;

    @JvmStatic
    public static final long LIZ(long j) {
        return (j == 0 || j == 3 || j == 2 || j != 1) ? 1L : 3L;
    }

    static {
        C18567078w c18567078w = new C18567078w() { // from class: X.0aZK
            @Override // X.C18567078w, X.InterfaceC1269100j1N
            public final void LJ(boolean z, boolean z2) {
                if (z) {
                    return;
                }
                while (true) {
                    LinkedList<SoftReference<Runnable>> linkedList = C944180aZJ.LIZ;
                    LinkedList<SoftReference<Runnable>> linkedList2 = C944180aZJ.LIZ;
                    if (!linkedList2.isEmpty()) {
                        Runnable runnable = linkedList2.pop().get();
                        if (runnable != null) {
                            ThreadUtils.LIZ().postDelayed(runnable, 1000L);
                        }
                    } else {
                        return;
                    }
                }
            }
        };
        LIZ = new LinkedList<>();
        IHostApp iHostApp = (IHostApp) ServiceManager.getService(IHostApp.class);
        if (iHostApp != null) {
            iHostApp.registerLiveLifeCycleListener(c18567078w);
        }
    }

    @JvmStatic
    public static final void LIZIZ(long j, String uid, String str, InterfaceC944200aZL interfaceC944200aZL) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (j != 1 && j != 3) {
            if (interfaceC944200aZL != null) {
                interfaceC944200aZL.onFailure();
            }
        } else if (!NotificationManagerCompat.from(C442650HHg.LIZ()).areNotificationsEnabled() && j == 1) {
            if (interfaceC944200aZL != null) {
                interfaceC944200aZL.onFailure();
            }
        } else {
            NotificationSettingStatusApi notificationSettingStatusApi = (NotificationSettingStatusApi) LiveClient.get().getService(NotificationSettingStatusApi.class);
            uid.toString();
            Observable<C941030aUE<C944220aZN>> observableUpdateFollowPushStatus = notificationSettingStatusApi.updateFollowPushStatus(uid, uid, (int) j);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            observableUpdateFollowPushStatus.compose(new C945080aal()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS6S2100100_22(j, uid, str, interfaceC944200aZL, 0), 71), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(interfaceC944200aZL, 186), 71));
        }
    }
}
