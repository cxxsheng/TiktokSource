package X;

import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentSubtitleSticker;
import com.bytedance.ies.nle.editor_jni.NLEStyStickerAnim;
import com.bytedance.ies.nle.editor_jni.NLEStyText;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RsP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C713740RsP extends AbstractC712450RqK {
    public final C713820RsX LIZIZ;

    public C713740RsP(C713820RsX lyricStickerParams) {
        Intrinsics.checkNotNullParameter(lyricStickerParams, "lyricStickerParams");
        this.LIZIZ = lyricStickerParams;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(lyricStickerParams);
        LJFF(StringBuilderCache.release(sb));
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
        Intrinsics.checkNotNullParameter(slot, "slot");
        NLESegmentSubtitleSticker nLESegmentSubtitleStickerLJIIIZ = NLESegmentSubtitleSticker.LJIIIZ(slot.LJJLIIIJILLIZJL());
        if (nLESegmentSubtitleStickerLJIIIZ != null) {
            String str = this.LIZIZ.LJIILJJIL;
            if (str != null) {
                if (nLESegmentSubtitleStickerLJIIIZ.LJIIL() == null) {
                    NLEResourceNode nLEResourceNode = new NLEResourceNode();
                    nLEResourceNode.LJIJ(NLEResType.SRT);
                    nLESegmentSubtitleStickerLJIIIZ.LJIIZILJ(nLEResourceNode);
                }
                nLESegmentSubtitleStickerLJIIIZ.LJIIL().LJIILJJIL(str);
            }
            C713820RsX c713820RsX = this.LIZIZ;
            if (c713820RsX.LJIILLIIL == null && c713820RsX.LJIIZILJ == null) {
                nLESegmentSubtitleStickerLJIIIZ.LJIJ(null);
            } else {
                if (nLESegmentSubtitleStickerLJIIIZ.LJIILIIL() == null) {
                    nLESegmentSubtitleStickerLJIIIZ.LJIJ(new NLEStyText());
                }
                if (this.LIZIZ.LJIILLIIL != null) {
                    if (nLESegmentSubtitleStickerLJIIIZ.LJIILIIL().LJIIJ() == null) {
                        NLEStyText nLEStyTextLJIILIIL = nLESegmentSubtitleStickerLJIIIZ.LJIILIIL();
                        NLEResourceNode nLEResourceNode2 = new NLEResourceNode();
                        nLEResourceNode2.LJIJ(NLEResType.FONT);
                        nLEStyTextLJIILIIL.LJJIZ(nLEResourceNode2);
                    }
                    nLESegmentSubtitleStickerLJIIIZ.LJIILIIL().LJIIJ().LJIILJJIL(this.LIZIZ.LJIILLIIL);
                } else {
                    nLESegmentSubtitleStickerLJIIIZ.LJIILIIL().LJJIZ(null);
                }
                if (this.LIZIZ.LJIIZILJ != null) {
                    NLEStyText nLEStyTextLJIILIIL2 = nLESegmentSubtitleStickerLJIIIZ.LJIILIIL();
                    Intrinsics.checkNotNull(this.LIZIZ.LJIIZILJ);
                    nLEStyTextLJIILIIL2.LJJJJI(r0.intValue());
                }
            }
            String str2 = this.LIZIZ.LJIJ;
            if (str2 != null) {
                nLESegmentSubtitleStickerLJIIIZ.LJIILL(str2);
            }
            nLESegmentSubtitleStickerLJIIIZ.setTimeClipStart(this.LIZIZ.LJIJJ * 1000);
            long j = this.LIZIZ.LJIJJLI;
            long j2 = -2;
            if (j != -2) {
                j2 = j * 1000;
            }
            nLESegmentSubtitleStickerLJIIIZ.setTimeClipEnd(j2);
            if (nLESegmentSubtitleStickerLJIIIZ.LIZIZ() == null) {
                nLESegmentSubtitleStickerLJIIIZ.LJFF(new NLEStyStickerAnim());
            }
            nLESegmentSubtitleStickerLJIIIZ.LIZIZ().LJIIJ(this.LIZIZ.LJIJI);
        }
        new C713760RsR(this.LIZIZ).LJII(slot);
    }
}
