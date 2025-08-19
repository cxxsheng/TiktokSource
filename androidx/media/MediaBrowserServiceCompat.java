package androidx.media;

import X.C1CAM;
import X.C1CET;
import X.C1CF6;
import X.C2231181CEf;
import X.C2231241CEl;
import X.C2231271CEo;
import X.RunnableC2231221CEj;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.media.session.MediaSession;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.os.RemoteException;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.os.ResultReceiver;
import androidx.collection.RenamedArrayMap;
import androidx.core.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes43.dex */
public abstract class MediaBrowserServiceCompat extends Service {
    public static final /* synthetic */ int f = 0;
    public C2231271CEo a;
    public final RenamedArrayMap<IBinder, C2231181CEf> b = new RenamedArrayMap<>();
    public C2231181CEf c;
    public final C1CET d;
    public MediaSessionCompat.Token e;

    /* loaded from: classes42.dex */
    public static final class BrowserRoot {
    }

    @Override // android.app.Service
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    public abstract BrowserRoot onGetRoot(String str, int i, Bundle bundle);

    public abstract void onLoadChildren(String str, Result<List<MediaBrowserCompat.MediaItem>> result);

    public void onSubscribe(String str, Bundle bundle) {
    }

    public void onUnsubscribe(String str) {
    }

    public MediaSessionCompat.Token getSessionToken() {
        return this.e;
    }

    public final Bundle getBrowserRootHints() {
        return this.a.LJ();
    }

    public final C1CF6 getCurrentBrowserInfo() {
        return this.a.LIZ();
    }

    public static class Result<T> {
        public final Object LIZ;
        public boolean LIZIZ;
        public boolean LIZJ;
        public int LIZLLL;

        public void LIZJ(T t2) {
        }

        public final boolean LIZ() {
            if (!this.LIZIZ && !this.LIZJ) {
                return false;
            }
            return true;
        }

        public void LIZIZ() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("It is not supported to send an error for ");
            sb.append(this.LIZ);
            throw new UnsupportedOperationException(StringBuilderCache.release(sb));
        }

        public Result(Object obj) {
            this.LIZ = obj;
        }

        public void sendResult(T t2) {
            if (!this.LIZIZ && !this.LIZJ) {
                this.LIZIZ = true;
                LIZJ(t2);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sendResult() called when either sendResult() or sendError() had already been called for: ");
                sb.append(this.LIZ);
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
        }
    }

    public MediaBrowserServiceCompat() {
        C1CET c1cet = new C1CET(this);
        QmiHandler.setName2(c1cet, "MediaBrowserServiceCompat_<init>_mHandler");
        this.d = c1cet;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            this.a = new C2231241CEl() { // from class: X.1CEv
                @Override // X.C2231201CEh, X.C1CF4
                public final C1CF6 LIZ() {
                    C2231181CEf c2231181CEf = this.LJI.c;
                    if (c2231181CEf != null) {
                        return c2231181CEf.b;
                    }
                    return new C1CF6(this.LIZIZ.getCurrentBrowserInfo());
                }

                {
                    super(this.LJI);
                }
            };
        } else if (i >= 26) {
            this.a = new C2231241CEl(this);
        } else {
            this.a = new C2231271CEo(this);
        }
        this.a.onCreate();
    }

    public void attachToBaseContext(Context context) {
        attachBaseContext(context);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.a.LIZIZ.onBind(intent);
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    public void notifyChildrenChanged(String str) {
        if (str != null) {
            C2231271CEo c2231271CEo = this.a;
            c2231271CEo.LJII(null, str);
            c2231271CEo.LIZLLL.d.post(new RunnableC2231221CEj(c2231271CEo, str, null));
            return;
        }
        throw new IllegalArgumentException("parentId cannot be null in notifyChildrenChanged");
    }

    public void setSessionToken(final MediaSessionCompat.Token token) {
        if (token != null) {
            if (this.e == null) {
                this.e = token;
                final C2231271CEo c2231271CEo = this.a;
                c2231271CEo.LIZLLL.d.LJII(new Runnable() { // from class: X.1CEi
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!((ArrayList) c2231271CEo.LIZ).isEmpty()) {
                            InterfaceC2231631CFy interfaceC2231631CFy = token.b;
                            if (interfaceC2231631CFy != null) {
                                Iterator it = ((ArrayList) c2231271CEo.LIZ).iterator();
                                while (it.hasNext()) {
                                    C445490HSe.LIZIZ((Bundle) it.next(), "extra_session_binder", interfaceC2231631CFy.asBinder());
                                }
                            }
                            ((ArrayList) c2231271CEo.LIZ).clear();
                        }
                        c2231271CEo.LIZIZ.setSessionToken((MediaSession.Token) token.a);
                    }
                });
                return;
            }
            throw new IllegalStateException("The session token has already been set.");
        }
        throw new IllegalArgumentException("Session token may not be null.");
    }

    public void onLoadItem(String str, Result<MediaBrowserCompat.MediaItem> result) {
        result.LIZLLL = 2;
        result.sendResult(null);
    }

    public boolean isValidPackage(String str, int i) {
        if (str == null) {
            return false;
        }
        for (String str2 : GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getPackagesForUid(getPackageManager(), i)) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public List<MediaBrowserCompat.MediaItem> applyOptions(List<MediaBrowserCompat.MediaItem> list, Bundle bundle) {
        if (list == null) {
            return null;
        }
        int i = bundle.getInt("android.media.browse.extra.PAGE", -1);
        int i2 = bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1);
        if (i == -1) {
            if (i2 == -1) {
                return list;
            }
        } else {
            int i3 = i2 * i;
            int size = i3 + i2;
            if (i >= 0 && i2 >= 1 && i3 < list.size()) {
                if (size > list.size()) {
                    size = list.size();
                }
                return list.subList(i3, size);
            }
        }
        return Collections.emptyList();
    }

    public void notifyChildrenChanged(String str, Bundle bundle) {
        if (str != null) {
            if (bundle != null) {
                C2231271CEo c2231271CEo = this.a;
                c2231271CEo.LJII(bundle, str);
                c2231271CEo.LIZLLL.d.post(new RunnableC2231221CEj(c2231271CEo, str, bundle));
                return;
            }
            throw new IllegalArgumentException("options cannot be null in notifyChildrenChanged");
        }
        throw new IllegalArgumentException("parentId cannot be null in notifyChildrenChanged");
    }

    public void onLoadChildren(String str, Result<List<MediaBrowserCompat.MediaItem>> result, Bundle bundle) {
        result.LIZLLL = 1;
        onLoadChildren(str, result);
    }

    public void onSearch(String str, Bundle bundle, Result<List<MediaBrowserCompat.MediaItem>> result) {
        result.LIZLLL = 4;
        result.sendResult(null);
    }

    public void onCustomAction(String str, Bundle bundle, Result<Bundle> result) {
        if (!result.LIZIZ && !result.LIZJ) {
            result.LIZJ = true;
            result.LIZIZ();
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendError() called when either sendResult() or sendError() had already been called for: ");
            sb.append(result.LIZ);
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
    }

    public void performLoadItem(final String str, C2231181CEf c2231181CEf, final ResultReceiver resultReceiver) {
        Result<MediaBrowserCompat.MediaItem> result = new Result<MediaBrowserCompat.MediaItem>(str) { // from class: X.1CEu
            @Override // androidx.media.MediaBrowserServiceCompat.Result
            public final void LIZJ(MediaBrowserCompat.MediaItem mediaItem) {
                MediaBrowserCompat.MediaItem mediaItem2 = mediaItem;
                if ((this.LIZLLL & 2) != 0) {
                    resultReceiver.LIZIZ(-1, null);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putParcelable("media_item", mediaItem2);
                resultReceiver.LIZIZ(0, bundle);
            }
        };
        this.c = c2231181CEf;
        onLoadItem(str, result);
        this.c = null;
        if (result.LIZ()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadItem must call detach() or sendResult() before returning for id=");
        sb.append(str);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public void notifyChildrenChanged(final C1CF6 c1cf6, final String str, final Bundle bundle) {
        if (c1cf6 != null) {
            if (str != null) {
                if (bundle != null) {
                    final C2231271CEo c2231271CEo = this.a;
                    c2231271CEo.LIZLLL.d.post(new Runnable() { // from class: X.1CEt
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            for (int i = 0; i < c2231271CEo.LIZLLL.b.size(); i++) {
                                C2231181CEf c2231181CEfValueAt = c2231271CEo.LIZLLL.b.valueAt(i);
                                if (c2231181CEfValueAt.b.equals(c1cf6)) {
                                    c2231271CEo.LJI(c2231181CEfValueAt, str, bundle);
                                }
                            }
                        }
                    });
                    return;
                }
                throw new IllegalArgumentException("options cannot be null in notifyChildrenChanged");
            }
            throw new IllegalArgumentException("parentId cannot be null in notifyChildrenChanged");
        }
        throw new IllegalArgumentException("remoteUserInfo cannot be null in notifyChildrenChanged");
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        int iOnStartCommand = super.onStartCommand(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iOnStartCommand;
    }

    public boolean removeSubscription(String str, C2231181CEf c2231181CEf, IBinder iBinder) {
        boolean z = true;
        boolean z2 = false;
        try {
            if (iBinder == null) {
                if (c2231181CEf.e.remove(str) == null) {
                    z = false;
                }
                return z;
            }
            List<Pair<IBinder, Bundle>> list = c2231181CEf.e.get(str);
            if (list != null) {
                Iterator<Pair<IBinder, Bundle>> it = list.iterator();
                while (it.hasNext()) {
                    if (iBinder == it.next().first) {
                        it.remove();
                        z2 = true;
                    }
                }
                if (list.size() == 0) {
                    c2231181CEf.e.remove(str);
                }
            }
            return z2;
        } finally {
            this.c = c2231181CEf;
            onUnsubscribe(str);
            this.c = null;
        }
    }

    public void performCustomAction(final String str, Bundle bundle, C2231181CEf c2231181CEf, final ResultReceiver resultReceiver) {
        Result<Bundle> result = new Result<Bundle>(str) { // from class: X.1CEz
            @Override // androidx.media.MediaBrowserServiceCompat.Result
            public final void LIZIZ() {
                resultReceiver.LIZIZ(-1, null);
            }

            @Override // androidx.media.MediaBrowserServiceCompat.Result
            public final void LIZJ(Bundle bundle2) {
                resultReceiver.LIZIZ(0, bundle2);
            }
        };
        this.c = c2231181CEf;
        onCustomAction(str, bundle, result);
        this.c = null;
        if (result.LIZ()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCustomAction must call detach() or sendResult() or sendError() before returning for action=");
        sb.append(str);
        sb.append(" extras=");
        sb.append(bundle);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public void performLoadChildren(final String str, final C2231181CEf c2231181CEf, final Bundle bundle, final Bundle bundle2) {
        Result<List<MediaBrowserCompat.MediaItem>> result = new Result<List<MediaBrowserCompat.MediaItem>>(str) { // from class: X.1CEg
            @Override // androidx.media.MediaBrowserServiceCompat.Result
            public final void LIZJ(List<MediaBrowserCompat.MediaItem> list) {
                List<MediaBrowserCompat.MediaItem> listApplyOptions = list;
                if (this.LJIIIIZZ.b.get(((C1CAP) c2231181CEf.d).LIZ()) == c2231181CEf) {
                    if ((this.LIZLLL & 1) != 0) {
                        listApplyOptions = this.LJIIIIZZ.applyOptions(listApplyOptions, bundle);
                    }
                    try {
                        ((C1CAP) c2231181CEf.d).LIZIZ(str, listApplyOptions, bundle, bundle2);
                    } catch (RemoteException unused) {
                    }
                }
            }
        };
        this.c = c2231181CEf;
        if (bundle == null) {
            onLoadChildren(str, result);
        } else {
            onLoadChildren(str, result, bundle);
        }
        this.c = null;
        if (result.LIZ()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadChildren must call detach() or sendResult() before returning for package=");
        sb.append(c2231181CEf.a);
        sb.append(" id=");
        sb.append(str);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public void performSearch(final String str, Bundle bundle, C2231181CEf c2231181CEf, final ResultReceiver resultReceiver) {
        Result<List<MediaBrowserCompat.MediaItem>> result = new Result<List<MediaBrowserCompat.MediaItem>>(str) { // from class: X.1CEs
            @Override // androidx.media.MediaBrowserServiceCompat.Result
            public final void LIZJ(List<MediaBrowserCompat.MediaItem> list) {
                List<MediaBrowserCompat.MediaItem> list2 = list;
                if ((this.LIZLLL & 4) == 0 && list2 != null) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putParcelableArray("search_results", (Parcelable[]) list2.toArray(new MediaBrowserCompat.MediaItem[0]));
                    resultReceiver.LIZIZ(0, bundle2);
                    return;
                }
                resultReceiver.LIZIZ(-1, null);
            }
        };
        this.c = c2231181CEf;
        onSearch(str, bundle, result);
        this.c = null;
        if (result.LIZ()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSearch must call detach() or sendResult() before returning for query=");
        sb.append(str);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public void addSubscription(String str, C2231181CEf c2231181CEf, IBinder iBinder, Bundle bundle) {
        List<Pair<IBinder, Bundle>> arrayList = c2231181CEf.e.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        for (Pair<IBinder, Bundle> pair : arrayList) {
            if (iBinder == pair.first && C1CAM.LIZ(bundle, pair.second)) {
                return;
            }
        }
        arrayList.add(new Pair<>(iBinder, bundle));
        c2231181CEf.e.put(str, arrayList);
        performLoadChildren(str, c2231181CEf, bundle, null);
        this.c = c2231181CEf;
        onSubscribe(str, bundle);
        this.c = null;
    }
}
