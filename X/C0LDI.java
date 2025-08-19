package X;

import X.C0LDI;
import X.C535900KtF;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.common.BaseShareContext;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService;
import com.ss.android.ugc.aweme.openplatform.share.handler.InfiniShareHelperKt;
import com.ss.android.ugc.aweme.openplatform.share.handler.IntentCallbackDsl;
import com.ss.android.ugc.aweme.poi.model.PoiBackendType;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.edit.EditCallback;
import com.ss.android.ugc.aweme.services.composer.publish.PublishComposerDsl;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.NoteConfig;
import com.ss.ugc.aweme.creation.publish.Challenge;
import com.ss.ugc.aweme.creation.publish.Cover;
import com.ss.ugc.aweme.poi.POIModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS10S1210000_12;
import kotlin.jvm.internal.ALambdaS141S1200000_12;
import kotlin.jvm.internal.ALambdaS3S0220000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0LDI, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LDI {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Intent intent, BaseShareContext shareModel, ShareDataWrapService wrap, String creationId) {
        boolean z;
        String jSONString;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(shareModel, "shareModel");
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        if (wrap.LIZIZ.LIZIZ() == 4096) {
            z = true;
        } else {
            z = false;
        }
        intent.putExtra("is_from_sys_share", z);
        intent.putExtra("extra_share_app_name", shareModel.mAppName);
        intent.putExtra("extra_share_context", shareModel);
        intent.putExtra("music_origin", (String) wrap.LIZIZ.LJJIJIIJI.getValue());
        intent.putExtra("creation_id", creationId);
        intent.putExtra("shoot_way", wrap.LIZIZ.LJIIJ());
        intent.putExtra("open_platform_share_context", shareModel);
        String str = shareModel.mExtras;
        Parcelable parcelable = null;
        if (str != null && (!CommonUtilsKt.LJIILIIL(str))) {
            try {
                String strOptString = new JSONObject(str).optString("aweme_callback_params");
                if (!(!CommonUtilsKt.LJIILIIL(strOptString)) || strOptString == null) {
                    objCreateFailure = null;
                } else {
                    JSONObject jSONObject = new JSONObject(strOptString);
                    Serializable map = new HashMap();
                    CommonUtilsKt.LIZ(map, jSONObject.optString("pass_through_mob_params"));
                    objCreateFailure = intent.putExtra("pass_through_mob_params", map);
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.o.sha.ha.inf135", "fillComposeIntent", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        PoiDetail poiDetail = wrap.LIZIZ.LJJIIZ;
        if (poiDetail != null) {
            POIModel pOIModel = new POIModel(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0L, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), null, null);
            pOIModel.setPoiId(poiDetail.getPoiId());
            pOIModel.setSourcePoiId(pOIModel.getPoiId());
            PoiBackendType poiBackendType = poiDetail.poiStruct.poiBackendType;
            if (poiBackendType == null || (jSONString = FormatExtensionKtKt.toJSONString(poiBackendType)) == null) {
                jSONString = "";
            }
            pOIModel.setPoiBackendType(jSONString);
            pOIModel.setSourcePoiName(poiDetail.getPoiName());
            pOIModel.getExtra().put("add_method", "open_platform_tool");
            intent.putExtra("poi_struct_in_tools_line", (Parcelable) pOIModel);
        }
        List list = (List) wrap.LIZIZ.LJJIJIIJIL.getValue();
        if (list != null && (!list.isEmpty())) {
            if (list instanceof Parcelable) {
                parcelable = (Parcelable) list;
            }
            intent.putExtra("extra_open_record_challenge", parcelable);
            intent.putExtra("av_challenge_list", (Serializable) list);
        }
    }

    public static void LIZIZ(FragmentActivity activity, final ShareDataWrapService wrap, final ShareContext shareModel, final String creationId, boolean z, InterfaceC544500LGz interfaceC544500LGz, final Function1 next, Function1 failedCallback) throws JSONException {
        int i;
        int i2;
        boolean z2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        Intrinsics.checkNotNullParameter(shareModel, "shareModel");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(next, "next");
        Intrinsics.checkNotNullParameter(failedCallback, "failedCallback");
        List<C0LF9> listLJ = wrap.LIZIZ.LJ();
        if ((listLJ instanceof Collection) && listLJ.isEmpty()) {
            i = 0;
        } else {
            Iterator<T> it = listLJ.iterator();
            i = 0;
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((C0LF9) it.next()).LIZIZ, UGCMonitor.TYPE_VIDEO) && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        List<C0LF9> listLJ2 = wrap.LIZIZ.LJ();
        if ((listLJ2 instanceof Collection) && listLJ2.isEmpty()) {
            i2 = 0;
        } else {
            Iterator<T> it2 = listLJ2.iterator();
            i2 = 0;
            while (it2.hasNext()) {
                if (Intrinsics.areEqual(((C0LF9) it2.next()).LIZIZ, "image") && (i2 = i2 + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (i == 0 && i2 > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        EditorComposer editorComposerInfiniEditor = CreationDslKt.infiniEditor(new ALambdaS3S0220000_12(wrap, z2, z, shareModel, 0));
        PublishComposerDsl publishComposerDsl = new PublishComposerDsl();
        InfiniShareHelperKt.LJ(publishComposerDsl, wrap);
        InfiniShareHelperKt.LJIIIZ(publishComposerDsl, wrap);
        InfiniShareHelperKt.LJII(publishComposerDsl, wrap.LIZIZ.LJJJJIZL);
        String str = wrap.LIZIZ.LJJL;
        if (str != null) {
            publishComposerDsl.setPublishcover(new Cover(str));
        }
        BizDataCompat bizDataCompatBizData = CreationDslKt.bizData(new ALambdaS10S1210000_12(creationId, wrap, shareModel, z, 5));
        if (shareModel.mTargetSceneType == 2) {
            shareModel.setEnterIntoType(BaseShareContext.EnterIntoType.ENTER_INTO_PUBLISH);
        } else {
            shareModel.setEnterIntoType(BaseShareContext.EnterIntoType.ENTER_INTO_EDIT);
        }
        DataConfig dataConfig = new DataConfig(null, new NoteConfig(null, null), null, null, null);
        if (!z || !Intrinsics.areEqual(wrap.LIZIZ.LJJJJJ, "note")) {
            dataConfig = null;
        }
        if (interfaceC544500LGz != null) {
            interfaceC544500LGz.LIZJ(wrap);
        }
        IComposerService iComposerServiceComposerService = wrap.LIZ.composerService();
        if (shareModel.mTargetSceneType == 2) {
            ApplicationHolder.getApplication().registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0LCb
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity2) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(Activity activity2) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivitySaveInstanceState(Activity activity2, Bundle outState) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                    Intrinsics.checkNotNullParameter(outState, "outState");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStarted(Activity activity2) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStopped(Activity activity2) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity2) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                    ShareDataWrapService shareDataWrapService = wrap;
                    shareDataWrapService.getClass();
                    if (shareDataWrapService.LIZ.publishService().isPublishActivity(activity2)) {
                        ApplicationHolder.getApplication().unregisterActivityLifecycleCallbacks(this);
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity2, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                    C535900KtF.LJ("InfiniShareHelper", "onCreate");
                    ShareDataWrapService shareDataWrapService = wrap;
                    shareDataWrapService.getClass();
                    if (shareDataWrapService.LIZ.publishService().isPublishActivity(activity2)) {
                        C535900KtF.LJ("InfiniShareHelper", "next.invoke");
                        next.invoke(wrap.LIZIZ);
                    }
                }
            });
            Callback callback = new Callback();
            IntentCallbackDsl intentCallbackDsl = new IntentCallbackDsl();
            intentCallbackDsl.defaultIntentTransient(new ALambdaS141S1200000_12(shareModel, wrap, creationId, 11));
            callback.setIntentCallback(intentCallbackDsl);
            String str2 = shareModel.mExtras;
            if (str2 != null) {
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    if (Intrinsics.areEqual(jSONObject.optString("share_from"), "vicut_export_dialog_click_share")) {
                        String strOptString = jSONObject.optString("enter_from");
                        String strOptString2 = jSONObject.optString("vc_activity_id");
                        String strOptString3 = jSONObject.optString("vc_activity_name");
                        bizDataCompatBizData.setEnterFrom(strOptString);
                        Challenge challenge = new Challenge(null, new ArrayList());
                        challenge.setChallengeIdList(CollectionsKt__CollectionsKt.mutableListOf(strOptString3));
                        publishComposerDsl.setChallenge(challenge);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("vc_activity_id", strOptString2);
                        jSONObject2.put("vc_activity_name", strOptString3);
                        com.ss.ugc.aweme.creation.Activity activity2 = new com.ss.ugc.aweme.creation.Activity(null, null, null, null);
                        activity2.setActivityMobJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                        bizDataCompatBizData.setActivity(activity2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.sha.ha.inf135", "hshex", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            C535900KtF.LJ("InfiniShareHelper", "videoComposerService.startPublish");
            iComposerServiceComposerService.startPublish(activity, editorComposerInfiniEditor, publishComposerDsl, bizDataCompatBizData, dataConfig, callback);
            return;
        }
        Callback callback2 = new Callback();
        callback2.setEditCallback(new EditCallback() { // from class: com.ss.android.ugc.aweme.openplatform.share.handler.InfiniShareHelper$shareWithInfiniComposer$2
            @Override // com.ss.android.ugc.aweme.services.composer.edit.EditCallback
            public boolean isRemainInIntent() {
                return EditCallback.DefaultImpls.isRemainInIntent(this);
            }

            @Override // com.ss.android.ugc.aweme.services.composer.edit.EditCallback
            public void onIntentAction(Intent intent) {
                Intrinsics.checkNotNullParameter(intent, "intent");
                C0LDI.LIZ(intent, shareModel, wrap, creationId);
            }

            @Override // com.ss.android.ugc.aweme.services.composer.edit.EditCallback
            public void onNavEditAction(boolean z3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("endAction=");
                sb.append(z3);
                C535900KtF.LJ("InfiniShareHelper", StringBuilderCache.release(sb));
                next.invoke(wrap.LIZIZ);
            }
        });
        C535900KtF.LJ("InfiniShareHelper", " videoComposerService.startEditor");
        IComposerService.DefaultImpls.startEditor$default(iComposerServiceComposerService, activity, editorComposerInfiniEditor, publishComposerDsl, bizDataCompatBizData, dataConfig, null, null, callback2, null, 256, null);
    }
}
