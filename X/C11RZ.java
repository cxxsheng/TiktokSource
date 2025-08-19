package X;

import com.bytedance.android.gamecp.base.core.service.depend.IAirCompressListener;
import com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener;
import com.bytedance.android.gamecp.base.core.service.depend.InstalledFinishData;
import com.bytedance.android.gamecp.base.core.service.depend.ProgressData;
import com.bytedance.android.gamecp.business.compress.AirCompressManager;
import com.bytedance.android.gamecp.business.downloadview.hande.DownloadEventListenerWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11RZ, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11RZ implements IGameDownloadListener {
    public final String a;
    public final IGameDownloadListener b;
    public int c;

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void onUpdate() {
        IGameDownloadListener iGameDownloadListener = this.b;
        if (iGameDownloadListener != null) {
            iGameDownloadListener.onUpdate();
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void onCancel() {
        this.c = 0;
        IGameDownloadListener iGameDownloadListener = this.b;
        if (iGameDownloadListener != null) {
            iGameDownloadListener.onCancel();
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void onReady() {
        AirCompressManager airCompressManager = AirCompressManager.LIZ;
        if (AirCompressManager.LJJIIZ(this.a)) {
            onError(0);
            return;
        }
        IGameDownloadListener iGameDownloadListener = this.b;
        if (iGameDownloadListener != null) {
            iGameDownloadListener.onReady();
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void LJIJJ(int i) {
        IGameDownloadListener iGameDownloadListener = this.b;
        if (iGameDownloadListener != null) {
            iGameDownloadListener.LJIJJ(i);
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void LLJJ(int i) {
        IGameDownloadListener iGameDownloadListener = this.b;
        if (iGameDownloadListener != null) {
            iGameDownloadListener.LLJJ(i);
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void R(int i) {
        IGameDownloadListener iGameDownloadListener = this.b;
        if (iGameDownloadListener != null) {
            iGameDownloadListener.R(i);
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void onError(int i) {
        IGameDownloadListener iGameDownloadListener = this.b;
        if (iGameDownloadListener != null) {
            iGameDownloadListener.onError(i);
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void LJJLIIIIJ(ProgressData progressData) {
        Intrinsics.checkNotNullParameter(progressData, "progressData");
        IGameDownloadListener iGameDownloadListener = this.b;
        if (iGameDownloadListener != null) {
            iGameDownloadListener.LJJLIIIIJ(progressData);
        }
        int iLJI = C11U6.LJI(progressData);
        if (iLJI >= this.c) {
            this.c = iLJI;
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void LJJLIIIJJI(ProgressData progressData) {
        Intrinsics.checkNotNullParameter(progressData, "progressData");
        IGameDownloadListener iGameDownloadListener = this.b;
        if (iGameDownloadListener != null) {
            iGameDownloadListener.LJJLIIIJJI(progressData);
        }
        int iLJI = C11U6.LJI(progressData);
        if (iLJI >= this.c) {
            this.c = iLJI;
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void onInstalled(InstalledFinishData installedFinishData) {
        Intrinsics.checkNotNullParameter(installedFinishData, "installedFinishData");
        IGameDownloadListener iGameDownloadListener = this.b;
        if (iGameDownloadListener != null) {
            iGameDownloadListener.onInstalled(installedFinishData);
        }
        AirCompressManager airCompressManager = AirCompressManager.LIZ;
        AirCompressManager.LJJJIL(this.a);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void LJJI(final String str) {
        AirCompressManager airCompressManager = AirCompressManager.LIZ;
        if (AirCompressManager.LJJIIJ(null, str)) {
            if (this.c == 0) {
                LJJLIIIJJI(new ProgressData(99, "0Kb/s", 0, "0Kb/s", 99, 0L, 0L, 0.0f, "", "0", false));
            }
            AirCompressManager.LJJIJIIJIL(this.a, new IAirCompressListener() { // from class: X.11Ra
                @Override // com.bytedance.android.gamecp.base.core.service.depend.IAirCompressListener
                public final void LIZIZ(double d) {
                }

                @Override // com.bytedance.android.gamecp.base.core.service.depend.IAirCompressListener
                public final void onAirCompressFailed() {
                    C11RZ c11rz = this.LIZ;
                    c11rz.c = 0;
                    c11rz.onError(0);
                }

                @Override // com.bytedance.android.gamecp.base.core.service.depend.IAirCompressListener
                public final void LIZ(int i) {
                    IGameDownloadListener iGameDownloadListener = this.LIZ.b;
                    if (iGameDownloadListener != null) {
                        iGameDownloadListener.LJJI(str);
                    }
                }
            });
        } else {
            IGameDownloadListener iGameDownloadListener = this.b;
            if (iGameDownloadListener == null) {
                return;
            }
            iGameDownloadListener.LJJI(str);
        }
    }

    public C11RZ(String str, DownloadEventListenerWrapper downloadEventListenerWrapper) {
        this.a = str;
        this.b = downloadEventListenerWrapper;
    }
}
