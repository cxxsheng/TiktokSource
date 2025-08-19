package X;

import com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener;
import com.bytedance.android.gamecp.base.core.service.depend.InstalledFinishData;
import com.bytedance.android.gamecp.base.core.service.depend.ProgressData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11RY, reason: invalid class name */
/* loaded from: classes35.dex */
public class C11RY implements IGameDownloadListener {
    public final IGameDownloadListener a;

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public void onCancel() {
        IGameDownloadListener iGameDownloadListener = this.a;
        if (iGameDownloadListener != null) {
            iGameDownloadListener.onCancel();
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public void onReady() {
        IGameDownloadListener iGameDownloadListener = this.a;
        if (iGameDownloadListener != null) {
            iGameDownloadListener.onReady();
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void onUpdate() {
        IGameDownloadListener iGameDownloadListener = this.a;
        if (iGameDownloadListener != null) {
            iGameDownloadListener.onUpdate();
        }
    }

    public C11RY(IGameDownloadListener iGameDownloadListener) {
        this.a = iGameDownloadListener;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public void LJIJJ(int i) {
        IGameDownloadListener iGameDownloadListener = this.a;
        if (iGameDownloadListener != null) {
            iGameDownloadListener.LJIJJ(i);
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void LJJI(String str) {
        IGameDownloadListener iGameDownloadListener = this.a;
        if (iGameDownloadListener != null) {
            iGameDownloadListener.LJJI(str);
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void LLJJ(int i) {
        IGameDownloadListener iGameDownloadListener = this.a;
        if (iGameDownloadListener != null) {
            iGameDownloadListener.LLJJ(i);
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void R(int i) {
        IGameDownloadListener iGameDownloadListener = this.a;
        if (iGameDownloadListener != null) {
            iGameDownloadListener.R(i);
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void onError(int i) {
        IGameDownloadListener iGameDownloadListener = this.a;
        if (iGameDownloadListener != null) {
            iGameDownloadListener.onError(i);
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public void LJJLIIIIJ(ProgressData progressData) {
        Intrinsics.checkNotNullParameter(progressData, "progressData");
        IGameDownloadListener iGameDownloadListener = this.a;
        if (iGameDownloadListener != null) {
            iGameDownloadListener.LJJLIIIIJ(progressData);
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public void LJJLIIIJJI(ProgressData progressData) {
        Intrinsics.checkNotNullParameter(progressData, "progressData");
        IGameDownloadListener iGameDownloadListener = this.a;
        if (iGameDownloadListener != null) {
            iGameDownloadListener.LJJLIIIJJI(progressData);
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void onInstalled(InstalledFinishData installedFinishData) {
        Intrinsics.checkNotNullParameter(installedFinishData, "installedFinishData");
        IGameDownloadListener iGameDownloadListener = this.a;
        if (iGameDownloadListener != null) {
            iGameDownloadListener.onInstalled(installedFinishData);
        }
    }
}
