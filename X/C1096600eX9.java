package X;

import com.bytedance.ies.nle.editor_jni.INLEInfoStickerGetBoundingBoxListener;
import com.bytedance.ies.nle.editor_jni.INLEListenerInfoStickerBuffer;
import com.bytedance.ies.nle.editor_jni.INLEStickerRuntime;
import com.bytedance.ies.nle.editor_jni.NLEError;
import com.bytedance.ies.nle.editor_jni.NLEPosition;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VEListener;
import java.nio.ByteBuffer;
import java.util.Map;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eX9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1096600eX9 extends C1096370eWm implements INLEStickerRuntime {
    public INLEListenerInfoStickerBuffer LIZIZ;

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final int LIZIZ() {
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null) {
            return -1;
        }
        return vEEditorLJLJL.stopStickerAnimationPreview();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final Map<String, String> LJJIIJ(String str) {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final boolean LJJJJZI(String str) {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final int LJJLJLI(String str) {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final int LJIJJ(INLEListenerInfoStickerBuffer iNLEListenerInfoStickerBuffer) {
        this.LIZIZ = iNLEListenerInfoStickerBuffer;
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null) {
            return -301;
        }
        return vEEditorLJLJL.setInfoStickerBufferCallback(new VEListener.VEInfoStickerBufferListener() { // from class: X.0eX8
            /* JADX WARN: Code restructure failed: missing block: B:11:0x0040, code lost:
            
                r0 = "";
             */
            @Override // com.ss.android.vesdk.VEListener.VEInfoStickerBufferListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final android.graphics.Bitmap onGetBuffer(int r5) {
                /*
                    r4 = this;
                    X.0eX9 r1 = r4.LIZ
                    java.lang.String r0 = "this$0"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                    com.bytedance.ies.nle.editor_jni.INLEListenerInfoStickerBuffer r3 = r1.LIZIZ
                    r0 = 0
                    if (r3 == 0) goto L46
                    com.bytedance.ies.nlemediajava.DefaultNLEIdVEIndexMapper r0 = r1.LJJJJZ()
                    kotlin.Lazy r0 = r0.LIZJ
                    java.lang.Object r0 = r0.getValue()
                    java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
                    java.util.Set r0 = r0.entrySet()
                    java.util.Iterator r2 = r0.iterator()
                L20:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L40
                    java.lang.Object r1 = r2.next()
                    java.util.Map$Entry r1 = (java.util.Map.Entry) r1
                    java.lang.Object r0 = r1.getValue()
                    java.lang.Number r0 = (java.lang.Number) r0
                    int r0 = r0.intValue()
                    if (r0 != r5) goto L20
                    java.lang.Object r0 = r1.getKey()
                    java.lang.String r0 = (java.lang.String) r0
                    if (r0 != 0) goto L42
                L40:
                    java.lang.String r0 = ""
                L42:
                    android.graphics.Bitmap r0 = r3.LIZ(r0)
                L46:
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1096590eX8.onGetBuffer(int):android.graphics.Bitmap");
            }
        });
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final int LJJII(int i) {
        C1096650eXE c1096650eXELJJIII = LJLJJLL().LJJIII();
        c1096650eXELJJIII.LJIILJJIL = i;
        VEEditor vEEditor = c1096650eXELJJIII.LIZLLL;
        if (vEEditor == null) {
            return -1;
        }
        return vEEditor.setInfoStickerRestoreMode(i);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final String LIZJ(String nleSlotUUID) {
        String infoStickerTemplateParams;
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        Integer numLJIIJ = LJJJJZ().LJIIJ(nleSlotUUID);
        if (numLJIIJ == null) {
            return "";
        }
        numLJIIJ.intValue();
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null || (infoStickerTemplateParams = vEEditorLJLJL.getInfoStickerTemplateParams(numLJIIJ.intValue())) == null) {
            return "-301";
        }
        return infoStickerTemplateParams;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final float LJ(String nleSlotUUID) {
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        Integer numLJIIJ = LJJJJZ().LJIIJ(nleSlotUUID);
        if (numLJIIJ == null) {
            return -1.0f;
        }
        numLJIIJ.intValue();
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null) {
            return -301.0f;
        }
        return vEEditorLJLJL.getInfoStickerRotate(numLJIIJ.intValue());
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final boolean LJFF(String nleSlotUUID) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null) {
            return false;
        }
        Integer numLJIIJ = LJJJJZ().LJIIJ(nleSlotUUID);
        if (numLJIIJ == null) {
            iIntValue = -1;
        } else {
            iIntValue = numLJIIJ.intValue();
        }
        return vEEditorLJLJL.getInfoStickerVisible(iIntValue);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final float LJIIIIZZ(String nleSlotUUID) {
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        Integer numLJIIJ = LJJJJZ().LJIIJ(nleSlotUUID);
        if (numLJIIJ == null) {
            return -1.0f;
        }
        numLJIIJ.intValue();
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null) {
            return -301.0f;
        }
        return vEEditorLJLJL.getInfoStickerScale(numLJIIJ.intValue());
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final int LJIIIZ(String nleSlotUUID) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null) {
            return -301;
        }
        Integer numLJIIJ = LJJJJZ().LJIIJ(nleSlotUUID);
        if (numLJIIJ == null) {
            iIntValue = -1;
        } else {
            iIntValue = numLJIIJ.intValue();
        }
        return vEEditorLJLJL.cancelInfoStickerPin(iIntValue);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final boolean LJIILJJIL(String nleSlotUUID) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null) {
            return false;
        }
        Integer numLJIIJ = LJJJJZ().LJIIJ(nleSlotUUID);
        if (numLJIIJ == null) {
            iIntValue = -1;
        } else {
            iIntValue = numLJIIJ.intValue();
        }
        return vEEditorLJLJL.getStickerIsDynamic(iIntValue);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final int LJIILLIIL(String nleSlotUUID) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null) {
            return -301;
        }
        Integer numLJIIJ = LJJJJZ().LJIIJ(nleSlotUUID);
        if (numLJIIJ == null) {
            iIntValue = -1;
        } else {
            iIntValue = numLJIIJ.intValue();
        }
        return vEEditorLJLJL.beginInfoStickerPin(iIntValue);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final boolean LJIIZILJ(String nleSlotUUID) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null) {
            return false;
        }
        Integer numLJIIJ = LJJJJZ().LJIIJ(nleSlotUUID);
        if (numLJIIJ == null) {
            iIntValue = -1;
        } else {
            iIntValue = numLJIIJ.intValue();
        }
        return vEEditorLJLJL.isInfoStickerAnimatable(iIntValue);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final NLEPosition LJJIJIIJI(String nleSlotUUID) {
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        NLEPosition nLEPosition = new NLEPosition();
        Integer numLJIIJ = LJJJJZ().LJIIJ(nleSlotUUID);
        if (numLJIIJ == null) {
            return nLEPosition;
        }
        numLJIIJ.intValue();
        float[] fArr = {0.0f, 0.0f};
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL != null) {
            vEEditorLJLJL.getSrtInfoStickerInitPosition(numLJIIJ.intValue(), fArr);
        }
        nLEPosition.LIZJ(fArr[0]);
        nLEPosition.LIZLLL(fArr[1]);
        return nLEPosition;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final byte[] LJLIL(String nleSlotUUID) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        ByteBuffer[] byteBufferArr = new ByteBuffer[1];
        ByteBuffer byteBuffer = byteBufferArr[0];
        if (byteBuffer != null) {
            byteBuffer.rewind();
        }
        ByteBuffer byteBuffer2 = byteBufferArr[0];
        if (byteBuffer2 != null) {
            byteBuffer2.remaining();
        }
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL != null) {
            Integer numLJIIJ = LJJJJZ().LJIIJ(nleSlotUUID);
            if (numLJIIJ == null) {
                iIntValue = -1;
            } else {
                iIntValue = numLJIIJ.intValue();
            }
            vEEditorLJLJL.getInfoStickerPinData(iIntValue, byteBufferArr);
        }
        ByteBuffer byteBuffer3 = byteBufferArr[0];
        if (byteBuffer3 == null) {
            return new byte[0];
        }
        byte[] bArr = new byte[byteBuffer3.remaining()];
        byteBuffer3.get(bArr);
        return bArr;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final int LJJL(int i, long j) {
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null) {
            return -1;
        }
        return vEEditorLJLJL.startStickerAnimationPreview(C724860SOr.LIZ(j), i);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final int LJJLIL(String nleSlotUUID, boolean z) {
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        VEEditor vEEditorLJLJL = LJLJL();
        int iIntValue = -1;
        if (vEEditorLJLJL == null) {
            return -1;
        }
        Integer numLJIIJ = LJJJJZ().LJIIJ(nleSlotUUID);
        if (numLJIIJ != null) {
            iIntValue = numLJIIJ.intValue();
        }
        return vEEditorLJLJL.enableStickerAnimationPreview(iIntValue, z);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final int LJIJ(String nleSlotUUID, boolean z) {
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        Integer numLJIIJ = LJJJJZ().LJIIJ(nleSlotUUID);
        if (numLJIIJ == null) {
            return -1;
        }
        numLJIIJ.intValue();
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null) {
            return -301;
        }
        return vEEditorLJLJL.setSrtManipulateState(numLJIIJ.intValue(), z);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.ies.nle.editor_jni.NLERectF LJLJJI(java.lang.String r4, boolean r5) {
        /*
            r3 = this;
            java.lang.String r0 = "nleSlotUUId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.bytedance.ies.nlemediajava.DefaultNLEIdVEIndexMapper r0 = r3.LJJJJZ()
            java.lang.Integer r0 = r0.LJIIJ(r4)
            if (r0 != 0) goto L15
            com.bytedance.ies.nle.editor_jni.NLERectF r0 = new com.bytedance.ies.nle.editor_jni.NLERectF
            r0.<init>()
            return r0
        L15:
            r0.intValue()
            if (r5 == 0) goto L48
            com.ss.android.vesdk.VEEditor r1 = r3.LJLJL()
            if (r1 == 0) goto L57
            int r0 = r0.intValue()
            float[] r2 = r1.getInfoStickerBoundingBox(r0)
        L28:
            if (r2 == 0) goto L57
            com.bytedance.ies.nle.editor_jni.NLERectF r1 = new com.bytedance.ies.nle.editor_jni.NLERectF
            r1.<init>()
            r0 = 0
            r0 = r2[r0]
            r1.setLeft(r0)
            r0 = 1
            r0 = r2[r0]
            r1.setBottom(r0)
            r0 = 2
            r0 = r2[r0]
            r1.setRight(r0)
            r0 = 3
            r0 = r2[r0]
            r1.setTop(r0)
            return r1
        L48:
            com.ss.android.vesdk.VEEditor r1 = r3.LJLJL()
            if (r1 == 0) goto L57
            int r0 = r0.intValue()
            float[] r2 = r1.getInfoStickerBoundingBoxWithoutRotate(r0)
            goto L28
        L57:
            com.bytedance.ies.nle.editor_jni.NLERectF r0 = new com.bytedance.ies.nle.editor_jni.NLERectF
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1096600eX9.LJLJJI(java.lang.String, boolean):com.bytedance.ies.nle.editor_jni.NLERectF");
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final NLEError LJJLIIIJL(String str, Long l, C0SLB c0slb) {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final NLEError LJLLLL(String str, Boolean bool, Long l, INLEInfoStickerGetBoundingBoxListener iNLEInfoStickerGetBoundingBoxListener) {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final int LJJIL(String str, float f, float f2, float f3, float f4) {
        return LJJLIIIJLLLLLLLZ(str, f, f2, f3, f4, -2.0f);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final int LJLI(String str, float f, float f2, float f3, float f4) {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final int LJIL(String str, float f, float f2, float f3, float f4, float f5) {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEStickerRuntime
    public final int LJJLIIIJLLLLLLLZ(String str, float f, float f2, float f3, float f4, float f5) {
        Integer numLJIIJ;
        int infoStickerPosition;
        if (str == null || (numLJIIJ = LJJJJZ().LJIIJ(str)) == null) {
            return -1;
        }
        if (((int) f4) != -2) {
            VEEditor vEEditorLJLJL = LJLJL();
            if (vEEditorLJLJL == null) {
                infoStickerPosition = -1;
            } else {
                infoStickerPosition = vEEditorLJLJL.setInfoStickerScale(numLJIIJ.intValue(), f4);
            }
        } else {
            infoStickerPosition = 0;
        }
        if (((int) f3) != -2) {
            VEEditor vEEditorLJLJL2 = LJLJL();
            if (vEEditorLJLJL2 == null) {
                infoStickerPosition = -1;
            } else {
                infoStickerPosition = vEEditorLJLJL2.setInfoStickerRotation(numLJIIJ.intValue(), f3);
            }
        }
        if (((int) f) != -2 || ((int) f2) != -2) {
            VEEditor vEEditorLJLJL3 = LJLJL();
            if (vEEditorLJLJL3 == null) {
                infoStickerPosition = -1;
            } else {
                infoStickerPosition = vEEditorLJLJL3.setInfoStickerPosition(numLJIIJ.intValue(), f, f2);
            }
        }
        if (((int) f5) != -2) {
            VEEditor vEEditorLJLJL4 = LJLJL();
            if (vEEditorLJLJL4 == null) {
                return -1;
            }
            return vEEditorLJLJL4.setInfoStickerAlpha(numLJIIJ.intValue(), f5);
        }
        return infoStickerPosition;
    }
}
