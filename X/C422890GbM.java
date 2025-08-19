package X;

import android.app.Activity;
import android.os.Bundle;
import com.bytedance.ies.ckresource_combined_impl.CKResource;
import com.bytedance.ies.ckresource_combined_impl.gson.GsonUtils;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateIdRequest;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateList;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.nle.editor_jni.NLETemplateJNI;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticContextModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticRequestId;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0GbM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C422890GbM extends AbstractC422060Ga1 {
    public final Activity LIZ;
    public final String LIZIZ;
    public final PixelPlasticContextModel LIZJ;
    public final HashMap<String, Object> LIZLLL;

    @Override // X.AbstractC422060Ga1
    public final void LIZ() {
        PixelPlasticRequestId pixelPlasticRequestId = new PixelPlasticRequestId(this.LIZIZ, 4L);
        HashMap<String, Object> map = this.LIZLLL;
        IEffectPlatformBaseListener<CKGenericTemplateList> iEffectPlatformBaseListener = new IEffectPlatformBaseListener<CKGenericTemplateList>() { // from class: X.0GbZ
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onSuccess(CKGenericTemplateList cKGenericTemplateList) {
                Object orNull;
                int size;
                List<PixelRequireMaterial> listLJIILL;
                CKGenericTemplateList response = cKGenericTemplateList;
                Intrinsics.checkNotNullParameter(response, "response");
                List<CKGenericTemplateModel> template_list = response.getTemplate_list();
                if (template_list != null && (orNull = CollectionsKt___CollectionsKt.getOrNull(template_list, 0)) != null) {
                    C422890GbM c422890GbM = this.LIZ;
                    String json = GsonUtil.toJson(orNull);
                    if (json == null) {
                        json = "";
                    }
                    String enterFrom = null;
                    PixelPlasticModel pixelPlasticModel = new PixelPlasticModel(json, c422890GbM.LIZJ, c422890GbM.LIZIZ, null, null, null, null);
                    CKGenericTemplateModel cKGenericTemplateModelLJIILLIIL = ExtensionKt.LJIILLIIL(pixelPlasticModel);
                    String shootway = null;
                    boolean zContains$default = StringsKt__StringsKt.contains$default((CharSequence) json, (CharSequence) "TEMPLATE_PRE_AIGC", false, 2, (Object) null);
                    if (ExtensionKt.LJ(cKGenericTemplateModelLJIILLIIL) && zContains$default && (listLJIILL = ExtensionKt.LJIILL(cKGenericTemplateModelLJIILLIIL)) != null) {
                        size = ((ArrayList) listLJIILL).size();
                    } else {
                        size = 1;
                    }
                    RecordConfig recordConfigBuild = new RecordConfig.Builder().build();
                    C681840Qi3 c681840Qi3 = new C681840Qi3(54);
                    c681840Qi3.LJJIIJ(AlbumSelectState.ONLY_SINGLE_PHOTO);
                    if (recordConfigBuild != null) {
                        String shootPreviousPage = recordConfigBuild.getShootPreviousPage();
                        if (shootPreviousPage != null) {
                            c681840Qi3.LIZ.putString("shoot_previous_page", shootPreviousPage);
                        }
                        if (recordConfigBuild != null) {
                            enterFrom = recordConfigBuild.getEnterFrom();
                        }
                    }
                    c681840Qi3.LIZLLL = enterFrom;
                    if (recordConfigBuild != null) {
                        shootway = recordConfigBuild.getShootway();
                    }
                    c681840Qi3.LIZJ = shootway;
                    c681840Qi3.LJIIJ(true);
                    c681840Qi3.LJ(3);
                    c681840Qi3.LJIILL(size, UserPublishActiveness.INVALID_VALUE);
                    c681840Qi3.LJIL(pixelPlasticModel);
                    c681840Qi3.LJIIIIZZ(true);
                    c681840Qi3.LJIIIZ(true);
                    Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
                    bundleLIZLLL.putSerializable("creation", CreationDslKt.creation(AFLambdaS362S0000000_9.get$arr$(49)));
                    C2268221DjV.LIZ().LJJLIIIIJ().startChooseMediaActivity(c422890GbM.LIZ, bundleLIZLLL);
                }
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onFail(CKGenericTemplateList cKGenericTemplateList, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
            }
        };
        String json = GsonUtil.toJson(CollectionsKt__CollectionsKt.arrayListOf(pixelPlasticRequestId));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        String strLJIILL = C2268221DjV.LIZ().LJLJJL().LJIILL();
        String json2 = GsonProtectorUtils.toJson(GsonUtils.LIZIZ.getINSTANCE(), NLETemplateJNI.NLETemplateModel_getSupportFeatureList());
        Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
        CKResource.LJIIIIZZ.fetchGenericTemplateByIds(new CKGenericTemplateIdRequest(json, strLJIILL, json2, null, 56), map, iEffectPlatformBaseListener);
    }

    public C422890GbM(Activity activity, String id, PixelPlasticContextModel contextModel, HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(contextModel, "contextModel");
        this.LIZ = activity;
        this.LIZIZ = id;
        this.LIZJ = contextModel;
        this.LIZLLL = map;
        C2268221DjV.LIZ().LJJJLZIJ();
        AppGenericTemplateService.LIZ.LJJIJL();
    }
}
