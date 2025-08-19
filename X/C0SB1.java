package X;

import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0SB1, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SB1 {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static final ReentrantLock LIZJ = new ReentrantLock();
    public static String LIZLLL;

    public static void LJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        if (LIZIZ) {
            nleModel.setExtra("extra_key_realign_origin_slots", "true");
        }
    }

    public static void LJFF(NLEModel nleModel) {
        int i;
        List listEmptyList;
        NLESegmentVideo nLESegmentVideoDynamicCast;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ArrayList<NLETrackSlot> arrayListLJJLIIJ = nleModel.LJJJLL().LJJLIIJ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrackSlot> it = arrayListLJJLIIJ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            NLETrackSlot next = it.next();
            String extra = next.getExtra("extra_key_has_origin_audio");
            if (extra != null && Boolean.parseBoolean(extra)) {
                arrayList.add(next);
            }
        }
        NLETrack nLETrackLIZ = C721260SAv.LIZ(nleModel);
        if (nLETrackLIZ == null || (listEmptyList = nLETrackLIZ.LJJLIIJ()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (arrayList.size() == listEmptyList.size()) {
            int size = arrayList.size();
            for (i = 0; i < size; i++) {
                NLETrackSlot nLETrackSlot = (NLETrackSlot) listEmptyList.get(i);
                NLETrackSlot nLETrackSlot2 = (NLETrackSlot) arrayList.get(i);
                nLETrackSlot.LJJIJLIJ(nLETrackSlot2.LJIIJJI());
                nLETrackSlot.LJJIII(nLETrackSlot2.LIZIZ());
                nLETrackSlot.LJJII(nLETrackSlot2.getDuration());
                NLESegmentVideo nLESegmentVideoDynamicCast2 = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlot2.LJJLIIIJILLIZJL());
                if (nLESegmentVideoDynamicCast2 != null && (nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL())) != null) {
                    nLESegmentVideoDynamicCast.setAbsSpeed(nLESegmentVideoDynamicCast2.getAbsSpeed());
                    nLESegmentVideoDynamicCast.setVolume(nLESegmentVideoDynamicCast2.getVolume());
                }
            }
        }
    }

    public static NLETrackSlot LIZJ(NLEModel nleModel, NLETrackSlot slot) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        Intrinsics.checkNotNullParameter(slot, "slot");
        if (LIZIZ) {
            int iLIZ = LIZ(nleModel, slot);
            NLETrack nLETrackLIZ = C721260SAv.LIZ(nleModel);
            if (nLETrackLIZ != null) {
                return nLETrackLIZ.LJJLIIIJL(iLIZ);
            }
            return null;
        }
        return null;
    }

    public static int LIZ(NLEModel nleModel, NLETrackSlot videoSlot) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        Intrinsics.checkNotNullParameter(videoSlot, "videoSlot");
        ArrayList<NLETrackSlot> arrayListLJJLIIJ = nleModel.LJJJLL().LJJLIIJ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrackSlot> it = arrayListLJJLIIJ.iterator();
        while (it.hasNext()) {
            NLETrackSlot next = it.next();
            String extra = next.getExtra("extra_key_has_origin_audio");
            if (extra != null && Boolean.parseBoolean(extra)) {
                arrayList.add(next);
            }
        }
        return arrayList.indexOf(videoSlot);
    }

    public static List LIZIZ(NLEModel nleModel, List videoSlotList) {
        NLETrack nLETrackLIZ;
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ;
        NLEResourceNode resource;
        String strLJ;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        Intrinsics.checkNotNullParameter(videoSlotList, "videoSlotList");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : videoSlotList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            int iLIZ = LIZ(nleModel, (NLETrackSlot) obj);
            if (iLIZ != -1 && (nLETrackLIZ = C721260SAv.LIZ(nleModel)) != null && (arrayListLJJLIIIJLLLLLLLZ = nLETrackLIZ.LJJLIIIJLLLLLLLZ()) != null) {
                ArrayList arrayList2 = new ArrayList();
                Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ.iterator();
                while (it.hasNext()) {
                    NLETrackSlot next = it.next();
                    NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) next.LJJLIIIJILLIZJL());
                    if (nLESegmentAudioDynamicCast != null && (resource = nLESegmentAudioDynamicCast.getResource()) != null && (strLJ = resource.LJ()) != null) {
                        String str = LIZLLL;
                        if (str == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("oriAudioPathDir");
                            str = null;
                        }
                        if (StringsKt__StringsJVMKt.startsWith$default(strLJ, str, false, 2, null)) {
                            arrayList2.add(next);
                        }
                    }
                }
                if (!arrayList2.isEmpty() && arrayList2.size() > iLIZ) {
                    Object obj2 = arrayList2.get(iLIZ);
                    Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                    arrayList.add(obj2);
                }
            }
            i = i2;
        }
        return arrayList;
    }

    public static void LIZLLL(NLEModel nleModel, FragmentActivity activity) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        Intrinsics.checkNotNullParameter(activity, "activity");
        NLETrack nLETrackLIZ = C721260SAv.LIZ(nleModel);
        if (nLETrackLIZ == null) {
            return;
        }
        if (LIZ) {
            String extra = nleModel.getExtra("extra_key_realign_origin_slots");
            if (extra != null) {
                ReentrantLock reentrantLock = LIZJ;
                reentrantLock.lock();
                try {
                    if (Boolean.parseBoolean(extra)) {
                        LJFF(nleModel);
                        nleModel.setExtra("extra_key_realign_origin_slots", "false");
                        C722920SHf.LJ(C721290SAy.LIZ(activity));
                    }
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            }
            return;
        }
        String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(activity).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        LIZLLL = absolutePath;
        LIZIZ = true;
        NLETrack nLETrackLJII = C722920SHf.LJII(nleModel);
        if (nLETrackLJII == null || (listEmptyList = nLETrackLJII.LJJLIIJ()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (nLETrackLIZ.LJJLIIJ().size() == listEmptyList.size()) {
            int size = listEmptyList.size();
            for (int i = 0; i < size; i++) {
                ((NLENode) listEmptyList.get(i)).setExtra("extra_key_has_origin_audio", "true");
            }
        } else {
            LJFF(nleModel);
        }
        LIZ = true;
    }

    public static void LJI(NLEModel nleModel, NLETrackSlot slot, C0SHM param) {
        NLETrackSlot nLETrackSlotLJJLIIIJL;
        float absSpeed;
        boolean keepTone;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        Intrinsics.checkNotNullParameter(slot, "slot");
        Intrinsics.checkNotNullParameter(param, "param");
        if (LIZIZ) {
            int iLIZ = LIZ(nleModel, slot);
            if (iLIZ == -1) {
                nleModel.setExtra("extra_key_realign_origin_slots", "true");
                return;
            }
            NLETrack nLETrackLIZ = C721260SAv.LIZ(nleModel);
            if (nLETrackLIZ != null && (nLETrackSlotLJJLIIIJL = nLETrackLIZ.LJJLIIIJL(iLIZ)) != null) {
                NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlotLJJLIIIJL.LJJLIIIJILLIZJL());
                Float f = param.LIZ;
                if (f != null) {
                    absSpeed = f.floatValue();
                } else {
                    absSpeed = nLESegmentAudioDynamicCast.getAbsSpeed();
                }
                Boolean bool = param.LIZIZ;
                if (bool != null) {
                    keepTone = bool.booleanValue();
                } else {
                    keepTone = nLESegmentAudioDynamicCast.getKeepTone();
                }
                nLETrackSlotLJJLIIIJL.LJJIII(nLETrackSlotLJJLIIIJL.LJIIJJI() + ((long) ((nLESegmentAudioDynamicCast.getTimeClipEnd() - nLESegmentAudioDynamicCast.getTimeClipStart()) / absSpeed)));
                nLESegmentAudioDynamicCast.setAbsSpeed(absSpeed + 0.001f);
                nLESegmentAudioDynamicCast.setKeepTone(keepTone);
                nleModel.setExtra("extra_key_realign_origin_slots", "true");
            }
        }
    }
}
