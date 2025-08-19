package com.bytedance.android.live.revlink.link.dynamiclayout.defaultconfig;

import X.C170L;
import X.C17F6;
import X.C20983716xE;
import X.C21039617Ex;
import X.C21039717Ey;
import com.bytedance.android.live.link.player.DeviceType;
import com.bytedance.android.live.revlink.link.dynamiclayout.model.AnchorHeightFixMode;
import com.bytedance.android.live.revlink.link.dynamiclayout.model.AudienceHeightFixMode;
import com.bytedance.android.livesdk.link.model.IAnchorUpdateLayoutContent;
import com.bytedance.live.layout.AdjustBase;
import com.bytedance.live.layout.LayoutAlign;
import com.bytedance.live.layout.LayoutScale;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class DefaultConfig$fullConfig$2 extends FunctionReferenceImpl implements Function0<C17F6> {
    public DefaultConfig$fullConfig$2(Object obj) {
        super(0, obj, DefaultConfig.class, "initFullConfig", "initFullConfig()Lcom/bytedance/android/live/revlink/link/dynamiclayout/model/RevLayoutConfig;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final C17F6 invoke() {
        float f;
        float f2;
        int i;
        char c;
        float f3;
        double d;
        float f4;
        this.receiver.getClass();
        C17F6 c17f6 = new C17F6();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Integer numValueOf = Integer.valueOf(DeviceType.NORMAL_MOBILE.ordinal());
        C21039617Ex c21039617Ex = new C21039617Ex();
        AdjustBase adjustBase = AdjustBase.CANVAS;
        c21039617Ex.LJIIL(adjustBase.ordinal());
        c21039617Ex.LJIJI(LayoutScale.FIT_HEIGHT.ordinal());
        LayoutAlign layoutAlign = LayoutAlign.RIGHT_CENTER;
        c21039617Ex.LJIILIIL(layoutAlign.ordinal());
        C21039717Ey c21039717Ey = new C21039717Ey();
        float f5 = 0.0f;
        c21039717Ey.LJIIIZ(0.0f);
        c21039717Ey.LJIIL(0.0f);
        c21039717Ey.LJIIJ(1.0f);
        c21039717Ey.LJIIIIZZ(1.0f);
        c21039617Ex.LJIJJLI(c21039717Ey);
        AnchorHeightFixMode anchorHeightFixMode = AnchorHeightFixMode.PreviewHeight;
        c21039617Ex.LJIILL(anchorHeightFixMode.ordinal());
        AudienceHeightFixMode audienceHeightFixMode = AudienceHeightFixMode.OriginContainerHeight;
        c21039617Ex.LJIIZILJ(audienceHeightFixMode.ordinal());
        linkedHashMap.put(numValueOf, c21039617Ex);
        Integer numValueOf2 = Integer.valueOf(DeviceType.PAD_V.ordinal());
        C21039617Ex c21039617Ex2 = new C21039617Ex();
        c21039617Ex2.LJIIL(adjustBase.ordinal());
        LayoutScale layoutScale = LayoutScale.ASPECT_FIT;
        c21039617Ex2.LJIJI(layoutScale.ordinal());
        c21039617Ex2.LJIILIIL(layoutAlign.ordinal());
        C21039717Ey c21039717Ey2 = new C21039717Ey();
        c21039717Ey2.LJIIIZ(0.0f);
        c21039717Ey2.LJIIL(0.0f);
        c21039717Ey2.LJIIJ(1.0f);
        c21039717Ey2.LJIIIIZZ(1.0f);
        c21039617Ex2.LJIJJLI(c21039717Ey2);
        c21039617Ex2.LJIILL(anchorHeightFixMode.ordinal());
        c21039617Ex2.LJIIZILJ(audienceHeightFixMode.ordinal());
        linkedHashMap.put(numValueOf2, c21039617Ex2);
        Integer numValueOf3 = Integer.valueOf(DeviceType.PAD_H.ordinal());
        C21039617Ex c21039617Ex3 = new C21039617Ex();
        c21039617Ex3.LJIIL(adjustBase.ordinal());
        c21039617Ex3.LJIJI(layoutScale.ordinal());
        c21039617Ex3.LJIILIIL(LayoutAlign.CENTER.ordinal());
        C21039717Ey c21039717Ey3 = new C21039717Ey();
        c21039717Ey3.LJIIIZ(0.0f);
        c21039717Ey3.LJIIL(0.0f);
        c21039717Ey3.LJIIJ(1.0f);
        c21039717Ey3.LJIIIIZZ(1.0f);
        c21039617Ex3.LJIJJLI(c21039717Ey3);
        c21039617Ex3.LJIILL(anchorHeightFixMode.ordinal());
        c21039617Ex3.LJIIZILJ(audienceHeightFixMode.ordinal());
        linkedHashMap.put(numValueOf3, c21039617Ex3);
        c17f6.LJI(linkedHashMap);
        ArrayList arrayList = new ArrayList();
        char c2 = 0;
        int i2 = 0;
        while (true) {
            f = 0.768f;
            f2 = 0.789f;
            i = 2;
            c = 1;
            if (i2 >= 5) {
                break;
            }
            if (i2 == 0) {
                C170L c170l = new C170L();
                c170l.LJIILIIL(0.0f);
                c170l.LJIILJJIL((float) C20983716xE.LIZ);
                c170l.LJIIL(0.768f);
                c170l.LJIIIIZZ(0.789f);
                c170l.LJIIIZ(i2);
                IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom;
                IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange2 = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeAllRoom;
                c170l.LJIJJ(MapsKt__MapsKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange.ordinal()), 13), TuplesKt.to(Integer.valueOf(anchorLayoutRange2.ordinal()), 12)));
                c170l.LJIJ(MapsKt__MapsKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange.ordinal()), 12), TuplesKt.to(Integer.valueOf(anchorLayoutRange2.ordinal()), 12)));
                arrayList.add(c170l);
            } else {
                C170L c170l2 = new C170L();
                c170l2.LJIILIIL(0.77077776f);
                c170l2.LJIILJJIL((float) (C20983716xE.LIZ + ((i2 - 1) * 0.197640625d)));
                c170l2.LJIIL(0.22922222f);
                c170l2.LJIIIIZZ(0.19607812f);
                c170l2.LJIIIZ(i2);
                IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange3 = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom;
                c170l2.LJIJJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange3.ordinal()), 13)));
                c170l2.LJIJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange3.ordinal()), 13)));
                arrayList.add(c170l2);
            }
            i2++;
        }
        ArrayList arrayList2 = new ArrayList();
        int i3 = 0;
        do {
            if (i3 == 0) {
                C170L c170l3 = new C170L();
                c170l3.LJIILIIL(0.0f);
                c170l3.LJIILJJIL((float) C20983716xE.LIZ);
                c170l3.LJIIL(f);
                c170l3.LJIIIIZZ(f2);
                c170l3.LJIIIZ(i3);
                IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange4 = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom;
                IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange5 = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeAllRoom;
                c170l3.LJIJJ(MapsKt__MapsKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange4.ordinal()), 14), TuplesKt.to(Integer.valueOf(anchorLayoutRange5.ordinal()), 12)));
                c170l3.LJIJ(MapsKt__MapsKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange4.ordinal()), 12), TuplesKt.to(Integer.valueOf(anchorLayoutRange5.ordinal()), 12)));
                arrayList2.add(c170l3);
            } else {
                C170L c170l4 = new C170L();
                c170l4.LJIILIIL(0.77077776f);
                c170l4.LJIILJJIL((float) (C20983716xE.LIZ + ((i3 - 1) * 0.1581125d)));
                c170l4.LJIIL(0.22922222f);
                c170l4.LJIIIIZZ(0.15655f);
                c170l4.LJIIIZ(i3);
                IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange6 = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom;
                c170l4.LJIJJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange6.ordinal()), 14)));
                c170l4.LJIJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange6.ordinal()), 14)));
                arrayList2.add(c170l4);
            }
            i3++;
            f = 0.768f;
            f2 = 0.789f;
        } while (i3 < 6);
        ArrayList arrayList3 = new ArrayList();
        int i4 = 0;
        while (true) {
            f3 = 0.49861112f;
            d = 0.5013888888888889d;
            f4 = 0.68072104f;
            if (i4 >= 7) {
                break;
            }
            if (i4 == 0) {
                C170L c170l5 = new C170L();
                c170l5.LJIILIIL(0.0f);
                c170l5.LJIILJJIL((float) C20983716xE.LIZ);
                c170l5.LJIIL(0.49861112f);
                c170l5.LJIIIIZZ(0.68072104f);
                c170l5.LJIIIZ(i4);
                Pair[] pairArr = new Pair[2];
                IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange7 = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom;
                pairArr[c2] = TuplesKt.to(Integer.valueOf(anchorLayoutRange7.ordinal()), 16);
                IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange8 = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeAllRoom;
                pairArr[c] = TuplesKt.to(Integer.valueOf(anchorLayoutRange8.ordinal()), 15);
                c170l5.LJIJJ(MapsKt__MapsKt.mapOf(pairArr));
                Pair[] pairArr2 = new Pair[2];
                pairArr2[c2] = TuplesKt.to(Integer.valueOf(anchorLayoutRange7.ordinal()), 15);
                pairArr2[c] = TuplesKt.to(Integer.valueOf(anchorLayoutRange8.ordinal()), 15);
                c170l5.LJIJ(MapsKt__MapsKt.mapOf(pairArr2));
                arrayList3.add(c170l5);
            } else {
                C170L c170l6 = new C170L();
                int i5 = i4 - 1;
                c170l6.LJIILIIL((float) (((i5 % 2) * 0.25069444444444444d) + 0.5013888888888889d));
                c170l6.LJIILJJIL((float) (C20983716xE.LIZ + ((i5 / 2) * 0.22742784288194445d)));
                c170l6.LJIIL(0.24791667f);
                c170l6.LJIIIIZZ(0.22586535f);
                c170l6.LJIIIZ(i4);
                IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange9 = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom;
                c170l6.LJIJJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange9.ordinal()), 16)));
                c170l6.LJIJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange9.ordinal()), 16)));
                arrayList3.add(c170l6);
            }
            i4++;
            c2 = 0;
            c = 1;
        }
        ArrayList arrayList4 = new ArrayList();
        int i6 = 0;
        while (i6 < 8) {
            if (i6 == 0) {
                C170L c170l7 = new C170L();
                c170l7.LJIILIIL(f5);
                c170l7.LJIILJJIL((float) C20983716xE.LIZ);
                c170l7.LJIIL(f3);
                c170l7.LJIIIIZZ(f4);
                c170l7.LJIIIZ(i6);
                IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange10 = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom;
                IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange11 = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeAllRoom;
                c170l7.LJIJJ(MapsKt__MapsKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange10.ordinal()), 17), TuplesKt.to(Integer.valueOf(anchorLayoutRange11.ordinal()), 15)));
                c170l7.LJIJ(MapsKt__MapsKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange10.ordinal()), 15), TuplesKt.to(Integer.valueOf(anchorLayoutRange11.ordinal()), 15)));
                arrayList4.add(c170l7);
            } else {
                C170L c170l8 = new C170L();
                int i7 = i6 - 1;
                c170l8.LJIILIIL((float) (((i7 % 2) * 0.25069444444444444d) + d));
                c170l8.LJIILJJIL((float) (C20983716xE.LIZ + ((i7 / 2) * 0.17057088216145835d)));
                c170l8.LJIIL(0.24791667f);
                c170l8.LJIIIIZZ(0.16900839f);
                c170l8.LJIIIZ(i6);
                IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange12 = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom;
                c170l8.LJIJJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange12.ordinal()), 17)));
                c170l8.LJIJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange12.ordinal()), 17)));
                arrayList4.add(c170l8);
            }
            i6++;
            f3 = 0.49861112f;
            f5 = 0.0f;
            f4 = 0.68072104f;
            d = 0.5013888888888889d;
        }
        ArrayList arrayList5 = new ArrayList();
        int i8 = 0;
        while (true) {
            C170L c170l9 = new C170L();
            c170l9.LJIILIIL(0.0f);
            c170l9.LJIILJJIL((float) C20983716xE.LIZ);
            c170l9.LJIIL(0.49861112f);
            c170l9.LJIIIIZZ(0.68072104f);
            c170l9.LJIIIZ(i8);
            Pair[] pairArr3 = new Pair[i];
            IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange13 = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom;
            pairArr3[0] = TuplesKt.to(Integer.valueOf(anchorLayoutRange13.ordinal()), 17);
            IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange14 = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeAllRoom;
            pairArr3[1] = TuplesKt.to(Integer.valueOf(anchorLayoutRange14.ordinal()), 15);
            c170l9.LJIJJ(MapsKt__MapsKt.mapOf(pairArr3));
            Pair[] pairArr4 = new Pair[i];
            pairArr4[0] = TuplesKt.to(Integer.valueOf(anchorLayoutRange13.ordinal()), 15);
            pairArr4[1] = TuplesKt.to(Integer.valueOf(anchorLayoutRange14.ordinal()), 15);
            c170l9.LJIJ(MapsKt__MapsKt.mapOf(pairArr4));
            arrayList5.add(c170l9);
            while (true) {
                i8++;
                i = 2;
                if (i8 < 9) {
                    if (i8 != 0) {
                        C170L c170l10 = new C170L();
                        int i9 = i8 - 1;
                        c170l10.LJIILIIL((float) (((i9 % 2) * 0.25069444444444444d) + 0.5013888888888889d));
                        c170l10.LJIILJJIL((float) (C20983716xE.LIZ + ((i9 / 2) * 0.17057088216145835d)));
                        c170l10.LJIIL(0.24791667f);
                        c170l10.LJIIIIZZ(0.16900839f);
                        c170l10.LJIIIZ(i8);
                        IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange15 = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom;
                        c170l10.LJIJJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange15.ordinal()), 17)));
                        c170l10.LJIJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange15.ordinal()), 17)));
                        arrayList5.add(c170l10);
                    }
                } else {
                    c17f6.LJIIIIZZ(MapsKt__MapsKt.mapOf(TuplesKt.to(1, DefaultConfig.LIZIZ(1, true)), TuplesKt.to(2, DefaultConfig.LIZIZ(2, true)), TuplesKt.to(3, DefaultConfig.LIZIZ(3, true)), TuplesKt.to(4, DefaultConfig.LIZIZ(4, true)), TuplesKt.to(5, arrayList), TuplesKt.to(6, arrayList2), TuplesKt.to(7, arrayList3), TuplesKt.to(8, arrayList4), TuplesKt.to(9, arrayList5)));
                    c17f6.LJIIIZ(MapsKt__MapsKt.mapOf(TuplesKt.to(1, DefaultConfig.LIZIZ(1, false)), TuplesKt.to(2, DefaultConfig.LIZIZ(2, false)), TuplesKt.to(3, DefaultConfig.LIZIZ(3, false)), TuplesKt.to(4, DefaultConfig.LIZIZ(4, false)), TuplesKt.to(5, arrayList), TuplesKt.to(6, arrayList2), TuplesKt.to(7, arrayList3), TuplesKt.to(8, arrayList4), TuplesKt.to(9, arrayList5)));
                    c17f6.LJII(MapsKt__MapsKt.mapOf(TuplesKt.to(1, DefaultConfig.LIZIZ(1, false)), TuplesKt.to(2, DefaultConfig.LIZIZ(2, false)), TuplesKt.to(3, DefaultConfig.LIZIZ(3, false)), TuplesKt.to(4, DefaultConfig.LIZIZ(4, false)), TuplesKt.to(5, arrayList), TuplesKt.to(6, arrayList2), TuplesKt.to(7, arrayList3), TuplesKt.to(8, arrayList4), TuplesKt.to(9, arrayList5)));
                    return c17f6;
                }
            }
        }
    }
}
