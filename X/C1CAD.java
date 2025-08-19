package X;

import android.content.ComponentName;
import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.os.Messenger;
import android.support.v4.media.session.MediaSessionCompat;
import androidx.collection.RenamedArrayMap;
import com.bytedance.qmi.handler.base.QmiHandler;

/* renamed from: X.1CAD, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CAD implements C1CAK, C1CAH {
    public final Context LIZ;
    public final Object LIZIZ;
    public final Bundle LIZJ;
    public final C1CAJ LIZLLL;
    public final RenamedArrayMap<String, C1CAF> LJ;
    public C21756619yb LJFF;
    public Messenger LJI;
    public MediaSessionCompat.Token LJII;

    @Override // X.C1CAK
    public final void LIZ() {
    }

    @Override // X.C1CAK
    public final void onServiceConnected() {
    }

    @Override // X.C1CAK
    public final void LIZIZ(Messenger messenger, String str, Bundle bundle) {
        C1CAF c1caf;
        if (this.LJI != messenger || (c1caf = this.LJ.get(str)) == null) {
            return;
        }
        c1caf.LIZ(bundle);
    }

    public C1CAD(Context context, ComponentName componentName, C1CA9 c1ca9) {
        C1CAJ c1caj = new C1CAJ(this);
        QmiHandler.setName2(c1caj, "MediaBrowserCompat$MediaBrowserImplApi21_<init>_mHandler");
        this.LIZLLL = c1caj;
        this.LJ = new RenamedArrayMap<>();
        this.LIZ = context;
        Bundle bundle = new Bundle();
        this.LIZJ = bundle;
        bundle.putInt("extra_client_version", 1);
        c1ca9.LIZIZ = this;
        this.LIZIZ = new MediaBrowser(context, componentName, c1ca9.LIZ, bundle);
    }
}
