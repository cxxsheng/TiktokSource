package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.support.v4.media.MediaBrowserCompat;

/* renamed from: X.1CA9, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CA9 extends C1CAE {
    public final Context LIZJ;
    public final Intent LIZLLL;
    public final BroadcastReceiver.PendingResult LJ;
    public MediaBrowserCompat LJFF;

    public final void LIZ() {
        this.LJFF.LIZ();
        this.LJ.finish();
    }

    public C1CA9(Context context, Intent intent, BroadcastReceiver.PendingResult pendingResult) {
        this.LIZJ = context;
        this.LIZLLL = intent;
        this.LJ = pendingResult;
    }
}
