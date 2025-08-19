package X;

import Y.ACallableS408S0100000_21;
import android.net.Uri;
import bolts.Task;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;

/* renamed from: X.0YPp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C877980YPp {
    public final C877990YPq LIZ = new C877990YPq();
    public int LIZIZ = -1;
    public boolean LIZJ;

    public final void LIZJ() {
        int i = this.LIZIZ;
        if (i == -1) {
            return;
        }
        this.LIZJ = true;
        C874150YAw.LIZ(i);
    }

    public final void LIZ() {
        if (!this.LIZJ) {
            return;
        }
        this.LIZJ = false;
        if (this.LIZIZ == -1) {
            return;
        }
        Task.callInBackground(new ACallableS408S0100000_21(this, 20));
    }

    public final void LIZIZ(DynamicPatch dynamicPatch) {
        if (dynamicPatch != null) {
            Uri uri = Uri.parse(dynamicPatch.getSchema());
            this.LIZ.LIZJ(uri.getQueryParameter("bundle"));
            this.LIZ.LJ(uri.getQueryParameter("channel"));
            this.LIZ.LIZLLL(dynamicPatch.getCardTypeName());
        }
    }
}
