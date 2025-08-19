package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.NLECanvasType;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLEStyCanvas;
import com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.ss.ugc.android.editor.core.settings.SettingsKey;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SAh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C721120SAh {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJI(NLESegmentVideo segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        NLEStyCanvas nLEStyCanvas = new NLEStyCanvas();
        nLEStyCanvas.LJIJJ(NLECanvasType.COLOR);
        nLEStyCanvas.LJIILLIIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#000000"));
        segment.setCanvasStyle(nLEStyCanvas);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0031, code lost:
    
        if (r3 == null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0033, code lost:
    
        r4 = r7.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003b, code lost:
    
        if (r4.hasNext() == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003d, code lost:
    
        r3 = r4.next();
        r2 = (com.bytedance.ies.nle.editor_jni.NLETrack) r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004d, code lost:
    
        if (r2.LIZJ() != (r7.size() - 1)) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0057, code lost:
    
        if (r2.LJJLIIIJLLLLLLLZ().isEmpty() == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0059, code lost:
    
        r5 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.bytedance.ies.nle.editor_jni.NLEModel r8) {
        /*
            java.lang.String r0 = "nleModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.util.List r7 = X.C721520SBv.LJFF(r8)
        L9:
            java.util.Iterator r4 = r7.iterator()
        Ld:
            boolean r0 = r4.hasNext()
            r5 = 0
            r6 = 1
            if (r0 == 0) goto L64
            java.lang.Object r3 = r4.next()
            r2 = r3
            com.bytedance.ies.nle.editor_jni.NLETrack r2 = (com.bytedance.ies.nle.editor_jni.NLETrack) r2
            int r1 = r2.LIZJ()
            int r0 = r7.size()
            int r0 = r0 - r6
            if (r1 != r0) goto Ld
            java.util.ArrayList r0 = r2.LJJLIIIJLLLLLLLZ()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Ld
            if (r3 == 0) goto L64
            java.util.Iterator r4 = r7.iterator()
        L37:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L5a
            java.lang.Object r3 = r4.next()
            r2 = r3
            com.bytedance.ies.nle.editor_jni.NLETrack r2 = (com.bytedance.ies.nle.editor_jni.NLETrack) r2
            int r1 = r2.LIZJ()
            int r0 = r7.size()
            int r0 = r0 - r6
            if (r1 != r0) goto L37
            java.util.ArrayList r0 = r2.LJJLIIIJLLLLLLLZ()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L37
            r5 = r3
        L5a:
            com.bytedance.ies.nle.editor_jni.NLETrack r5 = (com.bytedance.ies.nle.editor_jni.NLETrack) r5
            r8.LJJLIIIJLLLLLLLZ(r5)
            java.util.List r7 = X.C721520SBv.LJFF(r8)
            goto L9
        L64:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C721120SAh.LIZIZ(com.bytedance.ies.nle.editor_jni.NLEModel):void");
    }

    public static void LJFF(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            NLETrack nLETrack = next;
            Intrinsics.checkNotNull(nLETrack);
            if (C722920SHf.LJIILJJIL(nLETrack) == NLETrackType.STICKER) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIJ = ((NLETrack) it2.next()).LJJLIIJ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
            NLETimeSpaceNode nLETimeSpaceNode = (NLETimeSpaceNode) CollectionsKt___CollectionsKt.lastOrNull((List) arrayListLJJLIIJ);
            if (nLETimeSpaceNode != null && nLETimeSpaceNode.LIZIZ() > nleModel.LJJJLL().LIZLLL()) {
                nLETimeSpaceNode.LJJIIJZLJL(nleModel.LJJJLL().LIZLLL());
                nLETimeSpaceNode.LJJIII(nleModel.LJJJLL().LIZLLL());
            }
        }
    }

    public static void LJIIIIZZ(NLEModel nleModel) {
        NLESegment nLESegmentLJJLIIIJILLIZJL;
        NLETrack next;
        ArrayList<NLETrackSlot> arrayListLJJLIIJ;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (true) {
            nLESegmentLJJLIIIJILLIZJL = null;
            if (it.hasNext()) {
                next = it.next();
                NLETrack nLETrack = next;
                Intrinsics.checkNotNull(nLETrack);
                if (C721520SBv.LJIIL(nLETrack)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        NLETrack nLETrack2 = next;
        if (nLETrack2 != null && (arrayListLJJLIIJ = nLETrack2.LJJLIIJ()) != null) {
            NLETrackSlot nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIJ);
            if (nLETrackSlot != null) {
                nLESegmentLJJLIIIJILLIZJL = nLETrackSlot.LJJLIIIJILLIZJL();
            }
            NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLESegmentLJJLIIIJILLIZJL);
            if (nLESegmentAudioDynamicCast != null) {
                boolean z = true;
                if (arrayListLJJLIIJ.size() <= 1) {
                    z = false;
                }
                long jLJJLIIIJILLIZJL = nleModel.LJJJLL().LJJLIIIJILLIZJL();
                if (!z && nLESegmentAudioDynamicCast.getResource().getDuration() < jLJJLIIIJILLIZJL && nLETrackSlot != null) {
                    nLETrackSlot.LJJIII(nLESegmentAudioDynamicCast.getResource().getDuration());
                }
            }
        }
    }

    public static void LJIIIZ(NLEModel nleModel) {
        NLESegment nLESegmentLJJLIIIJILLIZJL;
        NLETrack next;
        ArrayList<NLETrackSlot> arrayListLJJLIIJ;
        long duration;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (true) {
            nLESegmentLJJLIIIJILLIZJL = null;
            if (it.hasNext()) {
                next = it.next();
                NLETrack nLETrack = next;
                Intrinsics.checkNotNull(nLETrack);
                if (C721520SBv.LJIIL(nLETrack)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        NLETrack nLETrack2 = next;
        if (nLETrack2 != null && (arrayListLJJLIIJ = nLETrack2.LJJLIIJ()) != null) {
            NLETrackSlot nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIJ);
            if (nLETrackSlot != null) {
                nLESegmentLJJLIIIJILLIZJL = nLETrackSlot.LJJLIIIJILLIZJL();
            }
            NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLESegmentLJJLIIIJILLIZJL);
            if (nLESegmentAudioDynamicCast != null) {
                long jLJJLIIIJILLIZJL = nleModel.LJJJLL().LJJLIIIJILLIZJL();
                if (nLETrackSlot != null) {
                    if (nLESegmentAudioDynamicCast.getResource().getDuration() < jLJJLIIIJILLIZJL) {
                        duration = nLESegmentAudioDynamicCast.getResource().getDuration();
                    } else {
                        duration = -2;
                    }
                    nLETrackSlot.LJJIII(duration);
                }
            }
        }
    }

    public static void LIZLLL(NLEModel nleModel) {
        long duration;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            NLETrack nLETrack = next;
            Intrinsics.checkNotNull(nLETrack);
            if (!C721520SBv.LJIILIIL(nLETrack)) {
                if (C721520SBv.LJIIL(nLETrack)) {
                    Intrinsics.checkNotNullExpressionValue(nLETrack.LJJLIIJ(), "getSortedSlots(...)");
                    if (!(!r0.isEmpty()) || ((int) nLETrack.LJJLIIJ().get(0).LIZIZ()) == -2) {
                    }
                }
            }
            arrayList.add(next);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            NLETrack nLETrack2 = (NLETrack) it2.next();
            long jLIZLLL = nleModel.LJJJLL().LIZLLL();
            ArrayList<NLETrackSlot> arrayListLJJLIIJ = nLETrack2.LJJLIIJ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
            Iterator<NLETrackSlot> it3 = arrayListLJJLIIJ.iterator();
            while (it3.hasNext()) {
                NLETrackSlot next2 = it3.next();
                Intrinsics.checkNotNull(next2);
                if (!C721520SBv.LJIIZILJ(next2) && next2.LIZIZ() > jLIZLLL) {
                    if (next2.LJIIJJI() < jLIZLLL) {
                        next2.LJJIIJZLJL(jLIZLLL);
                        Intrinsics.checkNotNull(nLETrack2);
                        if (C721520SBv.LJIIL(nLETrack2)) {
                            if (next2.LJJLIIIJILLIZJL().getResource().getDuration() < jLIZLLL) {
                                duration = next2.LJJLIIIJILLIZJL().getResource().getDuration();
                            } else {
                                duration = -2;
                            }
                        } else {
                            duration = jLIZLLL;
                        }
                        next2.LJJIII(duration);
                    } else {
                        nLETrack2.LJL(next2);
                    }
                }
            }
            if (nLETrack2.LJJLIIIJLLLLLLLZ().isEmpty()) {
                nleModel.LJJLIIIJLLLLLLLZ(nLETrack2);
            }
        }
    }

    public static void LJII(NLEModel nleModel) {
        ArrayList<NLETrackSlot> arrayListLJJLIIJ;
        NLESegment nLESegmentLJJLIIIJILLIZJL;
        boolean z;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            NLETrack nLETrack = next;
            Intrinsics.checkNotNull(nLETrack);
            if (C721520SBv.LJIIL(nLETrack) || C721520SBv.LJIILIIL(nLETrack)) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            NLETrack nLETrack2 = (NLETrack) it2.next();
            if (nLETrack2 != null && (arrayListLJJLIIJ = nLETrack2.LJJLIIJ()) != null) {
                NLETrackSlot nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIJ);
                if (nLETrackSlot != null) {
                    nLESegmentLJJLIIIJILLIZJL = nLETrackSlot.LJJLIIIJILLIZJL();
                } else {
                    nLESegmentLJJLIIIJILLIZJL = null;
                }
                NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLESegmentLJJLIIIJILLIZJL);
                if (nLESegmentAudioDynamicCast != null) {
                    if (arrayListLJJLIIJ.size() > 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long jLJJLIIIJILLIZJL = nleModel.LJJJLL().LJJLIIIJILLIZJL();
                    long duration = nLESegmentAudioDynamicCast.getResource().getDuration() - nLESegmentAudioDynamicCast.getTimeClipStart();
                    if (!z && nLETrackSlot != null) {
                        if (duration < jLJJLIIIJILLIZJL) {
                            jLJJLIIIJILLIZJL = nLETrackSlot.LJIIJJI() + ((long) (duration / nLESegmentAudioDynamicCast.getSpeed()));
                        }
                        nLETrackSlot.LJJIII(jLJJLIIIJILLIZJL);
                    }
                }
            }
        }
    }

    public static void LJIIJ(NLEModel nleModel) {
        NLETrack next;
        ArrayList<NLETrackSlot> arrayListLJJLIIJ;
        NLENode nLENode;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        StringBuilder sb = new StringBuilder();
        ArrayList<NLETrackSlot> arrayListLJJLIIJ2 = nleModel.LJJJLL().LJJLIIJ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ2, "getSortedSlots(...)");
        Iterator<NLETrackSlot> it = arrayListLJJLIIJ2.iterator();
        int i = 0;
        while (it.hasNext()) {
            NLETrackSlot next2 = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            sb.append(String.valueOf(next2.LIZIZ() / 1000));
            if (i != nleModel.LJJJLL().LJJLIIJ().size() - 1) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            i = i2;
        }
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        if (arrayListLJJLIIIJL != null) {
            Iterator<NLETrack> it2 = arrayListLJJLIIIJL.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    NLETrack nLETrack = next;
                    Intrinsics.checkNotNull(nLETrack);
                    if (C721520SBv.LJIIL(nLETrack)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            NLETrack nLETrack2 = next;
            if (nLETrack2 != null && (arrayListLJJLIIJ = nLETrack2.LJJLIIJ()) != null && (nLENode = (NLENode) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIJ)) != null) {
                nLENode.setExtra("audio_stick_points", sb.toString());
            }
        }
    }

    public static void LIZJ(NLEModel nleModel) {
        NLETrack next;
        ArrayList<NLETrackSlot> arrayListLJJLIIJ;
        NLETrackSlot nLETrackSlot;
        NLETrack nLETrack;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
            nLETrack = next;
            Intrinsics.checkNotNull(nLETrack);
        } while (!C721520SBv.LJIIL(nLETrack));
        NLETrack nLETrack2 = next;
        if (nLETrack2 != null && nLETrack2.LJJLIIJ().size() > 1 && (arrayListLJJLIIJ = nLETrack2.LJJLIIJ()) != null && (nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIJ)) != null) {
            ArrayList<NLETrackSlot> arrayListLJJLIIJ2 = nLETrack2.LJJLIIJ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ2, "getSortedSlots(...)");
            if (((NLETimeSpaceNode) CollectionsKt___CollectionsKt.last((List) arrayListLJJLIIJ2)).LIZIZ() < nleModel.LJJJLL().LJJLIIIJILLIZJL()) {
                ArrayList<NLETrackSlot> arrayListLJJLIIJ3 = nLETrack2.LJJLIIJ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ3, "getSortedSlots(...)");
                NLETimeSpaceNode nLETimeSpaceNode = (NLETimeSpaceNode) CollectionsKt___CollectionsKt.last((List) arrayListLJJLIIJ3);
                ArrayList<NLETrackSlot> arrayListLJJLIIJ4 = nLETrack2.LJJLIIJ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ4, "getSortedSlots(...)");
                nLETimeSpaceNode.LJJIII(((NLETimeSpaceNode) CollectionsKt___CollectionsKt.last((List) arrayListLJJLIIJ4)).LJIIJJI() + nLETrackSlot.LJJLIIIJILLIZJL().getResource().getDuration());
                ArrayList<NLETrackSlot> arrayListLJJLIIJ5 = nLETrack2.LJJLIIJ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ5, "getSortedSlots(...)");
                if (((NLETimeSpaceNode) CollectionsKt___CollectionsKt.last((List) arrayListLJJLIIJ5)).LIZIZ() < nleModel.LJJJLL().LJJLIIIJILLIZJL()) {
                    while (true) {
                        ArrayList<NLETrackSlot> arrayListLJJLIIJ6 = nLETrack2.LJJLIIJ();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ6, "getSortedSlots(...)");
                        if (((NLETimeSpaceNode) CollectionsKt___CollectionsKt.last((List) arrayListLJJLIIJ6)).LIZIZ() >= nleModel.LJJJLL().LJJLIIIJILLIZJL()) {
                            break;
                        }
                        NLENode nLENodeDeepClone = nLETrackSlot.deepClone(true);
                        ArrayList<NLETrackSlot> arrayListLJJLIIJ7 = nLETrack2.LJJLIIJ();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ7, "getSortedSlots(...)");
                        nLETrackSlot.LJJIJLIJ(((NLETimeSpaceNode) CollectionsKt___CollectionsKt.last((List) arrayListLJJLIIJ7)).LIZIZ());
                        nLETrackSlot.LJJIII(nLETrackSlot.LJIIJJI() + nLETrackSlot.LJJLIIIJILLIZJL().getResource().getDuration());
                        nLETrack2.LJJJJ(NLETrackSlot.LJJJJL(nLENodeDeepClone));
                    }
                }
                ArrayList<NLETrackSlot> arrayListLJJLIIJ8 = nLETrack2.LJJLIIJ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ8, "getSortedSlots(...)");
                NLETimeSpaceNode nLETimeSpaceNode2 = (NLETimeSpaceNode) CollectionsKt___CollectionsKt.lastOrNull((List) arrayListLJJLIIJ8);
                if (nLETimeSpaceNode2 != null) {
                    nLETimeSpaceNode2.LJJIII(nleModel.LJJJLL().LJJLIIIJILLIZJL());
                }
            }
        }
    }

    public static void LJ(boolean z, NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        if (z) {
            ArrayList<NLETrackSlot> arrayListLJJLIIJ = nleModel.LJJJLL().LJJLIIJ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
            ArrayList arrayList = new ArrayList();
            Iterator<NLETrackSlot> it = arrayListLJJLIIJ.iterator();
            while (it.hasNext()) {
                NLETrackSlot next = it.next();
                if (next.LJJLIIIJILLIZJL().getResource().LJIIIIZZ() == NLEResType.IMAGE) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                NLETrackSlot nLETrackSlot = (NLETrackSlot) it2.next();
                nLETrackSlot.LJJLIIIJILLIZJL().getResource().LJIIJJI(nLETrackSlot.LIZIZ() - nLETrackSlot.LJIIJJI());
            }
            return;
        }
        HashMap<String, Object> map = C0SO6.LIZ;
        long jLongValue = ((Number) C0SO6.LIZ(SettingsKey.PICTURE_TRACK_TIME, 4000L)).longValue();
        ArrayList<NLETrackSlot> arrayListLJJLIIJ2 = nleModel.LJJJLL().LJJLIIJ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ2, "getSortedSlots(...)");
        ArrayList arrayList2 = new ArrayList();
        Iterator<NLETrackSlot> it3 = arrayListLJJLIIJ2.iterator();
        while (it3.hasNext()) {
            NLETrackSlot next2 = it3.next();
            if (next2.LJJLIIIJILLIZJL().getResource().LJIIIIZZ() == NLEResType.IMAGE) {
                arrayList2.add(next2);
            }
        }
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            ((NLETrackSlot) it4.next()).LJJLIIIJILLIZJL().getResource().LJIIJJI(1000 * jLongValue);
        }
    }

    public static void LIZ(float f, NLEModel nleModel, List targetResTypes) {
        NLEResType nLEResTypeLJIIIIZZ;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        Intrinsics.checkNotNullParameter(targetResTypes, "targetResTypes");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            NLETrack nLETrack = next;
            Intrinsics.checkNotNull(nLETrack);
            if (C722920SHf.LJIILJJIL(nLETrack) == NLETrackType.AUDIO) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIJ = ((NLETrack) it2.next()).LJJLIIJ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
            Iterator<NLETrackSlot> it3 = arrayListLJJLIIJ.iterator();
            while (it3.hasNext()) {
                NLETrackSlot next2 = it3.next();
                NLEResourceNode resource = next2.LJJLIIIJILLIZJL().getResource();
                if (resource != null) {
                    nLEResTypeLJIIIIZZ = resource.LJIIIIZZ();
                } else {
                    nLEResTypeLJIIIIZZ = null;
                }
                if (CollectionsKt___CollectionsKt.contains(targetResTypes, nLEResTypeLJIIIIZZ)) {
                    NLESegment nLESegmentLJJLIIIJILLIZJL = next2.LJJLIIIJILLIZJL();
                    Intrinsics.checkNotNullExpressionValue(nLESegmentLJJLIIIJILLIZJL, "getMainSegment(...)");
                    C721520SBv.LJIL(nLESegmentLJJLIIIJILLIZJL, f);
                }
            }
        }
    }
}
