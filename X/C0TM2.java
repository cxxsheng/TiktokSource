package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.LikeCollectionType;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GenericTemplateScene;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.smartvideo.MvMobData;
import com.ss.android.ugc.aweme.staticimage.StaticImageVideoContext;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.creative.RecordInspireModel;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0TM2, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TM2 {
    public static final boolean LIZIZ(InterfaceC744940T3x interfaceC744940T3x) {
        Intrinsics.checkNotNullParameter(interfaceC744940T3x, "<this>");
        if (interfaceC744940T3x.Pq().isDuetUpload() && interfaceC744940T3x.Pq().getDuetUploadType() == 1) {
            return true;
        }
        return false;
    }

    public static final boolean LIZJ(InterfaceC744940T3x interfaceC744940T3x) {
        Intrinsics.checkNotNullParameter(interfaceC744940T3x, "<this>");
        if (interfaceC744940T3x.Pq().isDuetUpload() && interfaceC744940T3x.Pq().getDuetUploadType() == 2) {
            return true;
        }
        return false;
    }

    public static final boolean LIZLLL(InterfaceC744940T3x interfaceC744940T3x) {
        StaticImageVideoContext staticImageVideoContext;
        Intrinsics.checkNotNullParameter(interfaceC744940T3x, "<this>");
        if (interfaceC744940T3x.getSocialData().getExtraSocialExpressType() > 0 || interfaceC744940T3x.Qm() || (((staticImageVideoContext = interfaceC744940T3x.Om().getStaticImageVideoContext()) != null && staticImageVideoContext.isFromBackgroundChanging()) || ((interfaceC744940T3x.Ej() == 6 && interfaceC744940T3x.LJIILIIL() != null) || interfaceC744940T3x.no()))) {
            return true;
        }
        return false;
    }

    public static final String LIZ(InterfaceC744940T3x interfaceC744940T3x) {
        Object objCreateFailure;
        boolean z;
        boolean z2;
        boolean z3;
        Object objValueOf;
        String mvSource;
        boolean z4;
        boolean z5;
        Object obj;
        String categoryName;
        Object obj2;
        LikeCollectionType likeCollectionType;
        String previousTabDesc;
        boolean z6;
        Intrinsics.checkNotNullParameter(interfaceC744940T3x, "<this>");
        try {
            JSONObject jSONObject = new JSONObject();
            if (Intrinsics.areEqual(interfaceC744940T3x.Yq(), ProfileManager.VERSION)) {
                jSONObject.put("is_default_prop", ProfileManager.VERSION);
                z2 = true;
            } else {
                z2 = false;
            }
            String strLl = interfaceC744940T3x.Ll();
            if (strLl.length() > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                jSONObject.put("prop_selected_from", strLl);
                z2 = true;
            }
            String strKl = interfaceC744940T3x.Kl();
            if (StringExtKt.isNotNullOrEmpty(strKl)) {
                jSONObject.put("from_prop_id", strKl);
                z2 = true;
            }
            SlideGenericTemplateModel slideGenericTemplateModelCj = interfaceC744940T3x.cj();
            if (slideGenericTemplateModelCj == null) {
                objValueOf = "";
            } else {
                objValueOf = Integer.valueOf(slideGenericTemplateModelCj.getScene());
            }
            if (Intrinsics.areEqual(objValueOf, Integer.valueOf(GenericTemplateScene.MultiToOne.getIndex()))) {
                mvSource = "edit_ai_upload";
            } else if (Intrinsics.areEqual(objValueOf, Integer.valueOf(GenericTemplateScene.Follow.getIndex()))) {
                mvSource = "page_anchor";
            } else if (Intrinsics.areEqual(objValueOf, Integer.valueOf(GenericTemplateScene.Single.getIndex()))) {
                mvSource = "slide_bar";
            } else {
                MvMobData mvMobDataDm = interfaceC744940T3x.dm();
                if (mvMobDataDm == null || (mvSource = mvMobDataDm.getMvSource()) == null) {
                    mvSource = "default_null";
                }
            }
            if (mvSource.length() > 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z4) {
                jSONObject.put("mv_source", mvSource);
                z2 = true;
            }
            SlideGenericTemplateModel slideGenericTemplateModelCj2 = interfaceC744940T3x.cj();
            if (slideGenericTemplateModelCj2 != null) {
                if (StringExtKt.isNotNullOrEmpty(slideGenericTemplateModelCj2.getFromMVId())) {
                    jSONObject.put("from_mv_id", slideGenericTemplateModelCj2.getFromMVId());
                    z2 = true;
                }
                if (slideGenericTemplateModelCj2.isDefaultMV()) {
                    jSONObject.put("is_default_mv", ProfileManager.VERSION);
                    z2 = true;
                }
            }
            String fromGroupId = interfaceC744940T3x.getEditReportModel().getFromGroupId();
            if (fromGroupId == null) {
                fromGroupId = C1289670jYY.LIZIZ();
            }
            if (StringExtKt.isNotNullOrEmpty(fromGroupId)) {
                jSONObject.put("from_group_id", fromGroupId);
                z2 = true;
            }
            Integer previousTab = interfaceC744940T3x.getEditReportModel().getPreviousTab();
            if (previousTab != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                int type = LikeCollectionType.LIKE_VIDEO.getType();
                String str = "0";
                if (previousTab == null || previousTab.intValue() != type) {
                    obj2 = "0";
                } else {
                    obj2 = ProfileManager.VERSION;
                }
                jSONObject.put("is_like_tab", obj2);
                int type2 = LikeCollectionType.COLLECTION_VIDEO.getType();
                if (previousTab != null && previousTab.intValue() == type2) {
                    str = ProfileManager.VERSION;
                }
                jSONObject.put("is_collection_tab", str);
                LikeCollectionType[] likeCollectionTypeArrValues = LikeCollectionType.values();
                int length = likeCollectionTypeArrValues.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        likeCollectionType = likeCollectionTypeArrValues[i];
                        int type3 = likeCollectionType.getType();
                        if (previousTab != null && type3 == previousTab.intValue()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (z6) {
                            break;
                        }
                        i++;
                    } else {
                        likeCollectionType = null;
                        break;
                    }
                }
                if (likeCollectionType == null) {
                    previousTabDesc = null;
                } else {
                    previousTabDesc = likeCollectionType.getPreviousTabDesc();
                }
                jSONObject.put("shoot_previous_tab", previousTabDesc);
            }
            jSONObject.put("music_selected_from", interfaceC744940T3x.Mq());
            jSONObject.put("mv_tab", interfaceC744940T3x.lo());
            String enterDetailMethod = interfaceC744940T3x.getEditReportModel().getEnterDetailMethod();
            if (!TextUtils.isEmpty(enterDetailMethod)) {
                jSONObject.put("shoot_enter_detail_method", enterDetailMethod);
            }
            String activityMobJson = interfaceC744940T3x.getEditReportModel().getActivityMobJson();
            if (activityMobJson != null) {
                try {
                    JSONObject jSONObject2 = new JSONObject(activityMobJson);
                    if (jSONObject2.has("prop_from_origin_source")) {
                        jSONObject.put("prop_from_origin_source", jSONObject2.get("prop_from_origin_source"));
                    }
                    Result.m1866constructorimpl(jSONObject2);
                    obj = jSONObject2;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.inf.ut.if", "ass2pubtootag", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure2 = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure2);
                    obj = objCreateFailure2;
                }
                Result.m1865boximpl(obj);
            }
            RecordInspireModel recordInspireModelWo = interfaceC744940T3x.wo();
            if (recordInspireModelWo != null && (categoryName = recordInspireModelWo.getCategoryName()) != null) {
                jSONObject.put("inspiration_tab_name", categoryName);
            }
            if (!z2) {
                objCreateFailure = "";
            } else {
                objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.inf.ut.if", "ass2pubtootag", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            String str2 = (String) objCreateFailure;
            if (str2 != null) {
                if (str2.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    return str2;
                }
            }
        }
        return "";
    }
}
