package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.bean.RestoreScene;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.impl.RecommendFeedRestoreService;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.util.FeedRestoreManager;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.aweme.video.simkit.BusinessPlayInterceptor;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0I2D, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I2D extends C0I2F implements IBinder.DeathRecipient {
    public IBinder a;
    public boolean b;
    public TransmitHandler c;
    public final C0I2E d = new BroadcastReceiver() { // from class: X.0I2E
        public AsyncContext _async_context;

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                LIZ(intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public final void LIZ(Intent intent) {
            Bundle extras;
            Bundle bundle;
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            if ("itgsa.intent.action.KILL".equals(intent.getAction()) && (extras = intent.getExtras()) != null && (bundle = extras.getBundle("common")) != null) {
                int i = bundle.getInt(MiPushMessage.KEY_NOTIFY_TYPE);
                int i2 = bundle.getInt(MiPushMessage.KEY_NOTIFY_ID);
                bundle.getString(MiPushCommandMessage.KEY_REASON);
                bundle.getString("action");
                IBinder binder = bundle.getBinder("callback");
                Bundle bundle2 = extras.getBundle(MiPushMessage.KEY_EXTRA);
                if (bundle2 != null) {
                    bundle2.getInt("heapAlloc");
                    bundle2.getInt("heapCapacity");
                    bundle2.getInt("pss");
                    if (binder != null) {
                        this.LIZ.getClass();
                        RecommendFeedRestoreService.LJII().LIZLLL(RestoreScene.SCENE_SYSTEM_NOTIFY);
                        FeedPlayProgressParam feedPlayProgressParam = FeedRestoreManager.c;
                        if (feedPlayProgressParam != null) {
                            BusinessPlayInterceptor.save(feedPlayProgressParam.LIZJ(), (long) (feedPlayProgressParam.LIZLLL() * (feedPlayProgressParam.LJFF() / 100.0f)));
                        }
                        C0I2D c0i2d = this.LIZ;
                        synchronized (c0i2d) {
                            if (c0i2d.a == null) {
                                try {
                                    c0i2d.a = binder;
                                    binder.linkToDeath(c0i2d, 0);
                                } catch (RemoteException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.sys3.not2.VivoSystemNotifyFeedRestore", "checkRemote", "android/os/RemoteException", ProfileManager.VERSION);
                                    c0i2d.a = null;
                                    return;
                                }
                            }
                        }
                        Bundle bundle3 = new Bundle();
                        bundle3.putString("reply", "handleReceived");
                        c0i2d.LIZ(i, i2, bundle3);
                    }
                }
            }
        }
    };

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        synchronized (this) {
            IBinder iBinder = this.a;
            if (iBinder != null) {
                try {
                    iBinder.unlinkToDeath(this, 0);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.sys3.not2.VivoSystemNotifyFeedRestore", "binderDied", "java/lang/Exception", ProfileManager.VERSION);
                }
                this.a = null;
            } else {
                this.a = null;
            }
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied(IBinder iBinder) {
        super.binderDied(iBinder);
    }

    public final void LIZ(int i, int i2, Bundle bundle) {
        synchronized (this) {
            IBinder iBinder = this.a;
            if (iBinder != null) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    try {
                        parcelObtain.writeInt(i);
                        parcelObtain.writeInt(i2);
                        parcelObtain.writeInt(0);
                        parcelObtain.writeBundle(bundle);
                        iBinder.transact(1, parcelObtain, parcelObtain2, 1);
                        parcelObtain2.readException();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.sys3.not2.VivoSystemNotifyFeedRestore", "reply", "java/lang/Exception", ProfileManager.VERSION);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
