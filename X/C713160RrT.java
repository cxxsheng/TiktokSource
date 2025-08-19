package X;

import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentInfoSticker;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RrT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C713160RrT extends AbstractC712450RqK {
    public final C713810RsW LIZIZ;

    public C713160RrT(C713810RsW params) {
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
        if (NLESegmentInfoSticker.LJIIIZ(slot.LJJLIIIJILLIZJL()) != null) {
            if (this.LIZIZ.LJIILLIIL != null) {
                if (slot.LJJLIIIJJIZ() == null) {
                    slot.LJLIL(new NLEResourceNode());
                }
                slot.LJJLIIIJJIZ().LJIILJJIL(this.LIZIZ.LJIILLIIL);
            } else {
                slot.LJLIL(null);
            }
        }
        new C713760RsR(this.LIZIZ).LJII(slot);
    }
}
