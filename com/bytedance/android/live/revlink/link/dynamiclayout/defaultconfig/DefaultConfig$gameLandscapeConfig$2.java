package com.bytedance.android.live.revlink.link.dynamiclayout.defaultconfig;

import X.C170G;
import X.C17F6;
import X.C21000816zz;
import X.C21039617Ex;
import X.C21039717Ey;
import com.bytedance.android.live.link.player.DeviceType;
import com.bytedance.android.live.revlink.link.dynamiclayout.model.AnchorHeightFixMode;
import com.bytedance.android.live.revlink.link.dynamiclayout.model.AudienceHeightFixMode;
import com.bytedance.live.layout.AdjustBase;
import com.bytedance.live.layout.LayoutAlign;
import com.bytedance.live.layout.LayoutScale;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class DefaultConfig$gameLandscapeConfig$2 extends FunctionReferenceImpl implements Function0<C17F6> {
    public DefaultConfig$gameLandscapeConfig$2(Object obj) {
        super(0, obj, DefaultConfig.class, "initGameLinkLandScapeConfig", "initGameLinkLandScapeConfig()Lcom/bytedance/android/live/revlink/link/dynamiclayout/model/RevLayoutConfig;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final C17F6 invoke() {
        int i;
        DefaultConfig defaultConfig = (DefaultConfig) this.receiver;
        defaultConfig.getClass();
        C17F6 c17f6 = new C17F6();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        DeviceType deviceType = DeviceType.NORMAL_MOBILE;
        Integer numValueOf = Integer.valueOf(deviceType.ordinal());
        C21039617Ex c21039617Ex = new C21039617Ex();
        AdjustBase adjustBase = AdjustBase.CONTENT;
        c21039617Ex.LJIIL(adjustBase.ordinal());
        LayoutScale layoutScale = LayoutScale.FIT_WIDTH;
        c21039617Ex.LJIJI(layoutScale.ordinal());
        LayoutAlign layoutAlign = LayoutAlign.CENTER_TOP;
        c21039617Ex.LJIILIIL(layoutAlign.ordinal());
        C21039717Ey c21039717Ey = new C21039717Ey();
        c21039717Ey.LJIIIZ(0.0f);
        c21039717Ey.LJIIL(0.16f);
        c21039717Ey.LJIIJ(1.0f);
        c21039717Ey.LJIIIIZZ(1.0f);
        c21039617Ex.LJIJJLI(c21039717Ey);
        AnchorHeightFixMode anchorHeightFixMode = AnchorHeightFixMode.RationTransformHeight;
        c21039617Ex.LJIILL(anchorHeightFixMode.ordinal());
        int i2 = 16;
        c21039617Ex.LJIJJ(16);
        c21039617Ex.LJIILLIIL(16);
        linkedHashMap.put(numValueOf, c21039617Ex);
        Integer numValueOf2 = Integer.valueOf(DeviceType.PAD_V.ordinal());
        C21039617Ex c21039617Ex2 = new C21039617Ex();
        c21039617Ex2.LJIIL(adjustBase.ordinal());
        c21039617Ex2.LJIJI(layoutScale.ordinal());
        c21039617Ex2.LJIILIIL(layoutAlign.ordinal());
        C21039717Ey c21039717Ey2 = new C21039717Ey();
        c21039717Ey2.LJIIIZ(0.0f);
        c21039717Ey2.LJIIJJI();
        c21039717Ey2.LJIIJ(1.0f);
        c21039717Ey2.LJIIIIZZ(1.0f);
        c21039617Ex2.LJIJJLI(c21039717Ey2);
        c21039617Ex2.LJIILL(anchorHeightFixMode.ordinal());
        c21039617Ex2.LJIJJ(16);
        linkedHashMap.put(numValueOf2, c21039617Ex2);
        Integer numValueOf3 = Integer.valueOf(DeviceType.PAD_H.ordinal());
        C21039617Ex c21039617Ex3 = new C21039617Ex();
        c21039617Ex3.LJIIL(adjustBase.ordinal());
        LayoutScale layoutScale2 = LayoutScale.FIT_HEIGHT;
        c21039617Ex3.LJIJI(layoutScale2.ordinal());
        c21039617Ex3.LJIILIIL(LayoutAlign.CENTER.ordinal());
        C21039717Ey c21039717Ey3 = new C21039717Ey();
        c21039717Ey3.LJIIIZ(0.0f);
        c21039717Ey3.LJIIL(0.0f);
        c21039717Ey3.LJIIJ(1.0f);
        c21039717Ey3.LJIIIIZZ(1.0f);
        c21039617Ex3.LJIJJLI(c21039717Ey3);
        c21039617Ex3.LJIILL(anchorHeightFixMode.ordinal());
        AudienceHeightFixMode audienceHeightFixMode = AudienceHeightFixMode.OriginContainerHeight;
        c21039617Ex3.LJIIZILJ(audienceHeightFixMode.ordinal());
        linkedHashMap.put(numValueOf3, c21039617Ex3);
        Integer numValueOf4 = Integer.valueOf(DeviceType.FOLD_FULL.ordinal());
        C21039617Ex c21039617Ex4 = new C21039617Ex();
        c21039617Ex4.LJIIL(adjustBase.ordinal());
        c21039617Ex4.LJIJI(LayoutScale.ASPECT_FIT.ordinal());
        c21039617Ex4.LJIILIIL(layoutAlign.ordinal());
        C21039717Ey c21039717Ey4 = new C21039717Ey();
        c21039717Ey4.LJIIIZ(0.2f);
        c21039717Ey4.LJIIL(0.19f);
        c21039717Ey4.LJIIJ(0.8f);
        c21039717Ey4.LJIIIIZZ(1.0f);
        c21039617Ex4.LJIJJLI(c21039717Ey4);
        c21039617Ex4.LJIILL(anchorHeightFixMode.ordinal());
        c21039617Ex4.LJIIZILJ(audienceHeightFixMode.ordinal());
        c21039617Ex4.LJIJJ(16);
        c21039617Ex4.LJIILLIIL(16);
        linkedHashMap.put(numValueOf4, c21039617Ex4);
        Integer numValueOf5 = Integer.valueOf(deviceType.ordinal() + 256);
        C21039617Ex c21039617Ex5 = new C21039617Ex();
        c21039617Ex5.LJIIL(adjustBase.ordinal());
        c21039617Ex5.LJIJI(layoutScale2.ordinal());
        c21039617Ex5.LJIILIIL(layoutAlign.ordinal());
        C21039717Ey c21039717Ey5 = new C21039717Ey();
        c21039717Ey5.LJIIIZ(0.0f);
        c21039717Ey5.LJIIL(0.19f);
        c21039717Ey5.LJIIJ(1.0f);
        c21039717Ey5.LJIIIIZZ(0.59625f);
        c21039617Ex5.LJIJJLI(c21039717Ey5);
        boolean z = C170G.LIZ;
        if (z && !C21000816zz.LIZ.LIZJ()) {
            i = 20;
        } else {
            i = 4;
        }
        c21039617Ex5.LJIILLIIL(i);
        if (!z || C21000816zz.LIZ.LIZJ()) {
            i2 = 0;
        }
        c21039617Ex5.LJIJJ(i2);
        c21039617Ex5.LJIILL(anchorHeightFixMode.ordinal());
        c21039617Ex5.LJIIZILJ(audienceHeightFixMode.ordinal());
        linkedHashMap.put(numValueOf5, c21039617Ex5);
        c17f6.LJI(linkedHashMap);
        c17f6.LJIIIIZZ(defaultConfig.LIZ().LJ());
        return c17f6;
    }
}
