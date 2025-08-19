package com.bytedance.android.live.revlink.link.dynamiclayout.defaultconfig;

import X.C170L;
import X.C17F6;
import X.C21039617Ex;
import X.C21039717Ey;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.android.live.link.player.DeviceType;
import com.bytedance.android.live.revlink.link.dynamiclayout.model.AnchorHeightFixMode;
import com.bytedance.android.live.revlink.link.dynamiclayout.model.AudienceHeightFixMode;
import com.bytedance.live.layout.AdjustBase;
import com.bytedance.live.layout.LayoutAlign;
import com.bytedance.live.layout.LayoutScale;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class DefaultConfig$pkGameConfig$2 extends FunctionReferenceImpl implements Function0<C17F6> {
    public DefaultConfig$pkGameConfig$2(Object obj) {
        super(0, obj, DefaultConfig.class, "initPkGameNormalConfig", "initPkGameNormalConfig()Lcom/bytedance/android/live/revlink/link/dynamiclayout/model/RevLayoutConfig;", 0);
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
        LayoutScale layoutScale = LayoutScale.FIT_WIDTH;
        c21039617Ex.LJIJI(layoutScale.ordinal());
        LayoutAlign layoutAlign = LayoutAlign.CENTER_TOP;
        c21039617Ex.LJIILIIL(layoutAlign.ordinal());
        C21039717Ey c21039717Ey = new C21039717Ey();
        c21039717Ey.LJIIIZ(0.0f);
        c21039717Ey.LJIIL(0.19f);
        c21039717Ey.LJIIJ(1.0f);
        c21039717Ey.LJIIIIZZ(1.0f);
        c21039617Ex.LJIJJLI(c21039717Ey);
        c21039617Ex.LJIILLIIL(4);
        AnchorHeightFixMode anchorHeightFixMode = AnchorHeightFixMode.RationTransformHeight;
        c21039617Ex.LJIILL(anchorHeightFixMode.ordinal());
        AudienceHeightFixMode audienceHeightFixMode = AudienceHeightFixMode.OriginContainerHeight;
        c21039617Ex.LJIIZILJ(audienceHeightFixMode.ordinal());
        linkedHashMap.put(numValueOf, c21039617Ex);
        Integer numValueOf2 = Integer.valueOf(DeviceType.PAD_V.ordinal());
        C21039617Ex c21039617Ex2 = new C21039617Ex();
        c21039617Ex2.LJIIL(adjustBase.ordinal());
        c21039617Ex2.LJIJI(layoutScale.ordinal());
        c21039617Ex2.LJIILIIL(layoutAlign.ordinal());
        C21039717Ey c21039717Ey2 = new C21039717Ey();
        c21039717Ey2.LJIIIZ(0.0f);
        c21039717Ey2.LJIIL(0.19f);
        c21039717Ey2.LJIIJ(1.0f);
        c21039717Ey2.LJIIIIZZ(1.0f);
        c21039617Ex2.LJIJJLI(c21039717Ey2);
        c21039617Ex2.LJIILL(anchorHeightFixMode.ordinal());
        c21039617Ex2.LJIIZILJ(audienceHeightFixMode.ordinal());
        linkedHashMap.put(numValueOf2, c21039617Ex2);
        Integer numValueOf3 = Integer.valueOf(DeviceType.PAD_H.ordinal());
        C21039617Ex c21039617Ex3 = new C21039617Ex();
        c21039617Ex3.LJIIL(adjustBase.ordinal());
        c21039617Ex3.LJIJI(LayoutScale.ASPECT_FIT.ordinal());
        c21039617Ex3.LJIILIIL(layoutAlign.ordinal());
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
        c170l.LJIIIIZZ(0.25f);
        c170l.LJIIIZ(0);
        C170L c170l2 = new C170L();
        c170l2.LJIILIIL(0.5f);
        c170l2.LJIILJJIL(0.19f);
        c170l2.LJIIL(0.5f);
        c170l2.LJIIIIZZ(0.25f);
        c170l2.LJIIIZ(1);
        C170L c170l3 = new C170L();
        c170l3.LJIILIIL(0.0f);
        c170l3.LJIILJJIL(0.44f);
        c170l3.LJIIL(1.0f);
        c170l3.LJIIIIZZ(0.31640625f);
        c170l3.LJIIIZ(10001);
        C170L c170l4 = new C170L();
        c170l4.LJIILIIL(0.0f);
        c170l4.LJIILJJIL(0.0f);
        c170l4.LJIIL(1.0f);
        c170l4.LJIIIIZZ(1.0f);
        c170l4.LJIIIZ(BuildConfig.VERSION_CODE);
        mutableMap.put(2, CollectionsKt__CollectionsKt.listOf((Object[]) new C170L[]{c170l, c170l2, c170l3, c170l4}));
        c17f6.LJIIIIZZ(mutableMap);
        return c17f6;
    }
}
