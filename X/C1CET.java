package X;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.os.ResultReceiver;
import android.text.TextUtils;
import androidx.media.MediaBrowserServiceCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* renamed from: X.1CET, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CET extends TransmitHandler {
    public final C1CEU r;

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LJI(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public C1CET(MediaBrowserServiceCompat mediaBrowserServiceCompat) {
        this.r = new C1CEU(mediaBrowserServiceCompat);
    }

    public final void LJII(Runnable runnable) {
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(getLooper())) {
            runnable.run();
        } else {
            post(runnable);
        }
    }

    public final void LJI(Message message) {
        Bundle data = message.getData();
        switch (message.what) {
            case 1:
                final Bundle bundle = data.getBundle("data_root_hints");
                MediaSessionCompat.LIZ(bundle);
                final C1CEU c1ceu = this.r;
                final String string = data.getString("data_package_name");
                final int i = data.getInt("data_calling_pid");
                final int i2 = data.getInt("data_calling_uid");
                final C1CAP c1cap = new C1CAP(message.replyTo);
                if (c1ceu.LIZ.isValidPackage(string, i2)) {
                    c1ceu.LIZ.d.LJII(new Runnable() { // from class: X.1CEb
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws RemoteException {
                            IBinder iBinderLIZ = ((C1CAP) c1cap).LIZ();
                            c1ceu.LIZ.b.remove(iBinderLIZ);
                            C2231181CEf c2231181CEf = new C2231181CEf(c1ceu.LIZ, string, i, i2, bundle, c1cap);
                            MediaBrowserServiceCompat mediaBrowserServiceCompat = c1ceu.LIZ;
                            mediaBrowserServiceCompat.c = c2231181CEf;
                            MediaBrowserServiceCompat.BrowserRoot browserRootOnGetRoot = mediaBrowserServiceCompat.onGetRoot(string, i2, bundle);
                            c2231181CEf.f = browserRootOnGetRoot;
                            MediaBrowserServiceCompat mediaBrowserServiceCompat2 = c1ceu.LIZ;
                            mediaBrowserServiceCompat2.c = null;
                            if (browserRootOnGetRoot == null) {
                                try {
                                    ((C1CAP) c1cap).LIZJ(2, null);
                                    return;
                                } catch (RemoteException unused) {
                                    return;
                                }
                            }
                            try {
                                mediaBrowserServiceCompat2.b.put(iBinderLIZ, c2231181CEf);
                                iBinderLIZ.linkToDeath(c2231181CEf, 0);
                                if (c1ceu.LIZ.e != null) {
                                    C1CAQ c1caq = c1cap;
                                    c2231181CEf.f.getClass();
                                    MediaSessionCompat.Token token = c1ceu.LIZ.e;
                                    c2231181CEf.f.getClass();
                                    C1CAP c1cap2 = (C1CAP) c1caq;
                                    c1cap2.getClass();
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putInt("extra_service_version", 2);
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putString("data_media_item_id", null);
                                    bundle3.putParcelable("data_media_session_token", token);
                                    bundle3.putBundle("data_root_hints", bundle2);
                                    c1cap2.LIZJ(1, bundle3);
                                }
                            } catch (RemoteException unused2) {
                                c1ceu.LIZ.b.remove(iBinderLIZ);
                            }
                        }
                    });
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Package/uid mismatch: uid=");
                sb.append(i2);
                sb.append(" package=");
                sb.append(string);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            case 2:
                final C1CEU c1ceu2 = this.r;
                final C1CAP c1cap2 = new C1CAP(message.replyTo);
                c1ceu2.LIZ.d.LJII(new Runnable() { // from class: X.1CEd
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2231181CEf c2231181CEfRemove = c1ceu2.LIZ.b.remove(((C1CAP) c1cap2).LIZ());
                        if (c2231181CEfRemove != null) {
                            ((C1CAP) c2231181CEfRemove.d).LIZ().unlinkToDeath(c2231181CEfRemove, 0);
                        }
                    }
                });
                return;
            case 3:
                final Bundle bundle2 = data.getBundle("data_options");
                MediaSessionCompat.LIZ(bundle2);
                final C1CEU c1ceu3 = this.r;
                final String string2 = data.getString("data_media_item_id");
                final IBinder iBinderLIZ = C445490HSe.LIZ(data, "data_callback_token");
                final C1CAP c1cap3 = new C1CAP(message.replyTo);
                c1ceu3.LIZ.d.LJII(new Runnable() { // from class: X.1CEX
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2231181CEf c2231181CEf = c1ceu3.LIZ.b.get(((C1CAP) c1cap3).LIZ());
                        if (c2231181CEf == null) {
                            return;
                        }
                        c1ceu3.LIZ.addSubscription(string2, c2231181CEf, iBinderLIZ, bundle2);
                    }
                });
                return;
            case 4:
                final C1CEU c1ceu4 = this.r;
                final String string3 = data.getString("data_media_item_id");
                final IBinder iBinderLIZ2 = C445490HSe.LIZ(data, "data_callback_token");
                final C1CAP c1cap4 = new C1CAP(message.replyTo);
                c1ceu4.LIZ.d.LJII(new Runnable() { // from class: X.1CEZ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2231181CEf c2231181CEf = c1ceu4.LIZ.b.get(((C1CAP) c1cap4).LIZ());
                        if (c2231181CEf == null) {
                            return;
                        }
                        c1ceu4.LIZ.removeSubscription(string3, c2231181CEf, iBinderLIZ2);
                    }
                });
                return;
            case 5:
                final C1CEU c1ceu5 = this.r;
                final String string4 = data.getString("data_media_item_id");
                final ResultReceiver resultReceiver = (ResultReceiver) data.getParcelable("data_result_receiver");
                final C1CAP c1cap5 = new C1CAP(message.replyTo);
                c1ceu5.getClass();
                if (TextUtils.isEmpty(string4) || resultReceiver == null) {
                    return;
                }
                c1ceu5.LIZ.d.LJII(new Runnable() { // from class: X.1CEY
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2231181CEf c2231181CEf = c1ceu5.LIZ.b.get(((C1CAP) c1cap5).LIZ());
                        if (c2231181CEf == null) {
                            return;
                        }
                        c1ceu5.LIZ.performLoadItem(string4, c2231181CEf, resultReceiver);
                    }
                });
                return;
            case 6:
                final Bundle bundle3 = data.getBundle("data_root_hints");
                MediaSessionCompat.LIZ(bundle3);
                final C1CEU c1ceu6 = this.r;
                final C1CAP c1cap6 = new C1CAP(message.replyTo);
                final String string5 = data.getString("data_package_name");
                final int i3 = data.getInt("data_calling_pid");
                final int i4 = data.getInt("data_calling_uid");
                c1ceu6.LIZ.d.LJII(new Runnable() { // from class: X.1CEc
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws RemoteException {
                        IBinder iBinderLIZ3 = ((C1CAP) c1cap6).LIZ();
                        c1ceu6.LIZ.b.remove(iBinderLIZ3);
                        C2231181CEf c2231181CEf = new C2231181CEf(c1ceu6.LIZ, string5, i3, i4, bundle3, c1cap6);
                        c1ceu6.LIZ.b.put(iBinderLIZ3, c2231181CEf);
                        try {
                            iBinderLIZ3.linkToDeath(c2231181CEf, 0);
                        } catch (RemoteException unused) {
                        }
                    }
                });
                return;
            case 7:
                final C1CEU c1ceu7 = this.r;
                final C1CAP c1cap7 = new C1CAP(message.replyTo);
                c1ceu7.LIZ.d.LJII(new Runnable() { // from class: X.1CEa
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        IBinder iBinderLIZ3 = ((C1CAP) c1cap7).LIZ();
                        C2231181CEf c2231181CEfRemove = c1ceu7.LIZ.b.remove(iBinderLIZ3);
                        if (c2231181CEfRemove != null) {
                            iBinderLIZ3.unlinkToDeath(c2231181CEfRemove, 0);
                        }
                    }
                });
                return;
            case 8:
                final Bundle bundle4 = data.getBundle("data_search_extras");
                MediaSessionCompat.LIZ(bundle4);
                final C1CEU c1ceu8 = this.r;
                final String string6 = data.getString("data_search_query");
                final ResultReceiver resultReceiver2 = (ResultReceiver) data.getParcelable("data_result_receiver");
                final C1CAP c1cap8 = new C1CAP(message.replyTo);
                c1ceu8.getClass();
                if (TextUtils.isEmpty(string6) || resultReceiver2 == null) {
                    return;
                }
                c1ceu8.LIZ.d.LJII(new Runnable() { // from class: X.1CEV
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2231181CEf c2231181CEf = c1ceu8.LIZ.b.get(((C1CAP) c1cap8).LIZ());
                        if (c2231181CEf == null) {
                            return;
                        }
                        c1ceu8.LIZ.performSearch(string6, bundle4, c2231181CEf, resultReceiver2);
                    }
                });
                return;
            case 9:
                final Bundle bundle5 = data.getBundle("data_custom_action_extras");
                MediaSessionCompat.LIZ(bundle5);
                final C1CEU c1ceu9 = this.r;
                final String string7 = data.getString("data_custom_action");
                final ResultReceiver resultReceiver3 = (ResultReceiver) data.getParcelable("data_result_receiver");
                final C1CAP c1cap9 = new C1CAP(message.replyTo);
                c1ceu9.getClass();
                if (TextUtils.isEmpty(string7) || resultReceiver3 == null) {
                    return;
                }
                c1ceu9.LIZ.d.LJII(new Runnable() { // from class: X.1CEW
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2231181CEf c2231181CEf = c1ceu9.LIZ.b.get(((C1CAP) c1cap9).LIZ());
                        if (c2231181CEf == null) {
                            return;
                        }
                        c1ceu9.LIZ.performCustomAction(string7, bundle5, c2231181CEf, resultReceiver3);
                    }
                });
                return;
            default:
                return;
        }
    }

    @Override // com.ss.android.ugc.bytex.async.stack.TransmitHandler, com.bytedance.qmi.handler.base.QmiHandler, android.os.Handler
    public final boolean sendMessageAtTime(Message message, long j) {
        Bundle data = message.getData();
        data.setClassLoader(MediaBrowserCompat.class.getClassLoader());
        data.putInt("data_calling_uid", Binder.getCallingUid());
        data.putInt("data_calling_pid", Binder.getCallingPid());
        return super.sendMessageAtTime(message, j);
    }
}
