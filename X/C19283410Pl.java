package X;

import android.content.Context;
import android.net.Uri;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.anchor.api.AnchorApi;
import com.ss.android.ugc.aweme.anchor.api.model.AnchorCell;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.miniapp_api.settings.BdpVideoMountSecurityMoney;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.10Pl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19283410Pl {
    public static final C19283410Pl LIZ = new C19283410Pl();

    public static void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DmtToast.makeNeutralToast(context, context.getString(R.string.__res_0x7f112314)).show();
    }

    public static boolean LIZJ(JSONObject jSONObject) {
        String string;
        String strOptString;
        String strOptString2;
        InterfaceC1384310m1C interfaceC1384310m1CLIZLLL = C19452010wl.LIZIZ.LIZLLL();
        if (jSONObject != null) {
            string = JSONObjectProtectorUtils.getString(jSONObject, "enter_from");
        } else {
            string = null;
        }
        if (!interfaceC1384310m1CLIZLLL.LIZLLL(string)) {
            return false;
        }
        if (jSONObject != null) {
            strOptString = jSONObject.optString("enter_method");
        } else {
            strOptString = null;
        }
        if (!StringsKt__StringsJVMKt.equals$default(strOptString, "click_comment_icon", false, 2, null)) {
            if (jSONObject != null) {
                strOptString2 = jSONObject.optString("enter_method");
            } else {
                strOptString2 = null;
            }
            if (!StringsKt__StringsJVMKt.equals$default(strOptString2, "click_danmu", false, 2, null)) {
                return false;
            }
        }
        return true;
    }

    public static String LIZIZ(AnchorCell anchorCell, C106W c106w, String str, boolean z) {
        if (!Intrinsics.areEqual(str, "recently_Add")) {
            if (Intrinsics.areEqual(str, "search_result")) {
                return "search";
            }
            if (c106w != null) {
                if (c106w.LLJLLL(anchorCell) || z) {
                    return "recently";
                }
                return "recommend";
            }
            return "recommend";
        }
        return "recently";
    }

    public static void LJFF(AnchorCell cell, C106W c106w, String fragmentType, int i, String str, boolean z) {
        String shootWay;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(cell, "cell");
        Intrinsics.checkNotNullParameter(fragmentType, "fragmentType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (i >= 0) {
            eventMapBuilderNewBuilder.appendParam("bind_mp_order", i);
        }
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            eventMapBuilderNewBuilder.appendParam("recommend_reason", str);
        }
        String strLIZIZ = LIZIZ(cell, c106w, fragmentType, z);
        if (c106w == null || (shootWay = c106w.getShootWay()) == null) {
            shootWay = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", "publish_anchor_point");
        eventMapBuilderNewBuilder.appendParam("position", strLIZIZ);
        eventMapBuilderNewBuilder.appendParam("mp_id", cell.getId());
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, MicroConstants.Scene.PUBLISH_ANCHOR_POINT);
        eventMapBuilderNewBuilder.appendParam("launch_from", "publish_anchor_point");
        eventMapBuilderNewBuilder.appendParam("location", strLIZIZ);
        if (BdpApiUtils.isMicroAppSchema(cell.LIZLLL())) {
            str2 = "micro_app";
        } else {
            str2 = "micro_game";
        }
        eventMapBuilderNewBuilder.appendParam("_param_for_special", str2);
        eventMapBuilderNewBuilder.appendParam("entrance_form", "solid_entrance");
        if (!Intrinsics.areEqual(shootWay, "mp_record") && !Intrinsics.areEqual(shootWay, "microapp_upload_video")) {
            str3 = "publish_page";
        } else {
            str3 = "mp_shoot_dy";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", str3);
        if (!BdpApiUtils.isMicroAppSchema(cell.LIZLLL())) {
            strLIZIZ = "publish_page";
        }
        eventMapBuilderNewBuilder.appendParam("enter_position", strLIZIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.anchor.AnchorBaseUtils", "com.ss.android.ugc.aweme.anchor.AnchorBaseUtils", "reportMiniAppAnchorShow", "(Lcom/ss/android/ugc/aweme/anchor/api/model/AnchorCell;Lcom/ss/android/ugc/aweme/anchor/IFragmentNavigation;Ljava/lang/String;ILjava/lang/String;Z)V", "0");
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [T, X.10E2] */
    public static void LIZLLL(final Context context, final AnchorCell cell, final C106W c106w, final String fragmentType, final int i, final String str, final boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cell, "cell");
        Intrinsics.checkNotNullParameter(fragmentType, "fragmentType");
        if (BdpApiUtils.isMicroAppSchema(cell.LIZLLL()) && BdpVideoMountSecurityMoney.INSTANCE.getEnable()) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = new JsEventSubscriber(context, cell, c106w, fragmentType, i, str, z) { // from class: X.10E2
                public final Context a;
                public final AnchorCell b;
                public final C106W c;
                public final String d;
                public final int e;
                public final String f;
                public final boolean g;

                @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                    Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                    C19283410Pl c19283410Pl = C19283410Pl.LIZ;
                    Context context2 = this.a;
                    AnchorCell anchorCell = this.b;
                    C106W c106w2 = this.c;
                    String str2 = this.d;
                    int i2 = this.e;
                    String str3 = this.f;
                    boolean z2 = this.g;
                    c19283410Pl.getClass();
                    C19283410Pl.LJ(context2, anchorCell, c106w2, str2, i2, str3, z2);
                }

                {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(cell, "cell");
                    Intrinsics.checkNotNullParameter(fragmentType, "fragmentType");
                    this.a = context;
                    this.b = cell;
                    this.c = c106w;
                    this.d = fragmentType;
                    this.e = i;
                    this.f = str;
                    this.g = z;
                }
            };
            IRetrofit iRetrofit = AnchorApi.LIZ;
            String id = cell.getId();
            if (id == null) {
                id = "";
            }
            ((AnchorApi.RealApi) AnchorApi.LIZ.create(AnchorApi.RealApi.class)).getPreCheckResponse(new C2510509ls(id)).continueWith(new Continuation() { // from class: X.10Pk
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    BaseResponse baseResponse;
                    C2510609lt c2510609ltLJJLIIIJLJLI;
                    String shootWay;
                    String str2;
                    if (task != null && (baseResponse = (BaseResponse) task.getResult()) != null && baseResponse.status_code == 0) {
                        AnchorApi.RealApi.PreModifyCheckResponse preModifyCheckResponse = (AnchorApi.RealApi.PreModifyCheckResponse) task.getResult();
                        if (preModifyCheckResponse != null && (c2510609ltLJJLIIIJLJLI = preModifyCheckResponse.LJJLIIIJLJLI()) != null && c2510609ltLJJLIIIJLJLI.LIZ()) {
                            BulletSdk bulletSdk = BulletSdk.INSTANCE;
                            Context context2 = context;
                            C19283410Pl c19283410Pl = C19283410Pl.LIZ;
                            AnchorCell anchorCell = cell;
                            C106W c106w2 = c106w;
                            String str3 = fragmentType;
                            boolean z2 = z;
                            c19283410Pl.getClass();
                            if (c106w2 == null || (shootWay = c106w2.getShootWay()) == null) {
                                shootWay = "";
                            }
                            Uri.Builder builderBuildUpon = Uri.parse(BdpVideoMountSecurityMoney.INSTANCE.getSchema()).buildUpon();
                            String strLIZIZ = C19283410Pl.LIZIZ(anchorCell, c106w2, str3, z2);
                            builderBuildUpon.appendQueryParameter(Constants.APP_ID, anchorCell.getId());
                            builderBuildUpon.appendQueryParameter("mp_name", anchorCell.LIZJ());
                            builderBuildUpon.appendQueryParameter("entrance_form", "solid_entrance");
                            if (!Intrinsics.areEqual(shootWay, "mp_record") && !Intrinsics.areEqual(shootWay, "microapp_upload_video")) {
                                str2 = "publish_page";
                            } else {
                                str2 = "mp_shoot_dy";
                            }
                            builderBuildUpon.appendQueryParameter("enter_from_merge", str2);
                            if (!BdpApiUtils.isMicroAppSchema(anchorCell.LIZLLL())) {
                                strLIZIZ = "publish_page";
                            }
                            builderBuildUpon.appendQueryParameter("enter_position", strLIZIZ);
                            Uri uriBuild = builderBuildUpon.build();
                            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                            RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
                            final Ref.ObjectRef<JsEventSubscriber> objectRef2 = objectRef;
                            routerOpenConfig.setUiLifecycleListener(new C543870LEo() { // from class: X.0cEb
                                @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                                public final void onClose(IBulletUIComponent component) {
                                    Intrinsics.checkNotNullParameter(component, "component");
                                    JsEventSubscriber jsEventSubscriber = objectRef2.element;
                                    Intrinsics.checkNotNull(jsEventSubscriber);
                                    EventCenter.unregisterJsEventSubscriber("open_ability_closeTipDialog", jsEventSubscriber);
                                    objectRef2.element = null;
                                }

                                @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                                public final void onLoadSuccess(IBulletUIComponent component) {
                                    Intrinsics.checkNotNullParameter(component, "component");
                                    JsEventSubscriber jsEventSubscriber = objectRef2.element;
                                    Intrinsics.checkNotNull(jsEventSubscriber);
                                    EventCenter.registerJsEventSubscriber("open_ability_closeTipDialog", jsEventSubscriber);
                                }
                            });
                            if (!bulletSdk.open(context2, uriBuild, routerOpenConfig, "default_bid")) {
                                C19283410Pl.LJ(context, cell, c106w, fragmentType, i, str, z);
                            }
                        } else {
                            C19283410Pl c19283410Pl2 = C19283410Pl.LIZ;
                            Context context3 = context;
                            AnchorCell anchorCell2 = cell;
                            C106W c106w3 = c106w;
                            String str4 = fragmentType;
                            int i2 = i;
                            String str5 = str;
                            boolean z3 = z;
                            c19283410Pl2.getClass();
                            C19283410Pl.LJ(context3, anchorCell2, c106w3, str4, i2, str5, z3);
                        }
                    } else {
                        C19283410Pl c19283410Pl3 = C19283410Pl.LIZ;
                        Context context4 = context;
                        AnchorCell anchorCell3 = cell;
                        C106W c106w4 = c106w;
                        String str6 = fragmentType;
                        int i3 = i;
                        String str7 = str;
                        boolean z4 = z;
                        c19283410Pl3.getClass();
                        C19283410Pl.LJ(context4, anchorCell3, c106w4, str6, i3, str7, z4);
                    }
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
            return;
        }
        LJ(context, cell, c106w, fragmentType, i, str, z);
    }

    public static void LJ(Context context, AnchorCell cell, C106W c106w, String fragmentType, int i, String str, boolean z) {
        String shootWay;
        String str2;
        String str3;
        String schema;
        String str4;
        String from;
        String channel;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cell, "cell");
        Intrinsics.checkNotNullParameter(fragmentType, "fragmentType");
        if (BdpApiUtils.isAppBrandSchema(cell.LIZLLL())) {
            String strLIZIZ = LIZIZ(cell, c106w, fragmentType, z);
            IMiniAppService service = MiniAppServiceProxy.inst().getService();
            ExtraParams.Builder builder = new ExtraParams.Builder();
            builder.enterFrom("publish_anchor_point");
            String PUBLISH_ANCHOR_POINT = MicroConstants.Scene.PUBLISH_ANCHOR_POINT;
            builder.scene(PUBLISH_ANCHOR_POINT);
            builder.position(strLIZIZ);
            ExtraParams extraParamsBuild = builder.build();
            if (c106w == null || (shootWay = c106w.getShootWay()) == null) {
                shootWay = "";
            }
            if (!Intrinsics.areEqual(shootWay, "mp_record") && !Intrinsics.areEqual(shootWay, "microapp_upload_video")) {
                str2 = "publish_page";
            } else {
                str2 = "mp_shoot_dy";
            }
            SchemaInfo.Builder builder2 = new SchemaInfo.Builder(cell.LIZLLL());
            builder2.bdpLogLaunchFrom("publish_anchor_point");
            builder2.bdpLogLocation(strLIZIZ);
            Intrinsics.checkNotNullExpressionValue(PUBLISH_ANCHOR_POINT, "PUBLISH_ANCHOR_POINT");
            builder2.scene(PUBLISH_ANCHOR_POINT);
            builder2.launchMode(SchemaInfo.LaunchMode.HOST_STACK);
            builder2.bdpLogField("entrance_form", "solid_entrance");
            builder2.bdpLogField("enter_from_merge", str2);
            if (!BdpApiUtils.isMicroAppSchema(cell.LIZLLL())) {
                str3 = "publish_page";
            } else {
                str3 = strLIZIZ;
            }
            builder2.bdpLogField("enter_position", str3);
            if (c106w != null && (channel = c106w.getChannel()) != null && !StringsKt__StringsKt.isBlank(channel)) {
                builder2.bdpLogField("channel", channel);
            }
            if (c106w != null && (from = c106w.getFrom()) != null && !StringsKt__StringsKt.isBlank(from)) {
                builder2.bdpLogField("from", from);
            }
            SchemaInfo schemaInfoBuild = builder2.build();
            if (schemaInfoBuild != null) {
                schema = schemaInfoBuild.toSchema();
            } else {
                schema = null;
            }
            service.openMiniApp(context, schema, extraParamsBuild);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (i >= 0) {
                eventMapBuilderNewBuilder.appendParam("bind_mp_order", i);
            }
            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                eventMapBuilderNewBuilder.appendParam("recommend_reason", str);
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", "publish_anchor_point");
            eventMapBuilderNewBuilder.appendParam("position", strLIZIZ);
            eventMapBuilderNewBuilder.appendParam("mp_id", cell.getId());
            eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, PUBLISH_ANCHOR_POINT);
            eventMapBuilderNewBuilder.appendParam("launch_from", "publish_anchor_point");
            eventMapBuilderNewBuilder.appendParam("location", strLIZIZ);
            if (BdpApiUtils.isMicroAppSchema(cell.LIZLLL())) {
                str4 = "micro_app";
            } else {
                str4 = "micro_game";
            }
            eventMapBuilderNewBuilder.appendParam("_param_for_special", str4);
            eventMapBuilderNewBuilder.appendParam("entrance_form", "solid_entrance");
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", str2);
            if (!BdpApiUtils.isMicroAppSchema(cell.LIZLLL())) {
                strLIZIZ = "publish_page";
            }
            eventMapBuilderNewBuilder.appendParam("enter_position", strLIZIZ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.anchor.AnchorBaseUtils", "com.ss.android.ugc.aweme.anchor.AnchorBaseUtils", "realOpenMiniAppAnchor", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/anchor/api/model/AnchorCell;Lcom/ss/android/ugc/aweme/anchor/IFragmentNavigation;Ljava/lang/String;ILjava/lang/String;Z)V", "0");
            return;
        }
        AbstractC1566370qkq.LJIILLIIL(context, cell.LIZLLL(), false, null);
    }
}
