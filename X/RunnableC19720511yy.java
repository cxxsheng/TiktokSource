package X;

import android.content.Context;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerDownloadGameView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.11yy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class RunnableC19720511yy implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AdXPlayerDownloadGameView a;
    public final /* synthetic */ Context b;

    public RunnableC19720511yy(AdXPlayerDownloadGameView adXPlayerDownloadGameView, Context context) {
        this.a = adXPlayerDownloadGameView;
        this.b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String downloadUrl;
        this.a.LIZLLL();
        this.a.setCallback$ad_xplayer_impl_release(null);
        AdDownloadModel adDownloadModel = this.a.d;
        if (adDownloadModel != null && (downloadUrl = adDownloadModel.getDownloadUrl()) != null) {
            TTDownloader.inst(this.b).unbind(downloadUrl, this.a.LIZ(R.id._3b_res_0x7f0a04ea).hashCode());
        }
        InterfaceC19720811z1 interfaceC19720811z1 = this.a.c;
        if (interfaceC19720811z1 != null) {
            interfaceC19720811z1.LIZ();
        }
    }
}
