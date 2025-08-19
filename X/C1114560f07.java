package X;

import com.bytedance.ies.nle.editor_jni.INLEInfoStickerGetBoundingBoxListener;
import com.bytedance.ies.nle.editor_jni.INLEListenerInfoStickerBuffer;
import com.bytedance.ies.nle.editor_jni.INLEStickerRuntime;
import com.bytedance.ies.nle.editor_jni.NLEError;
import com.bytedance.ies.nle.editor_jni.NLEInfoStickerBufferCallbackWrapper;
import com.bytedance.ies.nle.editor_jni.NLEInfoStickerGetBoundingBoxCallbackWrapper;
import com.bytedance.ies.nle.editor_jni.NLEPosition;
import com.bytedance.ies.nle.editor_jni.NLERectF;
import com.bytedance.ies.nle.editor_jni.NLEStickerController;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionWrapper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f07, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1114560f07 extends C1097570eYi implements INLEStickerRuntime {
    public C1114670f0I LJ;

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final int LIZIZ() {
        NLEStickerController nLEStickerControllerLJZI = LJZI();
        if (nLEStickerControllerLJZI == null) {
            return -1;
        }
        return nLEStickerControllerLJZI.LJJIFFI();
    }

    public final NLEStickerController LJZI() {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LIZ;
        if (nLEMediaSessionWrapper.LIZ != null && !nLEMediaSessionWrapper.LIZLLL.get()) {
            return (NLEStickerController) nLEMediaSessionWrapper.LJIIL.getValue();
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1114560f07(NLEMediaSessionWrapper session) {
        super(session);
        Intrinsics.checkNotNullParameter(session, "session");
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final boolean LJIILJJIL(String str) {
        NLEStickerController nLEStickerControllerLJZI = LJZI();
        if (nLEStickerControllerLJZI == null) {
            return false;
        }
        return nLEStickerControllerLJZI.LJIILLIIL(str);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final int LJJII(int i) {
        NLEStickerController nLEStickerControllerLJZI = LJZI();
        if (nLEStickerControllerLJZI == null) {
            return -1;
        }
        return nLEStickerControllerLJZI.LJIJI(i);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final boolean LJJJJZI(String str) {
        NLEStickerController nLEStickerControllerLJZI = LJZI();
        if (nLEStickerControllerLJZI == null) {
            return false;
        }
        return nLEStickerControllerLJZI.LJFF(str);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final int LJJLJLI(String str) {
        NLEStickerController nLEStickerControllerLJZI = LJZI();
        if (nLEStickerControllerLJZI == null) {
            return -1;
        }
        return nLEStickerControllerLJZI.LIZJ(str);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final byte[] LJLIL(String str) {
        byte[] bArrLJIIIIZZ;
        NLEStickerController nLEStickerControllerLJZI = LJZI();
        if (nLEStickerControllerLJZI == null || (bArrLJIIIIZZ = nLEStickerControllerLJZI.LJIIIIZZ(str)) == null) {
            return new byte[0];
        }
        return bArrLJIIIIZZ;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final String LIZJ(String nleSlotUUID) {
        String strLJIIJJI;
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        NLEStickerController nLEStickerControllerLJZI = LJZI();
        if (nLEStickerControllerLJZI == null || (strLJIIJJI = nLEStickerControllerLJZI.LJIIJJI(nleSlotUUID)) == null) {
            return "";
        }
        return strLJIIJJI;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final float LJ(String nleSlotUUID) {
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        NLEStickerController nLEStickerControllerLJZI = LJZI();
        if (nLEStickerControllerLJZI == null) {
            return 0.0f;
        }
        return nLEStickerControllerLJZI.LJIIIZ(nleSlotUUID);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final boolean LJFF(String nleSlotUUID) {
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        NLEStickerController nLEStickerControllerLJZI = LJZI();
        if (nLEStickerControllerLJZI == null) {
            return false;
        }
        return nLEStickerControllerLJZI.LJIIL(nleSlotUUID);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final float LJIIIIZZ(String nleSlotUUID) {
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        NLEStickerController nLEStickerControllerLJZI = LJZI();
        if (nLEStickerControllerLJZI == null) {
            return 0.0f;
        }
        return nLEStickerControllerLJZI.LJIIJ(nleSlotUUID);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final int LJIIIZ(String nleSlotUUID) {
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        NLEStickerController nLEStickerControllerLJZI = LJZI();
        if (nLEStickerControllerLJZI == null) {
            return -1;
        }
        return nLEStickerControllerLJZI.LIZIZ(nleSlotUUID);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final int LJIILLIIL(String nleSlotUUID) {
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        NLEStickerController nLEStickerControllerLJZI = LJZI();
        if (nLEStickerControllerLJZI == null) {
            return -1;
        }
        return nLEStickerControllerLJZI.LIZ(nleSlotUUID);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final boolean LJIIZILJ(String nleSlotUUID) {
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        NLEStickerController nLEStickerControllerLJZI = LJZI();
        if (nLEStickerControllerLJZI == null) {
            return false;
        }
        return nLEStickerControllerLJZI.LJIIZILJ(nleSlotUUID);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0f0I] */
    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final int LJIJJ(final INLEListenerInfoStickerBuffer iNLEListenerInfoStickerBuffer) {
        if (LJZI() == null) {
            return -1;
        }
        if (iNLEListenerInfoStickerBuffer != null) {
            this.LJ = new NLEInfoStickerBufferCallbackWrapper() { // from class: X.0f0I
                @Override // com.bytedance.ies.nle.editor_jni.NLEInfoStickerBufferCallbackWrapper
                public final Object onGetBuffer(String str) {
                    return iNLEListenerInfoStickerBuffer.LIZ(str);
                }
            };
            NLEStickerController nLEStickerControllerLJZI = LJZI();
            if (nLEStickerControllerLJZI != null) {
                nLEStickerControllerLJZI.LJIJ(this.LJ);
                return 0;
            }
            return 0;
        }
        return 0;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final Map<String, String> LJJIIJ(String str) {
        HashMap<String, String> mapLJIILJJIL;
        NLEStickerController nLEStickerControllerLJZI = LJZI();
        if (nLEStickerControllerLJZI == null || (mapLJIILJJIL = nLEStickerControllerLJZI.LJIILJJIL(str)) == null) {
            return new LinkedHashMap();
        }
        return mapLJIILJJIL;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final NLEPosition LJJIJIIJI(String nleSlotUUID) {
        NLEPosition nLEPositionLJIILL;
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        NLEStickerController nLEStickerControllerLJZI = LJZI();
        if (nLEStickerControllerLJZI == null || (nLEPositionLJIILL = nLEStickerControllerLJZI.LJIILL(nleSlotUUID)) == null) {
            return new NLEPosition();
        }
        return nLEPositionLJIILL;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final int LJJL(int i, long j) {
        NLEStickerController nLEStickerControllerLJZI = LJZI();
        if (nLEStickerControllerLJZI == null) {
            return -1;
        }
        return nLEStickerControllerLJZI.LJJ(i, j);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final int LJJLIL(String str, boolean z) {
        NLEStickerController nLEStickerControllerLJZI = LJZI();
        if (nLEStickerControllerLJZI == null) {
            return -1;
        }
        return nLEStickerControllerLJZI.LJ(str, z);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final int LJIJ(String nleSlotUUID, boolean z) {
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        NLEStickerController nLEStickerControllerLJZI = LJZI();
        if (nLEStickerControllerLJZI == null) {
            return -1;
        }
        return nLEStickerControllerLJZI.LJIJJLI(nleSlotUUID, z);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final NLERectF LJLJJI(String nleSlotUUID, boolean z) {
        NLERectF nLERectFLJI;
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        NLEStickerController nLEStickerControllerLJZI = LJZI();
        if (nLEStickerControllerLJZI == null || (nLERectFLJI = nLEStickerControllerLJZI.LJI(nleSlotUUID, z)) == null) {
            return new NLERectF();
        }
        return nLERectFLJI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0f0C] */
    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final NLEError LJJLIIIJL(String str, Long l, final C0SLB c0slb) {
        long jLongValue = l.longValue();
        ?? r1 = new NLEInfoStickerGetBoundingBoxCallbackWrapper() { // from class: X.0f0C
            @Override // com.bytedance.ies.nle.editor_jni.NLEInfoStickerGetBoundingBoxCallbackWrapper
            public final void onResult(boolean z, int i, HashMap<String, NLERectF> map) {
                c0slb.LIZIZ(i, map);
            }
        };
        NLEStickerController nLEStickerControllerLJZI = LJZI();
        if (nLEStickerControllerLJZI == 0) {
            return null;
        }
        return nLEStickerControllerLJZI.LJIILIIL(str, jLongValue, r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0f0H] */
    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final NLEError LJLLLL(String str, Boolean bool, Long l, final INLEInfoStickerGetBoundingBoxListener iNLEInfoStickerGetBoundingBoxListener) {
        boolean zBooleanValue = bool.booleanValue();
        long jLongValue = l.longValue();
        ?? r5 = new NLEInfoStickerGetBoundingBoxCallbackWrapper() { // from class: X.0f0H
            @Override // com.bytedance.ies.nle.editor_jni.NLEInfoStickerGetBoundingBoxCallbackWrapper
            public final void onResult(boolean z, int i, float f, float f2, float f3, float f4) {
                iNLEInfoStickerGetBoundingBoxListener.LIZ(i, f, f2, f3, f4);
            }
        };
        NLEStickerController nLEStickerControllerLJZI = LJZI();
        if (nLEStickerControllerLJZI == 0) {
            return null;
        }
        return nLEStickerControllerLJZI.LJII(str, zBooleanValue, jLongValue, r5);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final int LJJIL(String str, float f, float f2, float f3, float f4) {
        return LJJLIIIJLLLLLLLZ(str, f, f2, f3, f4, -2.0f);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final int LJLI(String str, float f, float f2, float f3, float f4) {
        NLEStickerController nLEStickerControllerLJZI = LJZI();
        if (nLEStickerControllerLJZI == null) {
            return -1;
        }
        return nLEStickerControllerLJZI.LJIL(str, f, f2, f3, f4);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final int LJIL(String str, float f, float f2, float f3, float f4, float f5) {
        NLEStickerController nLEStickerControllerLJZI = LJZI();
        if (nLEStickerControllerLJZI == null) {
            return -1;
        }
        return nLEStickerControllerLJZI.LJJI(str, f, f2, f3, f4, f5);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final int LJJLIIIJLLLLLLLZ(String str, float f, float f2, float f3, float f4, float f5) {
        NLEStickerController nLEStickerControllerLJZI = LJZI();
        if (nLEStickerControllerLJZI == null) {
            return -1;
        }
        return nLEStickerControllerLJZI.LJIJJ(str, f, f2, f3, f4, f5);
    }
}
