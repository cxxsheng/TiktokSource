package X;

import android.graphics.Rect;
import com.bef.effectsdk.message.MessageCenter;
import com.bytedance.creativex.litecam.effect.LiteCamSimpleFaceInfo;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.faceinfo.VEFaceAttribute;
import com.ss.android.vesdk.faceinfo.VEFaceAttributeInfo;
import com.ss.android.vesdk.faceinfo.VEFaceDetectInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vqr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1762300vqr implements InterfaceC1374650llc {
    public final VERecorder LIZ;
    public final Function0<Boolean> LIZIZ;
    public final List<InterfaceC1763480vsl> LIZJ;
    public final List<MessageCenter.Listener> LIZLLL;

    @Override // X.InterfaceC1374650llc
    public final int LJIIJ(String[] nodePaths) {
        Intrinsics.checkNotNullParameter(nodePaths, "nodePaths");
        return this.LIZ.LIZIZ.removeComposerNodes(nodePaths, 1);
    }

    @Override // X.InterfaceC1374650llc
    public final int LJIJ(String[] nodePaths) {
        Intrinsics.checkNotNullParameter(nodePaths, "nodePaths");
        return this.LIZ.LIZIZ.appendComposerNodes(nodePaths, 1);
    }

    @Override // X.InterfaceC1374650llc
    public final int LIZIZ(String nodePath, float f) {
        Intrinsics.checkNotNullParameter(nodePath, "nodePath");
        return this.LIZ.LJIJ(nodePath, "Filter_intensity", f);
    }

    public C1762300vqr(VERecorder veRecorder, boolean z, Function0<Boolean> interceptCallbacks) {
        Intrinsics.checkNotNullParameter(veRecorder, "veRecorder");
        Intrinsics.checkNotNullParameter(interceptCallbacks, "interceptCallbacks");
        this.LIZ = veRecorder;
        this.LIZIZ = interceptCallbacks;
        this.LIZJ = new ArrayList();
        this.LIZLLL = new ArrayList();
        InterfaceC1762840vrj interfaceC1762840vrj = new InterfaceC1762840vrj() { // from class: X.0vqv
            @Override // X.InterfaceC1762840vrj
            public final void LIZ(VEFaceAttributeInfo vEFaceAttributeInfo, VEFaceDetectInfo vEFaceDetectInfo) {
                if (this.LIZ.LIZIZ.invoke().booleanValue()) {
                    return;
                }
                for (InterfaceC1763480vsl interfaceC1763480vsl : CollectionsKt___CollectionsKt.toList(this.LIZ.LIZJ)) {
                    if (vEFaceAttributeInfo != null) {
                        ArrayList arrayList = new ArrayList();
                        VEFaceAttribute[] info = vEFaceAttributeInfo.getInfo();
                        Intrinsics.checkNotNullExpressionValue(info, "getInfo(...)");
                        for (VEFaceAttribute vEFaceAttribute : info) {
                            Intrinsics.checkNotNull(vEFaceAttribute);
                            Intrinsics.checkNotNullParameter(vEFaceAttribute, "<this>");
                            arrayList.add(new LiteCamSimpleFaceInfo(vEFaceAttribute.getBoyProb()));
                        }
                        arrayList.toArray(new LiteCamSimpleFaceInfo[0]);
                    }
                    if (vEFaceDetectInfo != null) {
                        ArrayList arrayList2 = new ArrayList();
                        C1763950vtW[] info2 = vEFaceDetectInfo.getInfo();
                        if (info2 != null) {
                            for (C1763950vtW c1763950vtW : info2) {
                                Rect rect = c1763950vtW.LIZ;
                                Intrinsics.checkNotNullExpressionValue(rect, "getRect(...)");
                                arrayList2.add(rect);
                            }
                        }
                        arrayList2.toArray(new Rect[0]);
                    }
                    interfaceC1763480vsl.LIZ();
                }
            }
        };
        if (!z) {
            veRecorder.LIZIZ.regFaceInfoCallback(interfaceC1762840vrj);
        }
    }

    @Override // X.InterfaceC1374650llc
    public final void LIZ(int i, int i2, C1374680llf c1374680llf, boolean z, boolean z2) {
        this.LIZ.LJIIL(i, i2, c1374680llf, z, z2, false);
    }
}
