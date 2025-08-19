package X;

import android.content.Context;
import android.content.Intent;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.os.Parcel;
import android.service.media.MediaBrowserService;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.session.MediaSessionCompat;
import androidx.media.MediaBrowserServiceCompat;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1CEl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2231241CEl extends C2231271CEo implements C1CF2 {
    public final /* synthetic */ MediaBrowserServiceCompat LJFF;

    @Override // X.C2231271CEo, X.C1CF4
    public final void onCreate() {
        final MediaBrowserServiceCompat mediaBrowserServiceCompat = this.LJFF;
        Field field = C2231351CEw.LIZ;
        C2231301CEr c2231301CEr = new C2231301CEr(mediaBrowserServiceCompat, this) { // from class: X.1CEp
            @Override // X.C2231301CEr, X.C2231291CEq, android.app.Service, android.content.ContextWrapper
            public final void attachBaseContext(Context context) {
                if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
                    PlayerJatoHelper.onStartService();
                }
                super.attachBaseContext(context);
            }

            @Override // android.service.media.MediaBrowserService
            public final void onLoadChildren(String str, MediaBrowserService.Result<List<MediaBrowser.MediaItem>> result, Bundle bundle) {
                MediaSessionCompat.LIZ(bundle);
                ((C1CF2) this.a).LIZJ(str, new C1CF3(result), bundle);
            }

            @Override // X.C2231301CEr, X.C2231291CEq, android.app.Service
            public final int onStartCommand(Intent intent, int i, int i2) {
                int iOnStartCommand = super.onStartCommand(intent, i, i2);
                if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(C2231281CEp.class.getName())) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C2231281CEp.class.getName());
                    sb.append("： hook onStartCommand, return START_NOT_STICKY");
                    ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
                    return 2;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(C2231281CEp.class.getName());
                sb2.append("： didn't hook onStartCommand");
                ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
                return iOnStartCommand;
            }
        };
        this.LIZIZ = c2231301CEr;
        c2231301CEr.onCreate();
    }

    @Override // X.C2231201CEh, X.C1CF4
    public final Bundle LJ() {
        C2231181CEf c2231181CEf = this.LJFF.c;
        if (c2231181CEf != null) {
            if (c2231181CEf.c == null) {
                return null;
            }
            return new Bundle(this.LJFF.c.c);
        }
        C2231291CEq c2231291CEq = this.LIZIZ;
        Field field = C2231351CEw.LIZ;
        return c2231291CEq.getBrowserRootHints();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2231241CEl(MediaBrowserServiceCompat mediaBrowserServiceCompat) {
        super(mediaBrowserServiceCompat);
        this.LJFF = mediaBrowserServiceCompat;
    }

    @Override // X.C2231201CEh
    public final void LJII(Bundle bundle, String str) {
        if (bundle != null) {
            C2231291CEq c2231291CEq = this.LIZIZ;
            Field field = C2231351CEw.LIZ;
            c2231291CEq.notifyChildrenChanged(str, bundle);
            return;
        }
        super.LJII(bundle, str);
    }

    @Override // X.C1CF2
    public final void LIZJ(final String str, final C1CF3 c1cf3, Bundle bundle) {
        this.LJFF.onLoadChildren(str, new MediaBrowserServiceCompat.Result<List<MediaBrowserCompat.MediaItem>>(str) { // from class: X.1CEm
            @Override // androidx.media.MediaBrowserServiceCompat.Result
            public final void LIZJ(List<MediaBrowserCompat.MediaItem> list) throws IllegalAccessException, IllegalArgumentException {
                ArrayList arrayList;
                List<MediaBrowserCompat.MediaItem> list2 = list;
                ArrayList arrayList2 = null;
                if (list2 != null) {
                    arrayList = new ArrayList();
                    for (MediaBrowserCompat.MediaItem mediaItem : list2) {
                        Parcel parcelObtain = Parcel.obtain();
                        mediaItem.writeToParcel(parcelObtain, 0);
                        arrayList.add(parcelObtain);
                    }
                } else {
                    arrayList = null;
                }
                C1CF3 c1cf32 = c1cf3;
                int i = this.LIZLLL;
                c1cf32.getClass();
                try {
                    C2231351CEw.LIZ.setInt(c1cf32.LIZ, i);
                } catch (IllegalAccessException unused) {
                }
                MediaBrowserService.Result result = c1cf32.LIZ;
                if (arrayList != null) {
                    arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Parcel parcel = (Parcel) it.next();
                        parcel.setDataPosition(0);
                        arrayList2.add(MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
                        parcel.recycle();
                    }
                }
                result.sendResult(arrayList2);
            }
        }, bundle);
    }
}
