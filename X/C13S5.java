package X;

import com.ss.android.ugc.aweme.video.preload.enginepreloader.EnginePreloader;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.mediakit.medialoader.LoaderEventInfo;
import com.ss.mediakit.medialoader.LoaderListener;
import java.lang.ref.Reference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;

/* renamed from: X.13S5, reason: invalid class name */
/* loaded from: classes36.dex */
public class C13S5 implements LoaderListener {
    public final /* synthetic */ EnginePreloader LIZ;

    public C13S5(EnginePreloader enginePreloader) {
        this.LIZ = enginePreloader;
    }

    @Override // com.ss.mediakit.medialoader.LoaderListener
    public final void onLoaderTaskCancel(final LoaderEventInfo loaderEventInfo) {
        C20059413Tx.LJ.post(new Runnable() { // from class: X.13S4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                Iterator it = ((CopyOnWriteArrayList) this.b.LIZ.LJ).iterator();
                while (it.hasNext()) {
                    Reference reference = (Reference) it.next();
                    EnginePreloader enginePreloader = this.b.LIZ;
                    InterfaceC20053613Rr interfaceC20053613Rr = (InterfaceC20053613Rr) reference.get();
                    LoaderEventInfo loaderEventInfo2 = loaderEventInfo;
                    enginePreloader.getClass();
                    EnginePreloader.LJLJLLL(interfaceC20053613Rr, 2, loaderEventInfo2);
                }
            }
        });
    }

    @Override // com.ss.mediakit.medialoader.LoaderListener
    public final void onLoaderTaskCompleted(final LoaderEventInfo loaderEventInfo) {
        C20059413Tx.LJ.post(new Runnable() { // from class: X.13S3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                Iterator it = ((CopyOnWriteArrayList) this.b.LIZ.LJ).iterator();
                while (it.hasNext()) {
                    Reference reference = (Reference) it.next();
                    EnginePreloader enginePreloader = this.b.LIZ;
                    InterfaceC20053613Rr interfaceC20053613Rr = (InterfaceC20053613Rr) reference.get();
                    LoaderEventInfo loaderEventInfo2 = loaderEventInfo;
                    enginePreloader.getClass();
                    EnginePreloader.LJLJLLL(interfaceC20053613Rr, 1, loaderEventInfo2);
                }
            }
        });
    }

    @Override // com.ss.mediakit.medialoader.LoaderListener
    public final void onLoaderTaskStart(final LoaderEventInfo loaderEventInfo) {
        C20059413Tx.LJ.post(new Runnable() { // from class: X.13S2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                Iterator it = ((CopyOnWriteArrayList) this.b.LIZ.LJ).iterator();
                while (it.hasNext()) {
                    Reference reference = (Reference) it.next();
                    EnginePreloader enginePreloader = this.b.LIZ;
                    InterfaceC20053613Rr interfaceC20053613Rr = (InterfaceC20053613Rr) reference.get();
                    LoaderEventInfo loaderEventInfo2 = loaderEventInfo;
                    enginePreloader.getClass();
                    EnginePreloader.LJLJLLL(interfaceC20053613Rr, 0, loaderEventInfo2);
                }
            }
        });
    }
}
