package com.bytedance.android.live.revlink.link.dynamiclayout.defaultconfig;

import X.C170G;
import X.C170L;
import X.C17F6;
import X.C20979116wU;
import X.C21000816zz;
import X.C21039617Ex;
import X.C21039717Ey;
import com.bytedance.android.live.link.player.DeviceType;
import com.bytedance.android.live.revlink.link.dynamiclayout.model.AnchorHeightFixMode;
import com.bytedance.android.live.revlink.link.dynamiclayout.model.AudienceHeightFixMode;
import com.bytedance.android.livesdk.link.model.IAnchorUpdateLayoutContent;
import com.bytedance.live.layout.AdjustBase;
import com.bytedance.live.layout.LayoutAlign;
import com.bytedance.live.layout.LayoutScale;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class DefaultConfig$pkConfig$2 extends FunctionReferenceImpl implements Function0<C17F6> {
    public DefaultConfig$pkConfig$2(Object obj) {
        super(0, obj, DefaultConfig.class, "initPkConfig", "initPkConfig()Lcom/bytedance/android/live/revlink/link/dynamiclayout/model/RevLayoutConfig;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final C17F6 invoke() {
        int i;
        int i2;
        DefaultConfig defaultConfig = (DefaultConfig) this.receiver;
        defaultConfig.getClass();
        C17F6 c17f6 = new C17F6();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Integer numValueOf = Integer.valueOf(DeviceType.NORMAL_MOBILE.ordinal());
        C21039617Ex c21039617Ex = new C21039617Ex();
        AdjustBase adjustBase = AdjustBase.CONTENT;
        c21039617Ex.LJIIL(adjustBase.ordinal());
        c21039617Ex.LJIJI(LayoutScale.FIT_HEIGHT.ordinal());
        LayoutAlign layoutAlign = LayoutAlign.CENTER_TOP;
        c21039617Ex.LJIILIIL(layoutAlign.ordinal());
        C21039717Ey c21039717Ey = new C21039717Ey();
        c21039717Ey.LJIIIZ(0.0f);
        c21039717Ey.LJIIL(0.19f);
        c21039717Ey.LJIIJ(1.0f);
        c21039717Ey.LJIIIIZZ(0.59625f);
        c21039617Ex.LJIJJLI(c21039717Ey);
        boolean z = C170G.LIZ;
        if (z && !C21000816zz.LIZ.LIZJ()) {
            i = 20;
        } else {
            i = 4;
        }
        c21039617Ex.LJIILLIIL(i);
        if (z && !C21000816zz.LIZ.LIZJ()) {
            i2 = 16;
        } else {
            i2 = 0;
        }
        c21039617Ex.LJIJJ(i2);
        C20979116wU c20979116wU = new C20979116wU();
        c20979116wU.LIZJ();
        c20979116wU.LIZLLL();
        c21039617Ex.LJIILJJIL(c20979116wU);
        AnchorHeightFixMode anchorHeightFixMode = AnchorHeightFixMode.RationTransformHeight;
        c21039617Ex.LJIILL(anchorHeightFixMode.ordinal());
        AudienceHeightFixMode audienceHeightFixMode = AudienceHeightFixMode.OriginContainerHeight;
        c21039617Ex.LJIIZILJ(audienceHeightFixMode.ordinal());
        linkedHashMap.put(numValueOf, c21039617Ex);
        Integer numValueOf2 = Integer.valueOf(DeviceType.PAD_V.ordinal());
        C21039617Ex c21039617Ex2 = new C21039617Ex();
        c21039617Ex2.LJIIL(adjustBase.ordinal());
        c21039617Ex2.LJIJI(LayoutScale.FIT_WIDTH.ordinal());
        c21039617Ex2.LJIILIIL(layoutAlign.ordinal());
        C21039717Ey c21039717Ey2 = new C21039717Ey();
        c21039717Ey2.LJIIIZ(0.0f);
        c21039717Ey2.LJIIL(0.19f);
        c21039717Ey2.LJIIJ(1.0f);
        c21039717Ey2.LJIIIIZZ(0.59625f);
        c21039617Ex2.LJIJJLI(c21039717Ey2);
        c21039617Ex2.LJIILL(anchorHeightFixMode.ordinal());
        c21039617Ex2.LJIIZILJ(audienceHeightFixMode.ordinal());
        linkedHashMap.put(numValueOf2, c21039617Ex2);
        Integer numValueOf3 = Integer.valueOf(DeviceType.PAD_H.ordinal());
        C21039617Ex c21039617Ex3 = new C21039617Ex();
        c21039617Ex3.LJIIL(adjustBase.ordinal());
        c21039617Ex3.LJIJI(LayoutScale.ASPECT_FIT.ordinal());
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
        Map<Integer, ? extends List<C170L>> mutableMap = MapsKt__MapsKt.toMutableMap(defaultConfig.LIZ().LJ());
        C170L c170l = new C170L();
        c170l.LJIILIIL(0.0f);
        c170l.LJIILJJIL(0.19f);
        c170l.LJIIL(0.5f);
        c170l.LJIIIIZZ(0.40625f);
        c170l.LJIIIZ(0);
        IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom;
        c170l.LJIJJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange.ordinal()), 5)));
        c170l.LJIJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange.ordinal()), 5)));
        C170L c170l2 = new C170L();
        c170l2.LJIILIIL(0.5f);
        c170l2.LJIILJJIL(0.19f);
        c170l2.LJIIL(0.5f);
        c170l2.LJIIIIZZ(0.40625f);
        c170l2.LJIIIZ(1);
        c170l2.LJIJJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange.ordinal()), 5)));
        c170l2.LJIJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange.ordinal()), 5)));
        mutableMap.put(2, CollectionsKt__CollectionsKt.listOf((Object[]) new C170L[]{c170l, c170l2}));
        c17f6.LJIIIIZZ(mutableMap);
        return c17f6;
    }
}
