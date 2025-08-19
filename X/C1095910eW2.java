package X;

import androidx.collection.RenamedArrayMap;
import com.bytedance.ies.nle.editor_jni.NLEEditorJniJNI;
import com.bytedance.ies.nle.editor_jni.NLEFilter;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudioLoudnessBalanceFilter;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudioVolumeFilter;
import com.bytedance.ies.nle.editor_jni.NLESegmentFilter;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.ies.nlemediajava.DefaultNLEIdVEIndexMapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.filterparam.VEAudioDspFilterParam;
import com.ss.android.vesdk.filterparam.VEAudioLoudnessBalanceFilter;
import com.ss.android.vesdk.filterparam.VEAudioVolumeFilterParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0eW2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1095910eW2 {
    public final DefaultNLEIdVEIndexMapper LIZ;
    public VEEditor LIZIZ;
    public final RenamedArrayMap<String, Integer> LIZJ;
    public final C1096510eX0 LIZLLL;
    public final RenamedArrayMap<String, String> LJ;

    public final VEEditor LJIILLIIL() {
        VEEditor vEEditor = this.LIZIZ;
        if (vEEditor != null) {
            return vEEditor;
        }
        Intrinsics.throwUninitializedPropertyAccessException("veEditor");
        return null;
    }

    public C1095910eW2(DefaultNLEIdVEIndexMapper indexMapper) {
        Intrinsics.checkNotNullParameter(indexMapper, "indexMapper");
        this.LIZ = indexMapper;
        this.LIZJ = new RenamedArrayMap<>();
        this.LIZLLL = new C1096510eX0();
        this.LJ = new RenamedArrayMap<>();
    }

    public final void LJIILJJIL(NLEFilter nLEFilter) {
        Integer numValueOf;
        int iLIZ = C724860SOr.LIZ(nLEFilter.LIZIZ());
        TransmitHandler transmitHandler = C1098040eZT.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("disable name:");
        sb.append((Object) nLEFilter.getName());
        sb.append("  seqOut:");
        sb.append(iLIZ);
        C1098040eZT.LIZJ("NLEMediaJ", StringBuilderCache.release(sb));
        Integer num = this.LIZJ.get(nLEFilter.getName());
        if (num != null) {
            int iIntValue = num.intValue();
            VEEditor vEEditorLJIILLIIL = LJIILLIIL();
            if (vEEditorLJIILLIIL == null) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(vEEditorLJIILLIIL.disableAudioEffect(iIntValue, iLIZ));
            }
            numValueOf.intValue();
        }
    }

    public final void LJIIL(int i, String str) {
        TransmitHandler transmitHandler = C1098040eZT.a;
        C1098040eZT.LIZJ("NLEMediaJ", Intrinsics.stringPlus("deleteAudioFilter: ", str));
        VEEditor vEEditorLJIILLIIL = LJIILLIIL();
        if (vEEditorLJIILLIIL != null) {
            vEEditorLJIILLIIL.deleteAudioFilters(new int[]{i});
        }
        this.LIZJ.remove(str);
    }

    public final int LJIILL(NLETrackSlot nLETrackSlot, int i) {
        if (i != 0) {
            if (i != 1) {
                return -1;
            }
            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper = this.LIZ;
            String uuid = nLETrackSlot.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid, "it.uuid");
            Integer numLJII = defaultNLEIdVEIndexMapper.LJII(uuid);
            if (numLJII == null) {
                return -1;
            }
            return numLJII.intValue();
        }
        DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper2 = this.LIZ;
        String uuid2 = nLETrackSlot.getUUID();
        Intrinsics.checkNotNullExpressionValue(uuid2, "it.uuid");
        Integer numLJIILLIIL = defaultNLEIdVEIndexMapper2.LJIILLIIL(uuid2);
        if (numLJIILLIIL == null) {
            return -1;
        }
        return numLJIILLIIL.intValue();
    }

    public final void LIZ(NLETrack nLETrack, List<C1096040eWF> list) {
        NLEFilter nLEFilterLJJJI;
        NLETrackSlot nLETrackSlot;
        int i;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<C1096040eWF> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().LIZJ);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext() && (nLEFilterLJJJI = NLEFilter.LJJJI((NLENode) it2.next())) != null) {
            int iLIZ = C724860SOr.LIZ(nLEFilterLJJJI.LJIIJJI());
            int iLIZ2 = C724860SOr.LIZ(nLEFilterLJJJI.LIZIZ());
            String path = nLEFilterLJJJI.LJJJJ().getResource().LJ();
            ArrayList<NLETrackSlot> arrayListLJJLIIJ = nLETrack.LJJLIIJ();
            if (arrayListLJJLIIJ != null && (nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIJ)) != null) {
                NLETrackType nLETrackTypeLJJLJ = nLETrack.LJJLJ();
                if (nLETrackTypeLJJLJ != null && C1095940eW5.LIZIZ[nLETrackTypeLJJLJ.ordinal()] == 1) {
                    i = 1;
                } else {
                    i = 0;
                }
                if (nLETrack.LJJLIIIJ()) {
                    int iLJIILL = LJIILL(nLETrackSlot, i);
                    Intrinsics.checkNotNullExpressionValue(path, "path");
                    LJI(nLEFilterLJJJI, i, iLJIILL, path, iLIZ, iLIZ2);
                } else {
                    ArrayList<NLETrackSlot> arrayListLJJLIIJ2 = nLETrack.LJJLIIJ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ2, "track.sortedSlots");
                    Iterator<NLETrackSlot> it3 = arrayListLJJLIIJ2.iterator();
                    while (it3.hasNext()) {
                        NLETrackSlot next = it3.next();
                        int iLIZ3 = C724860SOr.LIZ(next.LJIIJJI());
                        int iLIZ4 = C724860SOr.LIZ(next.LIZIZ());
                        if (iLIZ4 <= 0) {
                            iLIZ4 = C724860SOr.LIZ(next.LIZLLL());
                        }
                        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iLIZ, iLIZ3);
                        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(iLIZ2, iLIZ4);
                        if (iCoerceAtMost - iCoerceAtLeast > 0) {
                            int iLJIILL2 = LJIILL(next, i);
                            Intrinsics.checkNotNullExpressionValue(path, "path");
                            LJI(nLEFilterLJJJI, i, iLJIILL2, path, iCoerceAtLeast, iCoerceAtMost);
                        }
                    }
                }
            } else {
                return;
            }
        }
    }

    public final void LJIIIZ(NLETrack nLETrack, NLETrack newTrack) {
        NLENode nLENode;
        NLEFilter nLEFilterLJJJI;
        Unit unit;
        ArrayList<NLEFilter> arrayListLJJLI;
        Intrinsics.checkNotNullParameter(newTrack, "newTrack");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (nLETrack != null && (arrayListLJJLI = nLETrack.LJJLI()) != null) {
            Iterator<NLEFilter> it = arrayListLJJLI.iterator();
            while (it.hasNext()) {
                NLEFilter next = it.next();
                if (Intrinsics.areEqual(next.LJJJJ().LIZLLL(), NLEEditorJniJNI.NLEFilterName_getAUDIO_COMMON_FILTER())) {
                    arrayList.add(next);
                }
            }
        }
        ArrayList<NLEFilter> arrayListLJJLI2 = newTrack.LJJLI();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLI2, "newTrack.filters");
        Iterator<NLEFilter> it2 = arrayListLJJLI2.iterator();
        while (it2.hasNext()) {
            NLEFilter next2 = it2.next();
            if (Intrinsics.areEqual(next2.LJJJJ().LIZLLL(), NLEEditorJniJNI.NLEFilterName_getAUDIO_COMMON_FILTER())) {
                arrayList2.add(next2);
            }
        }
        List<C1096040eWF> listLIZ = C1096030eWE.LIZ(arrayList2, arrayList);
        ArrayList arrayList3 = (ArrayList) listLIZ;
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            int i = C1095940eW5.LIZ[((C1096040eWF) it3.next()).LIZ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
                        Iterator it4 = arrayList3.iterator();
                        while (it4.hasNext()) {
                            arrayList4.add(((C1096040eWF) it4.next()).LIZJ);
                        }
                        Iterator it5 = arrayList4.iterator();
                        while (it5.hasNext()) {
                            NLENode nLENode2 = (NLENode) it5.next();
                            Integer num = this.LIZJ.get(nLENode2.getName());
                            if (num != null) {
                                int iIntValue = num.intValue();
                                String name = nLENode2.getName();
                                Intrinsics.checkNotNullExpressionValue(name, "node.name");
                                LJIIL(iIntValue, name);
                            }
                        }
                    }
                } else {
                    ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
                    Iterator it6 = arrayList3.iterator();
                    while (it6.hasNext()) {
                        arrayList5.add(((C1096040eWF) it6.next()).LIZJ);
                    }
                    Iterator it7 = arrayList5.iterator();
                    while (it7.hasNext() && (nLEFilterLJJJI = NLEFilter.LJJJI((nLENode = (NLENode) it7.next()))) != null) {
                        String str = this.LJ.get(nLEFilterLJJJI.getName());
                        if (str != null) {
                            this.LJ.remove(nLEFilterLJJJI.getName());
                            if (Intrinsics.areEqual(str, "action_range_start")) {
                                LJIILJJIL(nLEFilterLJJJI);
                                unit = Unit.INSTANCE;
                            } else {
                                Integer num2 = this.LIZJ.get(nLENode.getName());
                                if (num2 != null) {
                                    int iIntValue2 = num2.intValue();
                                    String name2 = nLENode.getName();
                                    Intrinsics.checkNotNullExpressionValue(name2, "node.name");
                                    LJIIL(iIntValue2, name2);
                                    LIZ(newTrack, listLIZ);
                                    unit = Unit.INSTANCE;
                                }
                            }
                            if (unit == null) {
                            }
                        }
                        LJIILJJIL(nLEFilterLJJJI);
                    }
                }
            } else {
                LIZ(newTrack, listLIZ);
            }
        }
    }

    public final void LJFF(NLETrack nLETrack, NLETrack newTrack) {
        int i;
        NLETrackSlot nLETrackSlot;
        NLETrackSlot nLETrackSlot2;
        NLETrackSlot nLETrackSlot3;
        String strLIZLLL;
        NLESegmentFilter nLESegmentFilterLJJJJ;
        ArrayList<NLEFilter> arrayListLJJLI;
        String strLIZLLL2;
        NLESegmentFilter nLESegmentFilterLJJJJ2;
        Intrinsics.checkNotNullParameter(newTrack, "newTrack");
        NLETrackType newTrackType = newTrack.LJJLJ();
        if (newTrackType != null) {
            int i2 = C1095940eW5.LIZIZ[newTrackType.ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    i = 0;
                } else {
                    return;
                }
            } else {
                i = 1;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            String strNLEFilterName_getAUDIO_DSP_FILTER = NLEEditorJniJNI.NLEFilterName_getAUDIO_DSP_FILTER();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            String strNLEFilterName_getAUDIO_LOUDNESS_BALANCE_FILTER = NLEEditorJniJNI.NLEFilterName_getAUDIO_LOUDNESS_BALANCE_FILTER();
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            String strNLEFilterName_getAUDIO_VOLUME_FILTER = NLEEditorJniJNI.NLEFilterName_getAUDIO_VOLUME_FILTER();
            if (nLETrack != null && (arrayListLJJLI = nLETrack.LJJLI()) != null) {
                Iterator<NLEFilter> it = arrayListLJJLI.iterator();
                while (it.hasNext()) {
                    NLEFilter next = it.next();
                    if (next != null && (nLESegmentFilterLJJJJ2 = next.LJJJJ()) != null) {
                        strLIZLLL2 = nLESegmentFilterLJJJJ2.LIZLLL();
                    } else {
                        strLIZLLL2 = null;
                    }
                    if (Intrinsics.areEqual(strLIZLLL2, strNLEFilterName_getAUDIO_DSP_FILTER)) {
                        arrayList.add(next);
                    } else if (Intrinsics.areEqual(strLIZLLL2, strNLEFilterName_getAUDIO_LOUDNESS_BALANCE_FILTER)) {
                        arrayList3.add(next);
                    } else if (Intrinsics.areEqual(strLIZLLL2, strNLEFilterName_getAUDIO_VOLUME_FILTER)) {
                        arrayList5.add(next);
                    }
                }
            }
            ArrayList<NLEFilter> arrayListLJJLI2 = newTrack.LJJLI();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLI2, "newTrack.filters");
            Iterator<NLEFilter> it2 = arrayListLJJLI2.iterator();
            while (it2.hasNext()) {
                NLEFilter next2 = it2.next();
                if (next2 != null && (nLESegmentFilterLJJJJ = next2.LJJJJ()) != null) {
                    strLIZLLL = nLESegmentFilterLJJJJ.LIZLLL();
                } else {
                    strLIZLLL = null;
                }
                if (Intrinsics.areEqual(strLIZLLL, strNLEFilterName_getAUDIO_DSP_FILTER)) {
                    arrayList2.add(next2);
                } else if (Intrinsics.areEqual(strLIZLLL, strNLEFilterName_getAUDIO_LOUDNESS_BALANCE_FILTER)) {
                    arrayList4.add(next2);
                } else if (Intrinsics.areEqual(strLIZLLL, strNLEFilterName_getAUDIO_VOLUME_FILTER)) {
                    arrayList6.add(next2);
                }
            }
            if (arrayList.size() > 0 || arrayList2.size() > 0) {
                Intrinsics.checkNotNullExpressionValue(newTrackType, "newTrackType");
                Iterator it3 = ((ArrayList) C1096030eWE.LIZ(arrayList2, arrayList)).iterator();
                while (it3.hasNext()) {
                    C1096040eWF c1096040eWF = (C1096040eWF) it3.next();
                    int i3 = C1095940eW5.LIZ[c1096040eWF.LIZ.ordinal()];
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 == 3) {
                                NLEFilter nLEFilterLJJJI = NLEFilter.LJJJI(c1096040eWF.LIZJ);
                                Intrinsics.checkNotNullExpressionValue(nLEFilterLJJJI, "dynamicCast(nodeChangeInfo.newNode)");
                                VEAudioDspFilterParam vEAudioDspFilterParam = new VEAudioDspFilterParam();
                                if (!newTrack.LJJLIIIJ() && !C711920RpT.LIZ(newTrack)) {
                                    ArrayList<NLETrackSlot> arrayListLJJLIIJ = newTrack.LJJLIIJ();
                                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "newTrack.sortedSlots");
                                    Iterator<NLETrackSlot> it4 = arrayListLJJLIIJ.iterator();
                                    while (it4.hasNext()) {
                                        NLETrackSlot it5 = it4.next();
                                        Intrinsics.checkNotNullExpressionValue(it5, "it");
                                        LJIIJJI(newTrackType, LJIILL(it5, i), vEAudioDspFilterParam, nLEFilterLJJJI);
                                    }
                                } else {
                                    ArrayList<NLETrackSlot> arrayListLJJLIIJ2 = newTrack.LJJLIIJ();
                                    if (arrayListLJJLIIJ2 != null && (nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIJ2)) != null) {
                                        LJIIJJI(newTrackType, LJIILL(nLETrackSlot, i), vEAudioDspFilterParam, nLEFilterLJJJI);
                                    }
                                }
                            }
                        } else {
                            LIZLLL(newTrack, newTrackType, i, c1096040eWF);
                        }
                    } else {
                        LIZLLL(newTrack, newTrackType, i, c1096040eWF);
                    }
                }
            }
            if (arrayList3.size() > 0 || arrayList4.size() > 0) {
                Intrinsics.checkNotNullExpressionValue(newTrackType, "newTrackType");
                Iterator it6 = ((ArrayList) C1096030eWE.LIZ(arrayList4, arrayList3)).iterator();
                while (it6.hasNext()) {
                    C1096040eWF c1096040eWF2 = (C1096040eWF) it6.next();
                    int i4 = C1095940eW5.LIZ[c1096040eWF2.LIZ.ordinal()];
                    if (i4 != 1) {
                        if (i4 != 2) {
                            if (i4 == 3) {
                                NLEFilter nLEFilterLJJJI2 = NLEFilter.LJJJI(c1096040eWF2.LIZJ);
                                Intrinsics.checkNotNullExpressionValue(nLEFilterLJJJI2, "dynamicCast(nodeChangeInfo.newNode)");
                                VEAudioLoudnessBalanceFilter vEAudioLoudnessBalanceFilter = new VEAudioLoudnessBalanceFilter();
                                if (!newTrack.LJJLIIIJ() && !C711920RpT.LIZ(newTrack)) {
                                    ArrayList<NLETrackSlot> arrayListLJJLIIJ3 = newTrack.LJJLIIJ();
                                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ3, "newTrack.sortedSlots");
                                    Iterator<NLETrackSlot> it7 = arrayListLJJLIIJ3.iterator();
                                    while (it7.hasNext()) {
                                        NLETrackSlot it8 = it7.next();
                                        Intrinsics.checkNotNullExpressionValue(it8, "it");
                                        LJIIJ(newTrackType, LJIILL(it8, i), vEAudioLoudnessBalanceFilter, nLEFilterLJJJI2);
                                    }
                                } else {
                                    ArrayList<NLETrackSlot> arrayListLJJLIIJ4 = newTrack.LJJLIIJ();
                                    if (arrayListLJJLIIJ4 != null && (nLETrackSlot2 = (NLETrackSlot) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIJ4)) != null) {
                                        LJIIJ(newTrackType, LJIILL(nLETrackSlot2, i), vEAudioLoudnessBalanceFilter, nLEFilterLJJJI2);
                                    }
                                }
                            }
                        } else {
                            LIZIZ(newTrack, newTrackType, i, c1096040eWF2);
                        }
                    } else {
                        LIZIZ(newTrack, newTrackType, i, c1096040eWF2);
                    }
                }
            }
            if (arrayList5.size() > 0 || arrayList6.size() > 0) {
                Intrinsics.checkNotNullExpressionValue(newTrackType, "newTrackType");
                Iterator it9 = ((ArrayList) C1096030eWE.LIZ(arrayList6, arrayList5)).iterator();
                while (it9.hasNext()) {
                    C1096040eWF c1096040eWF3 = (C1096040eWF) it9.next();
                    int i5 = C1095940eW5.LIZ[c1096040eWF3.LIZ.ordinal()];
                    if (i5 != 1) {
                        if (i5 != 2) {
                            if (i5 == 3) {
                                NLEFilter nLEFilterLJJJI3 = NLEFilter.LJJJI(c1096040eWF3.LIZJ);
                                Intrinsics.checkNotNullExpressionValue(nLEFilterLJJJI3, "dynamicCast(nodeChangeInfo.newNode)");
                                VEAudioVolumeFilterParam vEAudioVolumeFilterParam = new VEAudioVolumeFilterParam();
                                if (!newTrack.LJJLIIIJ() && !C711920RpT.LIZ(newTrack)) {
                                    ArrayList<NLETrackSlot> arrayListLJJLIIJ5 = newTrack.LJJLIIJ();
                                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ5, "newTrack.sortedSlots");
                                    Iterator<NLETrackSlot> it10 = arrayListLJJLIIJ5.iterator();
                                    while (it10.hasNext()) {
                                        NLETrackSlot it11 = it10.next();
                                        Intrinsics.checkNotNullExpressionValue(it11, "it");
                                        LJIILIIL(newTrackType, LJIILL(it11, i), vEAudioVolumeFilterParam, nLEFilterLJJJI3);
                                    }
                                } else {
                                    ArrayList<NLETrackSlot> arrayListLJJLIIJ6 = newTrack.LJJLIIJ();
                                    if (arrayListLJJLIIJ6 != null && (nLETrackSlot3 = (NLETrackSlot) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIJ6)) != null) {
                                        LJIILIIL(newTrackType, LJIILL(nLETrackSlot3, i), vEAudioVolumeFilterParam, nLEFilterLJJJI3);
                                    }
                                }
                            }
                        } else {
                            LJII(newTrack, newTrackType, i, c1096040eWF3);
                        }
                    } else {
                        LJII(newTrack, newTrackType, i, c1096040eWF3);
                    }
                }
            }
        }
    }

    public final void LJIIJ(NLETrackType nLETrackType, int i, VEAudioLoudnessBalanceFilter vEAudioLoudnessBalanceFilter, NLEFilter nLEFilter) {
        DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper = this.LIZ;
        String uuid = nLEFilter.getUUID();
        Intrinsics.checkNotNullExpressionValue(uuid, "nleFilter.uuid");
        Integer numLJFF = defaultNLEIdVEIndexMapper.LJFF(i, nLETrackType, vEAudioLoudnessBalanceFilter, uuid);
        if (numLJFF != null && numLJFF.intValue() >= 0) {
            LJIILLIIL().deleteFilters(new int[0]);
            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper2 = this.LIZ;
            String uuid2 = nLEFilter.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid2, "nleFilter.uuid");
            defaultNLEIdVEIndexMapper2.LJIJ(i, nLETrackType, vEAudioLoudnessBalanceFilter, uuid2, null);
        }
    }

    public final void LJIIJJI(NLETrackType nLETrackType, int i, VEAudioDspFilterParam vEAudioDspFilterParam, NLEFilter nLEFilter) {
        DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper = this.LIZ;
        String uuid = nLEFilter.getUUID();
        Intrinsics.checkNotNullExpressionValue(uuid, "nleFilter.uuid");
        Integer numLJFF = defaultNLEIdVEIndexMapper.LJFF(i, nLETrackType, vEAudioDspFilterParam, uuid);
        if (numLJFF != null && numLJFF.intValue() >= 0) {
            LJIILLIIL().deleteFilters(new int[0]);
            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper2 = this.LIZ;
            String uuid2 = nLEFilter.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid2, "nleFilter.uuid");
            defaultNLEIdVEIndexMapper2.LJIJ(i, nLETrackType, vEAudioDspFilterParam, uuid2, null);
        }
    }

    public final void LJIILIIL(NLETrackType nLETrackType, int i, VEAudioVolumeFilterParam vEAudioVolumeFilterParam, NLEFilter nLEFilter) {
        int iIntValue;
        DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper = this.LIZ;
        String uuid = nLEFilter.getUUID();
        Intrinsics.checkNotNullExpressionValue(uuid, "nleFilter.uuid");
        Integer numLJFF = defaultNLEIdVEIndexMapper.LJFF(i, nLETrackType, vEAudioVolumeFilterParam, uuid);
        if (numLJFF != null && (iIntValue = numLJFF.intValue()) >= 0) {
            LJIILLIIL().deleteFilters(new int[]{iIntValue});
            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper2 = this.LIZ;
            String uuid2 = nLEFilter.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid2, "nleFilter.uuid");
            defaultNLEIdVEIndexMapper2.LJIJ(i, nLETrackType, vEAudioVolumeFilterParam, uuid2, null);
        }
    }

    public final void LIZIZ(NLETrack nLETrack, NLETrackType nLETrackType, int i, C1096040eWF c1096040eWF) {
        NLETrackSlot nLETrackSlot;
        NLEFilter nLEFilterLJJJI = NLEFilter.LJJJI(c1096040eWF.LIZJ);
        Intrinsics.checkNotNullExpressionValue(nLEFilterLJJJI, "dynamicCast(nodeChangeInfo.newNode)");
        NLESegmentAudioLoudnessBalanceFilter nLESegmentAudioLoudnessBalanceFilterLJIILIIL = NLESegmentAudioLoudnessBalanceFilter.LJIILIIL(nLEFilterLJJJI.LJJJJ());
        if (nLESegmentAudioLoudnessBalanceFilterLJIILIIL == null) {
            return;
        }
        VEAudioLoudnessBalanceFilter vEAudioLoudnessBalanceFilter = new VEAudioLoudnessBalanceFilter();
        vEAudioLoudnessBalanceFilter.avgLoudness = nLESegmentAudioLoudnessBalanceFilterLJIILIIL.LJIILJJIL();
        vEAudioLoudnessBalanceFilter.peakLoudness = nLESegmentAudioLoudnessBalanceFilterLJIILIIL.LJIILL();
        vEAudioLoudnessBalanceFilter.targetLoudness = nLESegmentAudioLoudnessBalanceFilterLJIILIIL.LJIILLIIL();
        if (!nLETrack.LJJLIIIJ() && !C711920RpT.LIZ(nLETrack)) {
            ArrayList<NLETrackSlot> arrayListLJJLIIJ = nLETrack.LJJLIIJ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "newTrack.sortedSlots");
            Iterator<NLETrackSlot> it = arrayListLJJLIIJ.iterator();
            while (it.hasNext()) {
                NLETrackSlot it2 = it.next();
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                LIZJ(nLETrackType, i, LJIILL(it2, i), vEAudioLoudnessBalanceFilter, nLEFilterLJJJI);
            }
            return;
        }
        ArrayList<NLETrackSlot> arrayListLJJLIIJ2 = nLETrack.LJJLIIJ();
        if (arrayListLJJLIIJ2 != null && (nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIJ2)) != null) {
            LIZJ(nLETrackType, i, LJIILL(nLETrackSlot, i), vEAudioLoudnessBalanceFilter, nLEFilterLJJJI);
        }
    }

    public final void LIZLLL(NLETrack nLETrack, NLETrackType nLETrackType, int i, C1096040eWF c1096040eWF) {
        NLEResourceNode nLEResourceNodeLIZJ;
        String strLJ;
        NLETrackSlot nLETrackSlot;
        NLEFilter nLEFilterLJJJI = NLEFilter.LJJJI(c1096040eWF.LIZJ);
        Intrinsics.checkNotNullExpressionValue(nLEFilterLJJJI, "dynamicCast(nodeChangeInfo.newNode)");
        NLESegmentFilter nLESegmentFilterLJJJJ = nLEFilterLJJJI.LJJJJ();
        if (nLESegmentFilterLJJJJ != null && (nLEResourceNodeLIZJ = nLESegmentFilterLJJJJ.LIZJ()) != null && (strLJ = nLEResourceNodeLIZJ.LJ()) != null) {
            VEAudioDspFilterParam vEAudioDspFilterParam = new VEAudioDspFilterParam();
            vEAudioDspFilterParam.jsonDir = strLJ;
            if (!nLETrack.LJJLIIIJ() && !C711920RpT.LIZ(nLETrack)) {
                ArrayList<NLETrackSlot> arrayListLJJLIIJ = nLETrack.LJJLIIJ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "newTrack.sortedSlots");
                Iterator<NLETrackSlot> it = arrayListLJJLIIJ.iterator();
                while (it.hasNext()) {
                    NLETrackSlot it2 = it.next();
                    Intrinsics.checkNotNullExpressionValue(it2, "it");
                    LJ(nLETrackType, i, LJIILL(it2, i), vEAudioDspFilterParam, nLEFilterLJJJI);
                }
                return;
            }
            ArrayList<NLETrackSlot> arrayListLJJLIIJ2 = nLETrack.LJJLIIJ();
            if (arrayListLJJLIIJ2 != null && (nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIJ2)) != null) {
                LJ(nLETrackType, i, LJIILL(nLETrackSlot, i), vEAudioDspFilterParam, nLEFilterLJJJI);
            }
        }
    }

    public final void LJII(NLETrack nLETrack, NLETrackType nLETrackType, int i, C1096040eWF c1096040eWF) {
        NLETrackSlot nLETrackSlot;
        NLEFilter nLEFilterLJJJI = NLEFilter.LJJJI(c1096040eWF.LIZJ);
        Intrinsics.checkNotNullExpressionValue(nLEFilterLJJJI, "dynamicCast(nodeChangeInfo.newNode)");
        int iLIZ = C724860SOr.LIZ(nLEFilterLJJJI.LJIIJJI());
        int iLIZ2 = C724860SOr.LIZ(nLEFilterLJJJI.LIZIZ());
        NLESegmentAudioVolumeFilter nLESegmentAudioVolumeFilterLJIILIIL = NLESegmentAudioVolumeFilter.LJIILIIL(nLEFilterLJJJI.LJJJJ());
        if (nLESegmentAudioVolumeFilterLJIILIIL == null) {
            return;
        }
        VEAudioVolumeFilterParam vEAudioVolumeFilterParam = new VEAudioVolumeFilterParam();
        vEAudioVolumeFilterParam.volume = nLESegmentAudioVolumeFilterLJIILIIL.getVolume();
        if (!nLETrack.LJJLIIIJ() && !C711920RpT.LIZ(nLETrack)) {
            ArrayList<NLETrackSlot> arrayListLJJLIIJ = nLETrack.LJJLIIJ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "newTrack.sortedSlots");
            Iterator<NLETrackSlot> it = arrayListLJJLIIJ.iterator();
            while (it.hasNext()) {
                NLETrackSlot next = it.next();
                int iLIZ3 = C724860SOr.LIZ(next.LJIIJJI());
                int iLIZ4 = C724860SOr.LIZ(next.LIZIZ());
                if (iLIZ4 <= 0) {
                    iLIZ4 = C724860SOr.LIZ(next.LIZLLL());
                }
                int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iLIZ, iLIZ3);
                int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(iLIZ2, iLIZ4);
                if (iCoerceAtMost - iCoerceAtLeast > 0) {
                    LJIIIIZZ(nLETrackType, i, LJIILL(next, i), vEAudioVolumeFilterParam, nLEFilterLJJJI, iCoerceAtLeast, iCoerceAtMost);
                }
            }
            return;
        }
        ArrayList<NLETrackSlot> arrayListLJJLIIJ2 = nLETrack.LJJLIIJ();
        if (arrayListLJJLIIJ2 != null && (nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIJ2)) != null) {
            LJIIIIZZ(nLETrackType, i, LJIILL(nLETrackSlot, i), vEAudioVolumeFilterParam, nLEFilterLJJJI, iLIZ, iLIZ2);
        }
    }

    public final void LIZJ(NLETrackType nLETrackType, int i, int i2, VEAudioLoudnessBalanceFilter vEAudioLoudnessBalanceFilter, NLEFilter nLEFilter) {
        int iAddTrackFilter;
        DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper = this.LIZ;
        String uuid = nLEFilter.getUUID();
        Intrinsics.checkNotNullExpressionValue(uuid, "nleFilter.uuid");
        Integer numLJFF = defaultNLEIdVEIndexMapper.LJFF(i2, nLETrackType, vEAudioLoudnessBalanceFilter, uuid);
        if (numLJFF == null || (iAddTrackFilter = numLJFF.intValue()) < 0) {
            iAddTrackFilter = LJIILLIIL().addTrackFilter(i, i2, vEAudioLoudnessBalanceFilter);
            if (iAddTrackFilter >= 0) {
                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper2 = this.LIZ;
                String uuid2 = nLEFilter.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid2, "nleFilter.uuid");
                defaultNLEIdVEIndexMapper2.LJIJ(i2, nLETrackType, vEAudioLoudnessBalanceFilter, uuid2, Integer.valueOf(iAddTrackFilter));
            } else {
                return;
            }
        }
        LJIILLIIL().updateTrackFilterParam(iAddTrackFilter, vEAudioLoudnessBalanceFilter);
    }

    public final void LJ(NLETrackType nLETrackType, int i, int i2, VEAudioDspFilterParam vEAudioDspFilterParam, NLEFilter nLEFilter) {
        int iAddTrackFilter;
        DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper = this.LIZ;
        String uuid = nLEFilter.getUUID();
        Intrinsics.checkNotNullExpressionValue(uuid, "nleFilter.uuid");
        Integer numLJFF = defaultNLEIdVEIndexMapper.LJFF(i2, nLETrackType, vEAudioDspFilterParam, uuid);
        if (numLJFF == null || (iAddTrackFilter = numLJFF.intValue()) < 0) {
            iAddTrackFilter = LJIILLIIL().addTrackFilter(i, i2, vEAudioDspFilterParam);
            if (iAddTrackFilter >= 0) {
                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper2 = this.LIZ;
                String uuid2 = nLEFilter.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid2, "nleFilter.uuid");
                defaultNLEIdVEIndexMapper2.LJIJ(i2, nLETrackType, vEAudioDspFilterParam, uuid2, Integer.valueOf(iAddTrackFilter));
            } else {
                return;
            }
        }
        LJIILLIIL().updateTrackFilterParam(iAddTrackFilter, vEAudioDspFilterParam);
    }

    public final void LJI(NLEFilter nLEFilter, int i, int i2, String str, int i3, int i4) {
        byte[] bArr;
        Integer numValueOf;
        int iIntValue;
        C1096510eX0 c1096510eX0 = this.LIZLLL;
        Integer numValueOf2 = null;
        if (str == null) {
            c1096510eX0.getClass();
            bArr = null;
        } else {
            bArr = c1096510eX0.LIZ.get(str);
        }
        TransmitHandler transmitHandler = C1098040eZT.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add name:");
        sb.append((Object) nLEFilter.getName());
        sb.append(" trackType:");
        sb.append(i);
        sb.append(" trackIndex:");
        sb.append(i2);
        sb.append(" path:");
        sb.append(str);
        sb.append(" seqIn:");
        sb.append(i3);
        sb.append(" seqOut:");
        sb.append(i4);
        sb.append(" cache:");
        if (bArr == null) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(bArr.length);
        }
        sb.append(numValueOf);
        C1098040eZT.LIZJ("NLEMediaJ", StringBuilderCache.release(sb));
        if (i4 > i3) {
            VEEditor vEEditorLJIILLIIL = LJIILLIIL();
            if (vEEditorLJIILLIIL != null) {
                numValueOf2 = Integer.valueOf(vEEditorLJIILLIIL.addAudioCommonFilter(i, i2, str, bArr, i3, i4, new InterfaceC1098760ead() { // from class: X.0eW3
                    @Override // X.InterfaceC1098760ead
                    public final void LIZ(int i5, String str2, byte[] bArr2) {
                        C1095910eW2 this$0 = this.LIZ;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        if (i5 == 0) {
                            C1096510eX0 c1096510eX02 = this$0.LIZLLL;
                            c1096510eX02.getClass();
                            if (str2 != null && bArr2 != null) {
                                c1096510eX02.LIZ.put(str2, bArr2);
                            }
                        }
                    }
                }));
            }
            iIntValue = numValueOf2.intValue();
            if (iIntValue > 0) {
                this.LJ.put(nLEFilter.getName(), "action_range_apply");
            }
        } else {
            VEEditor vEEditorLJIILLIIL2 = LJIILLIIL();
            if (vEEditorLJIILLIIL2 != null) {
                numValueOf2 = Integer.valueOf(vEEditorLJIILLIIL2.enableAudioCommonFilter(i, i2, str, bArr, i3, new InterfaceC1098760ead() { // from class: X.0eW4
                    @Override // X.InterfaceC1098760ead
                    public final void LIZ(int i5, String str2, byte[] bArr2) {
                        C1095910eW2 this$0 = this.LIZ;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        if (i5 == 0) {
                            C1096510eX0 c1096510eX02 = this$0.LIZLLL;
                            c1096510eX02.getClass();
                            if (str2 != null && bArr2 != null) {
                                c1096510eX02.LIZ.put(str2, bArr2);
                            }
                        }
                    }
                }));
            }
            iIntValue = numValueOf2.intValue();
            if (iIntValue > 0) {
                this.LJ.put(nLEFilter.getName(), "action_range_start");
            }
        }
        this.LIZJ.put(nLEFilter.getName(), Integer.valueOf(iIntValue));
    }

    public final void LJIIIIZZ(NLETrackType nLETrackType, int i, int i2, VEAudioVolumeFilterParam vEAudioVolumeFilterParam, NLEFilter nLEFilter, int i3, int i4) {
        int iAddTrackFilter;
        DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper = this.LIZ;
        String uuid = nLEFilter.getUUID();
        Intrinsics.checkNotNullExpressionValue(uuid, "nleFilter.uuid");
        Integer numLJFF = defaultNLEIdVEIndexMapper.LJFF(i2, nLETrackType, vEAudioVolumeFilterParam, uuid);
        if (numLJFF != null && (iAddTrackFilter = numLJFF.intValue()) >= 0) {
            LJIILLIIL().updateTrackFilterTime(iAddTrackFilter, i3, i4);
        } else {
            iAddTrackFilter = LJIILLIIL().addTrackFilter(i, i2, vEAudioVolumeFilterParam, i3, i4);
            if (iAddTrackFilter < 0) {
                return;
            }
            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper2 = this.LIZ;
            String uuid2 = nLEFilter.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid2, "nleFilter.uuid");
            defaultNLEIdVEIndexMapper2.LJIJ(i2, nLETrackType, vEAudioVolumeFilterParam, uuid2, Integer.valueOf(iAddTrackFilter));
            if (iAddTrackFilter < 0) {
                return;
            }
        }
        LJIILLIIL().updateTrackFilterParam(iAddTrackFilter, vEAudioVolumeFilterParam);
    }
}
