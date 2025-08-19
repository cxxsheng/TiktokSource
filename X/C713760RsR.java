package X;

import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentSticker;
import com.bytedance.ies.nle.editor_jni.NLEStyStickerAnim;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.editor.nlepro.operate.sticker.BaseStickerParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RsR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C713760RsR extends AbstractC712450RqK {
    public final BaseStickerParams LIZIZ;

    public C713760RsR(BaseStickerParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZIZ = params;
    }

    @Override // X.AbstractC712450RqK
    public final void LIZJ(NLEEditor nleEditor) {
        Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 1.executeNLE ");
        sb.append(this.LIZIZ);
        LJFF(StringBuilderCache.release(sb));
        NLEModel nLEModelLJIIIZ = nleEditor.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
        String str = this.LIZIZ.LIZIZ;
        Intrinsics.checkNotNull(str);
        NLETrackSlot nLETrackSlotLIZ = C1146840fqB.LIZ(nLEModelLJIIIZ, str);
        if (nLETrackSlotLIZ != null) {
            LJII(nLETrackSlotLIZ);
        }
    }

    public final void LJII(NLETrackSlot slot) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(slot, "slot");
        slot.LJJIIJ(this.LIZIZ.LIZJ);
        slot.LJJIJLIJ(this.LIZIZ.LIZLLL * 1000);
        long j = this.LIZIZ.LJ;
        long j2 = -2;
        if (j != -2) {
            j2 = j * 1000;
        }
        slot.LJJIII(j2);
        slot.LJJIL((this.LIZIZ.LJFF - 0.5f) * 2);
        slot.LJJIZ(C713790RsU.LIZ(this.LIZIZ.LJI));
        slot.LJJIJIL(this.LIZIZ.LJII);
        slot.LJJIJL(this.LIZIZ.LJIIIZ);
        NLESegmentSticker nLESegmentStickerLIZ = NLESegmentSticker.LIZ(slot.LJJLIIIJILLIZJL());
        if (nLESegmentStickerLIZ != null) {
            nLESegmentStickerLIZ.setAlpha(this.LIZIZ.LJIIIIZZ);
            C713770RsS c713770RsS = this.LIZIZ.LJIIJ;
            if (c713770RsS == null) {
                nLESegmentStickerLIZ.LJFF(null);
                return;
            }
            if (nLESegmentStickerLIZ.LIZIZ() == null) {
                nLESegmentStickerLIZ.LJFF(new NLEStyStickerAnim());
            }
            NLEStyStickerAnim nLEStyStickerAnimLIZIZ = nLESegmentStickerLIZ.LIZIZ();
            Integer num = c713770RsS.LIZJ;
            int iIntValue2 = 0;
            if (num != null) {
                Intrinsics.checkNotNull(num);
                iIntValue = (int) (num.intValue() * 1000);
            } else {
                iIntValue = 0;
            }
            nLEStyStickerAnimLIZIZ.LJIIIZ(iIntValue);
            Integer num2 = c713770RsS.LJ;
            if (num2 != null) {
                Intrinsics.checkNotNull(num2);
                iIntValue2 = (int) (num2.intValue() * 1000);
            }
            nLEStyStickerAnimLIZIZ.LJIIL(iIntValue2);
            nLEStyStickerAnimLIZIZ.LJIIJ(c713770RsS.LIZ);
            String str = c713770RsS.LIZIZ;
            if (str != null) {
                if (nLEStyStickerAnimLIZIZ.LIZIZ() == null) {
                    nLEStyStickerAnimLIZIZ.LJIIIIZZ(new NLEResourceNode());
                }
                nLEStyStickerAnimLIZIZ.LIZIZ().LJIILJJIL(str);
            }
            String str2 = c713770RsS.LIZLLL;
            if (str2 == null) {
                return;
            }
            if (nLEStyStickerAnimLIZIZ.LJ() == null) {
                nLEStyStickerAnimLIZIZ.LJIIJJI(new NLEResourceNode());
            }
            nLEStyStickerAnimLIZIZ.LJ().LJIILJJIL(str2);
        }
    }
}
