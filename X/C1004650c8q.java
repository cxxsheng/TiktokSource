package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.basic.utils.BubbleClickAnalyzeMobHelper;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyByteSyncGeneralBubbleManager;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyDotCacheManager;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralDotManager;
import com.ss.android.ugc.aweme.feed.constants.NearbyDotRemoveEvent;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.struct.BubbleAutoRefreshFeedInfo;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStyle;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralDotStyle;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyTabDotInfo;
import com.ss.ugc.aweme.NearbyBubbleStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c8q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004650c8q {
    public static final int LIZJ(NearbyBubbleStruct nearbyBubbleStruct) {
        if (nearbyBubbleStruct != null) {
            return nearbyBubbleStruct.getTypeSafety();
        }
        return -1;
    }

    public static final NearbyPageType LIZLLL(NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct) {
        NearbyPageType nearbyPageTypeLIZJ;
        if (nearbyGeneralBubbleStruct == null || (nearbyPageTypeLIZJ = C979750bUg.LIZJ(Integer.valueOf(nearbyGeneralBubbleStruct.getPageType()))) == null) {
            nearbyPageTypeLIZJ = NearbyPageType.TAB_NEARBY;
        }
        return C979750bUg.LJFF(nearbyPageTypeLIZJ);
    }

    public static final void LIZ(NearbyTabDotInfo dotInfo) {
        InterfaceC1004980c9N interfaceC1004980c9N;
        Intrinsics.checkNotNullParameter(dotInfo, "dotInfo");
        InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && (interfaceC1004980c9N = (InterfaceC1004980c9N) topTabAbility.getTabAbility(InterfaceC1004980c9N.class)) != null) {
            interfaceC1004980c9N.Hp0(dotInfo);
        }
        C2401111IsM.LIZIZ.LLLLLILLIL().LJIIJJI(true, dotInfo, NearbyPageType.TAB_GROUP_BUY);
    }

    public static final void LJFF(NearbyTabDotInfo nearbyTabDotInfo) {
        NearbyPageType nearbyPageType = NearbyPageType.TAB_GROUP_BUY;
        if (nearbyTabDotInfo != null) {
            if (nearbyTabDotInfo.getDotType() == 1 || nearbyTabDotInfo.getDotType() == 2) {
                if (nearbyTabDotInfo.getDotType() != 0) {
                    nearbyTabDotInfo.setDotType(0);
                }
                C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
                c2401111IsM.LLLLLILLIL().LJIIJJI(true, nearbyTabDotInfo, nearbyPageType);
                c2401111IsM.LLF(999, nearbyPageType);
            }
        }
    }

    public static final void LJI(NearbyGeneralBubbleStruct canTriggerBubble) {
        Intrinsics.checkNotNullParameter(canTriggerBubble, "canTriggerBubble");
        String bubbleId = canTriggerBubble.getBubbleId();
        Integer type = canTriggerBubble.getType();
        if (type != null) {
            int iIntValue = type.intValue();
            NearbyPageType nearbyPageType = NearbyPageType.TAB_GROUP_BUY;
            if (C1003980c7l.LJIIJJI(iIntValue, nearbyPageType)) {
                NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
                if (Intrinsics.areEqual(NearbyGeneralBubbleManager.LJIIJ(nearbyPageType), bubbleId)) {
                    NearbyTabDotInfo nearbyTabDotInfoLJIIIZ = C1003980c7l.LJIIIZ(nearbyPageType);
                    NearbyGeneralBubbleStruct nearbyGeneralBubble = null;
                    String bubbleId2 = null;
                    if (nearbyTabDotInfoLJIIIZ != null) {
                        NearbyGeneralBubbleStruct nearbyGeneralBubble2 = nearbyTabDotInfoLJIIIZ.getNearbyGeneralBubble();
                        if (nearbyGeneralBubble2 != null) {
                            bubbleId2 = nearbyGeneralBubble2.getBubbleId();
                        }
                        NearbyGeneralBubbleManager.LIZIZ(bubbleId2);
                        nearbyGeneralBubble = nearbyTabDotInfoLJIIIZ.getNearbyGeneralBubble();
                    }
                    NearbyDotRemoveEvent nearbyDotRemoveEvent = NearbyDotRemoveEvent.GENERAL_TIME_TASK;
                    NearbyGeneralBubbleManager.LJIILJJIL(nearbyDotRemoveEvent.getValue(), nearbyPageType, nearbyGeneralBubble);
                    NearbyGeneralDotManager nearbyGeneralDotManager = NearbyGeneralDotManager.a;
                    int value = nearbyDotRemoveEvent.getValue();
                    NearbyGeneralBubbleStruct nearbyGeneralBubbleStructLJFF = NearbyGeneralBubbleManager.LJFF(nearbyPageType);
                    nearbyGeneralDotManager.getClass();
                    NearbyGeneralDotManager.LIZLLL(value, nearbyPageType, nearbyGeneralBubbleStructLJFF);
                    CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", "mDotDismissAutoTask: remove dot success!");
                    return;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mDotDismissAutoTask: remove dot failed!taskBubbleType = ");
            sb.append(iIntValue);
            sb.append(",bubbleId = ");
            sb.append(bubbleId);
            sb.append(", lastBubbleId = ");
            NearbyGeneralBubbleManager nearbyGeneralBubbleManager2 = NearbyGeneralBubbleManager.LIZ;
            sb.append(NearbyGeneralBubbleManager.LJIIJ(nearbyPageType));
            CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", StringBuilderCache.release(sb));
        }
    }

    public static final void LIZIZ(NearbyBubbleStruct nearbyBubbleStruct, boolean z, String str) {
        int typeSafety;
        int attributeSafety;
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct;
        C1004930c9I c1004930c9I = new C1004930c9I();
        if (nearbyBubbleStruct != null) {
            typeSafety = nearbyBubbleStruct.getTypeSafety();
        } else {
            typeSafety = -1;
        }
        c1004930c9I.LIZ = typeSafety;
        c1004930c9I.LIZIZ = z;
        c1004930c9I.LIZJ = str;
        if (nearbyBubbleStruct != null) {
            attributeSafety = nearbyBubbleStruct.getAttributeSafety();
        } else {
            attributeSafety = 0;
        }
        c1004930c9I.LJFF = Integer.valueOf(attributeSafety);
        c1004930c9I.LJI = true;
        c1004930c9I.LJII = 1;
        c1004930c9I.LJIIIIZZ = false;
        if (nearbyBubbleStruct != null) {
            nearbyGeneralBubbleStruct = nearbyBubbleStruct.nearbyGeneralBubbleStruct;
        } else {
            nearbyGeneralBubbleStruct = null;
        }
        c1004930c9I.LJIIIZ = nearbyGeneralBubbleStruct;
        C1004750c90.LIZIZ(c1004930c9I.LIZ());
    }

    public static final void LJII(NearbyGeneralBubbleStruct canTriggerBubble, boolean z, AbstractC1007290cD6 reason) {
        Intrinsics.checkNotNullParameter(canTriggerBubble, "canTriggerBubble");
        Intrinsics.checkNotNullParameter(reason, "reason");
        int iIntValue = 0;
        NearbyPageType nearbyPageTypeLJ = C979750bUg.LJ(canTriggerBubble.getPageType(), 0);
        if ((reason instanceof C1005950cAw) && ((C1005950cAw) reason).LIZIZ == 3) {
            NearbyDotCacheManager.LIZJ(canTriggerBubble);
        }
        NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
        NearbyGeneralBubbleManager.LIZJ(nearbyPageTypeLJ);
        C1003980c7l.LJIIZILJ(-1, nearbyPageTypeLJ);
        NearbyGeneralDotManager nearbyGeneralDotManager = NearbyGeneralDotManager.a;
        Integer type = canTriggerBubble.getType();
        if (type != null) {
            iIntValue = type.intValue();
        }
        int attribute = canTriggerBubble.getAttribute();
        nearbyGeneralDotManager.getClass();
        NearbyGeneralDotManager.LJ(iIntValue, false, "reason_dot_not_show_for_frame", z, attribute, canTriggerBubble);
    }

    public static final void LJ(NearbyBubbleStruct nearbyBubbleStruct, NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct, boolean z, String str) {
        int attributeSafety;
        C1004930c9I c1004930c9I = new C1004930c9I();
        c1004930c9I.LIZ = LIZJ(nearbyBubbleStruct);
        c1004930c9I.LIZIZ = z;
        c1004930c9I.LIZJ = str;
        if (nearbyBubbleStruct != null) {
            attributeSafety = nearbyBubbleStruct.getAttributeSafety();
        } else {
            attributeSafety = 0;
        }
        c1004930c9I.LJFF = Integer.valueOf(attributeSafety);
        c1004930c9I.LJIIIZ = nearbyGeneralBubbleStruct;
        C1004750c90.LIZIZ(c1004930c9I.LIZ());
    }

    public static final void LJIIIIZZ(NearbyTabDotInfo nearbyTabDotInfo, NearbyBubbleStruct nearbyBubbleStruct, NearbyGeneralBubbleStruct canTriggerBubble, boolean z, AbstractC1005910cAs result) {
        int iIntValue;
        int iIntValue2;
        int value;
        int i;
        boolean z2;
        int i2;
        NearbyTabDotInfo nearbyTabDotInfo2 = nearbyTabDotInfo;
        NearbyBubbleStruct nearbyBubbleStruct2 = nearbyBubbleStruct;
        Intrinsics.checkNotNullParameter(canTriggerBubble, "canTriggerBubble");
        Intrinsics.checkNotNullParameter(result, "result");
        NearbyPageType nearbyPageTypeLJ = C979750bUg.LJ(canTriggerBubble.getPageType(), 0);
        if (nearbyTabDotInfo2 == null) {
            nearbyTabDotInfo2 = nearbyTabDotInfo;
            NearbyTabDotInfo nearbyTabDotInfo3 = new NearbyTabDotInfo(0, null, 0, "", Long.MAX_VALUE, null, 0, false, null);
            nearbyTabDotInfo2.setDotScene(8);
            nearbyTabDotInfo2.setDotAttribute(0);
            if (canTriggerBubble.getDotStyle() != null) {
                Integer dotStyle = canTriggerBubble.getDotStyle();
                int value2 = NearbyGeneralDotStyle.STYLE_NORMAL.getValue();
                if (dotStyle == null || dotStyle.intValue() != value2) {
                    Integer dotStyle2 = canTriggerBubble.getDotStyle();
                    int value3 = NearbyGeneralDotStyle.STYLE_COUNT.getValue();
                    if (dotStyle2 != null && dotStyle2.intValue() == value3) {
                        i2 = 1;
                    } else {
                        int value4 = NearbyGeneralDotStyle.STYLE_TEXT.getValue();
                        if (dotStyle2 != null && dotStyle2.intValue() == value4) {
                            i2 = 2;
                        } else {
                            i2 = 0;
                        }
                    }
                    nearbyTabDotInfo2.setDotType(i2);
                    nearbyTabDotInfo2.setDotText(canTriggerBubble.getDotText());
                }
            }
            if (canTriggerBubble.getRemoveDotUserChange() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            nearbyTabDotInfo2.setNeedClearWhenUserChange(z2);
            nearbyTabDotInfo2.setNearbyGeneralBubble(canTriggerBubble);
        }
        if (nearbyBubbleStruct2 == null) {
            nearbyBubbleStruct2 = new NearbyBubbleStruct();
            nearbyBubbleStruct2.nearbyTabBubbleText = canTriggerBubble.getBubbleText();
            nearbyBubbleStruct2.nearbyTabBubbleType = canTriggerBubble.getType();
            nearbyBubbleStruct2.nearbyGeneralBubbleStruct = canTriggerBubble;
            Integer style = canTriggerBubble.getStyle();
            if (style != null) {
                value = style.intValue();
            } else {
                value = NearbyGeneralBubbleStyle.STYLE_DEFAULT.getValue();
            }
            nearbyBubbleStruct2.style = value;
            nearbyBubbleStruct2.dotText = canTriggerBubble.getDotText();
            Integer dotStyle3 = canTriggerBubble.getDotStyle();
            int value5 = NearbyGeneralDotStyle.STYLE_COUNT.getValue();
            if (dotStyle3 != null && dotStyle3.intValue() == value5) {
                i = 1;
            } else {
                int value6 = NearbyGeneralDotStyle.STYLE_TEXT.getValue();
                if (dotStyle3 != null && dotStyle3.intValue() == value6) {
                    i = 2;
                } else {
                    i = 0;
                }
            }
            nearbyBubbleStruct2.dotStyle = i;
        }
        LIZ(nearbyTabDotInfo2);
        if ((result instanceof C1005900cAr) && ((C1005900cAr) result).LIZ == 1) {
            nearbyTabDotInfo2.setDotType(0);
            nearbyBubbleStruct2.dotStyle = 0;
        }
        C972830bJW<BubbleClickAnalyzeMobHelper> c972830bJW = BubbleClickAnalyzeMobHelper.LJ;
        BubbleClickAnalyzeMobHelper bubbleClickAnalyzeMobHelperLIZ = C1004100c7x.LIZ(nearbyPageTypeLJ);
        if (bubbleClickAnalyzeMobHelperLIZ != null) {
            Integer type = canTriggerBubble.getType();
            if (type != null) {
                iIntValue2 = type.intValue();
            } else {
                iIntValue2 = -1;
            }
            NearbyBubbleStruct nearbyBubbleStruct3 = new NearbyBubbleStruct();
            nearbyBubbleStruct3.nearbyGeneralBubbleStruct = canTriggerBubble;
            bubbleClickAnalyzeMobHelperLIZ.LIZIZ = System.currentTimeMillis();
            bubbleClickAnalyzeMobHelperLIZ.LIZJ = iIntValue2;
            bubbleClickAnalyzeMobHelperLIZ.LIZLLL = nearbyBubbleStruct3;
        }
        if (canTriggerBubble.getRebootRecoverDot() == 1) {
            NearbyDotCacheManager.LIZIZ(nearbyPageTypeLJ, canTriggerBubble);
        }
        if (!z) {
            C1004880c9D.LIZIZ(nearbyPageTypeLJ);
            Integer type2 = canTriggerBubble.getType();
            if (type2 != null) {
                C983070ba2.LJFF(type2.intValue());
            }
        }
        C1003980c7l.LJIILL(nearbyBubbleStruct2);
        C1003980c7l.LJIILLIIL(-1, nearbyPageTypeLJ);
        nearbyBubbleStruct2.nearbyDotInfo = nearbyTabDotInfo2;
        NewNearbyUndertakeManager.Companion.getClass();
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(nearbyPageTypeLJ);
        if (newNearbyUndertakeManagerLIZ != null) {
            newNearbyUndertakeManagerLIZ.setUndertakeParams(nearbyBubbleStruct2);
        }
        NearbyByteSyncGeneralBubbleManager.LIZIZ(canTriggerBubble);
        C2401111IsM.LIZIZ.LJJ(nearbyPageTypeLJ, nearbyBubbleStruct2.getTypeSafety(), new BubbleAutoRefreshFeedInfo(nearbyBubbleStruct2.getTypeSafety(), false, -1L));
        NearbyGeneralDotManager nearbyGeneralDotManager = NearbyGeneralDotManager.a;
        Integer type3 = canTriggerBubble.getType();
        if (type3 != null) {
            iIntValue = type3.intValue();
        } else {
            iIntValue = 0;
        }
        int attribute = canTriggerBubble.getAttribute();
        nearbyGeneralDotManager.getClass();
        NearbyGeneralDotManager.LJ(iIntValue, true, null, z, attribute, canTriggerBubble);
    }
}
