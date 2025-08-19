package com.bytedance.android.live.revlink.link.dynamiclayout.defaultconfig;

import X.C170L;
import X.C17F6;
import X.C20983716xE;
import com.bytedance.android.livesdk.link.model.IAnchorUpdateLayoutContent;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class DefaultConfig$enlargeConfig$2 extends FunctionReferenceImpl implements Function0<C17F6> {
    public DefaultConfig$enlargeConfig$2(Object obj) {
        super(0, obj, DefaultConfig.class, "initEnlargeConfig", "initEnlargeConfig()Lcom/bytedance/android/live/revlink/link/dynamiclayout/model/RevLayoutConfig;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final C17F6 invoke() {
        float f;
        float f2;
        float f3;
        float f4;
        DefaultConfig defaultConfig = (DefaultConfig) this.receiver;
        defaultConfig.getClass();
        C17F6 c17f6 = new C17F6();
        c17f6.LJI(defaultConfig.LIZ().LIZIZ());
        Map<Integer, ? extends List<C170L>> mutableMap = MapsKt__MapsKt.toMutableMap(defaultConfig.LIZ().LJ());
        C170L c170l = new C170L();
        c170l.LJIILIIL(0.0f);
        double d = C20983716xE.LIZ;
        float f5 = (float) d;
        c170l.LJIILJJIL(f5);
        c170l.LJIIL(0.6613333f);
        c170l.LJIIIIZZ(0.693f);
        c170l.LJIIIZ(0);
        IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom;
        c170l.LJIJJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange.ordinal()), 3)));
        c170l.LJIJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange.ordinal()), 3)));
        C170L c170l2 = new C170L();
        c170l2.LJIILIIL(0.66411114f);
        c170l2.LJIILJJIL(f5);
        c170l2.LJIIL(0.3358889f);
        c170l2.LJIIIIZZ(0.22995834f);
        char c = 1;
        c170l2.LJIIIZ(1);
        c170l2.LJIJJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange.ordinal()), 4)));
        c170l2.LJIJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange.ordinal()), 4)));
        C170L c170l3 = new C170L();
        c170l3.LJIILIIL(0.66411114f);
        c170l3.LJIILJJIL((float) (d + 0.2299583333333333d + 0.0015625d));
        c170l3.LJIIL(0.3358889f);
        c170l3.LJIIIIZZ(0.22995834f);
        int i = 2;
        c170l3.LJIIIZ(2);
        c170l3.LJIJJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange.ordinal()), 3)));
        c170l3.LJIJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange.ordinal()), 3)));
        C170L c170l4 = new C170L();
        c170l4.LJIILIIL(0.66411114f);
        c170l4.LJIILJJIL((float) (d + 0.4630416666666666d));
        c170l4.LJIIL(0.3358889f);
        c170l4.LJIIIIZZ(0.22995834f);
        c170l4.LJIIIZ(3);
        c170l4.LJIJJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange.ordinal()), 3)));
        c170l4.LJIJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange.ordinal()), 3)));
        mutableMap.put(4, CollectionsKt__CollectionsKt.listOf((Object[]) new C170L[]{c170l, c170l2, c170l3, c170l4}));
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            f = 0.789f;
            f2 = 0.768f;
            if (i2 >= 5) {
                break;
            }
            if (i2 == 0) {
                C170L c170l5 = new C170L();
                c170l5.LJIILIIL(0.0f);
                c170l5.LJIILJJIL((float) C20983716xE.LIZ);
                c170l5.LJIIL(0.768f);
                c170l5.LJIIIIZZ(0.789f);
                c170l5.LJIIIZ(i2);
                Pair[] pairArr = new Pair[i];
                IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange2 = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom;
                pairArr[0] = TuplesKt.to(Integer.valueOf(anchorLayoutRange2.ordinal()), 13);
                IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange3 = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeAllRoom;
                pairArr[1] = TuplesKt.to(Integer.valueOf(anchorLayoutRange3.ordinal()), 12);
                c170l5.LJIJJ(MapsKt__MapsKt.mapOf(pairArr));
                Pair[] pairArr2 = new Pair[i];
                pairArr2[0] = TuplesKt.to(Integer.valueOf(anchorLayoutRange2.ordinal()), 12);
                pairArr2[1] = TuplesKt.to(Integer.valueOf(anchorLayoutRange3.ordinal()), 12);
                c170l5.LJIJ(MapsKt__MapsKt.mapOf(pairArr2));
                arrayList.add(c170l5);
            } else {
                C170L c170l6 = new C170L();
                c170l6.LJIILIIL(0.77077776f);
                c170l6.LJIILJJIL((float) (C20983716xE.LIZ + ((i2 - 1) * 0.197640625d)));
                c170l6.LJIIL(0.22922222f);
                c170l6.LJIIIIZZ(0.19607812f);
                c170l6.LJIIIZ(i2);
                IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange4 = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom;
                c170l6.LJIJJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange4.ordinal()), 13)));
                c170l6.LJIJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange4.ordinal()), 13)));
                arrayList.add(c170l6);
            }
            i2++;
            i = 2;
        }
        mutableMap.put(5, arrayList);
        ArrayList arrayList2 = new ArrayList();
        int i3 = 0;
        do {
            if (i3 == 0) {
                C170L c170l7 = new C170L();
                c170l7.LJIILIIL(0.0f);
                c170l7.LJIILJJIL((float) C20983716xE.LIZ);
                c170l7.LJIIL(f2);
                c170l7.LJIIIIZZ(f);
                c170l7.LJIIIZ(i3);
                IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange5 = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom;
                IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange6 = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeAllRoom;
                c170l7.LJIJJ(MapsKt__MapsKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange5.ordinal()), 14), TuplesKt.to(Integer.valueOf(anchorLayoutRange6.ordinal()), 12)));
                c170l7.LJIJ(MapsKt__MapsKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange5.ordinal()), 12), TuplesKt.to(Integer.valueOf(anchorLayoutRange6.ordinal()), 12)));
                arrayList2.add(c170l7);
            } else {
                C170L c170l8 = new C170L();
                c170l8.LJIILIIL(0.77077776f);
                c170l8.LJIILJJIL((float) (C20983716xE.LIZ + ((i3 - 1) * 0.1581125d)));
                c170l8.LJIIL(0.22922222f);
                c170l8.LJIIIIZZ(0.15655f);
                c170l8.LJIIIZ(i3);
                IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange7 = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom;
                c170l8.LJIJJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange7.ordinal()), 14)));
                c170l8.LJIJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange7.ordinal()), 14)));
                arrayList2.add(c170l8);
            }
            i3++;
            f = 0.789f;
            f2 = 0.768f;
        } while (i3 < 6);
        mutableMap.put(6, arrayList2);
        ArrayList arrayList3 = new ArrayList();
        int i4 = 0;
        while (true) {
            f3 = 0.68072104f;
            f4 = 0.49861112f;
            if (i4 >= 7) {
                break;
            }
            if (i4 == 0) {
                C170L c170l9 = new C170L();
                c170l9.LJIILIIL(0.0f);
                c170l9.LJIILJJIL((float) C20983716xE.LIZ);
                c170l9.LJIIL(0.49861112f);
                c170l9.LJIIIIZZ(0.68072104f);
                c170l9.LJIIIZ(i4);
                Pair[] pairArr3 = new Pair[2];
                IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange8 = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom;
                pairArr3[0] = TuplesKt.to(Integer.valueOf(anchorLayoutRange8.ordinal()), 16);
                IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange9 = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeAllRoom;
                pairArr3[c] = TuplesKt.to(Integer.valueOf(anchorLayoutRange9.ordinal()), 15);
                c170l9.LJIJJ(MapsKt__MapsKt.mapOf(pairArr3));
                Pair[] pairArr4 = new Pair[2];
                pairArr4[0] = TuplesKt.to(Integer.valueOf(anchorLayoutRange8.ordinal()), 15);
                pairArr4[c] = TuplesKt.to(Integer.valueOf(anchorLayoutRange9.ordinal()), 15);
                c170l9.LJIJ(MapsKt__MapsKt.mapOf(pairArr4));
                arrayList3.add(c170l9);
            } else {
                C170L c170l10 = new C170L();
                int i5 = i4 - 1;
                c170l10.LJIILIIL((float) (((i5 % 2) * 0.25069444444444444d) + 0.5013888888888889d));
                c170l10.LJIILJJIL((float) (C20983716xE.LIZ + ((i5 / 2) * 0.22742784288194445d)));
                c170l10.LJIIL(0.24791667f);
                c170l10.LJIIIIZZ(0.22586535f);
                c170l10.LJIIIZ(i4);
                IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange10 = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom;
                c170l10.LJIJJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange10.ordinal()), 16)));
                c170l10.LJIJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange10.ordinal()), 16)));
                arrayList3.add(c170l10);
            }
            i4++;
            c = 1;
        }
        mutableMap.put(7, arrayList3);
        ArrayList arrayList4 = new ArrayList();
        int i6 = 0;
        while (i6 < 8) {
            if (i6 == 0) {
                C170L c170l11 = new C170L();
                c170l11.LJIILIIL(0.0f);
                c170l11.LJIILJJIL((float) C20983716xE.LIZ);
                c170l11.LJIIL(0.49861112f);
                c170l11.LJIIIIZZ(f3);
                c170l11.LJIIIZ(i6);
                IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange11 = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom;
                IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange12 = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeAllRoom;
                c170l11.LJIJJ(MapsKt__MapsKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange11.ordinal()), 17), TuplesKt.to(Integer.valueOf(anchorLayoutRange12.ordinal()), 15)));
                c170l11.LJIJ(MapsKt__MapsKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange11.ordinal()), 15), TuplesKt.to(Integer.valueOf(anchorLayoutRange12.ordinal()), 15)));
                arrayList4.add(c170l11);
            } else {
                C170L c170l12 = new C170L();
                int i7 = i6 - 1;
                c170l12.LJIILIIL((float) (((i7 % 2) * 0.25069444444444444d) + 0.5013888888888889d));
                c170l12.LJIILJJIL((float) (C20983716xE.LIZ + ((i7 / 2) * 0.17057088216145835d)));
                c170l12.LJIIL(0.24791667f);
                c170l12.LJIIIIZZ(0.16900839f);
                c170l12.LJIIIZ(i6);
                IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange13 = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom;
                c170l12.LJIJJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange13.ordinal()), 17)));
                c170l12.LJIJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange13.ordinal()), 17)));
                arrayList4.add(c170l12);
            }
            i6++;
            f3 = 0.68072104f;
        }
        mutableMap.put(8, arrayList4);
        ArrayList arrayList5 = new ArrayList();
        int i8 = 0;
        while (true) {
            C170L c170l13 = new C170L();
            c170l13.LJIILIIL(0.0f);
            c170l13.LJIILJJIL((float) C20983716xE.LIZ);
            c170l13.LJIIL(f4);
            c170l13.LJIIIIZZ(0.68072104f);
            c170l13.LJIIIZ(i8);
            IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange14 = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom;
            IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange15 = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeAllRoom;
            c170l13.LJIJJ(MapsKt__MapsKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange14.ordinal()), 17), TuplesKt.to(Integer.valueOf(anchorLayoutRange15.ordinal()), 15)));
            c170l13.LJIJ(MapsKt__MapsKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange14.ordinal()), 15), TuplesKt.to(Integer.valueOf(anchorLayoutRange15.ordinal()), 15)));
            arrayList5.add(c170l13);
            while (true) {
                i8++;
                f4 = 0.49861112f;
                if (i8 < 9) {
                    if (i8 != 0) {
                        C170L c170l14 = new C170L();
                        int i9 = i8 - 1;
                        c170l14.LJIILIIL((float) (((i9 % 2) * 0.25069444444444444d) + 0.5013888888888889d));
                        c170l14.LJIILJJIL((float) (C20983716xE.LIZ + ((i9 / 2) * 0.17057088216145835d)));
                        c170l14.LJIIL(0.24791667f);
                        c170l14.LJIIIIZZ(0.16900839f);
                        c170l14.LJIIIZ(i8);
                        IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange16 = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom;
                        c170l14.LJIJJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange16.ordinal()), 17)));
                        c170l14.LJIJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange16.ordinal()), 17)));
                        arrayList5.add(c170l14);
                    }
                } else {
                    mutableMap.put(9, arrayList5);
                    c17f6.LJIIIIZZ(mutableMap);
                    return c17f6;
                }
            }
        }
    }
}
