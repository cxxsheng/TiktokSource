package X;

import com.lynx.canvas.effect.EffectResourceDownloader;
import java.io.File;

/* renamed from: X.1Fgr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2317541Fgr implements InterfaceC2317671Fh4 {
    public final /* synthetic */ long LIZ;
    public final /* synthetic */ File LIZIZ;
    public final /* synthetic */ File LIZJ;
    public final /* synthetic */ C2317391Fgc LIZLLL;

    @Override // X.InterfaceC2317671Fh4
    public final void onFinish() throws Throwable {
        C2317391Fgc c2317391Fgc = this.LIZLLL;
        String path = this.LIZIZ.getPath();
        InterfaceC2317671Fh4 interfaceC2317671Fh4 = new InterfaceC2317671Fh4() { // from class: X.1Fgs
            @Override // X.InterfaceC2317671Fh4
            public final void onFinish() {
                C2317541Fgr c2317541Fgr = this.LIZ;
                c2317541Fgr.LIZLLL.LIZ.LIZLLL(c2317541Fgr.LIZ, c2317541Fgr.LIZJ.getPath(), null);
            }

            @Override // X.InterfaceC2317671Fh4
            public final void onFailed(String str) {
                C2317541Fgr c2317541Fgr = this.LIZ;
                c2317541Fgr.LIZLLL.LIZ.LIZLLL(c2317541Fgr.LIZ, null, str);
            }
        };
        c2317391Fgc.getClass();
        C2317391Fgc.LIZLLL(path, interfaceC2317671Fh4);
    }

    @Override // X.InterfaceC2317671Fh4
    public final void onFailed(String str) {
        this.LIZLLL.LIZ.LIZLLL(this.LIZ, null, str);
    }

    public C2317541Fgr(EffectResourceDownloader effectResourceDownloader, long j, File file, File file2) {
        this.LIZLLL = effectResourceDownloader;
        this.LIZ = j;
        this.LIZIZ = file;
        this.LIZJ = file2;
    }
}
