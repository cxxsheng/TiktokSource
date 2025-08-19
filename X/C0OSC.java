package X;

import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.jump.EcomEntranceForm;
import com.bytedance.android.ec.common.api.jump.model.AbsBaseParams;
import com.bytedance.android.ec.common.api.jump.model.BaseParamsKt;
import com.bytedance.android.ec.common.api.jump.model.PageParams;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS427S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONObject;

/* renamed from: X.0OSC, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OSC {

    @SerializedName("click_area")
    public final String LIZ;

    @SerializedName("click_enter_from")
    public final Integer LIZIZ;

    @SerializedName("action")
    public final C0A42 LIZJ;

    @SerializedName("click_type")
    public final int LIZLLL;

    @SerializedName("btm_model")
    public final C0OEX LJ;

    @SerializedName("request_scene")
    public final int LJFF;

    @SerializedName("params")
    public final C0OSE LJI;
    public Pair<? extends KClass<? extends AbsBaseParams>, ? extends AbsBaseParams.Factory> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0OSC)) {
            return false;
        }
        C0OSC c0osc = (C0OSC) obj;
        return Intrinsics.areEqual(this.LIZ, c0osc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0osc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0osc.LIZJ) && this.LIZLLL == c0osc.LIZLLL && Intrinsics.areEqual(this.LJ, c0osc.LJ) && this.LJFF == c0osc.LJFF && Intrinsics.areEqual(this.LJI, c0osc.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        C0A42 c0a42 = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (c0a42 == null ? 0 : c0a42.hashCode())) * 31) + this.LIZLLL) * 31;
        C0OEX c0oex = this.LJ;
        int iHashCode4 = (((iHashCode3 + (c0oex == null ? 0 : c0oex.hashCode())) * 31) + this.LJFF) * 31;
        C0OSE c0ose = this.LJI;
        return iHashCode4 + (c0ose != null ? c0ose.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECLiveHybridJumpDispatcherModel(clickArea=");
        sb.append(this.LIZ);
        sb.append(", clickEnterFrom=");
        sb.append(this.LIZIZ);
        sb.append(", action=");
        sb.append(this.LIZJ);
        sb.append(", clickType=");
        sb.append(this.LIZLLL);
        sb.append(", btmModel=");
        sb.append(this.LJ);
        sb.append(", requestScene=");
        sb.append(this.LJFF);
        sb.append(", params=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0A42 LIZIZ() {
        return this.LIZJ;
    }

    public final C0OEX LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final Integer LJ() {
        return this.LIZIZ;
    }

    public final int LJFF() {
        return this.LIZLLL;
    }

    public final C0OSE LJI() {
        return this.LJI;
    }

    public final int LJII() {
        return this.LJFF;
    }

    public C0OSC() {
        this(null, null, null, 0, null, -1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final PromotionParams LIZ(PageFinder defaultPageFinder, C0OP6 c0op6) {
        String strLJ;
        String strLJFF;
        String strLIZ;
        PageFinder pageFinderLIZIZ;
        String value;
        Integer numLJI;
        JSONObject jSONObject;
        C0OP6 c0op62;
        C0OPC c0opcLIZLLL;
        AbsBaseParams absBaseParamsBuildParams;
        Map<String, Object> mapLIZ;
        JSONObject jSONObject2;
        Map<String, Object> mapLIZJ;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(defaultPageFinder, "defaultPageFinder");
        C0OSE c0ose = this.LJI;
        JSONObject jSONObject3 = null;
        if (c0ose != null) {
            strLJ = c0ose.LJ();
        } else {
            strLJ = null;
        }
        C0OSE c0ose2 = this.LJI;
        if (c0ose2 != null) {
            strLJFF = c0ose2.LJFF();
        } else {
            strLJFF = null;
        }
        AbsBaseParams absBaseParamsOrEmpty = BaseParamsKt.orEmpty((AbsBaseParams) UtilityKotlinExtentionsKt.LIZLLL(strLJ, strLJFF, AFLambdaS427S0000000_14.get$arr$(4)));
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(PageParams.class);
        C0OEX c0oex = this.LJ;
        if (c0oex != null) {
            strLIZ = c0oex.LIZ();
        } else {
            strLIZ = null;
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        C0OEX c0oex2 = this.LJ;
        if (c0oex2 != null) {
            pageFinderLIZIZ = c0oex2.LIZIZ(defaultPageFinder);
        } else {
            pageFinderLIZIZ = null;
        }
        String pageId = btmSDK.getPageId(pageFinderLIZIZ);
        C0OSE c0ose3 = this.LJI;
        if (c0ose3 == null || (value = c0ose3.LIZIZ()) == null) {
            value = EcomEntranceForm.Default.INSTANCE.getValue();
        }
        EcomEntranceForm.Custom custom = new EcomEntranceForm.Custom(value);
        C0OSE c0ose4 = this.LJI;
        if (c0ose4 != null) {
            numLJI = c0ose4.LJI();
        } else {
            numLJI = null;
        }
        AbstractC623850OSe abstractC623850OSeLIZ = C623820OSb.LIZ(numLJI);
        C0OSE c0ose5 = this.LJI;
        if (c0ose5 != null && (mapLIZJ = c0ose5.LIZJ()) != null) {
            try {
                objCreateFailure = new JSONObject(mapLIZJ);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.liv.r.mo.ECLiveHybridJumpDispatcherModel", "getPageParamsFactory", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            jSONObject = (JSONObject) objCreateFailure;
        } else {
            jSONObject = null;
        }
        C0OSE c0ose6 = this.LJI;
        if (c0ose6 != null && (mapLIZ = c0ose6.LIZ()) != null) {
            try {
                JSONObject jSONObject4 = new JSONObject(mapLIZ);
                Result.m1866constructorimpl(jSONObject4);
                jSONObject2 = jSONObject4;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.li.liv.r.mo.ECLiveHybridJumpDispatcherModel", "getPageParamsFactory", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
                jSONObject2 = objCreateFailure2;
            }
            if (!Result.m1872isFailureimpl(jSONObject2)) {
                jSONObject3 = jSONObject2;
            }
            jSONObject3 = jSONObject3;
        }
        AbsBaseParams absBaseParamsBuildParams2 = absBaseParamsOrEmpty.buildParams(orCreateKotlinClass, new PageParams.Factory(strLIZ, pageId, custom, abstractC623850OSeLIZ, null, jSONObject, jSONObject3, 16));
        Pair<? extends KClass<? extends AbsBaseParams>, ? extends AbsBaseParams.Factory> pair = this.LJII;
        if (pair != null && (absBaseParamsBuildParams = absBaseParamsBuildParams2.buildParams(pair.getFirst(), pair.getSecond())) != null) {
            absBaseParamsBuildParams2 = absBaseParamsBuildParams;
        }
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(PromotionParams.class);
        C0OSE c0ose7 = this.LJI;
        if (c0ose7 != null && (c0opcLIZLLL = c0ose7.LIZLLL()) != null) {
            c0op62 = c0opcLIZLLL.LIZIZ(c0op6);
        } else {
            c0op62 = new C0OP6();
        }
        return (PromotionParams) absBaseParamsBuildParams2.buildParams(orCreateKotlinClass2, new PromotionParams.Factory(c0op62));
    }

    public C0OSC(String str, Integer num, C0A42 c0a42, int i, C0OEX c0oex, int i2, C0OSE c0ose) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = c0a42;
        this.LIZLLL = i;
        this.LJ = c0oex;
        this.LJFF = i2;
        this.LJI = c0ose;
    }
}
