package X;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.INLEEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLETrackEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.NLETrackEditorImpl;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tw8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C767010Tw8 implements InterfaceC725460SQz<INLETrackEditor> {
    public final NLEModel LIZ;
    public final Function2<INLEEditor, BaseOperation, Unit> LIZIZ;
    public final List<NLETrackEditorImpl> LIZJ;

    @Override // X.InterfaceC725460SQz
    public final Object LIZ() {
        Iterator it = ((ArrayList) this.LIZJ).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (Intrinsics.areEqual(((INLETrackEditor) next).LJJIIJ(), "duel_track")) {
                return next;
            }
        }
        return null;
    }

    @Override // X.InterfaceC725460SQz
    public final void LJFF(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        Iterator<NLETrackEditorImpl> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            it.next().LJFF(nleModel);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C767010Tw8(NLEModel nleModel, Function2<? super INLEEditor, ? super BaseOperation, Unit> handleOperationDelegate) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        Intrinsics.checkNotNullParameter(handleOperationDelegate, "handleOperationDelegate");
        this.LIZ = nleModel;
        this.LIZIZ = handleOperationDelegate;
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            NLETrack nLETrack = next;
            Intrinsics.checkNotNull(nLETrack);
            String strLIZ = C766930Tw0.LIZ(nLETrack);
            if (strLIZ != null && strLIZ.length() != 0 && !nLETrack.LJJLIIIJ()) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            NLETrack nLETrack2 = (NLETrack) it2.next();
            NLEModel nLEModel = this.LIZ;
            Intrinsics.checkNotNull(nLETrack2);
            String strLIZ2 = C766930Tw0.LIZ(nLETrack2);
            Intrinsics.checkNotNull(strLIZ2);
            NLETrackEditorImpl nLETrackEditorImpl = new NLETrackEditorImpl(nLEModel, new C766990Tw6(false, strLIZ2));
            nLETrackEditorImpl.LIZJ = new ALambdaS491S0200000_18(this, nLETrackEditorImpl, 131);
            arrayList2.add(nLETrackEditorImpl);
        }
        this.LIZJ = arrayList2;
    }
}
