package X;

import O.O;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.bytedance.locallife.aweme.groupon.container.impl.model.ditoprotocol.GrouponNode;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bKz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C973740bKz {
    public static final C976630bPe LIZ(GrouponNode grouponNode) {
        Object obj;
        String str;
        Map mutableMap;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(grouponNode, "<this>");
        String str4 = null;
        if (grouponNode.LJIIIIZZ()) {
            if (grouponNode.LIZ() == null) {
                return new C976630bPe(0, null, null, null, null, null, null, null, null, null, null);
            }
            C976630bPe c976630bPe = (C976630bPe) C973380bKP.LIZIZ(grouponNode.LIZJ(), C976630bPe.class);
            if (c976630bPe != null) {
                c976630bPe.LJIILIIL(grouponNode.LJFF());
                c976630bPe.LJIIL(grouponNode.LIZLLL());
                Map<String, String> mapLJI = grouponNode.LJI();
                if (mapLJI != null) {
                    str3 = mapLJI.get("url");
                } else {
                    str3 = null;
                }
                c976630bPe.LJIIJJI(str3);
                NearbyC2DynamicCard nearbyC2DynamicCardLIZIZ = c976630bPe.LIZIZ();
                if (nearbyC2DynamicCardLIZIZ == null) {
                    return c976630bPe;
                }
                Map<String, String> mapLJI2 = grouponNode.LJI();
                if (mapLJI2 != null) {
                    str4 = mapLJI2.get("url");
                }
                nearbyC2DynamicCardLIZIZ.setSchema(str4);
                return c976630bPe;
            }
            return new C976630bPe(0, null, null, null, null, null, null, null, null, null, null);
        }
        if (grouponNode.LIZ() == null) {
            return new C976630bPe(0, null, null, null, null, null, null, null, null, null, null);
        }
        Map<String, Object> mapLIZ = grouponNode.LIZ();
        if (mapLIZ != null) {
            obj = mapLIZ.get("aweme_info");
        } else {
            obj = null;
        }
        System.currentTimeMillis();
        C973970bLM c973970bLM = C973960bLL.LIZ;
        if (obj != null && (obj instanceof String)) {
            Map<String, Object> mapLIZ2 = grouponNode.LIZ();
            if (mapLIZ2 != null) {
                mutableMap = MapsKt__MapsKt.toMutableMap(mapLIZ2);
                mutableMap.remove("aweme_info");
            } else {
                mutableMap = null;
            }
            String strLJIIIIZZ = C021S.LJIIIIZZ(mutableMap);
            System.currentTimeMillis();
            Object objLIZ = C021T.LIZ(strLJIIIIZZ, C976630bPe.class);
            C976630bPe c976630bPe2 = (C976630bPe) objLIZ;
            if (c976630bPe2 != null) {
                c976630bPe2.LJIILIIL(grouponNode.LJFF());
                c976630bPe2.LJIIL(grouponNode.LIZLLL());
                Map<String, String> mapLJI3 = grouponNode.LJI();
                if (mapLJI3 != null) {
                    str2 = mapLJI3.get("url");
                } else {
                    str2 = null;
                }
                c976630bPe2.LJIIJJI(str2);
                NearbyC2DynamicCard nearbyC2DynamicCardLIZIZ2 = c976630bPe2.LIZIZ();
                if (nearbyC2DynamicCardLIZIZ2 != null) {
                    Map<String, String> mapLJI4 = grouponNode.LJI();
                    if (mapLJI4 != null) {
                        str4 = mapLJI4.get("url");
                    }
                    nearbyC2DynamicCardLIZIZ2.setSchema(str4);
                }
                c976630bPe2.LJIIJ((Aweme) C021T.LIZ((String) obj, Aweme.class));
            }
            Intrinsics.checkNotNullExpressionValue(objLIZ, "also(...)");
            return c976630bPe2;
        }
        String strLJIIIIZZ2 = C021S.LJIIIIZZ(grouponNode.LIZ());
        System.currentTimeMillis();
        Object objLIZ2 = C021T.LIZ(strLJIIIIZZ2, C976630bPe.class);
        C976630bPe c976630bPe3 = (C976630bPe) objLIZ2;
        if (c976630bPe3 != null) {
            c976630bPe3.LJIILIIL(grouponNode.LJFF());
            c976630bPe3.LJIIL(grouponNode.LIZLLL());
            Map<String, String> mapLJI5 = grouponNode.LJI();
            if (mapLJI5 != null) {
                str = mapLJI5.get("url");
            } else {
                str = null;
            }
            c976630bPe3.LJIIJJI(str);
            NearbyC2DynamicCard nearbyC2DynamicCardLIZIZ3 = c976630bPe3.LIZIZ();
            if (nearbyC2DynamicCardLIZIZ3 != null) {
                Map<String, String> mapLJI6 = grouponNode.LJI();
                if (mapLJI6 != null) {
                    str4 = mapLJI6.get("url");
                }
                nearbyC2DynamicCardLIZIZ3.setSchema(str4);
            }
        }
        Intrinsics.checkNotNull(objLIZ2);
        return c976630bPe3;
    }

    public static final Object LIZIZ(String key, Map map, Type type) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(type, "type");
        Object obj = map.get(key);
        Object objFromJson = null;
        if (obj == null) {
            return null;
        }
        try {
            objFromJson = GsonProtectorUtils.fromJson(C021T.LIZIZ(), C021S.LJIIIIZZ(obj), type);
            return objFromJson;
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.con.im.mo.gro28", "obttyp1ob", "java/lang/IllegalStateException", ProfileManager.VERSION);
            CrashlyticsWrapper.log("GrouponDataParserTask", O.C("obtain raw object error: ", Log.getStackTraceString(e)));
            return objFromJson;
        }
    }
}
