package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralDotManager;
import com.ss.android.ugc.aweme.feed.constants.NearbyDotRemoveEvent;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStyle;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleUploadImpressionScene;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralDotStyle;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyTabDotInfo;
import com.ss.ugc.aweme.NearbyBubbleStruct;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.0c8t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004680c8t {
    public final String LIZ = "MsgReachCanShowHandler";
    public final NearbyPageType LIZIZ = NearbyPageType.TAB_GROUP_BUY;
    public C1021060cZJ LIZJ;
    public NearbyGeneralBubbleStruct LIZLLL;
    public NearbyBubbleStruct LJ;

    public static Object LJI() {
        Result.m1866constructorimpl("success");
        return "success";
    }

    public final NearbyBubbleStruct LIZIZ() {
        InterfaceC1004960c9L interfaceC1004960c9LLIZIZ;
        NearbyBubbleStruct nearbyBubbleStructLIZ;
        C1021060cZJ c1021060cZJ = this.LIZJ;
        if (c1021060cZJ == null || (interfaceC1004960c9LLIZIZ = C1004780c93.LIZIZ(c1021060cZJ)) == null || (nearbyBubbleStructLIZ = interfaceC1004960c9LLIZIZ.LIZ()) == null) {
            return this.LJ;
        }
        return nearbyBubbleStructLIZ;
    }

    public final NearbyPageType LIZJ() {
        NearbyPageType nearbyPageTypeLIZJ;
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct = this.LIZLLL;
        if (nearbyGeneralBubbleStruct == null || (nearbyPageTypeLIZJ = C979750bUg.LIZJ(Integer.valueOf(nearbyGeneralBubbleStruct.getPageType()))) == null) {
            nearbyPageTypeLIZJ = NearbyPageType.TAB_NEARBY;
        }
        return C979750bUg.LJFF(nearbyPageTypeLIZJ);
    }

    public final Object LIZ(String str) {
        String strRelease;
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct = this.LIZLLL;
        if (nearbyGeneralBubbleStruct == null || (strRelease = nearbyGeneralBubbleStruct.getReason()) == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mr_handle: ");
            sb.append(str);
            strRelease = StringBuilderCache.release(sb);
        }
        Object objCreateFailure = ResultKt.createFailure(new Throwable(strRelease));
        Result.m1866constructorimpl(objCreateFailure);
        return objCreateFailure;
    }

    public final void LIZLLL(String str) {
        int typeSafety;
        C1004930c9I c1004930c9I = new C1004930c9I();
        NearbyBubbleStruct nearbyBubbleStructLIZIZ = LIZIZ();
        if (nearbyBubbleStructLIZIZ != null) {
            typeSafety = nearbyBubbleStructLIZIZ.getTypeSafety();
        } else {
            typeSafety = -1;
        }
        c1004930c9I.LIZ = typeSafety;
        int attributeSafety = 0;
        c1004930c9I.LIZIZ = false;
        c1004930c9I.LIZJ = str;
        NearbyBubbleStruct nearbyBubbleStructLIZIZ2 = LIZIZ();
        if (nearbyBubbleStructLIZIZ2 != null) {
            attributeSafety = nearbyBubbleStructLIZIZ2.getAttributeSafety();
        }
        c1004930c9I.LJFF = Integer.valueOf(attributeSafety);
        c1004930c9I.LJIIIZ = this.LIZLLL;
        C1004750c90.LIZIZ(c1004930c9I.LIZ());
    }

    public final void LJ(String str) {
        int typeSafety;
        int attributeSafety;
        C1004930c9I c1004930c9I = new C1004930c9I();
        NearbyBubbleStruct nearbyBubbleStructLIZIZ = LIZIZ();
        if (nearbyBubbleStructLIZIZ != null) {
            typeSafety = nearbyBubbleStructLIZIZ.getTypeSafety();
        } else {
            typeSafety = -1;
        }
        c1004930c9I.LIZ = typeSafety;
        c1004930c9I.LIZIZ = false;
        c1004930c9I.LIZJ = str;
        NearbyBubbleStruct nearbyBubbleStructLIZIZ2 = LIZIZ();
        if (nearbyBubbleStructLIZIZ2 != null) {
            attributeSafety = nearbyBubbleStructLIZIZ2.getAttributeSafety();
        } else {
            attributeSafety = 0;
        }
        c1004930c9I.LJFF = Integer.valueOf(attributeSafety);
        c1004930c9I.LJI = true;
        c1004930c9I.LJII = 1;
        c1004930c9I.LJIIIIZZ = false;
        c1004930c9I.LJIIIZ = this.LIZLLL;
        C1004750c90.LIZIZ(c1004930c9I.LIZ());
    }

    public final NearbyBubbleStruct LJFF(NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct) {
        int value;
        int i;
        NearbyBubbleStruct nearbyBubbleStruct = new NearbyBubbleStruct();
        nearbyBubbleStruct.nearbyTabBubbleText = nearbyGeneralBubbleStruct.getBubbleText();
        nearbyBubbleStruct.nearbyTabBubbleType = nearbyGeneralBubbleStruct.getType();
        Integer style = nearbyGeneralBubbleStruct.getStyle();
        if (style != null) {
            value = style.intValue();
        } else {
            value = NearbyGeneralBubbleStyle.STYLE_DEFAULT.getValue();
        }
        nearbyBubbleStruct.style = value;
        nearbyBubbleStruct.nearbyGeneralBubbleStruct = nearbyGeneralBubbleStruct;
        nearbyBubbleStruct.dotText = nearbyGeneralBubbleStruct.getDotText();
        Integer dotStyle = nearbyGeneralBubbleStruct.getDotStyle();
        int value2 = NearbyGeneralDotStyle.STYLE_COUNT.getValue();
        if (dotStyle != null && dotStyle.intValue() == value2) {
            i = 1;
        } else {
            int value3 = NearbyGeneralDotStyle.STYLE_TEXT.getValue();
            if (dotStyle != null && dotStyle.intValue() == value3) {
                i = 2;
            } else {
                i = 0;
            }
        }
        nearbyBubbleStruct.dotStyle = i;
        this.LJ = nearbyBubbleStruct;
        return nearbyBubbleStruct;
    }

    public final Object LJII(NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct) {
        C1004610c8m c1004610c8m;
        int iIntValue;
        Map<String, Object> map;
        InterfaceC1004980c9N interfaceC1004980c9N;
        String bubbleId;
        int i;
        boolean z = false;
        int iIntValue2 = 0;
        if (!C1004600c8l.LJI(nearbyGeneralBubbleStruct)) {
            NearbyGeneralDotManager nearbyGeneralDotManager = NearbyGeneralDotManager.a;
            Integer type = nearbyGeneralBubbleStruct.getType();
            if (type != null) {
                iIntValue2 = type.intValue();
            }
            int attribute = nearbyGeneralBubbleStruct.getAttribute();
            nearbyGeneralDotManager.getClass();
            NearbyGeneralDotManager.LJ(iIntValue2, false, "reason_expired_bubble_msg", false, attribute, nearbyGeneralBubbleStruct);
            return LIZ("reason_expired_bubble_msg");
        }
        Integer numValueOf = null;
        NearbyTabDotInfo nearbyTabDotInfo = new NearbyTabDotInfo(0, null, 0, "", Long.MAX_VALUE, null, 0, false, null);
        nearbyTabDotInfo.setDotScene(8);
        nearbyTabDotInfo.setDotAttribute(0);
        if (nearbyGeneralBubbleStruct.getDotStyle() != null) {
            Integer dotStyle = nearbyGeneralBubbleStruct.getDotStyle();
            int value = NearbyGeneralDotStyle.STYLE_NORMAL.getValue();
            if (dotStyle == null || dotStyle.intValue() != value) {
                Integer dotStyle2 = nearbyGeneralBubbleStruct.getDotStyle();
                int value2 = NearbyGeneralDotStyle.STYLE_COUNT.getValue();
                if (dotStyle2 != null && dotStyle2.intValue() == value2) {
                    i = 1;
                } else {
                    int value3 = NearbyGeneralDotStyle.STYLE_TEXT.getValue();
                    if (dotStyle2 != null && dotStyle2.intValue() == value3) {
                        i = 2;
                    } else {
                        i = 0;
                    }
                }
                nearbyTabDotInfo.setDotType(i);
                nearbyTabDotInfo.setDotText(nearbyGeneralBubbleStruct.getDotText());
            }
        }
        if (nearbyGeneralBubbleStruct.getRemoveDotUserChange() == 1) {
            z = true;
        }
        nearbyTabDotInfo.setNeedClearWhenUserChange(z);
        nearbyTabDotInfo.setNearbyGeneralBubble(nearbyGeneralBubbleStruct);
        Keva keva = C1003980c7l.LIZ;
        NearbyTabDotInfo nearbyTabDotInfoLJIIIZ = C1003980c7l.LJIIIZ(this.LIZIZ);
        NearbyGeneralBubbleStruct nearbyGeneralBubble = null;
        if (nearbyTabDotInfoLJIIIZ != null) {
            NearbyGeneralDotManager nearbyGeneralDotManager2 = NearbyGeneralDotManager.a;
            int value4 = NearbyDotRemoveEvent.NEW_BUBBLE.getValue();
            NearbyGeneralBubbleStruct nearbyGeneralBubble2 = nearbyTabDotInfoLJIIIZ.getNearbyGeneralBubble();
            NearbyPageType nearbyPageType = this.LIZIZ;
            nearbyGeneralDotManager2.getClass();
            NearbyGeneralDotManager.LIZLLL(value4, nearbyPageType, nearbyGeneralBubble2);
            NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
            NearbyGeneralBubbleStruct nearbyGeneralBubble3 = nearbyTabDotInfoLJIIIZ.getNearbyGeneralBubble();
            if (nearbyGeneralBubble3 != null) {
                bubbleId = nearbyGeneralBubble3.getBubbleId();
            } else {
                bubbleId = null;
            }
            NearbyGeneralBubbleManager.LIZIZ(bubbleId);
            NearbyGeneralBubbleStruct nearbyGeneralBubble4 = nearbyTabDotInfoLJIIIZ.getNearbyGeneralBubble();
            if (nearbyGeneralBubble4 != null) {
                numValueOf = Integer.valueOf(nearbyGeneralBubble4.getUploadImpressionScene());
            }
            int value5 = NearbyGeneralBubbleUploadImpressionScene.DISAPPEAR.getValue();
            if (numValueOf != null && numValueOf.intValue() == value5) {
                NearbyGeneralBubbleManager.LJIJI(nearbyTabDotInfoLJIIIZ.getNearbyGeneralBubble());
            }
        }
        InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
        NearbyPageType nearbyPageType2 = this.LIZIZ;
        if (nearbyTabDotInfoLJIIIZ != null) {
            nearbyGeneralBubble = nearbyTabDotInfoLJIIIZ.getNearbyGeneralBubble();
        }
        C1021840caZ.LIZJ(nearbyPageType2, nearbyGeneralBubble, false, NearbyDotRemoveEvent.NEW_BUBBLE.getValue());
        C1003980c7l.LJ(this.LIZIZ);
        NearbyGeneralBubbleManager nearbyGeneralBubbleManager2 = NearbyGeneralBubbleManager.LIZ;
        if (C979750bUg.LJIIIIZZ(nearbyGeneralBubbleStruct.getPageType())) {
            c1004610c8m = NearbyGeneralBubbleManager.LJ;
        } else {
            c1004610c8m = NearbyGeneralBubbleManager.LIZLLL;
        }
        c1004610c8m.LIZIZ(nearbyGeneralBubbleStruct);
        Integer type2 = nearbyGeneralBubbleStruct.getType();
        if (type2 != null) {
            iIntValue = type2.intValue();
        } else {
            iIntValue = -1;
        }
        C1003980c7l.LJIIZILJ(iIntValue, this.LIZIZ);
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && (interfaceC1004980c9N = (InterfaceC1004980c9N) topTabAbility.getTabAbility(InterfaceC1004980c9N.class)) != null) {
            interfaceC1004980c9N.Hp0(nearbyTabDotInfo);
        }
        C1021060cZJ c1021060cZJ = this.LIZJ;
        if (c1021060cZJ != null && (map = c1021060cZJ.LJIIIIZZ) != null) {
            map.put("CLIENT_PARAMS_KEY_DOT_INFO", new C1004990c9O(nearbyTabDotInfo));
        }
        return LJI();
    }
}
