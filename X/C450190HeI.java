package X;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.event.BaseSignalReceiver;
import com.bytedance.push.event.sync.SmpSignalReceiver;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.huawei.hmf.tasks.OnFailureListener;
import com.huawei.hmf.tasks.OnSuccessListener;
import com.huawei.hmf.tasks.Task;
import com.huawei.hms.kit.awareness.Awareness;
import com.huawei.hms.kit.awareness.barrier.AwarenessBarrier;
import com.huawei.hms.kit.awareness.barrier.BarrierUpdateRequest;
import com.huawei.hms.kit.awareness.barrier.HeadsetBarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0HeI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C450190HeI extends AbstractC450020He1 {
    public long c;
    public C450290HeS e;
    public Context f;
    public final Map<Integer, String> d = new HashMap();
    public volatile int g = 0;

    @Override // X.AbstractC450020He1
    public final String LJJ() {
        return "headset_status";
    }

    @Override // X.AbstractC450020He1
    public final void LJJIII() {
        super.LJJIII();
        if (Build.VERSION.SDK_INT >= 24 && C0HI4.LJIIIIZZ()) {
            LJJIIJ(C0HAY.LIZ, "headset.connecting.barrier");
            LJJIIJ(C0HAY.LIZ, "headset.connected.barrier");
        }
    }

    public final boolean LJJIIJZLJL() {
        List<C450090He8> listLIZ;
        if (this.a != null && this.e != null) {
            return true;
        }
        C0HZB.LIZIZ().getClass();
        C448350HbK c448350HbKLJJJJLL = C0HZB.LIZLLL().LJJJJLL();
        if (c448350HbKLJJJJLL != null && (listLIZ = c448350HbKLJJJJLL.LIZ()) != null) {
            for (C450090He8 c450090He8 : listLIZ) {
                if (TextUtils.equals(c450090He8.LIZ, "headset_status")) {
                    this.a = c450090He8;
                    this.e = new C450290HeS(c450090He8.LJ);
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0185  */
    @Override // X.AbstractC450020He1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJI(android.content.Intent r20) {
        /*
            Method dump skipped, instructions count: 726
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C450190HeI.LJJI(android.content.Intent):void");
    }

    public final void LJJIIJ(Context context, final String str) {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[deleteBarrier]barrierLabel:");
            sb.append(str);
            C0HZA.LIZIZ("HeadSetReporterAdapter", StringBuilderCache.release(sb));
            BarrierUpdateRequest.Builder builder = new BarrierUpdateRequest.Builder();
            builder.deleteBarrier(str);
            BarrierUpdateRequest barrierUpdateRequestBuild = builder.build();
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            Task<Void> taskUpdateBarriers = Awareness.getBarrierClient(context).updateBarriers(barrierUpdateRequestBuild);
            taskUpdateBarriers.addOnSuccessListener(new OnSuccessListener<Void>() { // from class: X.0HeV
                @Override // com.huawei.hmf.tasks.OnSuccessListener
                public final void onSuccess(Void r3) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[deleteBarrier]delete barrier success,barrierLabel:");
                    sb2.append(str);
                    C0HZA.LIZIZ("HeadSetReporterAdapter", StringBuilderCache.release(sb2));
                    countDownLatch.countDown();
                }
            });
            taskUpdateBarriers.addOnFailureListener(new OnFailureListener() { // from class: X.0HeT
                @Override // com.huawei.hmf.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[deleteBarrier]delete barrier failed for ");
                    sb2.append(str);
                    sb2.append(" ");
                    C0HZA.LJFF("HeadSetReporterAdapter", StringBuilderCache.release(sb2), exc);
                    countDownLatch.countDown();
                }
            });
            countDownLatch.await(5000L, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.ev.sy.ada.HeadSetReporterAdapter", "deleteBarrier", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("error when deleteBarrier for ");
            sb2.append(str);
            sb2.append(" ,reason ");
            C0HZA.LJFF("HeadSetReporterAdapter", StringBuilderCache.release(sb2), th);
        }
    }

    @Override // X.AbstractC450020He1
    public final void LJJII(String str, C450090He8 c450090He8) {
        Intent intent;
        super.LJJII(str, c450090He8);
        this.f = C0HAY.LIZ;
        ((HashMap) this.d).put(0, "not_connect");
        ((HashMap) this.d).put(1, "connecting");
        ((HashMap) this.d).put(2, "connected");
        this.e = new C450290HeS(c450090He8.LJ);
        BaseSignalReceiver baseSignalReceiver = new BaseSignalReceiver() { // from class: X.0Hec
            public AsyncContext _async_context;
        };
        IntentFilter intentFilter = new IntentFilter();
        if (C0HI4.LJIIIIZZ() && TextUtils.equals(this.e.LIZIZ, "awareness")) {
            C0HZA.LIZIZ("HeadSetReporterAdapter", "[startSignalReport]listenByAwareness");
            try {
                if (((ArrayList) this.e.LIZJ).isEmpty()) {
                    C0HZA.LIZIZ("HeadSetReporterAdapter", "[listenByAwareness]do nothing because listenTypeList is empty");
                } else if (Build.VERSION.SDK_INT >= 24) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.f.getPackageName());
                    sb.append(".HEADSET_BARRIER_RECEIVER_ACTION");
                    String strRelease = StringBuilderCache.release(sb);
                    if (!TextUtils.isEmpty(this.e.LIZ)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[listenByAwareness]use settings intent:");
                        sb2.append(this.e.LIZ);
                        C0HZA.LIZIZ("HeadSetReporterAdapter", StringBuilderCache.release(sb2));
                        intent = Intent.parseUri(this.e.LIZ, 0);
                        intent.setPackage(this.f.getPackageName());
                        intent.setComponent(new ComponentName(this.f, (Class<?>) SmpSignalReceiver.class));
                    } else {
                        C0HZA.LIZIZ("HeadSetReporterAdapter", "[listenByAwareness]use local intent");
                        intent = new Intent(strRelease);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.f, new BaseSignalReceiver() { // from class: X.0Hec
                            public AsyncContext _async_context;
                        }, new IntentFilter(strRelease));
                    }
                    intent.putExtra("signal_name", "headset_status");
                    intent.putExtra("trigger_scene", this.b);
                    if (((ArrayList) this.e.LIZJ).contains("connecting")) {
                        LJJIIZI("headset.connecting.barrier", HeadsetBarrier.connecting(), PendingIntent.getBroadcast(this.f, (int) (System.currentTimeMillis() % 2147483647L), intent, 134217728));
                    }
                    if (((ArrayList) this.e.LIZJ).contains("connected")) {
                        LJJIIZI("headset.connected.barrier", HeadsetBarrier.keeping(1), PendingIntent.getBroadcast(this.f, (int) (System.currentTimeMillis() % 2147483647L), intent, 134217728));
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pus.ev.sy.ada.HeadSetReporterAdapter", "listenByAwareness", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[listenByAwareness]add barrier exception:");
                sb3.append(th.getLocalizedMessage());
                C0HZA.LJ("HeadSetReporterAdapter", StringBuilderCache.release(sb3));
            }
        } else {
            C0HZA.LIZIZ("HeadSetReporterAdapter", "[startSignalReport]listenByAndroidBroadcast");
            intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
            intentFilter.addAction("android.intent.action.HEADSET_PLUG");
            Intent intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.f, baseSignalReceiver, intentFilter);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[startSignalReport]finished register receiver:");
            sb4.append(intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver);
            C0HZA.LIZIZ("HeadSetReporterAdapter", StringBuilderCache.release(sb4));
        }
        this.c = System.currentTimeMillis();
    }

    public final void LJJIIZ(String str, String str2, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[reportSignalNow]triggerScene:");
        sb.append(str);
        sb.append(" actionType:");
        sb.append(str2);
        C0HZA.LIZIZ("HeadSetReporterAdapter", StringBuilderCache.release(sb));
        if (z) {
            synchronized (this) {
                this.g++;
            }
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "HeadSetReporterAdapter_reportSignalNow_handler");
        transmitHandler.post(new RunnableC450270HeQ(this, str2, str, z));
    }

    public final void LJJIIZI(final String str, AwarenessBarrier awarenessBarrier, PendingIntent pendingIntent) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[updateBarriers]targetBarrier:");
        sb.append(awarenessBarrier);
        sb.append(" barrierLabel:");
        sb.append(str);
        C0HZA.LIZIZ("HeadSetReporterAdapter", StringBuilderCache.release(sb));
        BarrierUpdateRequest.Builder builder = new BarrierUpdateRequest.Builder();
        builder.addBarrier(str, awarenessBarrier, pendingIntent);
        Task<Void> taskUpdateBarriers = Awareness.getBarrierClient(this.f).updateBarriers(builder.build());
        taskUpdateBarriers.addOnSuccessListener(new OnSuccessListener<Void>() { // from class: X.0HeZ
            @Override // com.huawei.hmf.tasks.OnSuccessListener
            public final void onSuccess(Void r3) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[updateBarriers]add barrier success，barrierLabel:");
                sb2.append(str);
                C0HZA.LIZIZ("HeadSetReporterAdapter", StringBuilderCache.release(sb2));
            }
        });
        taskUpdateBarriers.addOnFailureListener(new OnFailureListener() { // from class: X.0HeX
            @Override // com.huawei.hmf.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[updateBarriers]add barrier failed，barrierLabel:");
                sb2.append(str);
                sb2.append(" exception:");
                sb2.append(exc.getLocalizedMessage());
                C0HZA.LJ("HeadSetReporterAdapter", StringBuilderCache.release(sb2));
            }
        });
    }
}
