package X;

import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLESegmentMV;
import com.bytedance.ies.nle.editor_jni.NLESegmentMVResolution;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackMV;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.vesdk.VEMVParams;
import com.ss.android.vesdk.VESize;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eVA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1095370eVA {
    public static boolean LIZ;
    public static NLETrackMV LIZIZ;
    public static boolean LIZJ;
    public static NLETrack LIZLLL;

    public static VEMVParams LIZ(NLETrack nLETrack) {
        String strLJ;
        long duration;
        VEMVParams vEMVParams = new VEMVParams();
        ArrayList<NLETrackSlot> arrayListLJJLIIJ = nLETrack.LJJLIIJ();
        int size = arrayListLJJLIIJ.size();
        if (size > 0) {
            String[] strArr = new String[size];
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                strArr[i2] = "";
            }
            int[] iArr = new int[size];
            int i3 = 0;
            do {
                iArr[i3] = 0;
                i3++;
            } while (i3 < size);
            float[] fArr = new float[size];
            int i4 = 0;
            do {
                fArr[i4] = 1.0f;
                i4++;
            } while (i4 < size);
            Iterator<NLETrackSlot> it = arrayListLJJLIIJ.iterator();
            while (it.hasNext()) {
                NLETrackSlot next = it.next();
                int i5 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                NLETrackSlot nLETrackSlot = next;
                NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
                if (nLESegmentAudioDynamicCast != null) {
                    NLEResourceAV aVFile = nLESegmentAudioDynamicCast.getAVFile();
                    if (aVFile == null || (strLJ = aVFile.LJ()) == null) {
                        strLJ = "";
                    }
                    strArr[i] = strLJ;
                    NLEResourceAV aVFile2 = nLESegmentAudioDynamicCast.getAVFile();
                    if (aVFile2 == null) {
                        duration = 0;
                    } else {
                        duration = aVFile2.getDuration();
                    }
                    iArr[i] = C724860SOr.LIZ(duration);
                }
                fArr[i] = nLETrackSlot.getSpeed();
                i = i5;
            }
            vEMVParams.karaokeAudioPaths = strArr;
            vEMVParams.karaokeAudioDurations = iArr;
            vEMVParams.karaokeAudioSpeeds = fArr;
        }
        return vEMVParams;
    }

    public static VEMVParams LIZIZ(NLETrackMV nLETrackMV) {
        String strLJ;
        VEMVParams.MVResolution mVResolution;
        VEMVParams vEMVParams = new VEMVParams();
        NLEResourceNode nLEResourceNodeLJLJLJ = nLETrackMV.LJLJLJ();
        if (nLEResourceNodeLJLJLJ != null && (strLJ = nLEResourceNodeLJLJLJ.LJ()) != null) {
            vEMVParams.mvPath = strLJ;
            if (nLETrackMV.LJLLILLLL()) {
                vEMVParams.isSingleVideo = nLETrackMV.LJLL();
            }
            if (nLETrackMV.LJLLI()) {
                int iLJLJLLL = nLETrackMV.LJLJLLL();
                if (iLJLJLLL != NLESegmentMVResolution.RES_720P.swigValue() && iLJLJLLL == NLESegmentMVResolution.RES_1080P.swigValue()) {
                    mVResolution = VEMVParams.MVResolution.RES_1080P;
                } else {
                    mVResolution = VEMVParams.MVResolution.RES_720P;
                }
                vEMVParams.resMV = mVResolution;
            }
            ArrayList<NLETrackSlot> arrayListLJJLIIJ = nLETrackMV.LJJLIIJ();
            if (arrayListLJJLIIJ != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListLJJLIIJ, 10));
                Iterator<NLETrackSlot> it = arrayListLJJLIIJ.iterator();
                while (it.hasNext()) {
                    arrayList.add(NLESegmentMV.LIZ(it.next().LJJLIIIJILLIZJL()).LIZJ().LJ());
                }
                Object[] array = arrayList.toArray(new String[0]);
                if (array != null) {
                    vEMVParams.resourcesFilePaths = (String[]) array;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListLJJLIIJ, 10));
                    Iterator<NLETrackSlot> it2 = arrayListLJJLIIJ.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(NLESegmentMV.LIZ(it2.next().LJJLIIIJILLIZJL()).LIZLLL());
                    }
                    Object[] array2 = arrayList2.toArray(new String[0]);
                    if (array2 != null) {
                        vEMVParams.resourcesTypes = (String[]) array2;
                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListLJJLIIJ, 10));
                        Iterator<NLETrackSlot> it3 = arrayListLJJLIIJ.iterator();
                        while (it3.hasNext()) {
                            NLETrackSlot next = it3.next();
                            arrayList3.add(new VESize((int) NLESegmentMV.LIZ(next.LJJLIIIJILLIZJL()).LJ(), (int) NLESegmentMV.LIZ(next.LJJLIIIJILLIZJL()).LIZIZ()));
                        }
                        vEMVParams.imgSizes = arrayList3;
                        return vEMVParams;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
        }
        return vEMVParams;
    }

    public static VEMVParams LIZJ(NLETrackMV mvTrack, List list, NLETrack nLETrack) {
        String strLJ;
        NLETrackSlot next;
        String strLJ2;
        NLEResType nLEResTypeLJIIIIZZ;
        NLEResourceAV aVFile;
        VEMVParams.MVResolution mVResolution;
        Intrinsics.checkNotNullParameter(mvTrack, "mvTrack");
        VEMVParams vEMVParams = new VEMVParams();
        NLEResourceNode nLEResourceNodeLJLJLJ = mvTrack.LJLJLJ();
        if (nLEResourceNodeLJLJLJ != null && (strLJ = nLEResourceNodeLJLJLJ.LJ()) != null) {
            vEMVParams.mvPath = strLJ;
            if (mvTrack.LJLLILLLL()) {
                vEMVParams.isSingleVideo = mvTrack.LJLL();
            }
            if (mvTrack.LJLLI()) {
                int iLJLJLLL = mvTrack.LJLJLLL();
                if (iLJLJLLL != NLESegmentMVResolution.RES_720P.swigValue() && iLJLJLLL == NLESegmentMVResolution.RES_1080P.swigValue()) {
                    mVResolution = VEMVParams.MVResolution.RES_1080P;
                } else {
                    mVResolution = VEMVParams.MVResolution.RES_720P;
                }
                vEMVParams.resMV = mVResolution;
            }
            ArrayList<NLETrackSlot> arrayListLJJLIIJ = mvTrack.LJJLIIJ();
            if (arrayListLJJLIIJ != null) {
                vEMVParams.originalVolume = NLESegmentMV.LIZ(arrayListLJJLIIJ.get(0).LJJLIIIJILLIZJL()).getVolume();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListLJJLIIJ, 10));
                Iterator<NLETrackSlot> it = arrayListLJJLIIJ.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(C724860SOr.LIZ(it.next().getDuration())));
                }
                vEMVParams.mvDuration = CollectionsKt___CollectionsKt.toIntArray(arrayList);
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListLJJLIIJ, 10));
                Iterator<NLETrackSlot> it2 = arrayListLJJLIIJ.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(NLESegmentMV.LIZ(it2.next().LJJLIIIJILLIZJL()).LIZJ().LJ());
                }
                Object[] array = arrayList2.toArray(new String[0]);
                if (array != null) {
                    vEMVParams.resourcesFilePaths = (String[]) array;
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListLJJLIIJ, 10));
                    Iterator<NLETrackSlot> it3 = arrayListLJJLIIJ.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(NLESegmentMV.LIZ(it3.next().LJJLIIIJILLIZJL()).LIZLLL());
                    }
                    Object[] array2 = arrayList3.toArray(new String[0]);
                    if (array2 != null) {
                        vEMVParams.resourcesTypes = (String[]) array2;
                        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListLJJLIIJ, 10));
                        Iterator<NLETrackSlot> it4 = arrayListLJJLIIJ.iterator();
                        while (it4.hasNext()) {
                            NLETrackSlot next2 = it4.next();
                            arrayList4.add(new VESize((int) NLESegmentMV.LIZ(next2.LJJLIIIJILLIZJL()).LJ(), (int) NLESegmentMV.LIZ(next2.LJJLIIIJILLIZJL()).LIZIZ()));
                        }
                        vEMVParams.imgSizes = arrayList4;
                        if (nLETrack != null) {
                            ArrayList<NLETrackSlot> arrayListLJJLIIJ2 = nLETrack.LJJLIIJ();
                            int size = arrayListLJJLIIJ2.size();
                            String[] strArr = new String[size];
                            for (int i = 0; i < size; i++) {
                                strArr[i] = "";
                            }
                            int[] iArr = new int[size];
                            for (int i2 = 0; i2 < size; i2++) {
                                iArr[i2] = 0;
                            }
                            float[] fArr = new float[size];
                            for (int i3 = 0; i3 < size; i3++) {
                                fArr[i3] = 1.0f;
                            }
                            Iterator<NLETrackSlot> it5 = arrayListLJJLIIJ2.iterator();
                            int i4 = 0;
                            while (it5.hasNext()) {
                                NLETrackSlot next3 = it5.next();
                                int i5 = i4 + 1;
                                if (i4 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                NLETrackSlot nLETrackSlot = next3;
                                NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
                                if (nLESegmentAudioDynamicCast != null) {
                                    String strLJ3 = nLESegmentAudioDynamicCast.getAVFile().LJ();
                                    if (strLJ3 == null) {
                                        strLJ3 = "";
                                    }
                                    strArr[i4] = strLJ3;
                                    iArr[i4] = C724860SOr.LIZ(nLESegmentAudioDynamicCast.getAVFile().getDuration());
                                    fArr[i4] = nLETrackSlot.getSpeed();
                                }
                                i4 = i5;
                            }
                            if (size > 0) {
                                vEMVParams.karaokeAudioPaths = strArr;
                                vEMVParams.karaokeAudioDurations = iArr;
                                vEMVParams.karaokeAudioSpeeds = fArr;
                            }
                        }
                        if (list != null) {
                            Iterator it6 = list.iterator();
                            while (it6.hasNext()) {
                                ArrayList<NLETrackSlot> arrayListLJJLIIJ3 = ((NLETrack) it6.next()).LJJLIIJ();
                                if (arrayListLJJLIIJ3 != null) {
                                    Iterator<NLETrackSlot> it7 = arrayListLJJLIIJ3.iterator();
                                    while (true) {
                                        if (it7.hasNext()) {
                                            next = it7.next();
                                            NLESegmentAudio nLESegmentAudioDynamicCast2 = NLESegmentAudio.dynamicCast((NLENode) next.LJJLIIIJILLIZJL());
                                            if (nLESegmentAudioDynamicCast2 != null && (aVFile = nLESegmentAudioDynamicCast2.getAVFile()) != null) {
                                                nLEResTypeLJIIIIZZ = aVFile.LJIIIIZZ();
                                            } else {
                                                nLEResTypeLJIIIIZZ = null;
                                            }
                                            if (nLEResTypeLJIIIIZZ == NLEResType.MUSIC_MV_AUDIO) {
                                                break;
                                            }
                                        } else {
                                            next = null;
                                            break;
                                        }
                                    }
                                    NLETrackSlot nLETrackSlot2 = next;
                                    if (nLETrackSlot2 != null) {
                                        NLESegmentAudio nLESegmentAudioDynamicCast3 = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot2.LJJLIIIJILLIZJL());
                                        NLEResourceAV aVFile2 = nLESegmentAudioDynamicCast3.getAVFile();
                                        if (aVFile2 == null || (strLJ2 = aVFile2.LJ()) == null) {
                                            strLJ2 = "";
                                        }
                                        vEMVParams.bgmPath = strLJ2;
                                        vEMVParams.bgmTrimIn = C724860SOr.LIZ(nLETrackSlot2.LJIIJJI());
                                        vEMVParams.bgmTrimOut = C724860SOr.LIZ(nLETrackSlot2.LIZIZ());
                                        vEMVParams.backVolume = nLESegmentAudioDynamicCast3.getVolume();
                                    }
                                }
                            }
                        }
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                }
            }
        }
        return vEMVParams;
    }
}
