package X;

import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLESegmentTextSticker;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RrX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C713200RrX extends AbstractC712450RqK {
    public final C0S1O LIZIZ;

    public C713200RrX(C0S1O params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZIZ = params;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(params);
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
        NLESegmentTextSticker nLESegmentTextStickerLJIIIZ = NLESegmentTextSticker.LJIIIZ(slot.LJJLIIIJILLIZJL());
        if (nLESegmentTextStickerLJIIIZ != null && !Intrinsics.areEqual(nLESegmentTextStickerLJIIIZ.LJIILL(), this.LIZIZ.LJIIJJI)) {
            nLESegmentTextStickerLJIIIZ.LJIILIIL(this.LIZIZ.LJIIJJI);
        }
        new C713760RsR(this.LIZIZ).LJII(slot);
    }
}
