package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.BDUploadController;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.UploadManager;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImResCacheModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18pZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21445818pZ implements InterfaceC558330LoK, InterfaceC1745180vPF {
    public final /* synthetic */ RunnableC21445918pa a;

    @Override // X.InterfaceC558370LoO
    public final void LIZIZ(double d) {
    }

    @Override // X.InterfaceC1745180vPF
    public final void LIZ() {
        this.a.LIZJ();
    }

    public C21445818pZ(RunnableC21445918pa runnableC21445918pa) {
        this.a = runnableC21445918pa;
    }

    @Override // X.InterfaceC558370LoO
    public final void LIZJ(C558620Lon c558620Lon) {
        this.a.LIZIZ(c558620Lon);
    }

    @Override // X.InterfaceC558330LoK
    public final void LJIILL(final UrlModel urlModel, String str, boolean z) {
        if (urlModel != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doRealUpload imageLocalPath ");
            sb.append(this.a.a);
            IMLog.i("VideoUploadProcess-im-media", StringBuilderCache.release(sb));
            RunnableC21445918pa runnableC21445918pa = this.a;
            synchronized (runnableC21445918pa) {
                runnableC21445918pa.i = str;
                runnableC21445918pa.j = urlModel;
                Iterator it = ((ArrayList) runnableC21445918pa.f).iterator();
                while (it.hasNext()) {
                    ((InterfaceC21446318pe) it.next()).LJIIL(urlModel, str);
                }
            }
            UploadManager uploadManagerLIZJ = UploadManager.LIZJ();
            RunnableC21445918pa runnableC21445918pa2 = this.a;
            final String str2 = runnableC21445918pa2.b;
            String localPath = runnableC21445918pa2.c;
            boolean z2 = runnableC21445918pa2.d;
            final boolean z3 = runnableC21445918pa2.e;
            final C21446118pc c21446118pc = new C21446118pc(runnableC21445918pa2);
            BDUploadController bDUploadController = uploadManagerLIZJ.LIZ;
            C0MGV c0mgv = new C0MGV() { // from class: X.18pR
                @Override // X.C0MGV
                public final void LIZ() {
                    InterfaceC579730Mhk interfaceC579730Mhk = c21446118pc;
                    if (interfaceC579730Mhk != null && (interfaceC579730Mhk instanceof InterfaceC1745180vPF)) {
                        ((InterfaceC1745180vPF) interfaceC579730Mhk).LIZ();
                    }
                }

                @Override // X.InterfaceC558370LoO
                public final void LIZIZ(double d) {
                    InterfaceC579730Mhk interfaceC579730Mhk = c21446118pc;
                    if (interfaceC579730Mhk != null) {
                        interfaceC579730Mhk.LIZIZ(d);
                    }
                }

                @Override // X.InterfaceC558370LoO
                public final void LIZJ(C558620Lon c558620Lon) {
                    InterfaceC579730Mhk interfaceC579730Mhk = c21446118pc;
                    if (interfaceC579730Mhk != null) {
                        interfaceC579730Mhk.LIZJ(c558620Lon);
                    }
                }

                @Override // X.C0MGV
                public final void LJIIZILJ(String str3, EncryptedVideoContent encryptedVideoContent, EncryptUrlModel encryptedPosterContent) {
                    ConcurrentHashMap<String, ImResCacheModel> concurrentHashMap = C525130Kbs.LIZ;
                    C525130Kbs.LJ(1, urlModel, null, str2);
                    String str4 = str2;
                    boolean z4 = z3;
                    Intrinsics.checkNotNullParameter(encryptedVideoContent, "encryptedVideoContent");
                    Intrinsics.checkNotNullParameter(encryptedPosterContent, "encryptedPosterContent");
                    if (str4 != null) {
                        ImTask.callInBackground("ImResCacheManager_saveToDB", new CallableC525120Kbr(encryptedPosterContent, encryptedVideoContent, str4, z4));
                    }
                    InterfaceC579730Mhk interfaceC579730Mhk = c21446118pc;
                    if (interfaceC579730Mhk != null) {
                        interfaceC579730Mhk.LJIIJ(encryptedPosterContent, encryptedVideoContent, str3, true);
                    }
                }
            };
            bDUploadController.getClass();
            Intrinsics.checkNotNullParameter(localPath, "localPath");
            bDUploadController.LJIIIIZZ(localPath, false, z2, c0mgv, 0);
        }
    }
}
