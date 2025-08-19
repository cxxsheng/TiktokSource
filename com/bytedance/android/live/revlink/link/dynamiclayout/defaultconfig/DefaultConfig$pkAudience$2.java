package com.bytedance.android.live.revlink.link.dynamiclayout.defaultconfig;

import X.C170L;
import X.C170M;
import X.C17F6;
import X.C21039617Ex;
import X.C21039717Ey;
import com.bytedance.android.live.link.player.DeviceType;
import com.bytedance.android.live.revlink.impl.multianchor.model.WindowType;
import com.bytedance.android.live.revlink.link.dynamiclayout.model.AnchorHeightFixMode;
import com.bytedance.android.live.revlink.link.dynamiclayout.model.AudienceHeightFixMode;
import com.bytedance.android.livesdk.link.model.IAnchorUpdateLayoutContent;
import com.bytedance.live.layout.AdjustBase;
import com.bytedance.live.layout.LayoutAlign;
import com.bytedance.live.layout.LayoutScale;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.ranges.IntRange;

/* loaded from: classes39.dex */
public /* synthetic */ class DefaultConfig$pkAudience$2 extends FunctionReferenceImpl implements Function0<C17F6> {
    public DefaultConfig$pkAudience$2(Object obj) {
        super(0, obj, DefaultConfig.class, "initPkAudienceConfig", "initPkAudienceConfig()Lcom/bytedance/android/live/revlink/link/dynamiclayout/model/RevLayoutConfig;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final C17F6 invoke() {
        DefaultConfig defaultConfig = (DefaultConfig) this.receiver;
        defaultConfig.getClass();
        C17F6 c17f6 = new C17F6();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Integer numValueOf = Integer.valueOf(DeviceType.NORMAL_MOBILE.ordinal());
        C21039617Ex c21039617Ex = new C21039617Ex();
        AdjustBase adjustBase = AdjustBase.CONTENT;
        c21039617Ex.LJIIL(adjustBase.ordinal());
        c21039617Ex.LJIJI(LayoutScale.FIT_WIDTH.ordinal());
        c21039617Ex.LJIILIIL(LayoutAlign.CENTER_TOP.ordinal());
        C21039717Ey c21039717Ey = new C21039717Ey();
        c21039717Ey.LJIIIZ(0.0f);
        c21039717Ey.LJIIL(0.19f);
        c21039717Ey.LJIIJ(1.0f);
        c21039717Ey.LJIIIIZZ(0.59625f);
        c21039617Ex.LJIJJLI(c21039717Ey);
        c21039617Ex.LJIILLIIL(4);
        AnchorHeightFixMode anchorHeightFixMode = AnchorHeightFixMode.RationTransformHeight;
        c21039617Ex.LJIILL(anchorHeightFixMode.ordinal());
        AudienceHeightFixMode audienceHeightFixMode = AudienceHeightFixMode.OriginContainerHeight;
        c21039617Ex.LJIIZILJ(audienceHeightFixMode.ordinal());
        linkedHashMap.put(numValueOf, c21039617Ex);
        Integer numValueOf2 = Integer.valueOf(DeviceType.PAD_H.ordinal());
        C21039617Ex c21039617Ex2 = new C21039617Ex();
        c21039617Ex2.LJIIL(adjustBase.ordinal());
        c21039617Ex2.LJIJI(LayoutScale.ASPECT_FIT.ordinal());
        c21039617Ex2.LJIILIIL(LayoutAlign.CENTER.ordinal());
        C21039717Ey c21039717Ey2 = new C21039717Ey();
        c21039717Ey2.LJIIIZ(0.0f);
        c21039717Ey2.LJIIL(0.0f);
        c21039717Ey2.LJIIJ(1.0f);
        c21039717Ey2.LJIIIIZZ(1.0f);
        c21039617Ex2.LJIJJLI(c21039717Ey2);
        c21039617Ex2.LJIILL(anchorHeightFixMode.ordinal());
        c21039617Ex2.LJIIZILJ(audienceHeightFixMode.ordinal());
        linkedHashMap.put(numValueOf2, c21039617Ex2);
        c17f6.LJI(linkedHashMap);
        Map<Integer, ? extends List<C170L>> mutableMap = MapsKt__MapsKt.toMutableMap(defaultConfig.LIZ().LJ());
        C170L c170l = new C170L();
        c170l.LJIILIIL(0.0f);
        c170l.LJIILJJIL(0.19f);
        c170l.LJIIL(0.5f);
        c170l.LJIIIIZZ(0.265625f);
        c170l.LJIIIZ(30000);
        IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom;
        c170l.LJIJJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange.ordinal()), 100)));
        c170l.LJIJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange.ordinal()), 100)));
        C170L c170l2 = new C170L();
        c170l2.LJIILIIL(0.5f);
        c170l2.LJIILJJIL(0.19f);
        c170l2.LJIIL(0.5f);
        c170l2.LJIIIIZZ(0.265625f);
        c170l2.LJIIIZ(30001);
        c170l2.LJIJJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange.ordinal()), 100)));
        c170l2.LJIJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange.ordinal()), 100)));
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new C170L[]{c170l, c170l2});
        C170L c170l3 = new C170L();
        c170l3.LJIILIIL(0.0f);
        c170l3.LJIILJJIL(0.19f);
        c170l3.LJIIL(0.5f);
        c170l3.LJIIIIZZ(0.40625f);
        c170l3.LJIIIZ(0);
        c170l3.LJIJJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange.ordinal()), 5)));
        c170l3.LJIJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange.ordinal()), 5)));
        C170L c170l4 = new C170L();
        c170l4.LJIILIIL(0.5f);
        c170l4.LJIILJJIL(0.19f);
        c170l4.LJIIL(0.5f);
        c170l4.LJIIIIZZ(0.40625f);
        c170l4.LJIIIZ(1);
        c170l4.LJIJJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange.ordinal()), 5)));
        c170l4.LJIJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange.ordinal()), 5)));
        List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new C170L[]{c170l3, c170l4});
        IntRange intRange = new IntRange(0, 3);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            C170L c170l5 = new C170L();
            c170l5.LJIILIIL((iNextInt * 4.5f) / 18.0f);
            c170l5.LJIILJJIL(0.455625f);
            c170l5.LJIIL(0.25f);
            c170l5.LJIIIIZZ(0.140625f);
            c170l5.LJIIIZ(iNextInt + 20000);
            c170l5.LJIIJ(WindowType.Guest.ordinal());
            arrayList.add(c170l5);
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(listListOf);
        arrayList2.addAll(listListOf2);
        arrayList2.addAll(arrayList);
        mutableMap.put(2, arrayList2);
        c17f6.LJIIIIZZ(mutableMap);
        Map<Integer, ? extends List<? extends C170M>> mutableMap2 = MapsKt__MapsKt.toMutableMap(defaultConfig.LIZ().LJ());
        List<C170L> listLJ = DefaultConfig.LJ(0, false);
        List<C170L> listLJ2 = DefaultConfig.LJ(30000, true);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.addAll(listLJ2);
        arrayList3.addAll(listLJ);
        mutableMap2.put(2, arrayList3);
        c17f6.LJIIIZ(mutableMap2);
        return c17f6;
    }
}
