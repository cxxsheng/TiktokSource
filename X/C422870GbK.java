package X;

import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback;
import com.bytedance.creationkit.jni.NPPreset;
import com.bytedance.creationkit.jni.ResourcePriorityStrategy;
import com.bytedance.ies.ckresource_combined_impl.CKResource;
import com.bytedance.ies.ckresource_combined_impl.gson.GsonUtils;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateIdRequest;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateList;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.nle.editor_jni.NLETemplateJNI;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticRequestId;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GbK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C422870GbK {
    public static final /* synthetic */ int LIZ = 0;

    static {
        C2268221DjV.LIZ().LJJJLZIJ();
        AppGenericTemplateService.LIZ.LJJIJL();
    }

    public static void LIZ(String templateID, final Function1 function1, final Function1 function12) {
        Intrinsics.checkNotNullParameter(templateID, "templateID");
        String json = GsonUtil.toJson(CollectionsKt__CollectionsKt.arrayListOf(new PixelPlasticRequestId(templateID, 4L)));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        String strLJIILL = C2268221DjV.LIZ().LJLJJL().LJIILL();
        String json2 = GsonProtectorUtils.toJson(GsonUtils.LIZIZ.getINSTANCE(), NLETemplateJNI.NLETemplateModel_getSupportFeatureList());
        Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
        CKResource.LJIIIIZZ.fetchGenericTemplateByIds(new CKGenericTemplateIdRequest(json, strLJIILL, json2, null, 56), new HashMap<>(), new IEffectPlatformBaseListener<CKGenericTemplateList>() { // from class: X.0GYO
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onSuccess(CKGenericTemplateList cKGenericTemplateList) {
                CKGenericTemplateModel cKGenericTemplateModel;
                CKGenericTemplateList response = cKGenericTemplateList;
                Intrinsics.checkNotNullParameter(response, "response");
                C417920GKd.LJI("CKTemplatePreload", "fetchGenericTemplateByIds onSuccess");
                if (C1748690vUu.LIZIZ(response.getTemplate_list())) {
                    List<CKGenericTemplateModel> template_list = response.getTemplate_list();
                    if (template_list != null) {
                        cKGenericTemplateModel = (CKGenericTemplateModel) CollectionsKt___CollectionsKt.getOrNull(template_list, 0);
                    } else {
                        cKGenericTemplateModel = null;
                    }
                    final GenericTemplate genericTemplate = new GenericTemplate(cKGenericTemplateModel);
                    int i = C422870GbK.LIZ;
                    final Function1<GenericTemplate, Unit> function13 = function1;
                    final Function1<String, Unit> function14 = function12;
                    C2268221DjV.LIZ().LJJJLZIJ();
                    AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
                    appGenericTemplateService.LJIILL(genericTemplate);
                    appGenericTemplateService.LJIIIIZZ(genericTemplate, ResourcePriorityStrategy.None, new NPGenericTemplatePresetProcessCallback() { // from class: X.0GYj
                        @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
                        public final void onSuccess(NPPreset nPPreset) {
                            super.onSuccess(nPPreset);
                            C417920GKd.LJI("CKTemplatePreload", "tryPreloadResource onSuccess");
                            Function1<GenericTemplate, Unit> function15 = function13;
                            if (function15 != null) {
                                function15.invoke(genericTemplate);
                            }
                        }

                        @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
                        public final void onFailure(NPError nPError) {
                            String msg;
                            super.onFailure(nPError);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("tryPreloadResource onFailure msg:");
                            String msg2 = null;
                            if (nPError != null) {
                                msg = nPError.getMsg();
                            } else {
                                msg = null;
                            }
                            sb.append(msg);
                            C417920GKd.LJI("CKTemplatePreload", StringBuilderCache.release(sb));
                            Function1<String, Unit> function15 = function14;
                            if (function15 != null) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("download error msg:");
                                if (nPError != null) {
                                    msg2 = nPError.getMsg();
                                }
                                sb2.append(msg2);
                                function15.invoke(StringBuilderCache.release(sb2));
                            }
                        }
                    });
                    return;
                }
                Function1<String, Unit> function15 = function12;
                if (function15 != null) {
                    function15.invoke("error: success but list is empty");
                }
                C417920GKd.LJI("CKTemplatePreload", "fetchGenericTemplateByIds error: success but list is empty");
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onFail(CKGenericTemplateList cKGenericTemplateList, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fetchGenericTemplateByIds onFail error:");
                sb.append(exception.LIZIZ);
                sb.append(" logID:");
                sb.append(exception.LIZIZ);
                C417920GKd.LJI("CKTemplatePreload", StringBuilderCache.release(sb));
                Function1<String, Unit> function13 = function12;
                if (function13 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("error: ");
                    sb2.append(exception.LIZIZ);
                    sb2.append(" logID:");
                    sb2.append(exception.LIZIZ);
                    function13.invoke(StringBuilderCache.release(sb2));
                }
            }
        });
    }
}
