package X;

import com.bytedance.lighten.core.listener.ImageDownloadListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;

/* renamed from: X.0zEo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1892470zEo implements InterfaceC1892570zEy {
    public final ImageDownloadListener LIZ;
    public final C1892360zEd LIZIZ;
    public final /* synthetic */ C1892340zEb LIZJ;

    @Override // X.InterfaceC1892570zEy
    public final void LIZ(final File file) {
        C1892360zEd c1892360zEd;
        if (this.LIZ != null && (c1892360zEd = this.LIZIZ) != null) {
            this.LIZJ.getClass();
            C1892340zEb.LJIIIIZZ(c1892360zEd).execute(new Runnable() { // from class: X.0zEs
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.LIZ.onCompleted(file);
                }
            });
        }
    }

    public C1892470zEo(C1892340zEb c1892340zEb, C1892360zEd c1892360zEd, ImageDownloadListener imageDownloadListener) {
        this.LIZJ = c1892340zEb;
        this.LIZ = imageDownloadListener;
        this.LIZIZ = c1892360zEd;
    }
}
