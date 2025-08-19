package X;

import android.graphics.Bitmap;
import com.bytedance.ies.nle.editor_jni.INLEListenerGetImage;
import com.bytedance.ies.nle.editor_jni.INLEMediaRuntime;
import com.bytedance.ies.nle.editor_jni.NLEError;
import com.bytedance.ies.nle.editor_jni.NLEPlayerPreviewMode;
import com.bytedance.ies.nle.editor_jni.NLESegmentBrushSticker;
import com.bytedance.ies.nle.editor_jni.NLE_GET_FRAME_FLAGS;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.utils.SeekPrefMonitor$1$1$2;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VESize;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0eXC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1096630eXC extends C1096370eWm implements INLEMediaRuntime {
    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final void LJJJ(int i, int i2) {
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJJLIIIJJIZ(ArrayList<Long> arrayList, int i, int i2, NLE_GET_FRAME_FLAGS nle_get_frame_flags, INLEListenerGetImage iNLEListenerGetImage) {
        return 0;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJJZZI(long j) {
        return -1;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJIILL() {
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null) {
            return -301;
        }
        return vEEditorLJLJL.cancelGetVideoFrames();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJIJI() {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final Bitmap LJJI() {
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null) {
            return null;
        }
        return vEEditorLJLJL.getCurrDisplayImage();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final boolean LJJIII() {
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null) {
            return false;
        }
        return vEEditorLJLJL.isUseFilterProcess();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final String LJJIJIL() {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final void LJJJLZIJ() {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJJLIIIJ() {
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null) {
            return -301;
        }
        return vEEditorLJLJL.lockSeekVideoClip(-1);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final void LJJLIIIJILLIZJL() {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJJLIIJ() {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final Pair<Integer, Integer> getCanvasSize() {
        return new Pair<>(0, 0);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final Pair<Integer, Integer> LJII() {
        VESize vESize;
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null || (vESize = vEEditorLJLJL.getVideoResolution()) == null) {
            vESize = new VESize(0, 0);
        }
        return new Pair<>(Integer.valueOf(vESize.width), Integer.valueOf(vESize.height));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final Pair<Integer, Integer> LJJ() {
        VESize vESize;
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null || (vESize = vEEditorLJLJL.getInitSize()) == null) {
            vESize = new VESize(0, 0);
        }
        return new Pair<>(Integer.valueOf(vESize.width), Integer.valueOf(vESize.height));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final String LJIIJ(String str) {
        String metadata;
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null || (metadata = vEEditorLJLJL.getMetadata(str)) == null) {
            return "-301";
        }
        return metadata;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final Bitmap LJJIFFI(int i) {
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null) {
            return null;
        }
        return vEEditorLJLJL.getCurrDisplayImage(i);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJJIJIIJIL(String str) {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJJIJL(SeekPrefMonitor$1$1$2 seekPrefMonitor$1$1$2) {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final long LJJIZ(boolean z) {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJJJJ(boolean z) {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJJJLL(long j) {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJJJZ(boolean z) {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJJLIIIIJ(String str) {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJJLL(boolean z) {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final NLEError LJJZ(NLEPlayerPreviewMode nLEPlayerPreviewMode) {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJLJI(String str) {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJLL(int i) {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final void setBackgroundColor(int i) {
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL != null) {
            vEEditorLJLJL.setBackgroundColor(i);
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final String LJJJJLI(String nleSlotUUID) {
        String keyFrameParam;
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        Integer numLJIIJ = LJJJJZ().LJIIJ(nleSlotUUID);
        if (numLJIIJ == null) {
            return "";
        }
        numLJIIJ.intValue();
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null || (keyFrameParam = vEEditorLJLJL.getKeyFrameParam(numLJIIJ.intValue(), C724860SOr.LIZ(0L))) == null) {
            return "-301";
        }
        return keyFrameParam;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJLILLLLZI(String nleSlotUUID) {
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        Integer numLJIIJJI = LJJJJZ().LJIIJJI(nleSlotUUID);
        if (numLJIIJJI == null) {
            return -1;
        }
        numLJIIJJI.intValue();
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null) {
            return -301;
        }
        return vEEditorLJLJL.lockSeekVideoClip(numLJIIJJI.intValue());
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJJIJLIJ(int i, boolean z) {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJJJJI(String str, boolean z) {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJJJJL(String str, NLESegmentBrushSticker nLESegmentBrushSticker) {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final String LJJJI(String nleSlotUUID, String str) {
        VEEditor vEEditorLJLJL;
        VEEditor vEEditorLJLJL2;
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        Integer numLJIILLIIL = LJJJJZ().LJIILLIIL(nleSlotUUID);
        if (numLJIILLIIL != null && numLJIILLIIL.intValue() >= 0) {
            Integer numLJIIJJI = LJJJJZ().LJIIJJI(nleSlotUUID);
            if (numLJIIJJI != null && numLJIIJJI.intValue() >= 0 && (vEEditorLJLJL2 = LJLJL()) != null) {
                vEEditorLJLJL2.getClipFileInfoStringWithPath(0, numLJIILLIIL.intValue(), numLJIIJJI.intValue(), str);
            }
        } else {
            Integer numLJII = LJJJJZ().LJII(nleSlotUUID);
            if (numLJII != null && numLJII.intValue() >= 0) {
                LJJJJZ().getClass();
                Integer num = 0;
                if (num != null && num.intValue() >= 0 && (vEEditorLJLJL = LJLJL()) != null) {
                    vEEditorLJLJL.getClipFileInfoStringWithPath(1, numLJII.intValue(), num.intValue(), str);
                    return "";
                }
            }
        }
        return "";
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJJJJIZL(double d, double d2, double d3) {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJJJJLL(double d, double d2, double d3) {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJLLI(String str, String str2, boolean z) {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final void LJJIIZ(float f, float f2, float f3, int i, int i2) throws JSONException {
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL != null) {
            vEEditorLJLJL.setDisplayState(f, f2, f3, i, i2);
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJJIIZI(int i, String str, long j, long j2, boolean z) {
        throw new NotImplementedError(Intrinsics.stringPlus("An operation is not implemented: ", "Not yet implemented"));
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJJLI(ArrayList<Long> timeStamp, int i, int i2, NLE_GET_FRAME_FLAGS flag, boolean z, final INLEListenerGetImage l) {
        VEEditor.GET_FRAMES_FLAGS get_frames_flags;
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(flag, "flag");
        Intrinsics.checkNotNullParameter(l, "l");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(timeStamp, 10));
        Iterator<Long> it = timeStamp.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(C724860SOr.LIZ(it.next().longValue())));
        }
        int[] intArray = CollectionsKt___CollectionsKt.toIntArray(arrayList);
        VEEditor vEEditorLJLJL = LJLJL();
        if (vEEditorLJLJL == null) {
            return -301;
        }
        int i3 = C1IBA.LJIILLIIL[flag.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                get_frames_flags = VEEditor.GET_FRAMES_FLAGS.GET_FRAMES_MODE_NOEFFECT;
            } else {
                get_frames_flags = VEEditor.GET_FRAMES_FLAGS.GET_FRAMES_MODE_NOEFFECT;
            }
        } else {
            get_frames_flags = VEEditor.GET_FRAMES_FLAGS.GET_FRAMES_MODE_NORMAL;
        }
        return vEEditorLJLJL.getImages(intArray, i, i2, get_frames_flags, new InterfaceC730850Seu() { // from class: X.0eXD
            @Override // X.InterfaceC730850Seu
            public final int LIZ(byte[] bArr, int i4, int i5, int i6, float f) {
                INLEListenerGetImage l2 = l;
                Intrinsics.checkNotNullParameter(l2, "$l");
                return l2.LIZ(bArr, i4, i5, i6, f);
            }
        });
    }
}
