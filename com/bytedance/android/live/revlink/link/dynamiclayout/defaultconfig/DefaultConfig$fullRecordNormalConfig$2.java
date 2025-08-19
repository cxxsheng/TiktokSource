package com.bytedance.android.live.revlink.link.dynamiclayout.defaultconfig;

import X.C17F6;
import X.C21039617Ex;
import X.C21039717Ey;
import com.bytedance.android.live.link.player.DeviceType;
import com.bytedance.android.live.revlink.link.dynamiclayout.model.AnchorHeightFixMode;
import com.bytedance.android.live.revlink.link.dynamiclayout.model.AudienceHeightFixMode;
import com.bytedance.live.layout.AdjustBase;
import com.bytedance.live.layout.LayoutAlign;
import com.bytedance.live.layout.LayoutScale;
import java.util.LinkedHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class DefaultConfig$fullRecordNormalConfig$2 extends FunctionReferenceImpl implements Function0<C17F6> {
    public DefaultConfig$fullRecordNormalConfig$2(Object obj) {
        super(0, obj, DefaultConfig.class, "initFullRecordNormalConfig", "initFullRecordNormalConfig()Lcom/bytedance/android/live/revlink/link/dynamiclayout/model/RevLayoutConfig;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final C17F6 invoke() {
        this.receiver.getClass();
        C17F6 c17f6 = new C17F6();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Integer numValueOf = Integer.valueOf(DeviceType.NORMAL_MOBILE.ordinal());
        C21039617Ex c21039617Ex = new C21039617Ex();
        c21039617Ex.LJIIL(AdjustBase.CONTENT.ordinal());
        c21039617Ex.LJIJI(LayoutScale.FIT_WIDTH.ordinal());
        c21039617Ex.LJIILIIL(LayoutAlign.RIGHT_TOP.ordinal());
        C21039717Ey c21039717Ey = new C21039717Ey();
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
        AdjustBase adjustBase = AdjustBase.CANVAS;
        c21039617Ex2.LJIIL(adjustBase.ordinal());
        LayoutScale layoutScale = LayoutScale.ASPECT_FIT;
        c21039617Ex2.LJIJI(layoutScale.ordinal());
        c21039617Ex2.LJIILIIL(LayoutAlign.RIGHT_CENTER.ordinal());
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
        c17f6.LJIIIIZZ(MapsKt__MapsKt.mapOf(TuplesKt.to(1, DefaultConfig.LIZLLL(1, 4, true)), TuplesKt.to(2, DefaultConfig.LIZLLL(2, 4, true)), TuplesKt.to(3, DefaultConfig.LIZLLL(3, 4, true)), TuplesKt.to(4, DefaultConfig.LIZLLL(4, 4, true))));
        c17f6.LJIIIZ(MapsKt__MapsKt.mapOf(TuplesKt.to(1, DefaultConfig.LIZLLL(1, 6, false)), TuplesKt.to(2, DefaultConfig.LIZLLL(2, 6, false)), TuplesKt.to(3, DefaultConfig.LIZLLL(3, 6, false)), TuplesKt.to(4, DefaultConfig.LIZLLL(4, 6, false))));
        c17f6.LJII(MapsKt__MapsKt.mapOf(TuplesKt.to(1, DefaultConfig.LIZLLL(1, 6, false)), TuplesKt.to(2, DefaultConfig.LIZLLL(2, 6, false)), TuplesKt.to(3, DefaultConfig.LIZLLL(3, 6, false)), TuplesKt.to(4, DefaultConfig.LIZLLL(4, 6, false))));
        return c17f6;
    }
}
