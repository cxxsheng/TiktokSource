package X;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLESegmentInfoSticker;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RsJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C713680RsJ {
    public static final /* synthetic */ int LIZ = 0;

    public static NLESegmentInfoSticker LIZ(NLEModel nLEModel, StickerItemModel stickerItemModel) {
        ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModel.LJJLIIIJL();
        if (arrayListLJJLIIIJL != null) {
            Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
            while (it.hasNext()) {
                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = it.next().LJJLIIIJLLLLLLLZ();
                if (arrayListLJJLIIIJLLLLLLLZ != null) {
                    Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                    while (it2.hasNext()) {
                        NLETrackSlot next = it2.next();
                        NLESegmentInfoSticker nLESegmentInfoStickerLJIIIZ = NLESegmentInfoSticker.LJIIIZ(next.LJJLIIIJILLIZJL());
                        if (nLESegmentInfoStickerLJIIIZ != null && nLESegmentInfoStickerLJIIIZ.LJIIJJI().LJIIIIZZ() == NLEResType.INFO_STICKER && Intrinsics.areEqual(nLESegmentInfoStickerLJIIIZ.LJIIJJI().LJFF(), stickerItemModel.stickerId) && next.LIZJ() == stickerItemModel.layerWeight) {
                            return nLESegmentInfoStickerLJIIIZ;
                        }
                    }
                }
            }
            return null;
        }
        return null;
    }
}
