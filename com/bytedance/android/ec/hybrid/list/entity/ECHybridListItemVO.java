package com.bytedance.android.ec.hybrid.list.entity;

import X.C589790Mxy;
import X.C589800Mxz;
import X.C589820My1;
import android.text.TextUtils;
import com.bytedance.android.ec.hybrid.card.api.ECLynxSsrParam;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridItemDataShrinkHelper;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListItemAction;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECItemCardDigest;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECNAMallCardExtra;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtil;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS190S1100000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ECHybridListItemVO implements Cloneable {
    public static final C589790Mxy U = new Object() { // from class: X.0Mxy
    };
    public static final boolean V;
    public static final boolean W;

    /* renamed from: X, reason: collision with root package name */
    public static final boolean f5303X;

    /* renamed from: Y, reason: collision with root package name */
    public static final boolean f5304Y;
    public Long A;
    public Long B;
    public C589820My1 C;
    public boolean G;
    public int H;

    /* renamed from: J, reason: collision with root package name */
    public C589800Mxz f5305J;
    public long K;
    public long L;
    public Long M;
    public volatile ECHybridShrinkDataHolder N;

    /* renamed from: O, reason: collision with root package name */
    public volatile String f5306O;
    public transient Object P;
    public transient boolean Q;
    public transient Map<String, Object> R;
    public List<ECHybridListItemAction> S;
    public volatile Object T;
    public Integer a;
    public Integer b;
    public Integer c;
    public String d;
    public ECHybridShrinkDataHolder e;
    public Boolean f;
    public String g;
    public ECHybridShrinkDataHolder h;
    public Boolean i;
    public Object j;
    public boolean k;
    public Integer l;

    /* renamed from: m, reason: collision with root package name */
    public ECTrackDataVO f5307m;
    public List<String> o;
    public String p;
    public ECHybridShrinkDataHolder r;
    public ECNAMallCardExtra s;

    /* renamed from: t, reason: collision with root package name */
    public ECItemCardDigest f5308t;
    public ECLynxSsrParam u;
    public boolean v;
    public boolean w;
    public Integer x;
    public Integer y;
    public String z;
    public ECItemOperationType n = ECItemOperationType.NONE;
    public final List<String> q = new ArrayList();
    public final HashMap<String, Object> D = new HashMap<>();
    public Boolean E = Boolean.FALSE;
    public final Lazy F = LazyKt__LazyJVMKt.lazy((ECHybridListItemVO$itemExtraStringData$2) new Function0<List<String>>() { // from class: com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO$itemExtraStringData$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<String> invoke() {
            return new ArrayList();
        }
    });
    public boolean I = true;

    public final Integer getDataItemType() {
        return this.b;
    }

    public final boolean getFirstBind() {
        return this.I;
    }

    public final String getItemId() {
        return this.d;
    }

    public final Integer getItemType() {
        return this.c;
    }

    public final ECItemOperationType getOperationType() {
        return this.n;
    }

    public final ECTrackDataVO getTrackData() {
        return this.f5307m;
    }

    public final List<String> LJII() {
        return (List) this.F.getValue();
    }

    public final ECNAMallCardExtra LIZJ() {
        ECNAMallCardExtra eCNAMallCardExtra;
        if (f5304Y) {
            ECHybridShrinkDataHolder eCHybridShrinkDataHolder = this.r;
            Object objLIZ = null;
            if (eCHybridShrinkDataHolder != null) {
                objLIZ = eCHybridShrinkDataHolder.LIZ();
            }
            if (!(objLIZ instanceof ECNAMallCardExtra) || (eCNAMallCardExtra = (ECNAMallCardExtra) objLIZ) == null) {
                return this.s;
            }
            return eCNAMallCardExtra;
        }
        return this.s;
    }

    public final String LJIIIIZZ() {
        String str;
        if (W) {
            ECHybridShrinkDataHolder eCHybridShrinkDataHolder = this.e;
            Object objLIZ = null;
            if (eCHybridShrinkDataHolder != null) {
                objLIZ = eCHybridShrinkDataHolder.LIZ();
            }
            if (!(objLIZ instanceof String) || (str = (String) objLIZ) == null) {
                return this.g;
            }
            return str;
        }
        return this.g;
    }

    public final String LJIIIZ() {
        String str;
        if (V) {
            ECHybridShrinkDataHolder eCHybridShrinkDataHolder = this.N;
            Object objLIZ = null;
            if (eCHybridShrinkDataHolder != null) {
                objLIZ = eCHybridShrinkDataHolder.LIZ();
            }
            if (!(objLIZ instanceof String) || (str = (String) objLIZ) == null) {
                return this.f5306O;
            }
            return str;
        }
        return this.f5306O;
    }

    public final Object getItemData() {
        Object objLIZ;
        if (f5303X) {
            ECHybridShrinkDataHolder eCHybridShrinkDataHolder = this.h;
            if (eCHybridShrinkDataHolder == null || (objLIZ = eCHybridShrinkDataHolder.LIZ()) == null) {
                return this.j;
            }
            return objLIZ;
        }
        return this.j;
    }

    public final Integer getSpanSize() {
        Integer num = this.a;
        if (num != null) {
            Intrinsics.checkNotNull(num);
            if (num.intValue() > 0) {
                return this.a;
            }
        }
        return 1;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Mxy] */
    static {
        ECHybridItemDataShrinkHelper.LIZLLL.getClass();
        V = ECHybridItemDataShrinkHelper.Companion.LIZLLL("recommendInfo");
        W = ECHybridItemDataShrinkHelper.Companion.LIZLLL("rawItemData");
        f5303X = ECHybridItemDataShrinkHelper.Companion.LIZLLL("itemData");
        f5304Y = ECHybridItemDataShrinkHelper.Companion.LIZLLL(MiPushMessage.KEY_EXTRA);
    }

    public final boolean LJIIJJI() {
        ECHybridShrinkDataHolder eCHybridShrinkDataHolder;
        ECHybridShrinkDataHolder eCHybridShrinkDataHolder2;
        ECHybridShrinkDataHolder eCHybridShrinkDataHolder3;
        ECHybridShrinkDataHolder eCHybridShrinkDataHolder4 = this.e;
        if ((eCHybridShrinkDataHolder4 == null || eCHybridShrinkDataHolder4.LIZIZ()) && (((eCHybridShrinkDataHolder = this.h) == null || eCHybridShrinkDataHolder.LIZIZ()) && (((eCHybridShrinkDataHolder2 = this.N) == null || eCHybridShrinkDataHolder2.LIZIZ()) && ((eCHybridShrinkDataHolder3 = this.r) == null || eCHybridShrinkDataHolder3.LIZIZ())))) {
            return true;
        }
        return false;
    }

    public final boolean LJIILIIL() {
        Boolean bool = this.f;
        if (bool != null && this.i != null) {
            Intrinsics.checkNotNull(bool);
            if (bool.booleanValue()) {
                Boolean bool2 = this.i;
                Intrinsics.checkNotNull(bool2);
                if (bool2.booleanValue()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        if (TextUtils.isEmpty(LJIIIIZZ()) && getItemData() == null) {
            return true;
        }
        return false;
    }

    public final String LIZIZ() {
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        String recommendInfo;
        String strLJIIIZ;
        boolean z;
        boolean z2 = V;
        JSONObject jSONObject = null;
        boolean z3 = true;
        if (z2 && (strLJIIIZ = LJIIIZ()) != null) {
            if (strLJIIIZ.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                strLJIIIZ = null;
            }
            if (strLJIIIZ != null) {
                return strLJIIIZ;
            }
        }
        ECNAMallCardExtra eCNAMallCardExtraLIZJ = LIZJ();
        if (eCNAMallCardExtraLIZJ != null && (recommendInfo = eCNAMallCardExtraLIZJ.getRecommendInfo()) != null) {
            if (recommendInfo.length() <= 0) {
                z3 = false;
            }
            if (z3) {
                if (z2) {
                    LJIJJ(recommendInfo);
                }
                return recommendInfo;
            }
        }
        String strLJIIIZ2 = LJIIIZ();
        if (strLJIIIZ2 != null) {
            return strLJIIIZ2;
        }
        try {
            String strLJIIIIZZ = LJIIIIZZ();
            if (strLJIIIIZZ != null && (jSONObjectOptJSONObject = (jSONObject = new JSONObject(strLJIIIIZZ)).optJSONObject(MiPushMessage.KEY_EXTRA)) != null && (strOptString = jSONObjectOptJSONObject.optString("recommend_info")) != null) {
                LJIJJ(strOptString);
            }
            Result.m1866constructorimpl(jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.hy.lis.ent1.ech5", "ext19rci", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return LJIIIZ();
    }

    public final HashMap<String, Object> LJFF() {
        Map map;
        if (V) {
            Object obj = this.D.get("ec_lynx_props_extra");
            if ((obj instanceof Map) && (map = (Map) obj) != null && !map.isEmpty() && !map.containsKey("recommend_info") && LIZIZ() != null) {
                HashMap<String, Object> map2 = new HashMap<>(this.D);
                HashMap map3 = new HashMap(map);
                map3.put("recommend_info", LIZIZ());
                map2.put("ec_lynx_props_extra", map3);
                return map2;
            }
            return this.D;
        }
        return this.D;
    }

    public final Map<String, Object> getItemDataInMap() {
        Object objCreateFailure;
        Map<String, Object> map = this.R;
        if (map == null && !this.Q) {
            String strLJIIIIZZ = LJIIIIZZ();
            if (strLJIIIIZZ != null) {
                try {
                    objCreateFailure = TypeIntrinsics.asMutableMap(ECHybridGsonUtil.INSTANCE.getGson().fromJson(strLJIIIIZZ, Map.class));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.hy.lis.ent1.ech5", "gitdinma", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                Map<String, Object> map2 = (Map) objCreateFailure;
                this.R = map2;
                if (map2 != null) {
                    map2.putAll(LJFF());
                }
            }
            this.Q = true;
            return this.R;
        }
        if (map != null) {
            map.putAll(LJFF());
        }
        return this.R;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final ECHybridListItemVO clone() {
        ECTrackDataVO eCTrackDataVOLIZ;
        C589820My1 c589820My1LIZ;
        ECHybridListItemVO eCHybridListItemVO = new ECHybridListItemVO();
        eCHybridListItemVO.a = getSpanSize();
        eCHybridListItemVO.b = this.b;
        eCHybridListItemVO.c = this.c;
        eCHybridListItemVO.d = this.d;
        eCHybridListItemVO.LJIIZILJ(LJIIIIZZ());
        eCHybridListItemVO.setItemData(getItemData());
        eCHybridListItemVO.k = this.k;
        eCHybridListItemVO.l = this.l;
        ECTrackDataVO eCTrackDataVO = this.f5307m;
        C589800Mxz c589800MxzLIZ = null;
        if (eCTrackDataVO != null) {
            eCTrackDataVOLIZ = eCTrackDataVO.clone();
        } else {
            eCTrackDataVOLIZ = null;
        }
        eCHybridListItemVO.f5307m = eCTrackDataVOLIZ;
        if (eCTrackDataVOLIZ != null) {
            List<ECExposureDataVO> exposureData = eCTrackDataVOLIZ.getExposureData();
            if (exposureData != null) {
                for (ECExposureDataVO eCExposureDataVO : exposureData) {
                    eCExposureDataVO.getClass();
                    eCExposureDataVO.e = eCHybridListItemVO;
                }
            }
            List<ECExposureDataVO> list = eCTrackDataVOLIZ.e;
            if (list != null) {
                for (ECExposureDataVO eCExposureDataVO2 : list) {
                    eCExposureDataVO2.getClass();
                    eCExposureDataVO2.e = eCHybridListItemVO;
                }
            }
        }
        eCHybridListItemVO.n = this.n;
        eCHybridListItemVO.o = this.o;
        ((ArrayList) eCHybridListItemVO.q).addAll(this.q);
        ECHybridGsonUtil eCHybridGsonUtil = ECHybridGsonUtil.INSTANCE;
        eCHybridListItemVO.LJIILL((ECNAMallCardExtra) GsonProtectorUtils.fromJson(eCHybridGsonUtil.getGson(), ECHybridGsonUtilKt.toJSONString(LIZJ()), ECNAMallCardExtra.class));
        eCHybridListItemVO.u = (ECLynxSsrParam) GsonProtectorUtils.fromJson(eCHybridGsonUtil.getGson(), ECHybridGsonUtilKt.toJSONString(this.u), ECLynxSsrParam.class);
        eCHybridListItemVO.v = this.v;
        eCHybridListItemVO.w = this.w;
        eCHybridListItemVO.x = this.x;
        eCHybridListItemVO.y = this.y;
        eCHybridListItemVO.z = this.z;
        eCHybridListItemVO.A = this.A;
        eCHybridListItemVO.B = this.B;
        C589820My1 c589820My1 = this.C;
        if (c589820My1 != null) {
            c589820My1LIZ = c589820My1.clone();
        } else {
            c589820My1LIZ = null;
        }
        eCHybridListItemVO.C = c589820My1LIZ;
        for (Map.Entry<String, Object> entry : LJFF().entrySet()) {
            eCHybridListItemVO.LJFF().put(entry.getKey(), entry.getValue());
        }
        eCHybridListItemVO.E = this.E;
        Iterator<T> it = LJII().iterator();
        while (it.hasNext()) {
            eCHybridListItemVO.LJII().add(it.next());
        }
        eCHybridListItemVO.G = this.G;
        eCHybridListItemVO.H = this.H;
        eCHybridListItemVO.I = this.I;
        C589800Mxz c589800Mxz = this.f5305J;
        if (c589800Mxz != null) {
            c589800MxzLIZ = c589800Mxz.clone();
        }
        eCHybridListItemVO.f5305J = c589800MxzLIZ;
        eCHybridListItemVO.K = this.K;
        eCHybridListItemVO.L = this.L;
        eCHybridListItemVO.M = this.M;
        return eCHybridListItemVO;
    }

    public final void setAutoPlay(boolean z) {
        this.k = z;
    }

    public final void setItemId(String str) {
        this.d = str;
    }

    public final void setItemType(Integer num) {
        this.c = num;
    }

    public final void setOperationPaths(List<String> list) {
        this.o = list;
    }

    public final void setSpanSize(Integer num) {
        this.a = num;
    }

    public final void setOperationType(ECItemOperationType eCItemOperationType) {
        Intrinsics.checkNotNullParameter(eCItemOperationType, "<set-?>");
        this.n = eCItemOperationType;
    }

    public final void LJIILL(ECNAMallCardExtra eCNAMallCardExtra) {
        if (f5304Y) {
            ECHybridShrinkDataHolder eCHybridShrinkDataHolder = this.r;
            if (eCHybridShrinkDataHolder == null) {
                this.r = new ECHybridShrinkDataHolder(eCNAMallCardExtra, new ALambdaS190S1100000_14(MiPushMessage.KEY_EXTRA, this, 2), null, null);
                return;
            } else {
                eCHybridShrinkDataHolder.LIZJ(eCNAMallCardExtra);
                return;
            }
        }
        this.s = eCNAMallCardExtra;
    }

    public final void LJIIZILJ(String str) {
        boolean z;
        if (W) {
            ECHybridShrinkDataHolder eCHybridShrinkDataHolder = this.e;
            if (eCHybridShrinkDataHolder == null) {
                this.e = new ECHybridShrinkDataHolder(str, new ALambdaS190S1100000_14("rawItemData", this, 2), null, null);
            } else {
                eCHybridShrinkDataHolder.LIZJ(str);
            }
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            this.f = Boolean.valueOf(z);
            return;
        }
        this.g = str;
    }

    public final void LJIJJ(String str) {
        if (V) {
            if (this.N == null) {
                this.N = new ECHybridShrinkDataHolder(str, new ALambdaS190S1100000_14("recommendInfo", this, 2), new ALambdaS845S0100000_14(this, 27), new ALambdaS898S0100000_14(this, 20));
                return;
            }
            ECHybridShrinkDataHolder eCHybridShrinkDataHolder = this.N;
            if (eCHybridShrinkDataHolder == null) {
                return;
            }
            eCHybridShrinkDataHolder.LIZJ(str);
            return;
        }
        this.f5306O = str;
    }

    public final void LJIJJLI(ECHybridItemDataShrinkHelper helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        ECHybridShrinkDataHolder eCHybridShrinkDataHolder = this.e;
        if (eCHybridShrinkDataHolder != null) {
            eCHybridShrinkDataHolder.LIZLLL(helper);
        }
        ECHybridShrinkDataHolder eCHybridShrinkDataHolder2 = this.h;
        if (eCHybridShrinkDataHolder2 != null) {
            eCHybridShrinkDataHolder2.LIZLLL(helper);
        }
        ECHybridShrinkDataHolder eCHybridShrinkDataHolder3 = this.N;
        if (eCHybridShrinkDataHolder3 != null) {
            eCHybridShrinkDataHolder3.LIZLLL(helper);
        }
        ECHybridShrinkDataHolder eCHybridShrinkDataHolder4 = this.r;
        if (eCHybridShrinkDataHolder4 != null) {
            eCHybridShrinkDataHolder4.LIZLLL(helper);
        }
    }

    public final void setItemData(Object obj) {
        boolean z;
        if (f5303X) {
            ECHybridShrinkDataHolder eCHybridShrinkDataHolder = this.h;
            if (eCHybridShrinkDataHolder == null) {
                this.h = new ECHybridShrinkDataHolder(obj, new ALambdaS190S1100000_14("itemData", this, 2), null, null);
            } else {
                eCHybridShrinkDataHolder.LIZJ(obj);
            }
            if (obj == null) {
                z = true;
            } else {
                z = false;
            }
            this.i = Boolean.valueOf(z);
            return;
        }
        this.j = obj;
    }
}
