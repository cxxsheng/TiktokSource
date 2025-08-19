package X;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import android.os.RemoteException;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.ar.core.exceptions.FatalException;
import com.google.ar.core.u;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.19vb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class RunnableC21738019vb implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Activity a;
    public final /* synthetic */ C21739319vo b;
    public final /* synthetic */ C21738919vk c;

    public RunnableC21738019vb(C21738919vk c21738919vk, Activity activity, C21739319vo c21739319vo) {
        this.c = c21738919vk;
        this.a = activity;
        this.b = c21739319vo;
    }

    public static String LIZ(ApplicationInfo applicationInfo) {
        if (HeliosOptimize.shouldSkip(101319, applicationInfo)) {
            return applicationInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101319, applicationInfo, objArr)) {
            return applicationInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(-276406467);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = applicationInfo.packageName;
        heliosApiHook.postInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, str, extraInfo, true);
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.19vm] */
    @Override // java.lang.Runnable
    public final void run() {
        try {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            InterfaceC21737819vZ interfaceC21737819vZ = this.c.LIZJ;
            String strLIZ = LIZ(this.a.getApplicationInfo());
            Bundle bundle = new Bundle();
            bundle.putCharSequence("package.name", "com.google.ar.core");
            interfaceC21737819vZ.LLIILZL(strLIZ, Collections.singletonList(bundle), new Bundle(), new AbstractBinderC21738619vh() { // from class: X.19vm
                @Override // X.InterfaceC21738719vi
                public final void LJIIIIZZ(Bundle bundle2) {
                }

                @Override // X.InterfaceC21738719vi
                public final void LJIIIZ(Bundle bundle2) throws IntentSender.SendIntentException {
                    if (atomicBoolean.getAndSet(true)) {
                        return;
                    }
                    int i = bundle2.getInt("error.code", -100);
                    int i2 = bundle2.getInt("install.status", 0);
                    if (i2 == 4) {
                        this.b.b.LIZ(u.COMPLETED);
                        return;
                    }
                    if (i != 0) {
                        RunnableC21738019vb runnableC21738019vb = this.b;
                        C21738919vk.LJFF(runnableC21738019vb.a, runnableC21738019vb.b);
                        return;
                    }
                    if (bundle2.containsKey("resolution.intent")) {
                        RunnableC21738019vb runnableC21738019vb2 = this.b;
                        Activity activity = runnableC21738019vb2.a;
                        C21739319vo c21739319vo = runnableC21738019vb2.b;
                        PendingIntent pendingIntent = (PendingIntent) bundle2.getParcelable("resolution.intent");
                        if (pendingIntent != null) {
                            try {
                                activity.startIntentSenderForResult(pendingIntent.getIntentSender(), 1234, new Intent(activity, activity.getClass()), 0, 0, 0);
                                return;
                            } catch (IntentSender.SendIntentException e) {
                                c21739319vo.LIZIZ(new FatalException("Installation Intent failed", e));
                                return;
                            }
                        }
                        c21739319vo.LIZIZ(new FatalException("Installation intent failed to unparcel."));
                        return;
                    }
                    if (i2 != 10) {
                        switch (i2) {
                            case 1:
                            case 2:
                            case 3:
                                this.b.b.LIZ(u.ACCEPTED);
                                break;
                            case 4:
                                this.b.b.LIZ(u.COMPLETED);
                                break;
                            case 5:
                                this.b.b.LIZIZ(new FatalException("Unexpected FAILED install status without error."));
                                break;
                            case 6:
                                this.b.b.LIZ(u.CANCELLED);
                                break;
                            default:
                                C21739319vo c21739319vo2 = this.b.b;
                                StringBuilder sb = new StringBuilder(38);
                                sb.append("Unexpected install status: ");
                                sb.append(i2);
                                c21739319vo2.LIZIZ(new FatalException(sb.toString()));
                                break;
                        }
                        return;
                    }
                    this.b.b.LIZIZ(new FatalException("Unexpected REQUIRES_UI_INTENT install status without an intent."));
                }
            });
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName1(transmitHandler, "ad_run");
            transmitHandler.postDelayed(new Runnable() { // from class: X.19vc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!atomicBoolean.getAndSet(true)) {
                        RunnableC21738019vb runnableC21738019vb = this.b;
                        C21738919vk.LJFF(runnableC21738019vb.a, runnableC21738019vb.b);
                    }
                }
            }, PageSessionHandleDelay.DEFAULT);
        } catch (RemoteException unused) {
            C21738919vk.LJFF(this.a, this.b);
        }
    }
}
