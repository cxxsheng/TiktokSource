package X;

import android.os.Looper;
import android.view.SurfaceView;
import com.bytedance.ies.nle.editor_jni.INLEListenerCommon;
import com.bytedance.ies.nle.editor_jni.NLEEditorJniJNI;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLESegmentTransition;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackAlgorithm;
import com.bytedance.ies.nle.editor_jni.NLETrackMV;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.ies.nlemediajava.Scene;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.vesdk.ROTATE_DEGREE;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VEUserConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eXE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1096650eXE {
    public final String LIZ;
    public final SurfaceView LIZIZ;
    public PthreadHandlerThreadV2 LIZJ;
    public VEEditor LIZLLL;
    public final AtomicBoolean LJ;
    public InterfaceC730870Sew LJFF;
    public final C1096670eXG LJI;
    public final C1096680eXH LJII;
    public volatile InterfaceC1114870f0c LJIIIIZZ;
    public volatile InterfaceC1756010vgi LJIIIZ;
    public volatile CopyOnWriteArrayList<INLEListenerCommon> LJIIJ;
    public final C1096690eXI LJIIJJI;
    public boolean LJIIL;
    public final boolean LJIILIIL;
    public int LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public int LJIIZILJ;
    public boolean LJIJ;
    public int LJIJI;
    public boolean LJIJJ;
    public int LJIJJLI;
    public boolean LJIL;
    public boolean LJJ;

    public final void LIZ(INLEListenerCommon callback) {
        VEEditor vEEditor;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.LJIIJ.isEmpty() && (vEEditor = this.LIZLLL) != null) {
            vEEditor.setOnInfoListener(this.LJIIJJI);
        }
        if (!this.LJIIJ.contains(callback)) {
            this.LJIIJ.add(callback);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0eXG] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0eXH] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0eXI] */
    public C1096650eXE(String workSpace, SurfaceView surfaceView) {
        Intrinsics.checkNotNullParameter(workSpace, "workSpace");
        this.LIZ = workSpace;
        this.LIZIZ = surfaceView;
        this.LJ = new AtomicBoolean(false);
        this.LJI = new InterfaceC730870Sew() { // from class: X.0eXG
            @Override // X.InterfaceC730870Sew
            public final void LJIILLIIL() {
                InterfaceC730870Sew interfaceC730870Sew;
                C1096650eXE this$0 = this.LIZ;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (this$0.LJ.compareAndSet(false, true) && (interfaceC730870Sew = this$0.LJFF) != null) {
                    interfaceC730870Sew.LJIILLIIL();
                }
            }
        };
        this.LJII = new InterfaceC1755660vg9() { // from class: X.0eXH
            @Override // X.InterfaceC1755660vg9
            public final void LIZ() {
            }

            @Override // X.InterfaceC1755660vg9
            public final void LIZIZ() {
            }
        };
        this.LJIIJ = new CopyOnWriteArrayList<>();
        this.LJIIJJI = new VECommonCallback() { // from class: X.0eXI
            @Override // com.ss.android.vesdk.VECommonCallback
            public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
                VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
            }

            @Override // com.ss.android.vesdk.VECommonCallback
            public final void onCallback(int i, int i2, float f, String str) {
                C1096650eXE this$0 = this.LIZ;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Iterator<INLEListenerCommon> it = this$0.LJIIJ.iterator();
                while (it.hasNext()) {
                    it.next().LLIIIL(i, i2, f, str);
                }
            }
        };
        this.LJIIL = true;
        this.LJIILIIL = true;
        this.LJIILJJIL = 1;
        this.LJIIZILJ = -1;
        this.LJIJ = true;
        this.LJIJI = -1;
        this.LJIJJLI = 50;
        this.LJIL = true;
        this.LJJ = true;
    }

    public final int LIZJ(VEEditor veEditor, NLEModel model) {
        InterfaceC1095800eVr interfaceC1095800eVr;
        Intrinsics.checkNotNullParameter(veEditor, "veEditor");
        Intrinsics.checkNotNullParameter(model, "model");
        int i = C1095310eV4.LIZ[C1095120eUl.LIZ(model).ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    interfaceC1095800eVr = new InterfaceC1095800eVr() { // from class: X.0eVt
                        @Override // X.InterfaceC1095800eVr
                        public final int LIZ(VEEditor veEditor2, NLEModel nleModel) {
                            NLETrack next;
                            NLETrack next2;
                            int size;
                            int iInit2;
                            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ;
                            String strLJ;
                            NLEResourceNode resource;
                            Intrinsics.checkNotNullParameter(veEditor2, "veEditor");
                            Intrinsics.checkNotNullParameter(nleModel, "nleModel");
                            veEditor2.setScaleMode(VEEditor.SCALE_MODE.SCALE_MODE_CENTER_INSIDE_WITH_2DENGINE);
                            ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
                            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "nleModel.tracks");
                            Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    NLETrack nLETrack = next;
                                    if (nLETrack.LJJLIIIJ() && nLETrack.getEnable()) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            NLETrack nLETrack2 = next;
                            if (nLETrack2 == null) {
                                return -2;
                            }
                            int size2 = nLETrack2.LJJLIIIJLLLLLLLZ().size();
                            String[] strArr = new String[size2];
                            for (int i2 = 0; i2 < size2; i2++) {
                                strArr[i2] = "";
                            }
                            int[] iArr = new int[size2];
                            int[] iArr2 = new int[size2];
                            String[] strArr2 = new String[size2];
                            for (int i3 = 0; i3 < size2; i3++) {
                                strArr2[i3] = "";
                            }
                            float[] fArr = new float[size2];
                            ROTATE_DEGREE[] rotate_degreeArr = new ROTATE_DEGREE[size2];
                            for (int i4 = 0; i4 < size2; i4++) {
                                rotate_degreeArr[i4] = ROTATE_DEGREE.ROTATE_NONE;
                            }
                            VEEditor.VIDEO_RATIO video_ratio = VEEditor.VIDEO_RATIO.VIDEO_OUT_RATIO_ORIGINAL;
                            ArrayList<NLETrackSlot> arrayListLJJLIIJ = nLETrack2.LJJLIIJ();
                            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "mainTrack.sortedSlots");
                            Iterator<NLETrackSlot> it2 = arrayListLJJLIIJ.iterator();
                            int i5 = 0;
                            while (it2.hasNext()) {
                                NLETrackSlot next3 = it2.next();
                                int i6 = i5 + 1;
                                if (i5 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                NLETrackSlot nLETrackSlot = next3;
                                NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
                                String strLJ2 = nLESegmentVideoDynamicCast.getAVFile().LJ();
                                Intrinsics.checkNotNullExpressionValue(strLJ2, "videoSeg.avFile.resourceFile");
                                strArr[i5] = strLJ2;
                                iArr[i5] = C724860SOr.LIZ(nLESegmentVideoDynamicCast.getTimeClipStart());
                                iArr2[i5] = C724860SOr.LIZ(nLESegmentVideoDynamicCast.getTimeClipEnd());
                                fArr[i5] = nLESegmentVideoDynamicCast.getAbsSpeed();
                                rotate_degreeArr[i5] = C1IBB.LJII(nLETrackSlot.LJIIIZ());
                                NLESegmentTransition nLESegmentTransitionLJJJLL = nLETrackSlot.LJJJLL();
                                if (nLESegmentTransitionLJJJLL == null || (resource = nLESegmentTransitionLJJJLL.getResource()) == null || (strLJ = resource.LJ()) == null) {
                                    strLJ = "";
                                }
                                strArr2[i5] = strLJ;
                                i5 = i6;
                            }
                            ArrayList<NLETrack> arrayListLJJLIIIJL2 = nleModel.LJJLIIIJL();
                            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL2, "nleModel.tracks");
                            Iterator<NLETrack> it3 = arrayListLJJLIIIJL2.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    next2 = it3.next();
                                    if (next2.LJJLJ() == NLETrackType.AUDIO) {
                                        break;
                                    }
                                } else {
                                    next2 = null;
                                    break;
                                }
                            }
                            NLETrack nLETrack3 = next2;
                            if (nLETrack3 != null && (arrayListLJJLIIIJLLLLLLLZ = nLETrack3.LJJLIIIJLLLLLLLZ()) != null) {
                                size = arrayListLJJLIIIJLLLLLLLZ.size();
                            } else {
                                size = 0;
                            }
                            String[] strArr3 = new String[size];
                            for (int i7 = 0; i7 < size; i7++) {
                                strArr3[i7] = "";
                            }
                            int[] iArr3 = new int[size];
                            int[] iArr4 = new int[size];
                            int i8 = 0;
                            while (true) {
                                if (i8 < size2) {
                                    int i9 = iArr2[i8];
                                    i8++;
                                    if (i9 <= 0) {
                                        iInit2 = veEditor2.init(strArr, strArr2, strArr3, video_ratio);
                                        break;
                                    }
                                } else {
                                    iInit2 = veEditor2.init2(strArr, iArr, iArr2, strArr2, strArr3, iArr3, iArr4, fArr, fArr, rotate_degreeArr, video_ratio);
                                    break;
                                }
                            }
                            Pair<Integer, Integer> pairLIZ = C1095830eVu.LIZ(this, nleModel.LJJJJLI());
                            veEditor2.setWidthHeight(pairLIZ.getFirst().intValue(), pairLIZ.getSecond().intValue());
                            veEditor2.setTrackDurationType(0, 0, 0);
                            TransmitHandler transmitHandler = C1098040eZT.a;
                            C1098040eZT.LJ(iInit2, Intrinsics.stringPlus("initDefault: fail, result=", Integer.valueOf(iInit2)));
                            if (iInit2 < 0) {
                                C1095830eVu.LIZIZ(this, strArr, strArr3);
                            }
                            return iInit2;
                        }
                    };
                } else {
                    interfaceC1095800eVr = new InterfaceC1095800eVr() { // from class: X.0eVv
                        /* JADX WARN: Removed duplicated region for block: B:48:0x0113  */
                        /* JADX WARN: Removed duplicated region for block: B:51:0x0118  */
                        /* JADX WARN: Removed duplicated region for block: B:62:0x0159  */
                        @Override // X.InterfaceC1095800eVr
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final int LIZ(com.ss.android.vesdk.VEEditor r30, com.bytedance.ies.nle.editor_jni.NLEModel r31) {
                            /*
                                Method dump skipped, instructions count: 488
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1095840eVv.LIZ(com.ss.android.vesdk.VEEditor, com.bytedance.ies.nle.editor_jni.NLEModel):int");
                        }
                    };
                }
            } else {
                interfaceC1095800eVr = new InterfaceC1095800eVr() { // from class: X.0eVs
                    @Override // X.InterfaceC1095800eVr
                    public final int LIZ(VEEditor veEditor2, NLEModel nleModel) {
                        NLETrack next;
                        VEEditor.VIDEO_RATIO video_ratio;
                        Intrinsics.checkNotNullParameter(veEditor2, "veEditor");
                        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
                        veEditor2.setScaleMode(VEEditor.SCALE_MODE.SCALE_MODE_CENTER_INSIDE_WITH_2DENGINE);
                        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "nleModel.tracks");
                        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                NLETrack nLETrack = next;
                                if (nLETrack.LJJLIIIJ() && nLETrack.getEnable()) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        NLETrack nLETrack2 = next;
                        long jNLETrackAlgorithm_dynamicCast = NLEEditorJniJNI.NLETrackAlgorithm_dynamicCast(NLENode.getCPtr(nLETrack2), nLETrack2);
                        if (jNLETrackAlgorithm_dynamicCast == 0) {
                            return -1;
                        }
                        NLETrackAlgorithm nLETrackAlgorithm = new NLETrackAlgorithm(jNLETrackAlgorithm_dynamicCast, true);
                        ArrayList<NLETrackSlot> arrayListLJJLIIJ = nLETrackAlgorithm.LJJLIIJ();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "algorithmTrack.sortedSlots");
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListLJJLIIJ, 10));
                        Iterator<NLETrackSlot> it2 = arrayListLJJLIIJ.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(NLESegmentVideo.dynamicCast((NLENode) it2.next().LJJLIIIJILLIZJL()).getAVFile().LJ());
                        }
                        Object[] array = arrayList.toArray(new String[0]);
                        if (array != null) {
                            String[] strArr = (String[]) array;
                            float fLJLJJL = nLETrackAlgorithm.LJLJJL();
                            if (fLJLJJL == 1.3333334f) {
                                video_ratio = VEEditor.VIDEO_RATIO.VIDEO_OUT_RATIO_4_3;
                            } else if (fLJLJJL == 0.75f) {
                                video_ratio = VEEditor.VIDEO_RATIO.VIDEO_OUT_RATIO_3_4;
                            } else if (fLJLJJL == 1.7777778f) {
                                video_ratio = VEEditor.VIDEO_RATIO.VIDEO_OUT_RATIO_16_9;
                            } else if (fLJLJJL == 0.5625f) {
                                video_ratio = VEEditor.VIDEO_RATIO.VIDEO_OUT_RATIO_9_16;
                            } else if (fLJLJJL == 1.0f) {
                                video_ratio = VEEditor.VIDEO_RATIO.VIDEO_OUT_RATIO_1_1;
                            } else {
                                video_ratio = VEEditor.VIDEO_RATIO.VIDEO_OUT_RATIO_ORIGINAL;
                            }
                            int iInitWithAlgorithm = veEditor2.initWithAlgorithm(strArr, video_ratio);
                            Pair<Integer, Integer> pairLIZ = C1095830eVu.LIZ(this, nleModel.LJJJJLI());
                            veEditor2.setWidthHeight(pairLIZ.getFirst().intValue(), pairLIZ.getSecond().intValue());
                            TransmitHandler transmitHandler = C1098040eZT.a;
                            C1098040eZT.LJ(iInitWithAlgorithm, Intrinsics.stringPlus("initAlgorithm: fail, result=", Integer.valueOf(iInitWithAlgorithm)));
                            if (iInitWithAlgorithm < 0) {
                                C1095830eVu.LIZIZ(this, strArr, null);
                            }
                            return iInitWithAlgorithm;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                    }
                };
            }
        } else {
            interfaceC1095800eVr = new InterfaceC1095800eVr() { // from class: X.0eVq
                @Override // X.InterfaceC1095800eVr
                public final int LIZ(VEEditor veEditor2, NLEModel nleModel) {
                    NLETrack next;
                    NLETrack next2;
                    NLETrackSlot next3;
                    NLESegmentAudio nLESegmentAudioDynamicCast;
                    NLEResourceAV aVFile;
                    String strLJ;
                    int mVBackgroundAudioTrackIndex;
                    NLEResType nLEResTypeLJIIIIZZ;
                    NLEResourceAV aVFile2;
                    Intrinsics.checkNotNullParameter(veEditor2, "veEditor");
                    Intrinsics.checkNotNullParameter(nleModel, "nleModel");
                    ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "nleModel.tracks");
                    Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            NLETrack nLETrack = next;
                            if (nLETrack.LJJLIIIJ() && nLETrack.getEnable()) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    NLETrackMV nLETrackMVLJLJJLL = NLETrackMV.LJLJJLL(next);
                    if (nLETrackMVLJLJJLL == null) {
                        return -1;
                    }
                    ArrayList<NLETrack> arrayListLJJLIIIJL2 = nleModel.LJJLIIIJL();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL2, "nleModel.tracks");
                    ArrayList arrayList = new ArrayList();
                    Iterator<NLETrack> it2 = arrayListLJJLIIIJL2.iterator();
                    while (it2.hasNext()) {
                        NLETrack next4 = it2.next();
                        if (next4.LJJLJ() == NLETrackType.AUDIO) {
                            arrayList.add(next4);
                        }
                    }
                    ArrayList<NLETrack> arrayListLJJLIIIJL3 = nleModel.LJJLIIIJL();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL3, "nleModel.tracks");
                    Iterator<NLETrack> it3 = arrayListLJJLIIIJL3.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            next2 = it3.next();
                            NLETrack it4 = next2;
                            Intrinsics.checkNotNullExpressionValue(it4, "it");
                            if (C711920RpT.LIZ(it4) && it4.getEnable()) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    int iInitMV = veEditor2.initMV(C1095370eVA.LIZJ(nLETrackMVLJLJJLL, arrayList, next2));
                    Pair<Integer, Integer> pairLIZ = C1095830eVu.LIZ(this, nleModel.LJJJJLI());
                    veEditor2.setWidthHeight(pairLIZ.getFirst().intValue(), pairLIZ.getSecond().intValue());
                    Iterator it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        ArrayList<NLETrackSlot> arrayListLJJLIIJ = ((NLETrack) it5.next()).LJJLIIJ();
                        if (arrayListLJJLIIJ != null) {
                            Iterator<NLETrackSlot> it6 = arrayListLJJLIIJ.iterator();
                            while (true) {
                                if (it6.hasNext()) {
                                    next3 = it6.next();
                                    NLESegmentAudio nLESegmentAudioDynamicCast2 = NLESegmentAudio.dynamicCast((NLENode) next3.LJJLIIIJILLIZJL());
                                    if (nLESegmentAudioDynamicCast2 != null && (aVFile2 = nLESegmentAudioDynamicCast2.getAVFile()) != null) {
                                        nLEResTypeLJIIIIZZ = aVFile2.LJIIIIZZ();
                                    } else {
                                        nLEResTypeLJIIIIZZ = null;
                                    }
                                    if (nLEResTypeLJIIIIZZ == NLEResType.NORMAL_MV_AUDIO) {
                                        break;
                                    }
                                } else {
                                    next3 = null;
                                    break;
                                }
                            }
                            NLETrackSlot nLETrackSlot = next3;
                            if (nLETrackSlot != null && (nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL())) != null && (aVFile = nLESegmentAudioDynamicCast.getAVFile()) != null && (strLJ = aVFile.LJ()) != null && strLJ.length() != 0 && (mVBackgroundAudioTrackIndex = veEditor2.getMVBackgroundAudioTrackIndex()) >= 0) {
                                veEditor2.setVolume(mVBackgroundAudioTrackIndex, 1, 0.0f);
                            }
                        }
                    }
                    TransmitHandler transmitHandler = C1098040eZT.a;
                    C1098040eZT.LJ(iInitMV, Intrinsics.stringPlus("initMV: fail, result=", Integer.valueOf(iInitMV)));
                    return iInitMV;
                }
            };
        }
        int iLIZ = interfaceC1095800eVr.LIZ(veEditor, model);
        if (iLIZ < 0) {
            TransmitHandler transmitHandler = C1098040eZT.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createAndInitVEEditor: init VE fail, ret ");
            sb.append(iLIZ);
            sb.append(' ');
            sb.append(model);
            C1098040eZT.LJFF("NLEMediaJ", StringBuilderCache.release(sb));
        }
        this.LIZLLL = veEditor;
        return iLIZ;
    }

    public final VEEditor LIZIZ(NLEModel model, VEUserConfig vEUserConfig) {
        VEEditor vEEditor;
        Looper looper;
        VEUserConfig.VEUserConfigItem<?>[] configItems;
        Intrinsics.checkNotNullParameter(model, "model");
        VEEditor.setEnableEffectCanvas(true);
        Scene sceneLIZ = C1095120eUl.LIZ(model);
        VEUserConfig vEUserConfig2 = new VEUserConfig();
        VEUserConfig.ConfigID configID = VEUserConfig.ConfigID.ConfigID_GraphRefactor;
        Boolean bool = Boolean.TRUE;
        vEUserConfig2.addConfig(new VEUserConfig.VEUserConfigItem<>(configID, bool));
        VEUserConfig.ConfigID configID2 = VEUserConfig.ConfigID.ConfigID_EnbaleInfoStickerTrans;
        Boolean bool2 = Boolean.FALSE;
        vEUserConfig2.addConfig(new VEUserConfig.VEUserConfigItem<>(configID2, bool2));
        if (sceneLIZ == Scene.CANVAS) {
            if (!C1095120eUl.LIZJ(model)) {
                vEUserConfig2.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_UseNewEngineEffectOpt, 1));
            }
            VEUserConfig.ConfigID configID3 = VEUserConfig.ConfigID.ConfigID_EnableGlobalEffect;
            vEUserConfig2.addConfig(new VEUserConfig.VEUserConfigItem<>(configID3, bool));
            if (C1095120eUl.LIZIZ(model)) {
                vEUserConfig2.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_UseNewEngineEffectOpt, 2));
                vEUserConfig2.addConfig(new VEUserConfig.VEUserConfigItem<>(configID3, bool2));
            }
            vEUserConfig2.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_PinRefactor, bool2));
            vEUserConfig2.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_UseImageAllocator, bool));
            vEUserConfig2.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_UseRefaCanvasWrap, bool));
            vEUserConfig2.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_MaxSoftwareVideoReaderCount, 9));
            vEUserConfig2.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_MaxSoftwareFreeReaderCount, 2));
            vEUserConfig2.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_MaxImageTextureBufferCount, 10));
            vEUserConfig2.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_MaxImageTextureBufferWidth, 2200));
            vEUserConfig2.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_MaxImageTextureBufferHeight, 2200));
            vEUserConfig2.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_ForceDropFrameWithoutAudio, bool));
            vEUserConfig2.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_MaxAudioReaderCount, Integer.valueOf(UserPublishActiveness.INVALID_VALUE)));
            vEUserConfig2.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_MaxTexturePoolCount, 50));
            vEUserConfig2.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_TexturePoolCleanCount, 35));
            vEUserConfig2.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_UseEffectTransiton, bool));
            vEUserConfig2.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_ForceDetectFace, bool));
            vEUserConfig2.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_EnableStickerAmazing, bool));
            vEUserConfig2.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_LoadImageOptimize, bool));
            vEUserConfig2.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_EnableHighSpeedChange, bool));
            vEUserConfig2.addConfig(new VEUserConfig.VEUserConfigItem<>(VEUserConfig.ConfigID.ConfigID_EnableVideoOutputCallback, bool));
        }
        if (vEUserConfig != null && (configItems = vEUserConfig.getConfigItems()) != null) {
            int length = configItems.length;
            int i = 0;
            while (i < length) {
                VEUserConfig.VEUserConfigItem<?> vEUserConfigItem = configItems[i];
                i++;
                vEUserConfig2.addConfig(vEUserConfigItem);
            }
        }
        if (this.LIZIZ == null) {
            vEEditor = new VEEditor(this.LIZ, vEUserConfig2);
        } else {
            vEEditor = new VEEditor(this.LIZ, this.LIZIZ, vEUserConfig2);
        }
        vEEditor.setAutoPrepare(false);
        vEEditor.setLoopPlay(this.LJIJ);
        vEEditor.setDestroyVersion(false);
        if (this.LIZJ == null) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("nle-ve-async");
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            this.LIZJ = pthreadHandlerThreadV2;
        }
        PthreadHandlerThreadV2 pthreadHandlerThreadV22 = this.LIZJ;
        if (pthreadHandlerThreadV22 == null) {
            looper = null;
        } else {
            looper = pthreadHandlerThreadV22.getLooper();
        }
        vEEditor.setMessageHandlerLooper(looper);
        vEEditor.setDestroyVersion(false);
        vEEditor.setPreviewFps(this.LJIIZILJ);
        vEEditor.enableSimpleProcessor(false);
        vEEditor.setPageMode(this.LJIJI);
        vEEditor.enableImageEditor(this.LJIJJ);
        vEEditor.setDldThrVal(this.LJIJJLI);
        vEEditor.setDldEnabled(this.LJIL);
        vEEditor.setForceDetectForFirstFrameByClip(this.LJJ);
        vEEditor.enableHighSpeedForSingle(this.LJIIL);
        vEEditor.enableEffect(this.LJIILIIL);
        vEEditor.setInfoStickerRestoreMode(this.LJIILJJIL);
        vEEditor.setDleEnabledPreview(this.LJIILL);
        vEEditor.setDleEnabled(this.LJIILLIIL);
        vEEditor.setSurfaceReDraw(false);
        vEEditor.setFirstFrameListener(this.LJI);
        vEEditor.setmKeyFrameListener(this.LJII);
        if (this.LJIIIIZZ != null) {
            vEEditor.setVideoOutputListener(this.LJIIIIZZ);
        }
        if (!this.LJIIJ.isEmpty()) {
            vEEditor.setOnInfoListener(this.LJIIJJI);
        }
        if (this.LJIIIZ != null) {
            InterfaceC1756010vgi interfaceC1756010vgi = this.LJIIIZ;
            Intrinsics.checkNotNull(interfaceC1756010vgi);
            vEEditor.setListenerForMV(interfaceC1756010vgi);
        }
        return vEEditor;
    }
}
