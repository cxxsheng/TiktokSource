package X;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.services.apm.api.IActivityLifeObserver;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Al1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C276000Al1 implements IActivityLifeObserver {
    public final TransmitHandler a;
    public RunnableC275990Al0 b;

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onActivityPause(Activity activity) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onActivityResume(Activity activity) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onActivityStarted(Activity activity) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onChange(Activity activity, Fragment fragment) {
    }

    public C276000Al1() {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "FrontBackObserver_<init>_mHandler");
        this.a = transmitHandler;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.0Al0, java.lang.Runnable] */
    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onBackground(Activity activity) {
        if (LiveInfraSettingKeys.LIVE_ANIMATION_LEAK.getValue().giftTray) {
            RxBus.LIZJ().LIZ(new C06KR(true, 128));
        }
        C276010Al2 value = C276020Al3.LIZ.getValue();
        if (value.LIZ) {
            int i = value.LIZIZ;
            if (i == 0) {
                RxBus.LIZJ().LIZ(new C06KR(true, 16));
            } else {
                if (i <= 0) {
                    return;
                }
                ?? r3 = new Runnable() { // from class: X.0Al0
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        RxBus.LIZJ().LIZ(new C06KR(true, 16));
                        this.a.b = null;
                    }
                };
                this.b = r3;
                this.a.postDelayed(r3, i);
            }
        }
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onFront(Activity activity) {
        if (LiveInfraSettingKeys.LIVE_ANIMATION_LEAK.getValue().giftTray) {
            RxBus.LIZJ().LIZ(new C06KR(false, 128));
        }
        C276010Al2 value = C276020Al3.LIZ.getValue();
        if (value.LIZ) {
            RunnableC275990Al0 runnableC275990Al0 = this.b;
            if (runnableC275990Al0 != null) {
                QmiHandler.removeCallbacks2(this.a, runnableC275990Al0);
            } else {
                if (value.LIZJ) {
                    return;
                }
                RxBus.LIZJ().LIZ(new C06KR(false, 16));
            }
        }
    }
}
