package X;

import com.bytedance.android.ad.rifle.bridge.v1.LocalPhoneNoMethod;
import com.bytedance.ies.xbridge.XBridge;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0pQ8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1515090pQ8 {
    @JvmStatic
    public static void LIZ() {
        XBridge xBridge = XBridge.INSTANCE;
        XBridgePlatformType xBridgePlatformType = XBridgePlatformType.ALL;
        xBridge.registerMethod(C1515040pQ3.class, xBridgePlatformType, "RIFLE_AD_LITE_X_BRIDGE_NAME_SPACE");
        xBridge.registerMethod(C1513020pMn.class, xBridgePlatformType, "RIFLE_AD_LITE_X_BRIDGE_NAME_SPACE");
        xBridge.registerMethod(C1541990q7W.class, xBridgePlatformType, "RIFLE_AD_LITE_X_BRIDGE_NAME_SPACE");
        xBridge.registerMethod(LocalPhoneNoMethod.class, xBridgePlatformType, "RIFLE_AD_LITE_X_BRIDGE_NAME_SPACE");
        xBridge.registerMethod(C1509730pHU.class, xBridgePlatformType, "RIFLE_AD_LITE_X_BRIDGE_NAME_SPACE");
        xBridge.registerMethod(C1513920pOF.class, xBridgePlatformType, "RIFLE_AD_LITE_X_BRIDGE_NAME_SPACE");
        xBridge.registerMethod(C535830Kt8.class, xBridgePlatformType, "RIFLE_AD_LITE_X_BRIDGE_NAME_SPACE");
        xBridge.registerMethod(C535810Kt6.class, xBridgePlatformType, "RIFLE_AD_LITE_X_BRIDGE_NAME_SPACE");
        xBridge.registerMethod(C1516030pRe.class, XBridgePlatformType.LYNX, "RIFLE_AD_LITE_X_BRIDGE_NAME_SPACE");
        Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{C1515350pQY.class, C1515280pQR.class, C1515380pQb.class, C1515660pR3.class, C1515650pR2.class, C1515630pR0.class, C1515310pQU.class, C1515340pQX.class, C1513840pO7.class, C1515320pQV.class, C1515290pQS.class, C1515300pQT.class, C1515330pQW.class}).iterator();
        while (it.hasNext()) {
            XBridge.INSTANCE.registerMethod((Class) it.next(), XBridgePlatformType.ALL, "RIFLE_AD_LITE_X_BRIDGE_NAME_SPACE");
        }
        Iterator it2 = CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{C1515320pQV.class, C1515290pQS.class, C1515300pQT.class, C1515330pQW.class}).iterator();
        while (it2.hasNext()) {
            XBridge.INSTANCE.registerMethod((Class) it2.next(), XBridgePlatformType.ALL, "RIFLE_AD_LITE_X_BRIDGE_NAME_SPACE_NG");
        }
        XBridge xBridge2 = XBridge.INSTANCE;
        XBridgePlatformType xBridgePlatformType2 = XBridgePlatformType.ALL;
        xBridge2.registerMethod(C1515060pQ5.class, xBridgePlatformType2, "RIFLE_AD_LITE_X_BRIDGE_NAME_SPACE");
        xBridge2.registerMethod(C1541120q67.class, xBridgePlatformType2, "RIFLE_AD_LITE_X_BRIDGE_NAME_SPACE");
        xBridge2.registerMethod(C1515260pQP.class, xBridgePlatformType2, "RIFLE_AD_LITE_X_BRIDGE_NAME_SPACE");
        xBridge2.registerMethod(C1515060pQ5.class, xBridgePlatformType2, "RIFLE_AD_LITE_X_BRIDGE_NAME_SPACE_NG");
        xBridge2.registerMethod(C1541120q67.class, xBridgePlatformType2, "RIFLE_AD_LITE_X_BRIDGE_NAME_SPACE_NG");
        xBridge2.registerMethod(C1515260pQP.class, xBridgePlatformType2, "RIFLE_AD_LITE_X_BRIDGE_NAME_SPACE_NG");
    }
}
