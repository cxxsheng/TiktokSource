package X;

import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentComposerFilter;
import com.bytedance.ies.nle.editor_jni.NLEStringFloatPair;
import com.bytedance.ies.nlemediajava.DefaultNLEIdVEIndexMapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.filterparam.VEComposerFilterParam;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eVx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1095860eVx {
    public final DefaultNLEIdVEIndexMapper LIZ;
    public VEEditor LIZIZ;

    public final VEEditor LIZIZ() {
        VEEditor vEEditor = this.LIZIZ;
        if (vEEditor != null) {
            return vEEditor;
        }
        Intrinsics.throwUninitializedPropertyAccessException("veEditor");
        return null;
    }

    public C1095860eVx(DefaultNLEIdVEIndexMapper indexMapper) {
        Intrinsics.checkNotNullParameter(indexMapper, "indexMapper");
        this.LIZ = indexMapper;
    }

    public static int LIZ(NLESegmentComposerFilter nLESegmentComposerFilter) {
        NLEResType nLEResTypeLJIIIIZZ;
        Integer numValueOf;
        NLEResourceNode nLEResourceNodeLIZJ = nLESegmentComposerFilter.LIZJ();
        if (nLEResourceNodeLIZJ != null && (nLEResTypeLJIIIIZZ = nLEResourceNodeLIZJ.LJIIIIZZ()) != null && (numValueOf = Integer.valueOf(nLEResTypeLJIIIIZZ.swigValue())) != null) {
            return numValueOf.intValue();
        }
        return NLEResType.COMPOSER.swigValue();
    }

    public final void LIZJ(NLESegmentComposerFilter nLESegmentComposerFilter, VEComposerFilterParam vEComposerFilterParam, int i) {
        ArrayList<NLEStringFloatPair> arrayList = new ArrayList<>();
        int iLIZ = LIZ(nLESegmentComposerFilter);
        if (iLIZ == NLEResType.BEAUTY.swigValue()) {
            ArrayList<NLEStringFloatPair> arrayListLJIILLIIL = nLESegmentComposerFilter.LJIILLIIL();
            Intrinsics.checkNotNullExpressionValue(arrayListLJIILLIIL, "segment.effectNodeKeyValuePairs");
            Iterator<NLEStringFloatPair> it = arrayListLJIILLIIL.iterator();
            while (it.hasNext()) {
                NLEStringFloatPair next = it.next();
                ArrayList arrayList2 = new ArrayList();
                StringBuilder sb = StringBuilderCache.get();
                sb.append((Object) nLESegmentComposerFilter.LIZJ().LJ());
                sb.append(':');
                sb.append((Object) next.LIZJ());
                sb.append(':');
                sb.append(next.LIZLLL());
                arrayList2.add(StringBuilderCache.release(sb));
                ArrayList arrayList3 = new ArrayList();
                if (!nLESegmentComposerFilter.LJIIZILJ().isEmpty()) {
                    arrayList3.add(nLESegmentComposerFilter.LJIIZILJ().get(0));
                }
                Object[] array = arrayList2.toArray(new String[0]);
                if (array != null) {
                    String[] strArr = (String[]) array;
                    Object[] array2 = arrayList3.toArray(new String[0]);
                    if (array2 != null) {
                        vEComposerFilterParam.appendComposerNodesWithTag(strArr, (String[]) array2);
                        int iUpdateTrackFilterParam = LIZIZ().updateTrackFilterParam(i, vEComposerFilterParam);
                        if (iUpdateTrackFilterParam != 0) {
                            TransmitHandler transmitHandler = C1098040eZT.a;
                            C1098040eZT.LJFF("NLEDebugUtils", Intrinsics.stringPlus("addComposerFilter error from ve: ", Integer.valueOf(iUpdateTrackFilterParam)));
                        }
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                }
            }
            return;
        }
        if (iLIZ == NLEResType.COMPOSER.swigValue()) {
            ArrayList<NLEStringFloatPair> arrayListLJIILLIIL2 = nLESegmentComposerFilter.LJIILLIIL();
            NLEStringFloatPair nLEStringFloatPair = null;
            if (arrayListLJIILLIIL2 != null) {
                Iterator<NLEStringFloatPair> it2 = arrayListLJIILLIIL2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    NLEStringFloatPair next2 = it2.next();
                    if (Intrinsics.areEqual(next2.LIZJ(), "Filter_intensity")) {
                        nLEStringFloatPair = next2;
                        break;
                    }
                }
                NLEStringFloatPair nLEStringFloatPair2 = nLEStringFloatPair;
                if (nLEStringFloatPair2 != null) {
                    arrayList.add(nLEStringFloatPair2);
                    ArrayList<NLEStringFloatPair> arrayListLJIILLIIL3 = nLESegmentComposerFilter.LJIILLIIL();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJIILLIIL3, "segment.effectNodeKeyValuePairs");
                    Iterator<NLEStringFloatPair> it3 = arrayListLJIILLIIL3.iterator();
                    while (it3.hasNext()) {
                        NLEStringFloatPair next3 = it3.next();
                        if (!Intrinsics.areEqual(next3.LIZJ(), nLEStringFloatPair2.LIZJ())) {
                            arrayList.add(next3);
                        }
                    }
                }
            }
        } else {
            arrayList = nLESegmentComposerFilter.LJIILLIIL();
            Intrinsics.checkNotNullExpressionValue(arrayList, "segment.effectNodeKeyValuePairs");
        }
        ArrayList arrayList4 = new ArrayList();
        String strLJ = nLESegmentComposerFilter.LIZJ().LJ();
        Iterator<NLEStringFloatPair> it4 = arrayList.iterator();
        while (it4.hasNext()) {
            NLEStringFloatPair next4 = it4.next();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((Object) strLJ);
            sb2.append(':');
            sb2.append((Object) next4.LIZJ());
            sb2.append(':');
            sb2.append(next4.LIZLLL());
            strLJ = StringBuilderCache.release(sb2);
        }
        arrayList4.add(strLJ);
        ArrayList arrayList5 = new ArrayList();
        if (!nLESegmentComposerFilter.LJIIZILJ().isEmpty()) {
            arrayList5.add(nLESegmentComposerFilter.LJIIZILJ().get(0));
        }
        Object[] array3 = arrayList4.toArray(new String[0]);
        if (array3 != null) {
            String[] strArr2 = (String[]) array3;
            Object[] array4 = arrayList5.toArray(new String[0]);
            if (array4 != null) {
                vEComposerFilterParam.appendComposerNodesWithTag(strArr2, (String[]) array4);
                int iUpdateTrackFilterParam2 = LIZIZ().updateTrackFilterParam(i, vEComposerFilterParam);
                if (iUpdateTrackFilterParam2 != 0) {
                    TransmitHandler transmitHandler2 = C1098040eZT.a;
                    C1098040eZT.LJFF("NLEDebugUtils", Intrinsics.stringPlus("addComposerFilter error from ve: ", Integer.valueOf(iUpdateTrackFilterParam2)));
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }
}
