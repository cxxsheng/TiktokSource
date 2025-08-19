package X;

import com.ss.android.portrait.api.PortraitCenterService;
import com.ss.android.portrait.api.PortraitDataType;
import com.ss.android.portrait.api.PortraitSrcType;
import com.ss.android.portrait.api.PortraitType;
import com.ss.android.ugc.aweme.rank.api.feature.IAdFeatureService;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.12s2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19932312s2 {
    public static final C19932012rz LIZ = new AbstractC19909312oK() { // from class: X.12rz
        public static final /* synthetic */ int b = 0;

        @Override // X.AbstractC19909312oK
        public final ConcurrentHashMap<String, String> LJ() {
            return null;
        }

        @Override // X.AbstractC19909312oK
        public final void LIZIZ() {
        }

        @Override // X.AbstractC19909312oK
        public final boolean LIZ(String str, PortraitType type) {
            Intrinsics.checkNotNullParameter(type, "type");
            if (str == null) {
                return false;
            }
            if ((type == PortraitType.USER || type == PortraitType.ALL) && C19930912ro.LJII(str, PortraitSrcType.AdUserPortrait)) {
                return true;
            }
            if ((type != PortraitType.VIDEO && type != PortraitType.ALL) || !C19930912ro.LJII(str, PortraitSrcType.AdVideoPortrait)) {
                return false;
            }
            return true;
        }

        public static C1760580vo5 LJI(String str, String str2, String str3) {
            boolean zLIZ;
            PortraitDataType portraitDataType;
            JSONObject jSONObjectLIZLLL;
            JSONArray jSONArrayLJ;
            String strLIZIZ;
            IAdFeatureService iAdFeatureService = C19932212s1.LIZ;
            if (iAdFeatureService != null) {
                zLIZ = iAdFeatureService.LIZ(str2, str);
            } else {
                zLIZ = false;
            }
            if (zLIZ) {
                return null;
            }
            PortraitCenterService.LJIIJ.getClass();
            if (!C19929112rW.LIZ().LIZ) {
                portraitDataType = PortraitDataType.UNKNOWN;
            } else {
                C19930912ro.LJ();
                if (str != null) {
                    HashMap<String, HashSet<String>> map = C19930912ro.LJI;
                    portraitDataType = PortraitDataType.BOOL;
                    HashSet<String> hashSet = map.get(portraitDataType.getType());
                    if (hashSet == null || !hashSet.contains(str)) {
                        HashMap<String, HashSet<String>> map2 = C19930912ro.LJI;
                        portraitDataType = PortraitDataType.INT;
                        HashSet<String> hashSet2 = map2.get(portraitDataType.getType());
                        if (hashSet2 == null || !hashSet2.contains(str)) {
                            HashMap<String, HashSet<String>> map3 = C19930912ro.LJI;
                            portraitDataType = PortraitDataType.DOUBLE;
                            HashSet<String> hashSet3 = map3.get(portraitDataType.getType());
                            if (hashSet3 == null || !hashSet3.contains(str)) {
                                portraitDataType = PortraitDataType.STRING;
                            }
                        }
                    }
                } else {
                    portraitDataType = PortraitDataType.UNKNOWN;
                }
            }
            if (portraitDataType != PortraitDataType.INT && portraitDataType != PortraitDataType.DOUBLE) {
                InterfaceC19932112s0 dolphinFeaturesService = C13EC.LIZIZ.getDolphinFeaturesService();
                if (dolphinFeaturesService != null && (strLIZIZ = dolphinFeaturesService.LIZIZ(str, str3)) != null && !Intrinsics.areEqual(strLIZIZ, "")) {
                    return new C1760580vo5(strLIZIZ);
                }
            } else {
                InterfaceC19932112s0 dolphinFeaturesService2 = C13EC.LIZIZ.getDolphinFeaturesService();
                if (dolphinFeaturesService2 != null) {
                    float fLJIIIIZZ = dolphinFeaturesService2.LJIIIIZZ(str, str3);
                    if (fLJIIIIZZ != -1.0f) {
                        return new C1760580vo5(Float.valueOf(fLJIIIIZZ));
                    }
                }
            }
            InterfaceC19932112s0 dolphinFeaturesService3 = C13EC.LIZIZ.getDolphinFeaturesService();
            if (dolphinFeaturesService3 != null && (jSONArrayLJ = dolphinFeaturesService3.LJ(str, str3)) != null) {
                return new C1760580vo5(jSONArrayLJ);
            }
            InterfaceC19932112s0 dolphinFeaturesService4 = C13EC.LIZIZ.getDolphinFeaturesService();
            if (dolphinFeaturesService4 == null || (jSONObjectLIZLLL = dolphinFeaturesService4.LIZLLL(str, str3)) == null) {
                return null;
            }
            return new C1760580vo5(jSONObjectLIZLLL);
        }

        @Override // X.AbstractC19909312oK
        public final C1760580vo5 LIZJ(PortraitType type, String str, String str2, JSONObject jSONObject) {
            String string;
            Intrinsics.checkNotNullParameter(type, "type");
            C1760580vo5 c1760580vo5LJI = null;
            if (str == null) {
                return null;
            }
            if ((type != PortraitType.USER && type != PortraitType.ALL) || !C19930912ro.LJII(str, PortraitSrcType.AdUserPortrait) || (c1760580vo5LJI = LJI(str, str2, null)) == null) {
                if ((type == PortraitType.VIDEO || type == PortraitType.ALL) && C19930912ro.LJII(str, PortraitSrcType.AdVideoPortrait) && jSONObject != null) {
                    Object objOpt = jSONObject.opt("item_id");
                    if ((objOpt != null || (objOpt = jSONObject.opt("aweme_id")) != null || (jSONObject != null && (objOpt = jSONObject.opt("group_id")) != null)) && (string = objOpt.toString()) != null) {
                        return LJI(str, str2, string);
                    }
                    return c1760580vo5LJI;
                }
                return c1760580vo5LJI;
            }
            return c1760580vo5LJI;
        }
    };
}
