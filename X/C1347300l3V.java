package X;

import Y.ACListenerS63S0400000_9;
import Y.AObjectS121S0000000_28;
import Y.AObjectS196S0200000_28;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.services.DecoupleKt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.jsbridge.IToolExternalOpenMethod;
import com.ss.android.ugc.aweme.services.external.ui.PoiConfig;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.ugc.aweme.poi.POIModel;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0l3V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1347300l3V extends C815770Vsa implements IToolExternalOpenMethod {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;

    public C1347300l3V(WeakReference<Context> weakReference) {
        super(weakReference);
    }

    public final void LJ(WeakReference weakReference, JSONObject jSONObject) {
        JSONObject jSONObject2;
        try {
            Activity activity = ViewUtils.getActivity((Context) weakReference.get());
            if (activity == null || (jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "args")) == null) {
                return;
            }
            String strOptString = jSONObject2.optString("rate_id");
            this.e = strOptString;
            if (!TextUtils.isEmpty(strOptString) && LIZIZ(activity, jSONObject2)) {
                return;
            }
            LIZLLL(activity, jSONObject2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.rec13", "poiopsho4", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final boolean LIZIZ(final Activity activity, final JSONObject jSONObject) {
        final AwemeDraft awemeDraftQueryDraft;
        final IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull == null || (awemeDraftQueryDraft = orNull.draftService().queryDraft(2, this.e)) == null) {
            return false;
        }
        C1DRD c1drd = new C1DRD();
        String string = activity.getString(R.string.__res_0x7f116a82);
        C2260271DSc c2260271DSc = c1drd.LIZ;
        c2260271DSc.LIZ = string;
        c2260271DSc.LJIILL = false;
        c2260271DSc.LJIILLIIL = false;
        c1drd.LIZ(activity.getString(R.string.__res_0x7f110cca), new DialogInterface.OnClickListener() { // from class: X.0l3X
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                C1347300l3V c1347300l3V = this.a;
                IExternalService iExternalService = orNull;
                AwemeDraft awemeDraft = awemeDraftQueryDraft;
                Activity activity2 = activity;
                JSONObject jSONObject2 = jSONObject;
                c1347300l3V.getClass();
                iExternalService.draftService().deleteDraft(2, awemeDraft, "checkDraft2");
                c1347300l3V.LIZLLL(activity2, jSONObject2);
            }
        });
        c1drd.LIZIZ(activity.getString(R.string.__res_0x7f111e60), new ACListenerS63S0400000_9(this, orNull, activity, awemeDraftQueryDraft, 1));
        CreativeStyleDialogFactory.LIZ(activity, 1510, c1drd).show();
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.external.jsbridge.IToolExternalOpenMethod
    public final void deal(final IToolExternalOpenMethod.IMsg iMsg, JSONObject jSONObject) {
        boolean z = !CreativePermissionManager.LJ(25, this.mContextRef.get());
        PermissionResultListener permissionResultListener = new PermissionResultListener() { // from class: X.0l3Z
            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
            public final void onResult(boolean z2, List list, List list2) {
                C1347300l3V.LIZ(this.a, iMsg, z2, list);
            }
        };
        if (z) {
            CreativePermissionManager.LJJI((FragmentActivity) C815770Vsa.contextToActivity(this.mContextRef.get()), new String[]{"android.permission.CAMERA"}, 25, permissionResultListener);
        } else {
            permissionResultListener.onResult(true, new ArrayList(Arrays.asList("android.permission.CAMERA")), new ArrayList());
        }
    }

    public final void LIZLLL(Activity activity, JSONObject jSONObject) {
        final String string = UUID.randomUUID().toString();
        final String strOptString = jSONObject.optString("shoot_way");
        this.b = jSONObject.optString("enter_from");
        this.c = jSONObject.optString("poi_id");
        this.d = jSONObject.optString("challenge_id");
        RecordConfig.Builder builder = new RecordConfig.Builder();
        builder.creationId(string);
        builder.enterFrom(this.b);
        builder.shootWay(strOptString);
        builder.isFromJSB(true);
        String strOptString2 = jSONObject.optString("effect_id");
        if (!TextUtils.isEmpty(this.d)) {
            builder.challengeId(this.d);
            builder.tagId(this.d);
        }
        if (!TextUtils.isEmpty(this.c)) {
            POIModel pOIModel = new POIModel();
            String strOptString3 = jSONObject.optString("poi_name");
            pOIModel.setSelectPoiId(this.c);
            pOIModel.setSelectPoiName(strOptString3);
            pOIModel.setSourcePoiId(this.c);
            pOIModel.setSourcePoiName(strOptString3);
            pOIModel.setPoiRatingId(this.e);
            builder.poiSticker(new PoiConfig(pOIModel, strOptString2, this.d));
            builder.tagId(this.d);
        }
        IExternalService.Companion.asyncSpi(activity).execute(new AObjectS196S0200000_28(activity, builder, 8));
        CreativeMonitorExperiment.LJII("shoot", new Function1() { // from class: X.0l3W
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                C1347300l3V c1347300l3V = this.a;
                String str = strOptString;
                String str2 = string;
                EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
                c1347300l3V.getClass();
                eventMapBuilder.appendParam("shoot_way", str);
                eventMapBuilder.appendParam("creation_id", str2);
                if (!TextUtils.isEmpty(c1347300l3V.b)) {
                    eventMapBuilder.appendParam("enter_from", c1347300l3V.b);
                }
                if (!TextUtils.isEmpty(c1347300l3V.d)) {
                    eventMapBuilder.appendParam("tag_id", c1347300l3V.d);
                }
                if (!TextUtils.isEmpty(c1347300l3V.c)) {
                    eventMapBuilder.appendParam("poi_id", c1347300l3V.c);
                }
                eventMapBuilder.appendParam(AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams());
                return null;
            }
        });
    }

    public static /* synthetic */ void LIZ(C1347300l3V c1347300l3V, IToolExternalOpenMethod.IMsg iMsg, boolean z, List list) throws JSONException {
        JSONObject jSONObject;
        Object obj;
        c1347300l3V.getClass();
        if (z && list.size() > 0) {
            try {
                String string = JSONObjectProtectorUtils.getString(iMsg.getParams(), "type");
                if (TextUtils.equals("poi_shoot", string)) {
                    c1347300l3V.LJ(c1347300l3V.mContextRef, iMsg.getParams());
                    return;
                }
                iMsg.setFunc("open");
                iMsg.getParams().put("type", "openRecord");
                if (iMsg.getParams().has("args")) {
                    jSONObject = JSONObjectProtectorUtils.getJSONObject(iMsg.getParams(), "args");
                    jSONObject.put("recordOrigin", "jsBridge");
                    if ("challenge".equals(string)) {
                        jSONObject.put("id", jSONObject.get("challenge_id"));
                        jSONObject.put("recordParam", "challenge");
                    } else if ("music".equals(string)) {
                        jSONObject.put("id", jSONObject.get("music_id"));
                        jSONObject.put("recordParam", "music");
                    } else if ("effect".equals(string)) {
                        if (jSONObject.has("effect_id")) {
                            jSONObject.put("id", jSONObject.get("effect_id"));
                        }
                        jSONObject.put("recordParam", "sticker");
                        if (jSONObject.has("effect_meta_info")) {
                            jSONObject.put("effect_meta_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSONObjectProtectorUtils.getJSONObject(jSONObject, "effect_meta_info")));
                        }
                        if (jSONObject.has("effect_image")) {
                            jSONObject.put("effect_image", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSONObjectProtectorUtils.getJSONObject(jSONObject, "effect_image")));
                        }
                    } else if ("donation".equals(string)) {
                        jSONObject.put("id", jSONObject.get("charity_id"));
                        jSONObject.put("recordParam", "donation");
                    } else if ("star_atlas".equals(string)) {
                        jSONObject.put("id", jSONObject.get("star_atlas_id"));
                        jSONObject.put("recordParam", "star_atlas");
                        jSONObject.put("star_atlas_object", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSONObjectProtectorUtils.getJSONObject(iMsg.getParams(), "args")));
                    } else if ("tcm".equals(string)) {
                        jSONObject.put("recordParam", "tcm");
                        jSONObject.put("star_atlas_object", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSONObjectProtectorUtils.getJSONObject(iMsg.getParams(), "args")));
                    } else if (TextUtils.equals("task", string)) {
                        jSONObject.put("id", jSONObject.get("task_id"));
                        jSONObject.put("shoot_way", jSONObject.get("shoot_way"));
                        jSONObject.put("enter_from", jSONObject.get("enter_from"));
                        jSONObject.put("recordParam", "task_platform");
                        String str = "0";
                        if (!jSONObject.optBoolean("has_shopping_cart_authority", true)) {
                            obj = "0";
                        } else {
                            obj = ProfileManager.VERSION;
                        }
                        jSONObject.put("has_shopping_cart_authority", obj);
                        if (jSONObject.optBoolean("is_limited", false)) {
                            str = ProfileManager.VERSION;
                        }
                        jSONObject.put("is_limited", str);
                        c1347300l3V.a = JSONObjectProtectorUtils.getString(jSONObject, "task_id");
                        c1347300l3V.b = JSONObjectProtectorUtils.getString(jSONObject, "enter_from");
                    }
                    try {
                        jSONObject.put("group", ProfileManager.VERSION);
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.rec13", "lam71", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return;
                    }
                } else {
                    jSONObject = null;
                }
                if (TextUtils.equals("task", string)) {
                    DecoupleKt.getCommerceService(C2268221DjV.LIZ()).legacyCommerceService().LIZ(JSONObjectProtectorUtils.getString(jSONObject, "task_id"), new AObjectS121S0000000_28(7), new AObjectS196S0200000_28(c1347300l3V, iMsg, 7));
                } else {
                    c1347300l3V.open(iMsg.getParams());
                }
            } catch (Exception e2) {
                e = e2;
            }
        }
    }
}
