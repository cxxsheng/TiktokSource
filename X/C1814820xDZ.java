package X;

import com.bytedance.android.xr.fusion.XrAvCallManager;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xDZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1814820xDZ implements InterfaceC1814840xDb {
    public final IXRLiveCore LIZ;
    public final InterfaceC1814830xDa LIZIZ;

    public final void LJ() {
        C1822560xQ3.LIZLLL(C1814500xD3.LIZIZ, null, null, "RtcMediaManager, switchCamera", 3);
        int iSwitchCamera = this.LIZ.switchCamera();
        InterfaceC1814830xDa interfaceC1814830xDa = this.LIZIZ;
        if (interfaceC1814830xDa != null) {
            interfaceC1814830xDa.LIZIZ(iSwitchCamera);
        }
    }

    public final void LIZ(String[] nodePaths) {
        Intrinsics.checkNotNullParameter(nodePaths, "nodePaths");
        C1814500xD3 c1814500xD3 = C1814500xD3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RtcMediaManager, composerAppendNodes, nodePaths=");
        sb.append(ArraysKt___ArraysKt.toList(nodePaths));
        C1822560xQ3.LIZLLL(c1814500xD3, null, null, StringBuilderCache.release(sb), 3);
        this.LIZ.composerAppendNodes(nodePaths);
    }

    public final void LIZLLL(String str) {
        C1814500xD3 c1814500xD3 = C1814500xD3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RtcMediaManager, setStickerEffect:{");
        sb.append(str);
        sb.append('}');
        C1822560xQ3.LIZLLL(c1814500xD3, null, null, StringBuilderCache.release(sb), 3);
        this.LIZ.setSticker(str);
    }

    public C1814820xDZ(IXRLiveCore liveCore, XrAvCallManager xrAvCallManager) {
        Intrinsics.checkNotNullParameter(liveCore, "liveCore");
        this.LIZ = liveCore;
        this.LIZIZ = xrAvCallManager;
    }

    public final void LIZIZ(int i, String[] nodePaths) {
        Intrinsics.checkNotNullParameter(nodePaths, "nodePaths");
        C1814500xD3 c1814500xD3 = C1814500xD3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RtcMediaManager, removeComposerNodes, nodeNum=");
        sb.append(i);
        sb.append(", nodePaths=");
        sb.append(ArraysKt___ArraysKt.toList(nodePaths));
        C1822560xQ3.LIZLLL(c1814500xD3, null, null, StringBuilderCache.release(sb), 3);
        this.LIZ.composerRemoveNodes(nodePaths, i);
    }

    public final void LIZJ(int i, String[] nodePaths) {
        Intrinsics.checkNotNullParameter(nodePaths, "nodePaths");
        C1814500xD3 c1814500xD3 = C1814500xD3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RtcMediaManager, setComposerNodes, type=");
        sb.append(i);
        sb.append(", nodePaths=");
        sb.append(ArraysKt___ArraysKt.toList(nodePaths));
        C1822560xQ3.LIZLLL(c1814500xD3, null, null, StringBuilderCache.release(sb), 3);
        this.LIZ.composerSetNodes(nodePaths, i);
    }

    public final void LJFF(String path, String nodeTag, float f) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        C1814500xD3 c1814500xD3 = C1814500xD3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RtcMediaManager, updateComposerNode, path=");
        sb.append(path);
        sb.append(", nodeTag=");
        sb.append(nodeTag);
        sb.append(", nodeValue=");
        sb.append(f);
        C1822560xQ3.LIZLLL(c1814500xD3, null, null, StringBuilderCache.release(sb), 3);
        this.LIZ.composerUpdateNode(path, nodeTag, f);
    }
}
