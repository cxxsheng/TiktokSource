package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.discover.IStarListApi;
import com.ss.android.ugc.aweme.discover.StarListHelper;
import com.ss.android.ugc.aweme.enterprise.marketingtools.service.EnterpriseMarketingToolsServiceImpl;
import com.ss.android.ugc.aweme.miniapp.anchor.AnchorExtensionUtils;
import com.ss.android.ugc.aweme.miniapp.anchor.GameAnchorUtils;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.SharePublishServiceExtension;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiCreateInstanceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService;
import com.ss.android.ugc.aweme.port.in.IPublishService;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.sticker.data.CreateAnchorInfo;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.Mission;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16ah, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20844016ah implements IPublishService {
    public final String LIZIZ() {
        return CommonFeedServiceImpl.LJJJ().LJIILIIL().LIZIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.16Zd] */
    public final List<InterfaceC545250LJw> LIZJ() {
        AnchorExtensionUtils.LIZ.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new InterfaceC545250LJw() { // from class: X.0TGH
            @Override // X.InterfaceC545250LJw
            public final void LIZ(BaseShortVideoContext videoContext, LinkedHashMap<String, String> fieldMap, List<CreateAnchorInfo> list) {
                String taskId;
                Intrinsics.checkNotNullParameter(videoContext, "videoContext");
                Intrinsics.checkNotNullParameter(fieldMap, "fieldMap");
                CommerceModel commerceModel = videoContext.getCommerceModel();
                if (commerceModel != null && (taskId = commerceModel.getTaskId()) != null && taskId.length() != 0) {
                    fieldMap.put("task_id", taskId);
                }
            }
        });
        arrayList.add(new InterfaceC545250LJw() { // from class: X.0TGJ
            @Override // X.InterfaceC545250LJw
            public final void LIZ(BaseShortVideoContext videoContext, LinkedHashMap<String, String> fieldMap, List<CreateAnchorInfo> list) {
                String id;
                boolean z;
                boolean z2;
                String taskId;
                Mission mission;
                Mission mission2;
                Intrinsics.checkNotNullParameter(videoContext, "videoContext");
                Intrinsics.checkNotNullParameter(fieldMap, "fieldMap");
                CommerceModel commerceModel = videoContext.getCommerceModel();
                String type = null;
                if (commerceModel != null && (mission2 = commerceModel.getMission()) != null) {
                    id = mission2.getId();
                } else {
                    id = null;
                }
                CommerceModel commerceModel2 = videoContext.getCommerceModel();
                if (commerceModel2 != null && (mission = commerceModel2.getMission()) != null) {
                    type = mission.getType();
                }
                if (id != null && id.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    fieldMap.put("mission_id", id);
                }
                if (type != null && type.length() != 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (!z2) {
                    fieldMap.put("mission_type", type);
                }
                CommerceModel commerceModel3 = videoContext.getCommerceModel();
                if (commerceModel3 != null) {
                    String str = fieldMap.get("mission_id");
                    if (str == null || str.length() == 0) {
                        String str2 = fieldMap.get("mission_type");
                        if ((str2 == null || str2.length() == 0) && commerceModel3.getCommerceChallengeWithNationalTask() && (taskId = commerceModel3.getTaskId()) != null) {
                            fieldMap.put("mission_id", taskId);
                            fieldMap.put("mission_type", "3");
                        }
                    }
                }
            }
        });
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(arrayList.add(new InterfaceC545250LJw() { // from class: X.0TtX
                @Override // X.InterfaceC545250LJw
                public final void LIZ(BaseShortVideoContext videoContext, LinkedHashMap<String, String> fieldMap, List<CreateAnchorInfo> list) {
                    Object obj;
                    String content;
                    String string;
                    Intrinsics.checkNotNullParameter(videoContext, "videoContext");
                    Intrinsics.checkNotNullParameter(fieldMap, "fieldMap");
                    if (AVExternalServiceImpl.LIZ().publishService().shouldRemoveStarAtlasPublishData(videoContext)) {
                        C20837016Yz.LJFF("remove_star_atlas_publish_data");
                        return;
                    }
                    CommerceModel commerceModel = videoContext.getCommerceModel();
                    if (commerceModel == null) {
                        return;
                    }
                    String str = "";
                    if (commerceModel.getStarAtlasOrderId() != 0) {
                        fieldMap.put("star_atlas_order_id", String.valueOf(commerceModel.getStarAtlasOrderId()));
                        C20837016Yz.LJFF("write_star_atlas_order_id");
                        String starAtlasExtra = commerceModel.getStarAtlasExtra();
                        if (StringUtilKt.isNotNullOrEmpty(starAtlasExtra) && starAtlasExtra != null) {
                            fieldMap.put("star_atlas_extra", starAtlasExtra);
                        }
                        try {
                            String outerStarAtlas = commerceModel.getOuterStarAtlas();
                            if (outerStarAtlas != null) {
                                str = outerStarAtlas;
                            }
                            Object objOpt = new JSONObject(str).opt("channel");
                            if (objOpt != null && (string = objOpt.toString()) != null && StringUtilKt.isNotNullOrEmpty(string)) {
                                fieldMap.put("star_atlas_channel", string);
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sta85", "wrfiema", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            return;
                        }
                    }
                    Anchor anchor = commerceModel.getAnchor();
                    if (anchor != null && anchor.getType() == AnchorBusinessType.MICRO_APP.getTYPE()) {
                        try {
                            Anchor anchor2 = commerceModel.getAnchor();
                            if (anchor2 == null || (content = anchor2.getContent()) == null) {
                                content = "";
                            }
                            String strOptString = new JSONObject(content).optString(MiPushMessage.KEY_EXTRA);
                            if (strOptString != null) {
                                str = strOptString;
                            }
                            JSONObject jSONObject = new JSONObject(str);
                            fieldMap.put("star_atlas_order_id", jSONObject.optString("mission_id"));
                            fieldMap.put("mission_id", jSONObject.optString("mission_id"));
                            fieldMap.put("mission_type", jSONObject.optString("mission_type"));
                            fieldMap.put("star_atlas_extra", jSONObject.optString("star_atlas_extra"));
                            Result.m1866constructorimpl(jSONObject);
                            obj = jSONObject;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.sta85", "wrfiema", "java/lang/Throwable", ProfileManager.VERSION);
                            Object objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                            obj = objCreateFailure;
                        }
                        Result.m1865boximpl(obj);
                        return;
                    }
                    C20837016Yz.LJFF("star_atlas_order_id_is_empty");
                }
            }));
        }
        callScope.getCallResult();
        IPoiCreateInstanceService iPoiCreateInstanceServiceLJJJJIZL = PoiCreateInstanceImpl.LJJJJIZL();
        if (iPoiCreateInstanceServiceLJJJJIZL != null) {
            C1489900olV c1489900olVLJII = iPoiCreateInstanceServiceLJJJJIZL.LJII();
            if (c1489900olVLJII != null) {
                arrayList.add(c1489900olVLJII);
            }
            C1489890olU c1489890olULJJIIZ = iPoiCreateInstanceServiceLJJJJIZL.LJJIIZ();
            if (c1489890olULJJIIZ != null) {
                arrayList.add(c1489890olULJJIIZ);
            }
        }
        Object objLJIIIIZZ = NearbyServiceImpl.LIZIZ().LJIIIIZZ();
        Intrinsics.checkNotNull(objLJIIIIZZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.publish.IAVPublishServiceExtension");
        arrayList.add(objLJIIIIZZ);
        SharePublishServiceExtension sharePublishServiceExtensionLIZLLL = OpenPlatformServiceImpl.LJJIII().LIZLLL();
        Intrinsics.checkNotNull(sharePublishServiceExtensionLIZLLL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.publish.IAVPublishServiceExtension");
        arrayList.add(sharePublishServiceExtensionLIZLLL);
        arrayList.add(new InterfaceC545250LJw() { // from class: X.0LJz
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:14:0x0077  */
            @Override // X.InterfaceC545250LJw
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r22, java.util.LinkedHashMap<java.lang.String, java.lang.String> r23, java.util.List<com.ss.android.ugc.aweme.sticker.data.CreateAnchorInfo> r24) {
                /*
                    Method dump skipped, instructions count: 651
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C545280LJz.LIZ(com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext, java.util.LinkedHashMap, java.util.List):void");
            }
        });
        C16ZG c16zgLIZIZ = EnterpriseMarketingToolsServiceImpl.LIZLLL().LIZIZ(new InterfaceC20838316Zm() { // from class: X.16Zd
            @Override // X.InterfaceC20838316Zm
            public final boolean LIZ() {
                return C20834716Yc.LIZ();
            }

            @Override // X.InterfaceC20838316Zm
            public final String LIZIZ(Integer num, Integer num2, Integer num3, String str, String str2, String str3) {
                GameAnchorUtils.LIZ.getClass();
                return GameAnchorUtils.LIZIZ(num, num2, num3, str, str2, str3);
            }
        });
        if (c16zgLIZIZ != null) {
            arrayList.add(c16zgLIZIZ);
        }
        arrayList.add(new InterfaceC545250LJw() { // from class: X.0TGK
            @Override // X.InterfaceC545250LJw
            public final void LIZ(BaseShortVideoContext videoContext, LinkedHashMap<String, String> fieldMap, List<CreateAnchorInfo> list) {
                String avatarDecorationId;
                String avatarDecorationId2;
                Intrinsics.checkNotNullParameter(videoContext, "videoContext");
                Intrinsics.checkNotNullParameter(fieldMap, "fieldMap");
                CommerceModel commerceModel = videoContext.getCommerceModel();
                if (commerceModel != null) {
                    avatarDecorationId = commerceModel.getAvatarDecorationId();
                } else {
                    avatarDecorationId = null;
                }
                if (StringUtilsKt.isNonNullOrEmpty(avatarDecorationId)) {
                    CommerceModel commerceModel2 = videoContext.getCommerceModel();
                    if (commerceModel2 == null || (avatarDecorationId2 = commerceModel2.getAvatarDecorationId()) == null) {
                        avatarDecorationId2 = "";
                    }
                    fieldMap.put("avatar_decoration_id", avatarDecorationId2);
                }
            }
        });
        arrayList.add(new InterfaceC545250LJw() { // from class: X.0TGE
            @Override // X.InterfaceC545250LJw
            public final void LIZ(BaseShortVideoContext videoContext, LinkedHashMap<String, String> fieldMap, List<CreateAnchorInfo> list) {
                String douplusDraftId;
                String douplusDraftId2;
                Intrinsics.checkNotNullParameter(videoContext, "videoContext");
                Intrinsics.checkNotNullParameter(fieldMap, "fieldMap");
                CommerceModel commerceModel = videoContext.getCommerceModel();
                if (commerceModel != null) {
                    douplusDraftId = commerceModel.getDouplusDraftId();
                } else {
                    douplusDraftId = null;
                }
                if (!C1020003s3.LIZIZ(douplusDraftId)) {
                    CommerceModel commerceModel2 = videoContext.getCommerceModel();
                    if (commerceModel2 == null || (douplusDraftId2 = commerceModel2.getDouplusDraftId()) == null) {
                        douplusDraftId2 = "";
                    }
                    fieldMap.put("douplus_draft_id", douplusDraftId2);
                }
            }
        });
        return arrayList;
    }

    public final C0U2R LIZ(Context context, InterfaceC20847716bI interfaceC20847716bI) {
        C2244241Clv c2244241Clv = new C2244241Clv(context);
        c2244241Clv.setFrom(0);
        c2244241Clv.setCallback(interfaceC20847716bI);
        return c2244241Clv;
    }

    public final void LIZLLL(String str, String str2) {
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            IStarListApi iStarListApi = StarListHelper.LIZ;
            C1105340elF.LIZIZ = null;
        } else {
            IStarListApi iStarListApi2 = StarListHelper.LIZ;
            C1105340elF.LIZIZ = new C20846816b9(4, str, str2, "", C10W6.LIZJ().getUid(), "");
        }
    }
}
