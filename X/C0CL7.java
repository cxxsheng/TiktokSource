package X;

import com.bytedance.android.live.liveinteract.utils.RtcAudioScene;
import java.util.Set;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0CL7, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CL7 {
    public static final Integer[] LIZ = {5, 8, 12, 16};

    @JvmStatic
    public static final RtcAudioScene LIZ(int i) {
        Set<Integer> value;
        Integer numValueOf;
        boolean zContains;
        C0CCE value2;
        C0C5M c0c5mLJJIII;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value3;
        C312290C5w c312290C5wLJJIII;
        C310440BzT value4;
        InterfaceC1162204Zt<Set<Integer>> interfaceC1162204ZtBl1;
        InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ = C309360Bxj.LJFF().LJIJ();
        Integer numValueOf2 = null;
        if (interfaceC1702406epLJIJ != null && (value4 = interfaceC1702406epLJIJ.getValue()) != null && (interfaceC1162204ZtBl1 = value4.bl1()) != null) {
            value = interfaceC1162204ZtBl1.getValue();
        } else {
            value = null;
        }
        C0C62 c0c62LJFF = C309360Bxj.LJFF();
        if (c0c62LJFF != null && (interfaceC1702406epLJJ = c0c62LJFF.LJJ()) != null && (value3 = interfaceC1702406epLJJ.getValue()) != null && (c312290C5wLJJIII = value3.LJJIII()) != null) {
            numValueOf = Integer.valueOf(c312290C5wLJJIII.LIZIZ);
        } else {
            numValueOf = null;
        }
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value2 = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value2.LJJIII()) != null) {
            numValueOf2 = Integer.valueOf(c0c5mLJJIII.LIZJ);
        }
        if (value != null) {
            zContains = value.contains(21);
        } else {
            zContains = false;
        }
        if ((numValueOf2 != null && numValueOf2.intValue() == 62) || (numValueOf != null && numValueOf.intValue() == 63)) {
            return RtcAudioScene.REAL_TIME_CHORUS;
        }
        if (i == 9) {
            if (numValueOf != null && numValueOf.intValue() == 61) {
                return RtcAudioScene.REAL_TIME_CHORUS;
            }
            return RtcAudioScene.KTV;
        }
        if (zContains) {
            return RtcAudioScene.KTV;
        }
        if (ArraysKt___ArraysKt.contains(LIZ, Integer.valueOf(i))) {
            return RtcAudioScene.CHAT_ROOM;
        }
        return RtcAudioScene.NORMAL;
    }
}
