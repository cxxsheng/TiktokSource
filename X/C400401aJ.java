package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.01aJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C400401aJ {
    public static final /* synthetic */ int LJIIL = 0;
    public final Boolean LIZ;
    public final Boolean LIZIZ;
    public final Boolean LIZJ;
    public final Boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final Boolean LJIIJ;
    public final Boolean LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C400401aJ)) {
            return false;
        }
        C400401aJ c400401aJ = (C400401aJ) obj;
        return Intrinsics.areEqual(this.LIZ, c400401aJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c400401aJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c400401aJ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c400401aJ.LIZLLL) && this.LJ == c400401aJ.LJ && this.LJFF == c400401aJ.LJFF && this.LJI == c400401aJ.LJI && this.LJII == c400401aJ.LJII && this.LJIIIIZZ == c400401aJ.LJIIIIZZ && this.LJIIIZ == c400401aJ.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c400401aJ.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c400401aJ.LJIIJJI);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.LIZLLL;
        int iHashCode4 = (((((((((((((iHashCode3 + (bool4 == null ? 0 : bool4.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31;
        Boolean bool5 = this.LJIIJ;
        int iHashCode5 = (iHashCode4 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.LJIIJJI;
        return iHashCode5 + (bool6 != null ? bool6.hashCode() : 0);
    }

    public final String toString() {
        return "VideoKeywordEmptyReason(keywordFallbackAb=" + this.LIZ + ", argsKeywordEmpty=" + this.LIZIZ + ", keywordPresenterNull=" + this.LIZJ + ", keywordPresenterEditTextEmpty=" + this.LIZLLL + ", resultEmpty=" + this.LJ + ", moduleContextNull=" + this.LJFF + ", fragmentNull=" + this.LJI + ", searchResultParamNull=" + this.LJII + ", keywordFromSearchResultParamEmpty=" + this.LJIIIIZZ + ", fragmentActivityNull=" + this.LJIIIZ + ", keywordFromVmEmpty=" + this.LJIIJ + ", fragmentActivityFinishingOrDestroyed=" + this.LJIIJJI + ')';
    }

    public final JSONObject LIZ() {
        Object obj;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("keyword_fallback_ab", C400301aI.LIZ(this.LIZ));
            jSONObject.put("args_keyword_empty", C400301aI.LIZ(this.LIZIZ));
            jSONObject.put("keyword_presenter_null", C400301aI.LIZ(this.LIZJ));
            jSONObject.put("keyword_presenter_edit_text_empty", C400301aI.LIZ(this.LIZLLL));
            jSONObject.put("result_empty", C400301aI.LIZ(Boolean.valueOf(this.LJ)));
            jSONObject.put("module_context_null", C400301aI.LIZ(Boolean.valueOf(this.LJFF)));
            jSONObject.put("fragment_null", C400301aI.LIZ(Boolean.valueOf(this.LJI)));
            jSONObject.put("search_result_param_null", C400301aI.LIZ(Boolean.valueOf(this.LJII)));
            jSONObject.put("keyword_from_search_result_param_empty", C400301aI.LIZ(Boolean.valueOf(this.LJIIIIZZ)));
            jSONObject.put("fragment_activity_null", C400301aI.LIZ(Boolean.valueOf(this.LJIIIZ)));
            jSONObject.put("keyword_from_vm_empty", C400301aI.LIZ(this.LJIIJ));
            jSONObject.put("fragment_activity_finishing_or_destroyed", C400301aI.LIZ(this.LJIIJJI));
            Result.m1866constructorimpl(jSONObject);
            obj = jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.h.vid228", "tj", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        JSONObject jSONObject2 = new JSONObject();
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        Object obj2 = obj;
        if (zM1872isFailureimpl) {
            obj2 = jSONObject2;
        }
        return (JSONObject) obj2;
    }

    public C400401aJ(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, Boolean bool5, Boolean bool6) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = bool3;
        this.LIZLLL = bool4;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = z3;
        this.LJII = z4;
        this.LJIIIIZZ = z5;
        this.LJIIIZ = z6;
        this.LJIIJ = bool5;
        this.LJIIJJI = bool6;
    }
}
