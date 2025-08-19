package X;

import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLESegmentTimeEffect;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RpI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C711810RpI extends AbstractC712450RqK {
    @Override // X.AbstractC712450RqK
    public final void LIZ(INLEMediaSession nleSession) {
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        nleSession.LJIIIIZZ().prepare();
    }

    @Override // X.AbstractC712450RqK
    public final void LIZJ(NLEEditor nleEditor) {
        NLETrack next;
        Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleEditor.LJIIIZ().LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        loop0: while (true) {
            if (it.hasNext()) {
                next = it.next();
                NLETrack nLETrack = next;
                if (nLETrack.LJJJZ() == NLETrackType.EFFECT) {
                    ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrack.LJJLIIIJLLLLLLLZ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                    if (!(arrayListLJJLIIIJLLLLLLLZ instanceof Collection) || !arrayListLJJLIIIJLLLLLLLZ.isEmpty()) {
                        Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                        while (it2.hasNext()) {
                            if (NLESegmentTimeEffect.LIZ(it2.next().LJJLIIIJILLIZJL()) != null) {
                                break loop0;
                            }
                        }
                    }
                }
            } else {
                next = null;
                break;
            }
        }
        nleEditor.LJIIIZ().LJJLIIIJLLLLLLLZ(next);
    }
}
