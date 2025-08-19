package X;

import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLESegmentTextTemplate;
import com.bytedance.ies.nle.editor_jni.NLETextTemplateClip;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RsN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C713720RsN extends AbstractC712450RqK {
    public final C713220RrZ LIZIZ;

    public C713720RsN(C713220RrZ params) {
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
        NLESegmentTextTemplate nLESegmentTextTemplateLIZJ = NLESegmentTextTemplate.LIZJ(slot.LJJLIIIJILLIZJL());
        if (nLESegmentTextTemplateLIZJ != null) {
            if (nLESegmentTextTemplateLIZJ.LJFF().size() > 0) {
                nLESegmentTextTemplateLIZJ.LJFF().get(0).LJ(this.LIZIZ.LJIIL);
            } else {
                if (this.LIZIZ.LJIIL == null) {
                    return;
                }
                NLETextTemplateClip nLETextTemplateClip = new NLETextTemplateClip();
                nLETextTemplateClip.LJ(this.LIZIZ.LJIIL);
                nLESegmentTextTemplateLIZJ.LIZIZ(nLETextTemplateClip);
            }
        }
    }
}
