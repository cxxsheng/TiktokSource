package X;

import com.bytedance.ies.nle.editor_jni.NLELokiResourceProtocol;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLERefactoredComposerFilter;
import com.bytedance.ies.nle.editor_jni.NLERefactoredComposerSegment;
import com.bytedance.ies.nle.editor_jni.NLERefactoredComposerSegmentItem;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLEStringFloatPair;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.FilterParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.FilterParamsNewType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rr0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C712870Rr0 {
    public static final NLETrack LIZ(NLEModel nLEModel) {
        Intrinsics.checkNotNullParameter(nLEModel, "<this>");
        NLETrack nLETrack = new NLETrack();
        nLETrack.LJJIJLIJ(0L);
        nLETrack.LJJIII(-2L);
        C712020Rpd.LJIJ(nLETrack, "ADJUSTMENT");
        NLETrackSlot nLETrackSlot = new NLETrackSlot();
        nLETrackSlot.LJJIJLIJ(0L);
        nLETrackSlot.LJJIII(-2L);
        nLETrackSlot.LJLIIL(new NLERefactoredComposerSegment());
        nLETrack.LJJJJ(nLETrackSlot);
        nLEModel.LJJJI(nLETrack);
        return nLETrack;
    }

    public static final boolean LIZIZ(NLEModel nLEModel) {
        Intrinsics.checkNotNullParameter(nLEModel, "<this>");
        ArrayList<NLERefactoredComposerFilter> arrayListLJJLIIIJJI = nLEModel.LJJJLL().LJJLIIIJJI();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJJI, "getRefactoredComposerFilters(...)");
        Iterator<NLERefactoredComposerFilter> it = arrayListLJJLIIIJJI.iterator();
        while (it.hasNext()) {
            NLERefactoredComposerFilter next = it.next();
            NLERefactoredComposerFilter nLERefactoredComposerFilter = next;
            Intrinsics.checkNotNull(nLERefactoredComposerFilter);
            if (C712930Rr6.LIZ(nLERefactoredComposerFilter) == FilterParamsNewType.ADJUSTMENT) {
                if (next != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public static final NLERefactoredComposerSegmentItem LIZJ(FilterParams filterParams) {
        String str;
        String str2;
        float f;
        Intrinsics.checkNotNullParameter(filterParams, "<this>");
        NLERefactoredComposerSegmentItem nLERefactoredComposerSegmentItem = new NLERefactoredComposerSegmentItem();
        NLEResourceNode nLEResourceNode = new NLEResourceNode();
        C712880Rr1 c712880Rr1 = filterParams.LIZIZ;
        String str3 = null;
        if (c712880Rr1 != null) {
            str = c712880Rr1.LIZIZ;
        } else {
            str = null;
        }
        nLEResourceNode.LJIILL(new NLELokiResourceProtocol(str).LIZIZ());
        nLEResourceNode.LJIJ(NLEResType.COMPOSER);
        C712880Rr1 c712880Rr12 = filterParams.LIZIZ;
        if (c712880Rr12 != null) {
            str2 = c712880Rr12.LIZJ;
        } else {
            str2 = null;
        }
        nLEResourceNode.LJIILJJIL(str2);
        nLERefactoredComposerSegmentItem.LJII(nLEResourceNode);
        nLERefactoredComposerSegmentItem.LJIIIIZZ(0L);
        nLERefactoredComposerSegmentItem.LJFF(-2L);
        NLEStringFloatPair nLEStringFloatPair = new NLEStringFloatPair();
        nLEStringFloatPair.LJ("Filter_intensity");
        C712880Rr1 c712880Rr13 = filterParams.LIZIZ;
        if (c712880Rr13 != null) {
            f = c712880Rr13.LIZLLL;
        } else {
            f = 0.0f;
        }
        nLEStringFloatPair.LJFF(f);
        nLERefactoredComposerSegmentItem.LIZ(nLEStringFloatPair);
        C712880Rr1 c712880Rr14 = filterParams.LIZIZ;
        if (c712880Rr14 != null) {
            str3 = c712880Rr14.LIZ;
        }
        nLERefactoredComposerSegmentItem.setExtra("adjustment", str3);
        return nLERefactoredComposerSegmentItem;
    }

    public static final NLERefactoredComposerSegmentItem LIZLLL(C712910Rr4 c712910Rr4) {
        Intrinsics.checkNotNullParameter(c712910Rr4, "<this>");
        NLERefactoredComposerSegmentItem nLERefactoredComposerSegmentItem = new NLERefactoredComposerSegmentItem();
        NLEResourceNode nLEResourceNode = new NLEResourceNode();
        nLEResourceNode.LJIILL(new NLELokiResourceProtocol(c712910Rr4.LJFF).LIZIZ());
        nLEResourceNode.LJIJ(NLEResType.COMPOSER);
        nLEResourceNode.LJIILJJIL(c712910Rr4.LJ);
        nLERefactoredComposerSegmentItem.LJII(nLEResourceNode);
        nLERefactoredComposerSegmentItem.LJIIIIZZ(0L);
        nLERefactoredComposerSegmentItem.LJFF(-2L);
        NLEStringFloatPair nLEStringFloatPair = new NLEStringFloatPair();
        nLEStringFloatPair.LJ("Filter_intensity");
        nLEStringFloatPair.LJFF(c712910Rr4.LJIIIZ);
        nLERefactoredComposerSegmentItem.LIZ(nLEStringFloatPair);
        nLERefactoredComposerSegmentItem.setExtra("adjustment", c712910Rr4.LJIIJ);
        return nLERefactoredComposerSegmentItem;
    }

    public static final Pair LJ(String resourcePath, List list) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(resourcePath, "resourcePath");
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (C712930Rr6.LIZ((NLERefactoredComposerFilter) next) == FilterParamsNewType.ADJUSTMENT) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        NLERefactoredComposerFilter nLERefactoredComposerFilter = (NLERefactoredComposerFilter) next;
        if (nLERefactoredComposerFilter == null) {
            return null;
        }
        ArrayList<NLERefactoredComposerSegmentItem> arrayListLIZLLL = nLERefactoredComposerFilter.LJJJJ().LIZLLL();
        Intrinsics.checkNotNullExpressionValue(arrayListLIZLLL, "getRefactoredComposerSegmentItemLists(...)");
        Iterator<NLERefactoredComposerSegmentItem> it2 = arrayListLIZLLL.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            NLERefactoredComposerSegmentItem next2 = it2.next();
            if (Intrinsics.areEqual(next2.getResource().LJ(), resourcePath)) {
                if (next2 != null) {
                    return new Pair(nLERefactoredComposerFilter, next2);
                }
            }
        }
        return new Pair(nLERefactoredComposerFilter, null);
    }

    public static final void LJFF(NLERefactoredComposerSegmentItem nLERefactoredComposerSegmentItem, FilterParams params) {
        NLEStringFloatPair next;
        float f;
        Intrinsics.checkNotNullParameter(nLERefactoredComposerSegmentItem, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        ArrayList<NLEStringFloatPair> arrayListLIZIZ = nLERefactoredComposerSegmentItem.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(arrayListLIZIZ, "getAttributeLists(...)");
        Iterator<NLEStringFloatPair> it = arrayListLIZIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.LIZJ(), "Filter_intensity")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        NLEStringFloatPair nLEStringFloatPair = next;
        if (nLEStringFloatPair != null) {
            C712880Rr1 c712880Rr1 = params.LIZIZ;
            if (c712880Rr1 != null) {
                f = c712880Rr1.LIZLLL;
            } else {
                f = 0.0f;
            }
            nLEStringFloatPair.LJFF(f);
        }
    }
}
