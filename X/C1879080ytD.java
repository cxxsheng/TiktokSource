package X;

import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.property.EnableGenericTemplateCustomInfo;
import com.ss.android.ugc.aweme.property.ToolsTemplateSupportKoutu;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.ApplyGenericTemplateActionWithProcess;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.OptimizeApplyGenericTemplateActionWithProcess;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ytD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1879080ytD {
    public static AbstractC1879070ytC LIZ;

    public static boolean LIZLLL(C1879060ytB params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return C0U83.LIZLLL(params.LIZIZ);
    }

    public static boolean LIZIZ(C1879060ytB params) {
        Intrinsics.checkNotNullParameter(params, "params");
        CreationData creationData = params.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if ((!((Boolean) ToolsTemplateSupportKoutu.LIZ.getValue()).booleanValue() && (!creationData.fromDraft() || !CreationReviewerExtKt.I(creationData))) || !C0U83.LIZIZ(params.LIZIZ)) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(C1879060ytB params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (LIZIZ(params)) {
            C2268221DjV.LIZ().LJJJLZIJ();
            if (AppGenericTemplateService.LIZ.LJJIJLIJ(params.LIZIZ, params.LIZJ, params.LIZLLL, params.LJIIIIZZ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static AbstractC1879070ytC LIZ(C1879060ytB c1879060ytB, InterfaceC1879140ytJ interfaceC1879140ytJ) {
        boolean zLIZLLL;
        boolean zLIZIZ;
        boolean z;
        String template_id;
        Boolean bool = c1879060ytB.LJII.LIZLLL;
        if (bool != null) {
            zLIZLLL = bool.booleanValue();
        } else {
            zLIZLLL = LIZLLL(c1879060ytB);
        }
        Boolean bool2 = c1879060ytB.LJII.LJ;
        if (bool2 != null) {
            zLIZIZ = bool2.booleanValue();
        } else {
            zLIZIZ = LIZIZ(c1879060ytB);
        }
        boolean zLIZ = C0U83.LIZ(c1879060ytB.LIZIZ);
        if (c1879060ytB.LJII.LJFF && EnableGenericTemplateCustomInfo.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        C1879090ytE c1879090ytE = c1879060ytB.LJII;
        if (c1879090ytE.LIZ) {
            if (!zLIZLLL && !zLIZIZ && !z) {
                return new C1879100ytF(c1879060ytB, interfaceC1879140ytJ);
            }
            return new OptimizeApplyGenericTemplateActionWithProcess(c1879060ytB, interfaceC1879140ytJ, zLIZLLL, zLIZ);
        }
        if (c1879090ytE.LIZJ) {
            if (!zLIZLLL && !zLIZIZ && !z) {
                return new C1879100ytF(c1879060ytB, interfaceC1879140ytJ);
            }
            return new OptimizeApplyGenericTemplateActionWithProcess(c1879060ytB, interfaceC1879140ytJ, zLIZLLL, zLIZ);
        }
        if (c1879090ytE.LIZIZ) {
            if (!zLIZLLL && !zLIZIZ && !z) {
                return new C1879100ytF(c1879060ytB, interfaceC1879140ytJ);
            }
            return new OptimizeApplyGenericTemplateActionWithProcess(c1879060ytB, interfaceC1879140ytJ, zLIZLLL, zLIZ);
        }
        CKGenericTemplateModel genericTemplateModel = c1879060ytB.LIZIZ.getGenericTemplateModel();
        if (genericTemplateModel != null) {
            template_id = genericTemplateModel.getTemplate_id();
        } else {
            template_id = null;
        }
        List listLIZJ = C425070Ges.LIZJ(template_id);
        if (listLIZJ != null) {
            listLIZJ.isEmpty();
        }
        if (zLIZLLL) {
            return new OptimizeApplyGenericTemplateActionWithProcess(c1879060ytB, interfaceC1879140ytJ, zLIZLLL, zLIZ);
        }
        if (zLIZIZ) {
            return new OptimizeApplyGenericTemplateActionWithProcess(c1879060ytB, interfaceC1879140ytJ, zLIZLLL, zLIZ);
        }
        if (z) {
            return new ApplyGenericTemplateActionWithProcess(c1879060ytB, interfaceC1879140ytJ);
        }
        return new C1879100ytF(c1879060ytB, interfaceC1879140ytJ);
    }
}
