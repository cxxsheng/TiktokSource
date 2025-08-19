package com.bytedance.android.live.revlink.link.dynamiclayout.defaultconfig;

import X.C17F6;
import X.C21039617Ex;
import X.C21039717Ey;
import com.bytedance.android.live.link.player.DeviceType;
import com.bytedance.android.live.revlink.link.dynamiclayout.model.AudienceHeightFixMode;
import com.bytedance.live.layout.AdjustBase;
import com.bytedance.live.layout.LayoutAlign;
import com.bytedance.live.layout.LayoutScale;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class DefaultConfig$gameHorizontalConfig$2 extends FunctionReferenceImpl implements Function0<C17F6> {
    public DefaultConfig$gameHorizontalConfig$2(Object obj) {
        super(0, obj, DefaultConfig.class, "initGameLinkHorizontalConfig", "initGameLinkHorizontalConfig()Lcom/bytedance/android/live/revlink/link/dynamiclayout/model/RevLayoutConfig;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final C17F6 invoke() {
        this.receiver.getClass();
        C17F6 c17f6 = new C17F6();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Integer numValueOf = Integer.valueOf(DeviceType.NORMAL_MOBILE_H.ordinal());
        C21039617Ex c21039617Ex = new C21039617Ex();
        AdjustBase adjustBase = AdjustBase.CONTENT;
        c21039617Ex.LJIIL(adjustBase.ordinal());
        LayoutScale layoutScale = LayoutScale.ASPECT_FIT;
        c21039617Ex.LJIJI(layoutScale.ordinal());
        LayoutAlign layoutAlign = LayoutAlign.CENTER;
        c21039617Ex.LJIILIIL(layoutAlign.ordinal());
        c21039617Ex.LJIJ();
        AudienceHeightFixMode audienceHeightFixMode = AudienceHeightFixMode.OriginContainerHeight;
        c21039617Ex.LJIIZILJ(audienceHeightFixMode.ordinal());
        C21039717Ey c21039717Ey = new C21039717Ey();
        c21039717Ey.LJIIIZ(0.0f);
        c21039717Ey.LJIIL(0.0f);
        c21039717Ey.LJIIJ(1.0f);
        c21039717Ey.LJIIIIZZ(1.0f);
        c21039617Ex.LJIJJLI(c21039717Ey);
        linkedHashMap.put(numValueOf, c21039617Ex);
        Integer numValueOf2 = Integer.valueOf(DeviceType.PAD_H.ordinal());
        C21039617Ex c21039617Ex2 = new C21039617Ex();
        c21039617Ex2.LJIIL(adjustBase.ordinal());
        c21039617Ex2.LJIJI(layoutScale.ordinal());
        c21039617Ex2.LJIILIIL(layoutAlign.ordinal());
        c21039617Ex2.LJIIZILJ(audienceHeightFixMode.ordinal());
        C21039717Ey c21039717Ey2 = new C21039717Ey();
        c21039717Ey2.LJIIIZ(0.0f);
        c21039717Ey2.LJIIL(0.0f);
        c21039717Ey2.LJIIJ(1.0f);
        c21039717Ey2.LJIIIIZZ(1.0f);
        c21039617Ex2.LJIJJLI(c21039717Ey2);
        linkedHashMap.put(numValueOf2, c21039617Ex2);
        c17f6.LJI(linkedHashMap);
        return c17f6;
    }
}
