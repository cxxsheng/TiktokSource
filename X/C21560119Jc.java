package X;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.minigame.merge.miniapphost.ad.ipc.AdIpcDownloadModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.19Jc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21560119Jc implements C19IE {
    public final C19IE LIZ;

    @Override // X.C19IE
    public final void onDownloadStart() {
        LJFF(new Runnable() { // from class: X.19Jg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ.onDownloadStart();
            }
        });
    }

    @Override // X.C19IE
    public final void onIdle() {
        LJFF(new Runnable() { // from class: X.19Jf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ.onIdle();
            }
        });
    }

    public C21560119Jc(C19IE c19ie) {
        this.LIZ = c19ie;
    }

    public static void LJFF(Runnable runnable) {
        BdpPool.execute(BdpTask.TaskType.MAIN, runnable);
    }

    @Override // X.C19IE
    public final void LIZIZ(final AdIpcDownloadModel adIpcDownloadModel) {
        LJFF(new Runnable() { // from class: X.19Je
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.b.LIZ.LIZIZ(adIpcDownloadModel);
            }
        });
    }

    @Override // X.C19IE
    public final void LIZJ(final AdIpcDownloadModel adIpcDownloadModel) {
        LJFF(new Runnable() { // from class: X.19Jb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.b.LIZ.LIZJ(adIpcDownloadModel);
            }
        });
    }

    @Override // X.C19IE
    public final void LIZLLL(final AdIpcDownloadModel adIpcDownloadModel) {
        LJFF(new Runnable() { // from class: X.19Jd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.b.LIZ.LIZLLL(adIpcDownloadModel);
            }
        });
    }

    @Override // X.C19IE
    public final void LIZ(final AdIpcDownloadModel adIpcDownloadModel, final int i) {
        LJFF(new Runnable() { // from class: X.19JZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.c.LIZ.LIZ(adIpcDownloadModel, i);
            }
        });
    }

    @Override // X.C19IE
    public final void LJ(final AdIpcDownloadModel adIpcDownloadModel, final int i) {
        LJFF(new Runnable() { // from class: X.19Ja
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.c.LIZ.LJ(adIpcDownloadModel, i);
            }
        });
    }
}
