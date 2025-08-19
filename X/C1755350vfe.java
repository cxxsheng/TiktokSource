package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.clipparam.VEClipParam;
import com.ss.android.vesdk.filterparam.VEBaseFilterParam;
import com.ss.android.vesdk.filterparam.VERepeatFilterParam;
import com.ss.android.vesdk.filterparam.VESlowMotionFilterParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0vfe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1755350vfe {
    public final C1755500vft LIZ;

    public final int LJFF() {
        VEBaseFilterParam vEBaseFilterParam = this.LIZ.LJFF;
        if (vEBaseFilterParam == null) {
            return 0;
        }
        if (vEBaseFilterParam instanceof VERepeatFilterParam) {
            return 1;
        }
        if (!(vEBaseFilterParam instanceof VESlowMotionFilterParam)) {
            return 0;
        }
        return 2;
    }

    public C1755350vfe() {
        C1755500vft c1755500vft = new C1755500vft();
        this.LIZ = c1755500vft;
        c1755500vft.LIZ = new ArrayList();
        c1755500vft.LIZIZ = new ArrayList();
        c1755500vft.LIZJ = new ArrayList();
        c1755500vft.LIZLLL = new ArrayList();
        c1755500vft.LJFF = null;
        c1755500vft.LJ = -1;
    }

    public final void LJI() {
        ((ArrayList) this.LIZ.LIZ).clear();
        ((ArrayList) this.LIZ.LIZIZ).clear();
        ((ArrayList) this.LIZ.LIZJ).clear();
        ((ArrayList) this.LIZ.LIZLLL).clear();
        C1755500vft c1755500vft = this.LIZ;
        c1755500vft.LJFF = null;
        c1755500vft.getClass();
        this.LIZ.LJ = -1;
    }

    public static List LJ(VEBaseFilterParam vEBaseFilterParam, List list) {
        int i;
        int i2;
        ArrayList arrayList = new ArrayList();
        if (vEBaseFilterParam instanceof VERepeatFilterParam) {
            VERepeatFilterParam vERepeatFilterParam = (VERepeatFilterParam) vEBaseFilterParam;
            int i3 = vERepeatFilterParam.seqIn;
            int i4 = vERepeatFilterParam.repeatDuration + i3;
            float f = vERepeatFilterParam.repeatTime;
            ArrayList arrayList2 = new ArrayList();
            Iterator it = ((ArrayList) list).iterator();
            int i5 = 0;
            while (it.hasNext()) {
                C1755450vfo c1755450vfo = (C1755450vfo) it.next();
                int i6 = c1755450vfo.LJ;
                if (i6 < i4 && (i2 = c1755450vfo.LJFF) > i3) {
                    if (i6 >= i3 && i2 <= i4) {
                        arrayList2.add(new C1755450vfo(1, c1755450vfo.LIZIZ, c1755450vfo.LIZJ, i5, i6, i2, c1755450vfo.LJI, c1755450vfo.LJII, c1755450vfo.LJIIIIZZ, c1755450vfo.LJIIIZ));
                    } else if (i6 < i3 && i2 > i4) {
                        int i7 = c1755450vfo.LJI;
                        double d = c1755450vfo.LJIIIIZZ;
                        int i8 = ((int) ((i3 - i6) * d)) + i7;
                        int i9 = i7 + ((int) ((i4 - i6) * d));
                        arrayList2.add(new C1755450vfo(0, c1755450vfo.LIZIZ, c1755450vfo.LIZJ, i5, i6, i2, i7, i8, d, c1755450vfo.LJIIIZ));
                        arrayList2.add(new C1755450vfo(1, c1755450vfo.LIZIZ, c1755450vfo.LIZJ, i5, c1755450vfo.LJ, c1755450vfo.LJFF, i8, i9, c1755450vfo.LJIIIIZZ, c1755450vfo.LJIIIZ));
                        i5 = i5;
                        arrayList2.add(new C1755450vfo(0, c1755450vfo.LIZIZ, c1755450vfo.LIZJ, i5, c1755450vfo.LJ, c1755450vfo.LJFF, i9, c1755450vfo.LJII, c1755450vfo.LJIIIIZZ, c1755450vfo.LJIIIZ));
                    } else if (i6 == i3 && i2 > i4) {
                        int i10 = c1755450vfo.LJI;
                        double d2 = c1755450vfo.LJIIIIZZ;
                        int i11 = ((int) ((i4 - i6) * d2)) + i10;
                        arrayList2.add(new C1755450vfo(1, c1755450vfo.LIZIZ, c1755450vfo.LIZJ, i5, i6, i2, i10, i11, d2, c1755450vfo.LJIIIZ));
                        arrayList2.add(new C1755450vfo(0, c1755450vfo.LIZIZ, c1755450vfo.LIZJ, i5, c1755450vfo.LJ, c1755450vfo.LJFF, i11, c1755450vfo.LJII, c1755450vfo.LJIIIIZZ, c1755450vfo.LJIIIZ));
                    } else if (i6 < i3 && i2 == i4) {
                        int i12 = c1755450vfo.LJI;
                        double d3 = c1755450vfo.LJIIIIZZ;
                        int i13 = ((int) ((i3 - i6) * d3)) + i12;
                        arrayList2.add(new C1755450vfo(0, c1755450vfo.LIZIZ, c1755450vfo.LIZJ, i5, i6, i2, i12, i13, d3, c1755450vfo.LJIIIZ));
                        arrayList2.add(new C1755450vfo(1, c1755450vfo.LIZIZ, c1755450vfo.LIZJ, i5, c1755450vfo.LJ, c1755450vfo.LJFF, i13, c1755450vfo.LJII, c1755450vfo.LJIIIIZZ, c1755450vfo.LJIIIZ));
                    } else if (i6 < i3 && i2 > i3 && i2 < i4) {
                        int i14 = c1755450vfo.LJI;
                        double d4 = c1755450vfo.LJIIIIZZ;
                        int i15 = ((int) ((i3 - i6) * d4)) + i14;
                        arrayList2.add(new C1755450vfo(0, c1755450vfo.LIZIZ, c1755450vfo.LIZJ, i5, i6, i2, i14, i15, d4, c1755450vfo.LJIIIZ));
                        arrayList2.add(new C1755450vfo(1, c1755450vfo.LIZIZ, c1755450vfo.LIZJ, i5, c1755450vfo.LJ, c1755450vfo.LJFF, i15, c1755450vfo.LJII, c1755450vfo.LJIIIIZZ, c1755450vfo.LJIIIZ));
                    } else if (i6 < i4 && i2 > i4 && i6 > i3) {
                        int i16 = c1755450vfo.LJI;
                        double d5 = c1755450vfo.LJIIIIZZ;
                        int i17 = ((int) ((i4 - i6) * d5)) + i16;
                        arrayList2.add(new C1755450vfo(1, c1755450vfo.LIZIZ, c1755450vfo.LIZJ, i5, i6, i2, i16, i17, d5, c1755450vfo.LJIIIZ));
                        arrayList2.add(new C1755450vfo(0, c1755450vfo.LIZIZ, c1755450vfo.LIZJ, i5, c1755450vfo.LJ, c1755450vfo.LJFF, i17, c1755450vfo.LJII, c1755450vfo.LJIIIIZZ, c1755450vfo.LJIIIZ));
                    }
                } else {
                    arrayList2.add(new C1755450vfo(0, c1755450vfo.LIZIZ, c1755450vfo.LIZJ, i5, i6, c1755450vfo.LJFF, c1755450vfo.LJI, c1755450vfo.LJII, c1755450vfo.LJIIIIZZ, c1755450vfo.LJIIIZ));
                }
                i5++;
            }
            ArrayList arrayList3 = new ArrayList();
            boolean z = false;
            int i18 = 0;
            for (int i19 = 0; i19 < arrayList2.size(); i19++) {
                if (((C1755450vfo) arrayList2.get(i19)).LIZ == 1) {
                    arrayList3.add(arrayList2.get(i19));
                    if (!z) {
                        i18 = i19;
                        z = true;
                    }
                }
            }
            for (int i20 = 0; i20 < f - 1.0f; i20++) {
                arrayList2.addAll(i18, arrayList3);
            }
            arrayList.addAll(arrayList2);
        } else if (vEBaseFilterParam instanceof VESlowMotionFilterParam) {
            VESlowMotionFilterParam vESlowMotionFilterParam = (VESlowMotionFilterParam) vEBaseFilterParam;
            int i21 = vESlowMotionFilterParam.seqIn;
            int i22 = vESlowMotionFilterParam.slowMotionDuration + i21;
            float f2 = vESlowMotionFilterParam.slowMotionSpeed;
            ArrayList arrayList4 = new ArrayList();
            Iterator it2 = ((ArrayList) list).iterator();
            int i23 = 0;
            while (it2.hasNext()) {
                C1755450vfo c1755450vfo2 = (C1755450vfo) it2.next();
                int i24 = c1755450vfo2.LJ;
                if (i24 < i22 && (i = c1755450vfo2.LJFF) > i21) {
                    if (i24 >= i21 && i <= i22) {
                        arrayList4.add(new C1755450vfo(2, c1755450vfo2.LIZIZ, c1755450vfo2.LIZJ, i23, i24, i, c1755450vfo2.LJI, c1755450vfo2.LJII, f2 * c1755450vfo2.LJIIIIZZ, c1755450vfo2.LJIIIZ));
                    } else if (i24 < i21 && i > i22) {
                        int i25 = c1755450vfo2.LJI;
                        double d6 = c1755450vfo2.LJIIIIZZ;
                        int i26 = ((int) ((i21 - i24) * d6)) + i25;
                        int i27 = i25 + ((int) ((i22 - i24) * d6));
                        arrayList4.add(new C1755450vfo(0, c1755450vfo2.LIZIZ, c1755450vfo2.LIZJ, i23, i24, i, i25, i26, d6, c1755450vfo2.LJIIIZ));
                        arrayList4.add(new C1755450vfo(2, c1755450vfo2.LIZIZ, c1755450vfo2.LIZJ, i23, c1755450vfo2.LJ, c1755450vfo2.LJFF, i26, i27, c1755450vfo2.LJIIIIZZ * f2, c1755450vfo2.LJIIIZ));
                        i23 = i23;
                        arrayList4.add(new C1755450vfo(0, c1755450vfo2.LIZIZ, c1755450vfo2.LIZJ, i23, c1755450vfo2.LJ, c1755450vfo2.LJFF, i27, c1755450vfo2.LJII, c1755450vfo2.LJIIIIZZ, c1755450vfo2.LJIIIZ));
                    } else if (i24 == i21 && i > i22) {
                        int i28 = c1755450vfo2.LJI;
                        double d7 = c1755450vfo2.LJIIIIZZ;
                        int i29 = ((int) ((i22 - i24) * d7)) + i28;
                        arrayList4.add(new C1755450vfo(2, c1755450vfo2.LIZIZ, c1755450vfo2.LIZJ, i23, i24, i, i28, i29, f2 * d7, c1755450vfo2.LJIIIZ));
                        arrayList4.add(new C1755450vfo(0, c1755450vfo2.LIZIZ, c1755450vfo2.LIZJ, i23, c1755450vfo2.LJ, c1755450vfo2.LJFF, i29, c1755450vfo2.LJII, c1755450vfo2.LJIIIIZZ, c1755450vfo2.LJIIIZ));
                    } else if (i24 < i21 && i == i22) {
                        int i30 = c1755450vfo2.LJI;
                        double d8 = c1755450vfo2.LJIIIIZZ;
                        int i31 = ((int) ((i21 - i24) * d8)) + i30;
                        arrayList4.add(new C1755450vfo(0, c1755450vfo2.LIZIZ, c1755450vfo2.LIZJ, i23, i24, i, i30, i31, d8, c1755450vfo2.LJIIIZ));
                        arrayList4.add(new C1755450vfo(2, c1755450vfo2.LIZIZ, c1755450vfo2.LIZJ, i23, c1755450vfo2.LJ, c1755450vfo2.LJFF, i31, c1755450vfo2.LJII, f2 * c1755450vfo2.LJIIIIZZ, c1755450vfo2.LJIIIZ));
                    } else if (i24 < i21 && i > i21 && i < i22) {
                        int i32 = c1755450vfo2.LJI;
                        double d9 = c1755450vfo2.LJIIIIZZ;
                        int i33 = ((int) ((i21 - i24) * d9)) + i32;
                        arrayList4.add(new C1755450vfo(0, c1755450vfo2.LIZIZ, c1755450vfo2.LIZJ, i23, i24, i, i32, i33, d9, c1755450vfo2.LJIIIZ));
                        arrayList4.add(new C1755450vfo(2, c1755450vfo2.LIZIZ, c1755450vfo2.LIZJ, i23, c1755450vfo2.LJ, c1755450vfo2.LJFF, i33, c1755450vfo2.LJII, f2 * c1755450vfo2.LJIIIIZZ, c1755450vfo2.LJIIIZ));
                    } else if (i24 < i22 && i > i22 && i24 > i21) {
                        int i34 = c1755450vfo2.LJI;
                        double d10 = c1755450vfo2.LJIIIIZZ;
                        int i35 = ((int) ((i22 - i24) * d10)) + i34;
                        arrayList4.add(new C1755450vfo(2, c1755450vfo2.LIZIZ, c1755450vfo2.LIZJ, i23, i24, i, i34, i35, f2 * d10, c1755450vfo2.LJIIIZ));
                        arrayList4.add(new C1755450vfo(0, c1755450vfo2.LIZIZ, c1755450vfo2.LIZJ, i23, c1755450vfo2.LJ, c1755450vfo2.LJFF, i35, c1755450vfo2.LJII, c1755450vfo2.LJIIIIZZ, c1755450vfo2.LJIIIZ));
                    }
                } else {
                    arrayList4.add(new C1755450vfo(0, c1755450vfo2.LIZIZ, c1755450vfo2.LIZJ, i23, i24, c1755450vfo2.LJFF, c1755450vfo2.LJI, c1755450vfo2.LJII, c1755450vfo2.LJIIIIZZ, c1755450vfo2.LJIIIZ));
                }
                i23++;
            }
            arrayList.addAll(arrayList4);
            return arrayList;
        }
        return arrayList;
    }

    public static void LIZIZ(List list, List list2, List list3, List list4) {
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) list2;
            if (arrayList2.size() > 0) {
                boolean[] zArr = new boolean[arrayList.size()];
                for (int i = 0; i < arrayList2.size(); i++) {
                    C1755450vfo c1755450vfo = (C1755450vfo) arrayList2.get(i);
                    int i2 = c1755450vfo.LIZLLL;
                    if (!zArr[i2]) {
                        zArr[i2] = true;
                    } else {
                        VEClipParam vEClipParam = new VEClipParam();
                        vEClipParam.clipType = c1755450vfo.LIZIZ;
                        vEClipParam.path = c1755450vfo.LIZJ;
                        vEClipParam.trimIn = c1755450vfo.LJI;
                        vEClipParam.trimOut = c1755450vfo.LJII;
                        vEClipParam.speed = c1755450vfo.LJIIIIZZ;
                        vEClipParam.clipRotate = c1755450vfo.LJIIIZ;
                        vEClipParam.clipIndex = i;
                        ((ArrayList) list3).add(vEClipParam);
                    }
                    VEClipParam vEClipParam2 = new VEClipParam();
                    vEClipParam2.clipType = c1755450vfo.LIZIZ;
                    vEClipParam2.path = c1755450vfo.LIZJ;
                    vEClipParam2.trimIn = c1755450vfo.LJI;
                    vEClipParam2.trimOut = c1755450vfo.LJII;
                    vEClipParam2.speed = c1755450vfo.LJIIIIZZ;
                    vEClipParam2.clipRotate = c1755450vfo.LJIIIZ;
                    vEClipParam2.clipIndex = i;
                    ((ArrayList) list4).add(vEClipParam2);
                }
            }
        }
    }

    public static void LIZJ(List list, List list2, List list3, List list4) {
        ArrayList arrayList = (ArrayList) list;
        boolean[] zArr = new boolean[arrayList.size()];
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = (ArrayList) list2;
            if (i >= arrayList2.size()) {
                break;
            }
            C1755450vfo c1755450vfo = (C1755450vfo) arrayList2.get(i);
            int i3 = c1755450vfo.LIZLLL;
            if (!zArr[i3]) {
                zArr[i3] = true;
            } else {
                VEClipParam vEClipParam = new VEClipParam();
                vEClipParam.path = c1755450vfo.LIZJ;
                vEClipParam.trimIn = c1755450vfo.LJI;
                vEClipParam.trimOut = c1755450vfo.LJII;
                vEClipParam.speed = c1755450vfo.LJIIIIZZ;
                vEClipParam.clipRotate = c1755450vfo.LJIIIZ;
                vEClipParam.clipIndex = i - i2;
                i2++;
                ((ArrayList) list3).add(vEClipParam);
            }
            i++;
        }
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            VEClipParam vEClipParam2 = new VEClipParam();
            vEClipParam2.path = ((C1755450vfo) arrayList.get(i4)).LIZJ;
            vEClipParam2.trimIn = ((C1755450vfo) arrayList.get(i4)).LJI;
            vEClipParam2.trimOut = ((C1755450vfo) arrayList.get(i4)).LJII;
            vEClipParam2.speed = ((C1755450vfo) arrayList.get(i4)).LJIIIIZZ;
            vEClipParam2.clipRotate = ((C1755450vfo) arrayList.get(i4)).LJIIIZ;
            vEClipParam2.clipIndex = i4;
            ((ArrayList) list4).add(vEClipParam2);
        }
    }

    public final void LIZLLL(List<VEClipParam> list, List<VEClipParam> list2, List<VEClipParam> list3, List<VEClipParam> list4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteTimeEffect  mTrack.videoClips=");
        sb.append(((ArrayList) this.LIZ.LIZ).size());
        sb.append("mTrack.videoTimeEffectClips=");
        sb.append(((ArrayList) this.LIZ.LIZJ).size());
        sb.append("mTrack.audioClips=");
        sb.append(((ArrayList) this.LIZ.LIZIZ).size());
        sb.append("mTrack.audioTimeEffectClips=");
        sb.append(((ArrayList) this.LIZ.LIZLLL).size());
        C1765120vvP.LIZJ("VETimeEffectManager", StringBuilderCache.release(sb));
        if (((ArrayList) this.LIZ.LIZ).size() > 0) {
            C1755500vft c1755500vft = this.LIZ;
            LIZJ(c1755500vft.LIZ, c1755500vft.LIZJ, list, list2);
        }
        if (((ArrayList) this.LIZ.LIZIZ).size() > 0) {
            C1755500vft c1755500vft2 = this.LIZ;
            LIZJ(c1755500vft2.LIZIZ, c1755500vft2.LIZLLL, list3, list4);
        }
        LJI();
    }

    public final void LIZ(int i, List list, List list2, VEBaseFilterParam vEBaseFilterParam, List list3, List list4, List list5, List list6) {
        LJI();
        if (list != null && list.size() != 0) {
            this.LIZ.getClass();
            this.LIZ.LJ = i;
            for (int i2 = 0; i2 < list.size(); i2++) {
                VEClipParam vEClipParam = (VEClipParam) list.get(i2);
                ((ArrayList) this.LIZ.LIZ).add(new C1755450vfo(0, vEClipParam.clipType, vEClipParam.path, i2, vEClipParam.seqIn, vEClipParam.seqOut, vEClipParam.trimIn, vEClipParam.trimOut, vEClipParam.speed, vEClipParam.clipRotate));
            }
            int i3 = 0;
            while (true) {
                ArrayList arrayList = (ArrayList) list2;
                if (i3 >= arrayList.size()) {
                    break;
                }
                VEClipParam vEClipParam2 = (VEClipParam) arrayList.get(i3);
                ((ArrayList) this.LIZ.LIZIZ).add(new C1755450vfo(0, vEClipParam2.clipType, vEClipParam2.path, i3, vEClipParam2.seqIn, vEClipParam2.seqOut, vEClipParam2.trimIn, vEClipParam2.trimOut, vEClipParam2.speed, vEClipParam2.clipRotate));
                i3++;
            }
            C1755500vft c1755500vft = this.LIZ;
            c1755500vft.LJFF = vEBaseFilterParam;
            ((ArrayList) c1755500vft.LIZJ).clear();
            C1755500vft c1755500vft2 = this.LIZ;
            ((ArrayList) c1755500vft2.LIZJ).addAll(LJ(vEBaseFilterParam, c1755500vft2.LIZ));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addTimeEffect  mTrack.videoClips=");
            sb.append(((ArrayList) this.LIZ.LIZ).size());
            sb.append(" mTrack.timeEffectClips=");
            sb.append(((ArrayList) this.LIZ.LIZJ).size());
            C1765120vvP.LIZJ("VETimeEffectManager", StringBuilderCache.release(sb));
            C1755500vft c1755500vft3 = this.LIZ;
            LIZIZ(c1755500vft3.LIZ, c1755500vft3.LIZJ, list3, list4);
            ((ArrayList) this.LIZ.LIZLLL).clear();
            if (((ArrayList) this.LIZ.LIZIZ).size() > 0) {
                C1755500vft c1755500vft4 = this.LIZ;
                ((ArrayList) c1755500vft4.LIZLLL).addAll(LJ(vEBaseFilterParam, c1755500vft4.LIZIZ));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("addTimeEffect  mTrack.audioClips=");
                sb2.append(((ArrayList) this.LIZ.LIZIZ).size());
                sb2.append(" mTrack.audioTimeEffectClips=");
                sb2.append(((ArrayList) this.LIZ.LIZLLL).size());
                C1765120vvP.LIZJ("VETimeEffectManager", StringBuilderCache.release(sb2));
                C1755500vft c1755500vft5 = this.LIZ;
                LIZIZ(c1755500vft5.LIZIZ, c1755500vft5.LIZLLL, list5, list6);
                return;
            }
            return;
        }
        C1765120vvP.LIZJ("VETimeEffectManager", "addTimeEffect init param error");
    }
}
