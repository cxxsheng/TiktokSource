package X;

import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.base.AbstractDialog;
import com.bytedance.scene.Scene;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.contact.ContactServiceImpl;
import com.ss.android.ugc.aweme.contact.api.IContactService;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fpC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1146230fpC extends AbstractC1122990fDi {
    public static void LIZJ(String str, Function3 function3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("err_message", str);
        jSONObject.put("err_code", 3);
        function3.invoke(1, "success", jSONObject);
    }

    @Override // X.AbstractC1122990fDi
    public final void LIZIZ(final Context context, final JSONObject jSONObject, final Function3<? super Integer, ? super String, ? super JSONObject, Unit> callback) throws JSONException {
        IContactService iContactServiceLIZJ;
        Object obj;
        Intrinsics.checkNotNullParameter(callback, "callback");
        String str = "";
        String strOptString = jSONObject.optString("enter_from", "");
        if (strOptString == null) {
            strOptString = "";
        }
        String strOptString2 = jSONObject.optString("enter_method", "");
        if (strOptString2 == null) {
            strOptString2 = "";
        }
        String strOptString3 = jSONObject.optString(Scene.SCENE_SERVICE, "permission_enter");
        if (strOptString3 != null) {
            str = strOptString3;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (context != null && (context instanceof Activity)) {
            C1146250fpE c1146250fpE = new C1146250fpE();
            c1146250fpE.LIZJ(strOptString);
            c1146250fpE.LIZIZ(strOptString2);
            c1146250fpE.LJ(str);
            C1146020for c1146020forLIZ = c1146250fpE.LIZ();
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IContactService.class, false);
            if (serviceFromMap != null) {
                iContactServiceLIZJ = (IContactService) serviceFromMap;
            } else {
                iContactServiceLIZJ = ContactServiceImpl.LIZJ();
            }
            AbstractDialog abstractDialogLIZLLL = iContactServiceLIZJ.LIZ().LIZLLL(context, c1146020forLIZ, new C1148410fsi() { // from class: X.0fpD
                @Override // X.C1148410fsi
                public final void LIZJ() throws JSONException {
                    if (!booleanRef.element) {
                        C1146230fpC c1146230fpC = this;
                        Function3<Integer, String, JSONObject, Unit> function3 = callback;
                        c1146230fpC.getClass();
                        C1146230fpC.LIZJ("user deny", function3);
                    }
                }

                @Override // X.C1148410fsi
                public final void LIZLLL() throws JSONException {
                    String strOptString4;
                    String strOptString5;
                    booleanRef.element = true;
                    C1146230fpC c1146230fpC = this;
                    JSONObject jSONObject2 = jSONObject;
                    c1146230fpC.getClass();
                    String strOptString6 = null;
                    if (jSONObject2 != null) {
                        strOptString4 = jSONObject2.optString("enter_from", "");
                    } else {
                        strOptString4 = null;
                    }
                    if (jSONObject2 != null) {
                        strOptString5 = jSONObject2.optString("enter_method", "");
                    } else {
                        strOptString5 = null;
                    }
                    if (jSONObject2 != null) {
                        strOptString6 = jSONObject2.optString(Scene.SCENE_SERVICE, "permission_result");
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_form", strOptString4);
                    eventMapBuilderNewBuilder.appendParam("enter_method", strOptString5);
                    eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, strOptString6);
                    eventMapBuilderNewBuilder.appendParam("status", "deny");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("address_list_permission", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.jsb.bridge.LuckycatContactsAuthAlert", "com.ss.android.ugc.aweme.jsb.bridge.LuckycatContactsAuthAlert", "mobContactsPermissionRefuse", "(Lorg/json/JSONObject;)V", "0");
                    C1146230fpC c1146230fpC2 = this;
                    Function3<Integer, String, JSONObject, Unit> function3 = callback;
                    c1146230fpC2.getClass();
                    C1146230fpC.LIZJ("user deny", function3);
                }

                @Override // X.C1148410fsi
                public final void LJ() {
                    String strOptString4;
                    String strOptString5;
                    C1146230fpC c1146230fpC = this;
                    JSONObject jSONObject2 = jSONObject;
                    c1146230fpC.getClass();
                    String strOptString6 = null;
                    if (jSONObject2 != null) {
                        strOptString4 = jSONObject2.optString("enter_from", "");
                    } else {
                        strOptString4 = null;
                    }
                    if (jSONObject2 != null) {
                        strOptString5 = jSONObject2.optString("enter_method", "");
                    } else {
                        strOptString5 = null;
                    }
                    if (jSONObject2 != null) {
                        strOptString6 = jSONObject2.optString(Scene.SCENE_SERVICE, "permission_enter");
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_form", strOptString4);
                    eventMapBuilderNewBuilder.appendParam("enter_method", strOptString5);
                    eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, strOptString6);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("address_list_permission", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.jsb.bridge.LuckycatContactsAuthAlert", "com.ss.android.ugc.aweme.jsb.bridge.LuckycatContactsAuthAlert", "mobContactsPermissionDialogShow", "(Lorg/json/JSONObject;)V", "0");
                }

                @Override // X.C1148410fsi
                public final void LIZIZ() {
                    String strOptString4;
                    String strOptString5;
                    booleanRef.element = true;
                    C1146230fpC c1146230fpC = this;
                    JSONObject jSONObject2 = jSONObject;
                    c1146230fpC.getClass();
                    String strOptString6 = null;
                    if (jSONObject2 != null) {
                        strOptString4 = jSONObject2.optString("enter_from", "");
                    } else {
                        strOptString4 = null;
                    }
                    if (jSONObject2 != null) {
                        strOptString5 = jSONObject2.optString("enter_method", "");
                    } else {
                        strOptString5 = null;
                    }
                    if (jSONObject2 != null) {
                        strOptString6 = jSONObject2.optString(Scene.SCENE_SERVICE, "permission_result");
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_form", strOptString4);
                    eventMapBuilderNewBuilder.appendParam("enter_method", strOptString5);
                    eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, strOptString6);
                    eventMapBuilderNewBuilder.appendParam("status", "confirm");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("address_list_permission", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.jsb.bridge.LuckycatContactsAuthAlert", "com.ss.android.ugc.aweme.jsb.bridge.LuckycatContactsAuthAlert", "mobContactsPermissionConfirm", "(Lorg/json/JSONObject;)V", "0");
                    if (C19343610fH.LIZIZ.LIZIZ().LIZLLL() != 1) {
                        return;
                    }
                    final C1146230fpC c1146230fpC2 = this;
                    final Function3<Integer, String, JSONObject, Unit> function3 = callback;
                    final Context context2 = context;
                    InterfaceC1550930qLw interfaceC1550930qLw = new InterfaceC1550930qLw() { // from class: X.0KxN
                        @Override // X.InterfaceC1550930qLw
                        public final void onGranted() throws JSONException {
                            C1146230fpC c1146230fpC3 = c1146230fpC2;
                            Function3<Integer, String, JSONObject, Unit> function32 = function3;
                            c1146230fpC3.getClass();
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("err_message", "");
                            jSONObject3.put("err_code", 1);
                            function32.invoke(1, "success", jSONObject3);
                        }

                        /* JADX WARN: Removed duplicated region for block: B:12:0x008b  */
                        @Override // X.InterfaceC1550930qLw
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void onDenied(java.lang.String r15) throws org.json.JSONException {
                            /*
                                r14 = this;
                                X.0fpC r0 = r1
                                kotlin.jvm.functions.Function3<java.lang.Integer, java.lang.String, org.json.JSONObject, kotlin.Unit> r5 = r2
                                r0.getClass()
                                r2 = 1
                                java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
                                org.json.JSONObject r3 = new org.json.JSONObject
                                r3.<init>()
                                java.lang.String r1 = "err_message"
                                java.lang.String r0 = ""
                                r3.put(r1, r0)
                                java.lang.String r1 = "err_code"
                                r0 = 2
                                r3.put(r1, r0)
                                java.lang.String r0 = "success"
                                r5.invoke(r4, r0, r3)
                                android.content.Context r10 = r3
                                java.lang.String r0 = "null cannot be cast to non-null type android.app.Activity"
                                kotlin.jvm.internal.Intrinsics.checkNotNull(r10, r0)
                                android.app.Activity r10 = (android.app.Activity) r10
                                r1 = 102609(0x190d1, float:1.43786E-40)
                                boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r10)
                                java.lang.String r3 = "android.permission.READ_CONTACTS"
                                if (r0 != 0) goto L8b
                                java.lang.Object[] r11 = new java.lang.Object[r2]
                                r5 = 0
                                r11[r5] = r3
                                boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r10, r11)
                                if (r0 != 0) goto L8b
                                com.bytedance.helios.statichook.api.HeliosApiHook r6 = new com.bytedance.helios.statichook.api.HeliosApiHook
                                r6.<init>()
                                com.bytedance.helios.statichook.api.ExtraInfo r13 = new com.bytedance.helios.statichook.api.ExtraInfo
                                java.lang.String r0 = "(Ljava/lang/String;)Z"
                                r13.<init>(r5, r0)
                                r4 = 616492707(0x24beeea3, float:8.280363E-17)
                                java.lang.String r1 = java.lang.String.valueOf(r4)
                                java.lang.String r0 = "auto_cert_"
                                java.lang.String r0 = r0.concat(r1)
                                r13.proxyCallerToken = r0
                                r13.setHashTokenValue(r4)
                                r13.psm = r5
                                r7 = 102609(0x190d1, float:1.43786E-40)
                                java.lang.String r8 = "android/app/Activity"
                                java.lang.String r9 = "shouldShowRequestPermissionRationale"
                                java.lang.String r12 = "boolean"
                                com.bytedance.helios.statichook.api.Result r1 = r6.preInvoke(r7, r8, r9, r10, r11, r12, r13)
                                boolean r0 = r1.isIntercept()
                                if (r0 == 0) goto L8b
                                java.lang.Object r0 = r1.getReturnValue()
                                java.lang.Boolean r0 = (java.lang.Boolean) r0
                                boolean r0 = r0.booleanValue()
                            L7f:
                                if (r0 != 0) goto L8a
                                com.bytedance.bdp.bdpbase.util.ToastUtils r3 = com.bytedance.bdp.bdpbase.util.ToastUtils.INSTANCE
                                android.content.Context r1 = r3
                                java.lang.String r0 = "你已禁止该权限，需在系统设置中手动开启"
                                r3.showToast(r1, r0, r2)
                            L8a:
                                return
                            L8b:
                                boolean r0 = r10.shouldShowRequestPermissionRationale(r3)
                                goto L7f
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C538460KxN.onDenied(java.lang.String):void");
                        }
                    };
                    LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
                    Context context3 = context;
                    Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type android.app.Activity");
                    luckyCatConfigManager.requestPermissions((Activity) context3, new String[]{"android.permission.READ_CONTACTS"}, interfaceC1550930qLw);
                }
            });
            if (abstractDialogLIZLLL != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(abstractDialogLIZLLL);
                obj = Unit.INSTANCE;
            } else {
                LIZJ("dialog is null", callback);
                obj = this;
            }
            if (obj != null) {
                return;
            }
        }
        LIZJ("context is null or not activity", callback);
    }
}
