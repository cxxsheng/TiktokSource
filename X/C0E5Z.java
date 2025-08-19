package X;

import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.common.init.YataSDK;
import com.bytedance.android.ec.yata.common.protocol.Strategy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;

/* renamed from: X.0E5Z, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E5Z implements C0E3X<C0E5Z> {
    public transient List<String> LIZ;

    @SerializedName("extend_block")
    public final Boolean LIZIZ;

    @SerializedName("node_name")
    public final String LIZJ;

    @SerializedName("type")
    public final String LIZLLL;

    @SerializedName("position")
    public final String LJ;

    @SerializedName("is_async_host")
    public final Boolean LJFF;

    @SerializedName("is_passive_change")
    public final Boolean LJI;

    @SerializedName("collection_params")
    public final String LJII;

    @SerializedName("dynamic_features")
    public final Map<String, Object> LJIIIIZZ;

    @SerializedName("placeholder_type")
    public final String LJIIIZ;

    public final Object[] LJI() {
        return new Object[]{this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0E5Z) {
            return CheckNpe.checkEqual(((C0E5Z) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Features:%s,%s,%s,%s,%s,%s,%s,%s,%s", LJI());
    }

    public final Boolean LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public final String LJIIIIZZ() {
        return this.LIZLLL;
    }

    public final Boolean LJIIIZ() {
        return this.LJFF;
    }

    public final Boolean LJIILLIIL() {
        return this.LJI;
    }

    public final String LJII() {
        String str = this.LJ;
        if (str == null) {
            return "body";
        }
        return str;
    }

    public final boolean LJIIZILJ() {
        return Intrinsics.areEqual(this.LJIIIZ, "ignore");
    }

    public C0E5Z() {
        this(Boolean.FALSE, null, null, null, Boolean.FALSE, Boolean.FALSE, null, null, null);
    }

    public final C0E5Z LIZ() {
        return new C0E5Z(this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ);
    }

    public final List<String> LIZIZ() {
        Object obj;
        boolean z;
        if (this.LIZ == null) {
            try {
                String str = this.LJII;
                if (str == null) {
                    str = "[]";
                }
                JSONArray jSONArray = new JSONArray(str);
                ArrayList arrayList = new ArrayList();
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    String path = jSONArray.optString(i);
                    if (path != null && !StringsKt__StringsKt.isBlank(path)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        Intrinsics.checkExpressionValueIsNotNull(path, "path");
                        arrayList.add(path);
                    }
                }
                Result.m1866constructorimpl(arrayList);
                obj = arrayList;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.y.com.pro12.dat.Features", "getCollectionParamList$yata_store_release", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
            boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
            Object obj2 = obj;
            if (zM1872isFailureimpl) {
                obj2 = null;
            }
            List<String> listEmptyList = (List) obj2;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            this.LIZ = listEmptyList;
        }
        List<String> list = this.LIZ;
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    @Override // X.C0E3X
    public final Map<String, Object> LIZLLL() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("extend_block", this.LIZIZ), TuplesKt.to("node_name", this.LIZJ), TuplesKt.to("type", this.LIZLLL), TuplesKt.to("position", this.LJ), TuplesKt.to("is_async_host", this.LJFF), TuplesKt.to("is_passive_change", this.LJI), TuplesKt.to("collection_params", this.LJII), TuplesKt.to("dynamic_features", this.LJIIIIZZ), TuplesKt.to("placeholder_type", this.LJIIIZ));
    }

    @Override // X.C0E3X
    public final /* bridge */ /* synthetic */ C0E5Z LIZJ(int i) {
        return LIZ();
    }

    @Deprecated(message = "OnlyFor V1 动画")
    public final boolean LJIIJJI(YaTaInstance yaTaInstance) {
        Object obj;
        Map mapLJI;
        Map mapLJI2;
        Map<String, Object> map = this.LJIIIIZZ;
        Object obj2 = null;
        if (map != null && (mapLJI = C02GR.LJI("animation", map)) != null && (mapLJI2 = C02GR.LJI("appearing", mapLJI)) != null) {
            obj = mapLJI2.get("enable");
        } else {
            obj = null;
        }
        if (obj instanceof Boolean) {
            obj2 = obj;
        }
        boolean zAreEqual = Intrinsics.areEqual(obj2, Boolean.TRUE);
        if (!zAreEqual) {
            yaTaInstance.getClass();
            YataSDK.INSTANCE.getClass();
            YataSDK.LIZIZ();
            return false;
        }
        return zAreEqual;
    }

    @Deprecated(message = "OnlyFor V1 动画")
    public final boolean LJIILJJIL(YaTaInstance yaTaInstance) {
        Object obj;
        Map mapLJI;
        Map mapLJI2;
        Map<String, Object> map = this.LJIIIIZZ;
        Object obj2 = null;
        if (map != null && (mapLJI = C02GR.LJI("animation", map)) != null && (mapLJI2 = C02GR.LJI("disappearing", mapLJI)) != null) {
            obj = mapLJI2.get("enable");
        } else {
            obj = null;
        }
        if (obj instanceof Boolean) {
            obj2 = obj;
        }
        boolean zAreEqual = Intrinsics.areEqual(obj2, Boolean.TRUE);
        if (!zAreEqual) {
            yaTaInstance.getClass();
            YataSDK.INSTANCE.getClass();
            YataSDK.LIZIZ();
            return false;
        }
        return zAreEqual;
    }

    public final boolean LJIIL(IYaTaInstance iYaTaInstance, Strategy strategy, String str) {
        Map mapLJI;
        Map mapLJI2;
        if (strategy != null) {
            Map<String, Object> map = this.LJIIIIZZ;
            if (map != null && (mapLJI2 = C02GR.LJI("animation", map)) != null) {
                mapLJI = C02GR.LJI("appearing", mapLJI2);
            } else {
                mapLJI = null;
            }
            if (LJIIJ(strategy, str, mapLJI)) {
                return true;
            }
            YataSDK yataSDK = YataSDK.INSTANCE;
            yataSDK.getClass();
            if (YataSDK.LIZIZ()) {
                iYaTaInstance.getClass();
                yataSDK.getClass();
                YataSDK.LIZIZ();
                return false;
            }
            return false;
        }
        return false;
    }

    public final boolean LJIILIIL(IYaTaInstance iYaTaInstance, Strategy strategy, String str) {
        Map mapLJI;
        Map mapLJI2;
        if (strategy != null) {
            Map<String, Object> map = this.LJIIIIZZ;
            if (map != null && (mapLJI2 = C02GR.LJI("animation", map)) != null) {
                mapLJI = C02GR.LJI("changing", mapLJI2);
            } else {
                mapLJI = null;
            }
            if (LJIIJ(strategy, str, mapLJI)) {
                return true;
            }
            YataSDK.INSTANCE.getClass();
            if (YataSDK.LIZIZ()) {
                iYaTaInstance.getClass();
                YataSDK.LIZIZ();
                return false;
            }
            return false;
        }
        return false;
    }

    public final boolean LJIILL(IYaTaInstance iYaTaInstance, Strategy strategy, String str) {
        Map mapLJI;
        Map mapLJI2;
        if (strategy != null) {
            Map<String, Object> map = this.LJIIIIZZ;
            if (map != null && (mapLJI2 = C02GR.LJI("animation", map)) != null) {
                mapLJI = C02GR.LJI("disappearing", mapLJI2);
            } else {
                mapLJI = null;
            }
            if (LJIIJ(strategy, str, mapLJI)) {
                return true;
            }
            YataSDK yataSDK = YataSDK.INSTANCE;
            yataSDK.getClass();
            if (YataSDK.LIZIZ()) {
                iYaTaInstance.getClass();
                yataSDK.getClass();
                YataSDK.LIZIZ();
                return false;
            }
            return false;
        }
        return false;
    }

    public static boolean LJIIJ(Strategy strategy, String str, Map map) {
        Object obj;
        if (map != null) {
            Object obj2 = map.get("enable");
            if (!(obj2 instanceof Boolean)) {
                obj2 = null;
            }
            Boolean bool = (Boolean) obj2;
            if (bool == null || !bool.booleanValue()) {
                return false;
            }
            Object obj3 = map.get("conditions");
            if (!(obj3 instanceof List)) {
                obj3 = null;
            }
            List<Map> list = (List) obj3;
            if (list == null || list.isEmpty()) {
                return true;
            }
            for (Map map2 : list) {
                if (map2 != null) {
                    obj = map2.get("source");
                } else {
                    obj = null;
                }
                if (!(obj instanceof String)) {
                    obj = null;
                }
                if (Intrinsics.areEqual(obj, strategy.getMode())) {
                    Object obj4 = map2.get("triggers");
                    if (!(obj4 instanceof List)) {
                        obj4 = null;
                    }
                    List list2 = (List) obj4;
                    if (list2 != null) {
                        for (Object obj5 : list2) {
                            if (Intrinsics.areEqual(obj5, "*")) {
                                return true;
                            }
                            if (Intrinsics.areEqual(obj5, str) && obj5 != null) {
                                return true;
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return false;
    }

    public C0E5Z(Boolean bool, String str, String str2, String str3, Boolean bool2, Boolean bool3, String str4, Map<String, ? extends Object> map, String str5) {
        this.LIZIZ = bool;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = bool2;
        this.LJI = bool3;
        this.LJII = str4;
        this.LJIIIIZZ = map;
        this.LJIIIZ = str5;
    }
}
