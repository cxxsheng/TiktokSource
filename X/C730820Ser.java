package X;

import com.ss.android.vesdk.VEFileDownloader;

/* renamed from: X.0Ser, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public class C730820Ser extends AbstractC730840Set {
    public final /* synthetic */ InterfaceC730810Seq LIZ;
    public final /* synthetic */ VEFileDownloader LIZIZ;

    @Override // X.InterfaceC730810Seq
    public final void onConnected(String str) {
        InterfaceC730810Seq interfaceC730810Seq = this.LIZ;
        if (interfaceC730810Seq != null) {
            interfaceC730810Seq.onConnected(str);
        }
    }

    @Override // X.InterfaceC730810Seq
    public final void onFinished(String str) {
        this.LIZIZ.destroyFileDownload();
        InterfaceC730810Seq interfaceC730810Seq = this.LIZ;
        if (interfaceC730810Seq != null) {
            interfaceC730810Seq.onFinished(str);
        }
    }

    public C730820Ser(VEFileDownloader vEFileDownloader, InterfaceC730810Seq interfaceC730810Seq) {
        this.LIZIZ = vEFileDownloader;
        this.LIZ = interfaceC730810Seq;
    }

    @Override // X.InterfaceC730810Seq
    public final void onOpenResult(String str, boolean z) {
        InterfaceC730810Seq interfaceC730810Seq = this.LIZ;
        if (interfaceC730810Seq != null) {
            interfaceC730810Seq.onOpenResult(str, z);
        }
    }

    @Override // X.InterfaceC730810Seq
    public final void onProgress(String str, float f) {
        InterfaceC730810Seq interfaceC730810Seq = this.LIZ;
        if (interfaceC730810Seq != null) {
            interfaceC730810Seq.onProgress(str, f);
        }
    }

    @Override // X.InterfaceC730810Seq
    public final void onError(String str, int i, int i2, String str2) {
        this.LIZIZ.destroyFileDownload();
        InterfaceC730810Seq interfaceC730810Seq = this.LIZ;
        if (interfaceC730810Seq != null) {
            interfaceC730810Seq.onError(str, i, i2, str2);
        }
    }

    @Override // X.AbstractC730840Set
    public final void LIZ(String str, int i, int i2, float f, String str2) {
        InterfaceC730810Seq interfaceC730810Seq = this.LIZ;
        if (interfaceC730810Seq != null && (interfaceC730810Seq instanceof AbstractC730840Set)) {
            ((AbstractC730840Set) interfaceC730810Seq).LIZ(str, i, i2, f, str2);
        }
    }
}
