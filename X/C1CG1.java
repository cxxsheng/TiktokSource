package X;

import android.net.Uri;
import android.os.Bundle;
import android.support.v4.media.session.MediaSessionCompat;

/* renamed from: X.1CG1, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CG1 extends C1CG3 implements C1CG4 {
    public final /* synthetic */ MediaSessionCompat.Callback LIZJ;

    @Override // X.C1CG4
    public final void onPrepare() {
        this.LIZJ.onPrepare();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1CG1(MediaSessionCompat.Callback callback) {
        super(callback);
        this.LIZJ = callback;
    }

    @Override // X.C1CG4
    public final void LIZLLL(String str, Bundle bundle) {
        this.LIZJ.onPrepareFromSearch(str, bundle);
    }

    @Override // X.C1CG4
    public final void LJIILIIL(String str, Bundle bundle) {
        this.LIZJ.onPrepareFromMediaId(str, bundle);
    }

    @Override // X.C1CG4
    public final void LJIILJJIL(Uri uri, Bundle bundle) {
        this.LIZJ.onPrepareFromUri(uri, bundle);
    }
}
